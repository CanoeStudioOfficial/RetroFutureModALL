/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSculkSensor;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

public final class TileEntitySculkSensor
extends TileEntity
implements ITickable,
FFDVibrations.Receiver {
    private static final int[] RESONANCE_NOTES = new int[]{0, 0, 2, 4, 6, 7, 9, 10, 12, 14, 15, 18, 19, 21, 22, 24};
    private Signal candidate;
    private Signal travelling;
    private int travelTicks;
    private boolean resendParticle;
    private long phaseEnd;
    private int power;
    private int frequency;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public void onLoad() {
        FFDVibrations.track(this.field_145850_b, this);
        this.resendParticle = this.travelling != null;
    }

    public void func_145843_s() {
        if (this.field_145850_b != null) {
            FFDVibrations.untrack(this.field_145850_b, this);
        }
        super.func_145843_s();
    }

    public void onChunkUnload() {
        FFDVibrations.untrack(this.field_145850_b, this);
    }

    @Override
    public BlockPos vibrationPosition() {
        return this.field_174879_c;
    }

    @Override
    public int vibrationRadius() {
        return this.func_145838_q() == FFDBlocks.CALIBRATED_SCULK_SENSOR ? 16 : 8;
    }

    @Override
    public boolean canTriggerAvoidVibration() {
        return !this.func_145837_r() && this.travelling == null;
    }

    @Override
    public boolean accepts(FFDVibrations.Event event, int frequency, BlockPos origin, @Nullable Entity source) {
        if (frequency == 0 || this.func_145837_r() || this.travelling != null || this.phaseEnd != 0L || origin.equals((Object)this.field_174879_c) && (event == FFDVibrations.Event.BLOCK_PLACE || event == FFDVibrations.Event.BLOCK_DESTROY)) {
            return false;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockSculkSensor) || state.func_177229_b(BlockSculkSensor.PHASE) != BlockSculkSensor.Phase.INACTIVE) {
            return false;
        }
        if (state.func_177230_c() == FFDBlocks.CALIBRATED_SCULK_SENSOR) {
            EnumFacing back = ((EnumFacing)state.func_177229_b((IProperty)BlockSculkSensor.FACING)).func_176734_d();
            int filter = this.field_145850_b.func_175651_c(this.field_174879_c.func_177972_a(back), back);
            return filter == 0 || filter == frequency;
        }
        return true;
    }

    @Override
    public void offer(FFDVibrations.Event event, int frequency, Vec3d origin, @Nullable Entity source, float distance, long tick) {
        if (this.candidate != null && (this.candidate.tick != tick || this.candidate.distance < distance || this.candidate.distance == distance && this.candidate.frequency >= frequency)) {
            return;
        }
        this.candidate = new Signal(frequency, origin, source == null ? null : source.func_110124_au(), distance, tick);
        this.func_70296_d();
    }

    public void onStep(Entity entity) {
        if (this.accepts(FFDVibrations.Event.STEP, 1, entity.func_180425_c(), entity)) {
            Vec3d origin = entity.func_174791_d();
            float distance = (float)origin.func_72438_d(FFDVibrations.center(this.field_174879_c));
            this.offer(FFDVibrations.Event.STEP, 1, origin, entity, distance, this.field_145850_b.func_82737_E());
        }
    }

    public int strength(boolean comparator) {
        return comparator ? this.frequency : this.power;
    }

    public void func_73660_a() {
        if (!(this.field_145850_b instanceof WorldServer) || this.candidate == null && this.travelling == null && this.phaseEnd == 0L) {
            return;
        }
        long now = this.field_145850_b.func_82737_E();
        if (this.phaseEnd != 0L && now >= this.phaseEnd) {
            this.advancePhase(now);
        }
        if (this.travelling == null && this.candidate != null && this.candidate.tick < now) {
            this.travelling = this.candidate;
            this.candidate = null;
            this.travelTicks = MathHelper.func_76141_d((float)this.travelling.distance);
            this.resendParticle = true;
            this.func_70296_d();
        }
        if (this.travelling == null) {
            return;
        }
        if (this.resendParticle) {
            if (this.travelTicks > 0) {
                FFDNetwork.sendVibration(this.field_145850_b, this.travelling.origin, this.field_174879_c, this.travelTicks);
            }
            this.resendParticle = false;
        }
        if (--this.travelTicks <= 0) {
            Signal signal = this.travelling;
            this.travelling = null;
            this.activate(signal, now);
            this.func_70296_d();
        }
    }

    private void activate(Signal signal, long now) {
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockSculkSensor) || state.func_177229_b(BlockSculkSensor.PHASE) != BlockSculkSensor.Phase.INACTIVE) {
            return;
        }
        this.frequency = signal.frequency;
        this.power = Math.max(1, 15 - MathHelper.func_76128_c((double)(15.0 / (double)this.vibrationRadius() * (double)signal.distance)));
        this.phaseEnd = now + (long)(state.func_177230_c() == FFDBlocks.CALIBRATED_SCULK_SENSOR ? 10 : 30);
        this.changePhase(state, BlockSculkSensor.Phase.ACTIVE);
        this.playIfDry(FFDSounds.SCULK_SENSOR_CLICKING);
        Entity source = signal.source == null ? null : ((WorldServer)this.field_145850_b).func_175733_a(signal.source);
        FFDVibrations.emit(this.field_145850_b, FFDVibrations.Event.SENSOR_CLICK, this.field_174879_c, source, state);
        for (EnumFacing side : EnumFacing.field_82609_l) {
            BlockPos adjacent = this.field_174879_c.func_177972_a(side);
            if (!this.field_145850_b.func_175668_a(adjacent, false) || this.field_145850_b.func_180495_p(adjacent).func_177230_c() != FFDItems.effectiveBlock(FFDBlocks.AMETHYST_BLOCK)) continue;
            FFDVibrations.resonate(this.field_145850_b, adjacent, this.frequency, source);
            float pitch = (float)Math.pow(2.0, ((double)RESONANCE_NOTES[this.frequency] - 12.0) / 12.0);
            this.field_145850_b.func_184133_a(null, adjacent, FFDSounds.AMETHYST_RESONATE, SoundCategory.BLOCKS, 1.0f, pitch);
        }
    }

    private void advancePhase(long now) {
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.phaseEnd = 0L;
        if (!(state.func_177230_c() instanceof BlockSculkSensor)) {
            return;
        }
        if (state.func_177229_b(BlockSculkSensor.PHASE) == BlockSculkSensor.Phase.ACTIVE) {
            this.power = 0;
            this.phaseEnd = now + 10L;
            this.changePhase(state, BlockSculkSensor.Phase.COOLDOWN);
        } else if (state.func_177229_b(BlockSculkSensor.PHASE) == BlockSculkSensor.Phase.COOLDOWN) {
            this.changePhase(state, BlockSculkSensor.Phase.INACTIVE);
            this.playIfDry(FFDSounds.SCULK_SENSOR_CLICKING_STOP);
        }
        this.func_70296_d();
    }

    private void changePhase(IBlockState state, BlockSculkSensor.Phase phase) {
        this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a(BlockSculkSensor.PHASE, (Comparable)((Object)phase)), 3);
        this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), state.func_177230_c(), false);
    }

    private void playIfDry(SoundEvent sound) {
        if (!WaterloggedBlockApi.isWaterlogged((IBlockAccess)this.field_145850_b, this.field_174879_c)) {
            this.field_145850_b.func_184133_a(null, this.field_174879_c, sound, SoundCategory.BLOCKS, 1.0f, 0.8f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f);
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        tag.func_74772_a("PhaseEnd", this.phaseEnd);
        tag.func_74768_a("Power", this.power);
        tag.func_74768_a("Frequency", this.frequency);
        if (this.candidate != null) {
            tag.func_74782_a("Candidate", (NBTBase)this.candidate.write());
        }
        if (this.travelling != null) {
            tag.func_74782_a("Travelling", (NBTBase)this.travelling.write());
            tag.func_74768_a("TravelTicks", this.travelTicks);
        }
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.phaseEnd = tag.func_74763_f("PhaseEnd");
        this.power = MathHelper.func_76125_a((int)tag.func_74762_e("Power"), (int)0, (int)15);
        this.frequency = MathHelper.func_76125_a((int)tag.func_74762_e("Frequency"), (int)0, (int)15);
        this.candidate = Signal.read(tag.func_74775_l("Candidate"));
        this.travelling = Signal.read(tag.func_74775_l("Travelling"));
        this.travelTicks = MathHelper.func_76125_a((int)tag.func_74762_e("TravelTicks"), (int)0, (int)16);
    }

    private static final class Signal {
        private final int frequency;
        private final Vec3d origin;
        @Nullable
        private final UUID source;
        private final float distance;
        private final long tick;

        private Signal(int frequency, Vec3d origin, @Nullable UUID source, float distance, long tick) {
            this.frequency = frequency;
            this.origin = origin;
            this.source = source;
            this.distance = distance;
            this.tick = tick;
        }

        private NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("Frequency", this.frequency);
            tag.func_74780_a("X", this.origin.field_72450_a);
            tag.func_74780_a("Y", this.origin.field_72448_b);
            tag.func_74780_a("Z", this.origin.field_72449_c);
            if (this.source != null) {
                tag.func_186854_a("Source", this.source);
            }
            tag.func_74776_a("Distance", this.distance);
            tag.func_74772_a("Tick", this.tick);
            return tag;
        }

        @Nullable
        private static Signal read(NBTTagCompound tag) {
            int frequency = tag.func_74762_e("Frequency");
            if (frequency < 1 || frequency > 15) {
                return null;
            }
            return new Signal(frequency, new Vec3d(tag.func_74769_h("X"), tag.func_74769_h("Y"), tag.func_74769_h("Z")), tag.func_186855_b("Source") ? tag.func_186857_a("Source") : null, MathHelper.func_76131_a((float)tag.func_74760_g("Distance"), (float)0.0f, (float)16.0f), tag.func_74763_f("Tick"));
        }
    }
}

