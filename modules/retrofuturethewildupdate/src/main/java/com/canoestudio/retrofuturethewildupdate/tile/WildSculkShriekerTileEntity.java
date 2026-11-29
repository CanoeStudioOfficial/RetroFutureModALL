package com.canoestudio.retrofuturethewildupdate.tile;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.WildNetwork;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkShriekerBlock;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityWarden;
import com.canoestudio.retrofuturethewildupdate.common.vibration.SculkVibrationQueue;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildVibrations;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildWardenWarning;
import com.canoestudio.retrofuturethewildupdate.potion.PotionDarkness;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public final class WildSculkShriekerTileEntity extends TileEntity
        implements ITickable, WildVibrations.Receiver {
    private final SculkVibrationQueue vibrations = new SculkVibrationQueue();
    private long shriekEnds;
    private int warning;

    @Override
    public boolean shouldRefresh(World world, BlockPos pos,
                                 IBlockState previous,
                                 IBlockState replacement) {
        return previous.getBlock() != replacement.getBlock();
    }

    @Override
    public void onLoad() {
        WildVibrations.track(world, this);
    }

    @Override
    public void invalidate() {
        if (world != null) {
            WildVibrations.untrack(world, this);
        }
        super.invalidate();
    }

    @Override
    public void onChunkUnload() {
        WildVibrations.untrack(world, this);
    }

    @Override
    public BlockPos vibrationPosition() {
        return pos;
    }

    @Override
    public int vibrationRadius() {
        return 8;
    }

    @Override
    public boolean accepts(WildVibrations.Event event, int frequency,
                           BlockPos origin, @Nullable Entity source) {
        return event == WildVibrations.Event.SENSOR_CLICK
                && !isInvalid() && shriekEnds == 0L
                && vibrations.canReceive()
                && WildWardenWarning.eligible(
                        WildWardenWarning.player(source));
    }

    @Override
    public void offer(WildVibrations.Event event, int frequency,
                      Vec3d origin, @Nullable Entity source,
                      float distance, long tick) {
        EntityPlayerMP player = WildWardenWarning.player(source);
        if (player != null) {
            vibrations.offer(event, frequency, origin, player, distance,
                    tick);
            markDirty();
        }
    }

    public void onStep(Entity entity) {
        tryShriek(WildWardenWarning.player(entity));
    }

    private void tryShriek(@Nullable EntityPlayerMP player) {
        if (!(world instanceof WorldServer)
                || !WildWardenWarning.eligible(player)
                || player.world != world) {
            return;
        }
        IBlockState state = world.getBlockState(pos);
        if (state.getBlock() != WildBlocks.SCULK_SHRIEKER
                || state.getValue(WildSculkShriekerBlock.SHRIEKING)) {
            return;
        }
        boolean responds = canRespond(state);
        warning = responds
                ? WildWardenWarning.warn((WorldServer) world, pos, player) : 0;
        if (responds && warning == 0) {
            return;
        }
        shriekEnds = world.getTotalWorldTime() + 90L;
        world.setBlockState(pos, state.withProperty(
                WildSculkShriekerBlock.SHRIEKING, true), 2);
        WildNetwork.sendSculkParticles(world, pos,
                WildNetwork.SCULK_SHRIEK);
        if (!WaterloggedBlockApi.isWaterlogged(world, pos)) {
            world.playSound(null, pos, WildSounds.SCULK_SHRIEK,
                    SoundCategory.BLOCKS, 2.0F,
                    0.6F + world.rand.nextFloat() * 0.4F);
        }
        WildVibrations.emit(world, WildVibrations.Event.SHRIEK, pos,
                player, state);
        markDirty();
    }

    @Override
    public void update() {
        if (!(world instanceof WorldServer)) {
            return;
        }
        WorldServer server = (WorldServer) world;
        if (shriekEnds != 0L
                && world.getTotalWorldTime() >= shriekEnds) {
            shriekEnds = 0L;
            IBlockState state = world.getBlockState(pos);
            if (state.getBlock() != WildBlocks.SCULK_SHRIEKER) {
                return;
            }
            world.setBlockState(pos, state.withProperty(
                    WildSculkShriekerBlock.SHRIEKING, false), 3);
            respond(state);
        }
        if (vibrations.isPending()) {
            SculkVibrationQueue.Signal signal =
                    vibrations.tick(server, pos);
            if (signal != null) {
                tryShriek(WildWardenWarning.player(
                        signal.source(server)));
            }
            markDirty();
        }
    }

    public void respond(IBlockState state) {
        int level = warning;
        warning = 0;
        markDirty();
        if (!(world instanceof WorldServer) || level == 0
                || !canRespond(state)) {
            return;
        }
        WorldServer server = (WorldServer) world;
        if (level < WildWardenWarning.MAX_LEVEL
                || !EntityWarden.tryEmerge(server, pos)) {
            SoundEvent sound = level == 1
                    ? WildSounds.WARDEN_NEARBY_CLOSE
                    : level == 2 ? WildSounds.WARDEN_NEARBY_CLOSER
                            : WildSounds.WARDEN_NEARBY_CLOSEST;
            BlockPos soundPos = pos.add(world.rand.nextInt(21) - 10,
                    world.rand.nextInt(21) - 10,
                    world.rand.nextInt(21) - 10);
            world.playSound(null, soundPos, sound,
                    SoundCategory.HOSTILE, 5.0F, 1.0F);
        }
        PotionDarkness.applyAround(server, WildVibrations.center(pos),
                null, 40);
    }

    private boolean canRespond(IBlockState state) {
        return state.getValue(WildSculkShriekerBlock.CAN_SUMMON)
                && world.getDifficulty() != EnumDifficulty.PEACEFUL
                && world.getGameRules().getBoolean(
                        "minecraft:spawn_wardens");
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setLong("ShriekEnds", shriekEnds);
        compound.setInteger("Warning", warning);
        compound.setTag("Vibrations", vibrations.write());
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        shriekEnds = compound.getLong("ShriekEnds");
        warning = MathHelper.clamp(compound.getInteger("Warning"), 0,
                WildWardenWarning.MAX_LEVEL);
        vibrations.read(compound.getCompoundTag("Vibrations"));
    }
}
