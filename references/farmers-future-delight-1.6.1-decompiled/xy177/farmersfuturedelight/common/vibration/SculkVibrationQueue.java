/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.vibration;

import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

public final class SculkVibrationQueue {
    private Signal candidate;
    private Signal travelling;
    private int remaining;
    private boolean showParticle;

    public boolean canReceive() {
        return this.travelling == null;
    }

    public boolean isPending() {
        return this.candidate != null || this.travelling != null;
    }

    public void offer(FFDVibrations.Event event, int frequency, Vec3d origin, @Nullable Entity source, float distance, long tick) {
        if (!this.canReceive() || this.candidate != null && (this.candidate.tick != tick || this.candidate.distance < distance || this.candidate.distance == distance && this.candidate.frequency >= frequency)) {
            return;
        }
        this.candidate = new Signal(event, frequency, origin, source == null ? null : source.func_110124_au(), distance, tick);
    }

    @Nullable
    public Signal tick(WorldServer world, BlockPos destination) {
        if (this.travelling == null && this.candidate != null && this.candidate.tick < world.func_82737_E()) {
            this.travelling = this.candidate;
            this.candidate = null;
            this.remaining = MathHelper.func_76141_d((float)this.travelling.distance);
            this.showParticle = true;
        }
        if (this.travelling == null) {
            return null;
        }
        if (this.showParticle) {
            if (this.remaining > 0) {
                FFDNetwork.sendVibration((World)world, this.travelling.origin, destination, this.remaining);
            }
            this.showParticle = false;
        }
        if (this.remaining > 0 && --this.remaining > 0) {
            return null;
        }
        Signal received = this.travelling;
        this.travelling = null;
        return received;
    }

    public NBTTagCompound write() {
        NBTTagCompound tag = new NBTTagCompound();
        if (this.candidate != null) {
            tag.func_74782_a("Candidate", (NBTBase)this.candidate.write());
        }
        if (this.travelling != null) {
            tag.func_74782_a("Travelling", (NBTBase)this.travelling.write());
            tag.func_74768_a("Remaining", this.remaining);
        }
        return tag;
    }

    public void read(NBTTagCompound tag) {
        this.candidate = Signal.read(tag.func_74775_l("Candidate"));
        this.travelling = Signal.read(tag.func_74775_l("Travelling"));
        this.remaining = MathHelper.func_76125_a((int)tag.func_74762_e("Remaining"), (int)0, (int)16);
        this.showParticle = this.travelling != null;
    }

    public static final class Signal {
        public final FFDVibrations.Event event;
        public final Vec3d origin;
        private final int frequency;
        @Nullable
        private final UUID source;
        private final float distance;
        private final long tick;

        private Signal(FFDVibrations.Event event, int frequency, Vec3d origin, @Nullable UUID source, float distance, long tick) {
            this.event = event;
            this.frequency = frequency;
            this.origin = origin;
            this.source = source;
            this.distance = distance;
            this.tick = tick;
        }

        @Nullable
        public Entity source(WorldServer world) {
            return this.source == null ? null : world.func_175733_a(this.source);
        }

        private NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("Event", this.event.name());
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
            FFDVibrations.Event event;
            if (!tag.func_150297_b("Event", 8)) {
                return null;
            }
            try {
                event = FFDVibrations.Event.valueOf(tag.func_74779_i("Event"));
            }
            catch (IllegalArgumentException exception) {
                return null;
            }
            return new Signal(event, MathHelper.func_76125_a((int)tag.func_74762_e("Frequency"), (int)0, (int)15), new Vec3d(tag.func_74769_h("X"), tag.func_74769_h("Y"), tag.func_74769_h("Z")), tag.func_186855_b("Source") ? tag.func_186857_a("Source") : null, MathHelper.func_76131_a((float)tag.func_74760_g("Distance"), (float)0.0f, (float)16.0f), tag.func_74763_f("Tick"));
        }
    }
}

