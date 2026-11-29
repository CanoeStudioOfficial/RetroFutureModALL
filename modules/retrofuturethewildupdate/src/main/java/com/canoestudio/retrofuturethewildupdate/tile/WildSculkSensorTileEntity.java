package com.canoestudio.retrofuturethewildupdate.tile;

import java.util.UUID;
import javax.annotation.Nullable;

import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkSensorBlock;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildVibrations;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public final class WildSculkSensorTileEntity extends TileEntity
        implements ITickable, WildVibrations.Receiver {
    private static final int[] RESONANCE_NOTES = {
            0, 0, 2, 4, 6, 7, 9, 10, 12, 14, 15, 18, 19, 21, 22, 24
    };

    private Signal candidate;
    private Signal travelling;
    private int travelTicks;
    private boolean resendParticle;
    private long phaseEnd;
    private int power;
    private int frequency;

    public void onStep(Entity source) {
        BlockPos origin = source.getPosition();
        if (accepts(WildVibrations.Event.STEP, 1, origin, source)) {
            Vec3d center = source.getPositionVector();
            float distance = (float) center.distanceTo(
                    WildVibrations.center(pos));
            offer(WildVibrations.Event.STEP, 1, center, source, distance,
                    world.getTotalWorldTime());
        }
    }

    @Override
    public void onLoad() {
        super.onLoad();
        WildVibrations.track(world, this);
        resendParticle = travelling != null;
    }

    @Override
    public void invalidate() {
        if (world != null) {
            WildVibrations.untrack(world, this);
        }
        super.invalidate();
    }

    @Override
    public BlockPos vibrationPosition() {
        return pos;
    }

    @Override
    public int vibrationRadius() {
        return isCalibrated() ? 16 : 8;
    }

    @Override
    public boolean canTriggerAvoidVibration() {
        return !isInvalid() && travelling == null;
    }

    @Override
    public boolean accepts(WildVibrations.Event event, int eventFrequency,
                           BlockPos origin, @Nullable Entity source) {
        if (eventFrequency == 0 || world == null || isInvalid()
                || travelling != null || phaseEnd != 0L) {
            return false;
        }
        if (origin.equals(pos) && (event == WildVibrations.Event.BLOCK_PLACE
                || event == WildVibrations.Event.BLOCK_DESTROY)) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        if (!(state.getBlock() instanceof WildSculkSensorBlock)
                || state.getValue(WildSculkSensorBlock.PHASE)
                        != WildSculkSensorBlock.Phase.INACTIVE) {
            return false;
        }
        if (!isCalibrated()) {
            return true;
        }
        EnumFacing back = state.getValue(
                WildSculkSensorBlock.FACING).getOpposite();
        int filter = world.getRedstonePower(pos.offset(back), back);
        return filter == 0 || filter == eventFrequency;
    }

    @Override
    public void offer(WildVibrations.Event event, int eventFrequency,
                      Vec3d origin, @Nullable Entity source, float distance,
                      long tick) {
        if (candidate != null && (candidate.tick != tick
                || candidate.distance < distance
                || candidate.distance == distance
                        && candidate.frequency >= eventFrequency)) {
            return;
        }
        candidate = new Signal(tick, eventFrequency, origin,
                source == null ? null : source.getUniqueID(), distance);
        markDirty();
    }

    @Override
    public void update() {
        if (world == null || world.isRemote) {
            return;
        }
        long now = world.getTotalWorldTime();
        if (phaseEnd != 0L && now >= phaseEnd) {
            advancePhase(now);
        }
        if (travelling == null && candidate != null
                && candidate.tick < now) {
            travelling = candidate;
            candidate = null;
            travelTicks = MathHelper.ceil(travelling.distance);
            resendParticle = true;
            markDirty();
        }
        if (travelling == null) {
            return;
        }
        if (resendParticle) {
            if (travelTicks > 0) {
                com.canoestudio.retrofuturethewildupdate.WildNetwork
                        .sendVibration(world, travelling.origin, pos,
                                travelTicks);
            }
            resendParticle = false;
        }
        if (--travelTicks <= 0) {
            Signal signal = travelling;
            travelling = null;
            activate(signal, now);
            markDirty();
        }
    }

    private void activate(Signal signal, long now) {
        IBlockState state = world.getBlockState(pos);
        if (!(state.getBlock() instanceof WildSculkSensorBlock)
                || state.getValue(WildSculkSensorBlock.PHASE)
                        != WildSculkSensorBlock.Phase.INACTIVE) {
            return;
        }
        frequency = MathHelper.clamp(signal.frequency, 0, 15);
        power = Math.max(1, 15 - MathHelper.floor(
                15.0D / vibrationRadius() * signal.distance));
        phaseEnd = now + (isCalibrated() ? 10L : 30L);
        changePhase(state, WildSculkSensorBlock.Phase.ACTIVE);
        playClick(WildSounds.SCULK_SENSOR_CLICKING);
        Entity source = resolveSource(signal.source);
        WildVibrations.emit(world, WildVibrations.Event.SENSOR_CLICK,
                pos, source, state);
        resonateAmethyst(signal.source);
    }

    private void advancePhase(long now) {
        IBlockState state = world.getBlockState(pos);
        phaseEnd = 0L;
        if (!(state.getBlock() instanceof WildSculkSensorBlock)) {
            return;
        }
        if (state.getValue(WildSculkSensorBlock.PHASE)
                == WildSculkSensorBlock.Phase.ACTIVE) {
            power = 0;
            phaseEnd = now + 10L;
            changePhase(state, WildSculkSensorBlock.Phase.COOLDOWN);
        } else if (state.getValue(WildSculkSensorBlock.PHASE)
                == WildSculkSensorBlock.Phase.COOLDOWN) {
            changePhase(state, WildSculkSensorBlock.Phase.INACTIVE);
            playClick(WildSounds.SCULK_SENSOR_CLICKING_STOP);
        }
        markDirty();
    }

    private void changePhase(IBlockState state,
                             WildSculkSensorBlock.Phase phase) {
        world.setBlockState(pos, state.withProperty(
                WildSculkSensorBlock.PHASE, phase), 3);
        world.notifyNeighborsOfStateChange(pos.down(), state.getBlock(),
                false);
    }

    private void resonateAmethyst(@Nullable UUID sourceId) {
        Entity source = resolveSource(sourceId);
        for (EnumFacing side : EnumFacing.VALUES) {
            BlockPos adjacent = pos.offset(side);
            if (world.isBlockLoaded(adjacent, false)
                    && world.getBlockState(adjacent).getBlock()
                            == RFCBlocks.AMETHYST_BLOCK) {
                WildVibrations.resonate(world, adjacent, frequency, source);
                float pitch = (float) Math.pow(2.0D,
                        (RESONANCE_NOTES[frequency] - 12.0D) / 12.0D);
                world.playSound(null, adjacent, WildSounds.AMETHYST_RESONATE,
                        SoundCategory.BLOCKS, 1.0F, pitch);
            }
        }
    }

    @Nullable
    private Entity resolveSource(@Nullable UUID source) {
        if (source == null || !(world instanceof WorldServer)) {
            return null;
        }
        return ((WorldServer) world).getEntityFromUuid(source);
    }

    private void playClick(SoundEvent sound) {
        if (!com.canoestudio.retrofuturecore.api.WaterloggedBlockApi
                .isWaterlogged(world, pos)) {
            world.playSound(null, pos, sound, SoundCategory.BLOCKS, 1.0F,
                    0.8F + world.rand.nextFloat() * 0.2F);
        }
    }

    private boolean isCalibrated() {
        return getBlockType() == WildBlocks.CALIBRATED_SCULK_SENSOR;
    }

    public int getRedstonePower() {
        return power;
    }

    public int getComparatorPower() {
        return frequency;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setLong("PhaseEnd", phaseEnd);
        compound.setInteger("Power", power);
        compound.setInteger("Frequency", frequency);
        if (candidate != null) {
            compound.setTag("Candidate", candidate.write());
        }
        if (travelling != null) {
            compound.setTag("Travelling", travelling.write());
            compound.setInteger("TravelTicks", travelTicks);
        }
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        phaseEnd = compound.getLong("PhaseEnd");
        power = MathHelper.clamp(compound.getInteger("Power"), 0, 15);
        frequency = MathHelper.clamp(compound.getInteger("Frequency"), 0, 15);
        candidate = Signal.read(compound.getCompoundTag("Candidate"));
        travelling = Signal.read(compound.getCompoundTag("Travelling"));
        travelTicks = MathHelper.clamp(
                compound.getInteger("TravelTicks"), 0, 16);
    }

    @Override
    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState,
                                 IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }

    private static final class Signal {
        private final long tick;
        private final int frequency;
        private final Vec3d origin;
        @Nullable
        private final UUID source;
        private final float distance;

        private Signal(long tick, int frequency, Vec3d origin,
                       @Nullable UUID source, float distance) {
            this.tick = tick;
            this.frequency = frequency;
            this.origin = origin;
            this.source = source;
            this.distance = distance;
        }

        private NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.setLong("Tick", tick);
            tag.setInteger("Frequency", frequency);
            tag.setDouble("X", origin.x);
            tag.setDouble("Y", origin.y);
            tag.setDouble("Z", origin.z);
            tag.setFloat("Distance", distance);
            if (source != null) {
                tag.setUniqueId("Source", source);
            }
            return tag;
        }

        @Nullable
        private static Signal read(NBTTagCompound tag) {
            if (!tag.hasKey("Tick")) {
                return null;
            }
            int frequency = tag.getInteger("Frequency");
            if (frequency < 1 || frequency > 15) {
                return null;
            }
            return new Signal(tag.getLong("Tick"), frequency,
                    new Vec3d(tag.getDouble("X"), tag.getDouble("Y"),
                            tag.getDouble("Z")),
                    tag.hasUniqueId("Source")
                            ? tag.getUniqueId("Source") : null,
                    tag.getFloat("Distance"));
        }
    }
}
