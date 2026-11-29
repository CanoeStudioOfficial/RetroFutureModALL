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
package com.canoestudio.retrofuturethewildupdate.common.vibration;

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
import com.canoestudio.retrofuturethewildupdate.WildNetwork;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildVibrations;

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

    public void offer(WildVibrations.Event event, int frequency, Vec3d origin, @Nullable Entity source, float distance, long tick) {
        if (!this.canReceive() || this.candidate != null && (this.candidate.tick != tick || this.candidate.distance < distance || this.candidate.distance == distance && this.candidate.frequency >= frequency)) {
            return;
        }
        this.candidate = new Signal(event, frequency, origin, source == null ? null : source.getUniqueID(), distance, tick);
    }

    @Nullable
    public Signal tick(WorldServer world, BlockPos destination) {
        if (this.travelling == null && this.candidate != null && this.candidate.tick < world.getTotalWorldTime()) {
            this.travelling = this.candidate;
            this.candidate = null;
            this.remaining = MathHelper.floor((float)this.travelling.distance);
            this.showParticle = true;
        }
        if (this.travelling == null) {
            return null;
        }
        if (this.showParticle) {
            if (this.remaining > 0) {
                WildNetwork.sendVibration((World)world, this.travelling.origin, destination, this.remaining);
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
            tag.setTag("Candidate", (NBTBase)this.candidate.write());
        }
        if (this.travelling != null) {
            tag.setTag("Travelling", (NBTBase)this.travelling.write());
            tag.setInteger("Remaining", this.remaining);
        }
        return tag;
    }

    public void read(NBTTagCompound tag) {
        this.candidate = Signal.read(tag.getCompoundTag("Candidate"));
        this.travelling = Signal.read(tag.getCompoundTag("Travelling"));
        this.remaining = MathHelper.clamp((int)tag.getInteger("Remaining"), (int)0, (int)16);
        this.showParticle = this.travelling != null;
    }

    public static final class Signal {
        public final WildVibrations.Event event;
        public final Vec3d origin;
        private final int frequency;
        @Nullable
        private final UUID source;
        private final float distance;
        private final long tick;

        private Signal(WildVibrations.Event event, int frequency, Vec3d origin, @Nullable UUID source, float distance, long tick) {
            this.event = event;
            this.frequency = frequency;
            this.origin = origin;
            this.source = source;
            this.distance = distance;
            this.tick = tick;
        }

        @Nullable
        public Entity source(WorldServer world) {
            return this.source == null ? null : world.getEntityFromUuid(this.source);
        }

        private NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.setString("Event", this.event.name());
            tag.setInteger("Frequency", this.frequency);
            tag.setDouble("X", this.origin.x);
            tag.setDouble("Y", this.origin.y);
            tag.setDouble("Z", this.origin.z);
            if (this.source != null) {
                tag.setUniqueId("Source", this.source);
            }
            tag.setFloat("Distance", this.distance);
            tag.setLong("Tick", this.tick);
            return tag;
        }

        @Nullable
        private static Signal read(NBTTagCompound tag) {
            WildVibrations.Event event;
            if (!tag.hasKey("Event", 8)) {
                return null;
            }
            try {
                event = WildVibrations.Event.valueOf(tag.getString("Event"));
            }
            catch (IllegalArgumentException exception) {
                return null;
            }
            return new Signal(event, MathHelper.clamp((int)tag.getInteger("Frequency"), (int)0, (int)15), new Vec3d(tag.getDouble("X"), tag.getDouble("Y"), tag.getDouble("Z")), tag.hasUniqueId("Source") ? tag.getUniqueId("Source") : null, MathHelper.clamp((float)tag.getFloat("Distance"), (float)0.0f, (float)16.0f), tag.getLong("Tick"));
        }
    }
}

