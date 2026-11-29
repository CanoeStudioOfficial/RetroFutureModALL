/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.IMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDPotions;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class TileEntityConduit
extends TileEntity
implements ITickable {
    private final List<BlockPos> framePositions = new ArrayList<BlockPos>();
    private int tickCount;
    private float activeRotation;
    private boolean active;
    private boolean eyeOpen;
    @Nullable
    private EntityLivingBase target;
    @Nullable
    private UUID targetUuid;
    private long nextShortSound;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public void func_73660_a() {
        if (this.field_145850_b == null) {
            return;
        }
        ++this.tickCount;
        long time = this.field_145850_b.func_82737_E();
        if (time % 40L == 0L) {
            this.setActive(this.scanFrame());
            if (!this.field_145850_b.field_72995_K && this.active) {
                this.applyConduitPower();
                this.updateTarget();
            }
        }
        if (!this.field_145850_b.field_72995_K && this.active && time % 80L == 0L) {
            this.playSound(FFDSounds.CONDUIT_AMBIENT);
        }
        if (!this.field_145850_b.field_72995_K && this.active && time > this.nextShortSound) {
            this.nextShortSound = time + 60L + (long)this.field_145850_b.field_73012_v.nextInt(40);
            this.playSound(FFDSounds.CONDUIT_AMBIENT_SHORT);
        }
        if (this.field_145850_b.field_72995_K) {
            this.resolveClientTarget();
            this.spawnParticles();
            if (this.active) {
                this.activeRotation += 1.0f;
            }
        }
    }

    private boolean scanFrame() {
        int z;
        int y;
        int x;
        this.framePositions.clear();
        if (!this.field_145850_b.func_175648_a(this.field_174879_c, 2, false)) {
            this.eyeOpen = false;
            return false;
        }
        for (x = -1; x <= 1; ++x) {
            for (y = -1; y <= 1; ++y) {
                for (z = -1; z <= 1; ++z) {
                    if (WaterloggedBlockApi.containsWater((IBlockAccess)this.field_145850_b, this.field_174879_c.func_177982_a(x, y, z))) continue;
                    this.eyeOpen = false;
                    return false;
                }
            }
        }
        for (x = -2; x <= 2; ++x) {
            for (y = -2; y <= 2; ++y) {
                for (z = -2; z <= 2; ++z) {
                    BlockPos framePos;
                    int absX = Math.abs(x);
                    int absY = Math.abs(y);
                    int absZ = Math.abs(z);
                    if (absX <= 1 && absY <= 1 && absZ <= 1 || (x != 0 || absY != 2 && absZ != 2) && (y != 0 || absX != 2 && absZ != 2) && (z != 0 || absX != 2 && absY != 2) || !TileEntityConduit.isFrameBlock(this.field_145850_b.func_180495_p(framePos = this.field_174879_c.func_177982_a(x, y, z)))) continue;
                    this.framePositions.add(framePos);
                }
            }
        }
        this.eyeOpen = this.framePositions.size() >= 42;
        return this.framePositions.size() >= 16;
    }

    private static boolean isFrameBlock(IBlockState state) {
        return FFDConfig.isConduitFrameBlock(state);
    }

    private void applyConduitPower() {
        int radius = this.getEffectRadius();
        double radiusSq = radius * radius;
        AxisAlignedBB area = new AxisAlignedBB(this.field_174879_c).func_186662_g((double)radius);
        for (EntityPlayer player : this.field_145850_b.func_72872_a(EntityPlayer.class, area)) {
            if (!(this.field_174879_c.func_177951_i((Vec3i)player.func_180425_c()) < radiusSq) || !player.func_70026_G()) continue;
            player.func_70690_d(new PotionEffect(FFDPotions.CONDUIT_POWER, 260, 0, true, true));
        }
    }

    private void updateTarget() {
        EntityLivingBase previous = this.target;
        if (!this.eyeOpen) {
            this.target = null;
        } else if (this.target == null && this.targetUuid != null) {
            this.target = this.findTarget(this.targetUuid);
            this.targetUuid = null;
        } else if (this.target == null) {
            List candidates = this.field_145850_b.func_175647_a(EntityLivingBase.class, this.getAttackBox(), entity -> entity instanceof IMob && entity.func_70026_G() && entity.func_70089_S());
            if (!candidates.isEmpty()) {
                this.target = (EntityLivingBase)candidates.get(this.field_145850_b.field_73012_v.nextInt(candidates.size()));
            }
        } else if (!this.target.func_70089_S() || this.field_174879_c.func_177951_i((Vec3i)this.target.func_180425_c()) >= 64.0) {
            this.target = null;
        }
        if (this.target != null) {
            this.field_145850_b.func_184148_a(null, this.target.field_70165_t, this.target.field_70163_u, this.target.field_70161_v, FFDSounds.CONDUIT_ATTACK_TARGET, SoundCategory.BLOCKS, 1.0f, 1.0f);
            this.target.func_70097_a(DamageSource.field_76376_m, 4.0f);
        }
        if (previous != this.target) {
            this.targetUuid = this.target == null ? null : this.target.func_110124_au();
            this.func_70296_d();
            IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
        }
    }

    private void resolveClientTarget() {
        if (this.targetUuid == null) {
            this.target = null;
        } else if (this.target == null || !this.target.func_110124_au().equals(this.targetUuid)) {
            this.target = this.findTarget(this.targetUuid);
            if (this.target == null) {
                this.targetUuid = null;
            }
        }
    }

    @Nullable
    private EntityLivingBase findTarget(UUID uuid) {
        List matches = this.field_145850_b.func_175647_a(EntityLivingBase.class, this.getAttackBox(), entity -> entity.func_110124_au().equals(uuid));
        return matches.size() == 1 ? (EntityLivingBase)matches.get(0) : null;
    }

    private AxisAlignedBB getAttackBox() {
        return new AxisAlignedBB(this.field_174879_c).func_186662_g(8.0);
    }

    private void spawnParticles() {
        Random random = this.field_145850_b.field_73012_v;
        float bob = MathHelper.func_76126_a((float)((float)(this.tickCount + 35) * 0.1f)) / 2.0f + 0.5f;
        bob = (bob * bob + bob) * 0.3f;
        double sourceX = (double)this.field_174879_c.func_177958_n() + 0.5;
        double sourceY = (double)this.field_174879_c.func_177956_o() + 1.5 + (double)bob;
        double sourceZ = (double)this.field_174879_c.func_177952_p() + 0.5;
        for (BlockPos framePos : this.framePositions) {
            if (random.nextInt(50) != 0) continue;
            double motionX = (double)(framePos.func_177958_n() - this.field_174879_c.func_177958_n()) - 0.5 + (double)random.nextFloat();
            double motionY = (double)(framePos.func_177956_o() - this.field_174879_c.func_177956_o()) - 2.0 + (double)random.nextFloat();
            double motionZ = (double)(framePos.func_177952_p() - this.field_174879_c.func_177952_p()) - 0.5 + (double)random.nextFloat();
            FarmerFutureDelight.proxy.spawnConduitParticle(this.field_145850_b, sourceX, sourceY, sourceZ, motionX, motionY, motionZ);
        }
        if (this.target != null) {
            double x = this.target.field_70165_t + (double)((random.nextFloat() - 0.5f) * (3.0f + this.target.field_70130_N));
            double y = this.target.field_70163_u + (double)this.target.func_70047_e() + (double)((random.nextFloat() - 1.0f) * this.target.field_70131_O);
            double z = this.target.field_70161_v + (double)((random.nextFloat() - 0.5f) * (3.0f + this.target.field_70130_N));
            FarmerFutureDelight.proxy.spawnConduitParticle(this.field_145850_b, x, y, z, random.nextFloat() - 0.5f, random.nextFloat() - 0.5f, random.nextFloat() - 0.5f);
        }
    }

    private void setActive(boolean active) {
        if (this.active != active && !this.field_145850_b.field_72995_K) {
            this.playSound(active ? FFDSounds.CONDUIT_ACTIVATE : FFDSounds.CONDUIT_DEACTIVATE);
        }
        this.active = active;
    }

    private void playSound(SoundEvent sound) {
        this.field_145850_b.func_184133_a(null, this.field_174879_c, sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    public boolean isActive() {
        return this.active;
    }

    public boolean isEyeOpen() {
        return this.eyeOpen;
    }

    public int getFrameCount() {
        return this.framePositions.size();
    }

    public int getEffectRadius() {
        return this.framePositions.size() / 7 * 16;
    }

    public List<BlockPos> getFramePositions() {
        return Collections.unmodifiableList(this.framePositions);
    }

    @Nullable
    public EntityLivingBase getTarget() {
        return this.target;
    }

    public int getTickCount() {
        return this.tickCount;
    }

    public float getActiveRotation(float partialTicks) {
        return (this.activeRotation + partialTicks) * -0.0375f;
    }

    public void func_145839_a(NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.targetUuid = compound.func_186855_b("TargetUuid") ? compound.func_186857_a("TargetUuid") : null;
    }

    public NBTTagCompound func_189515_b(NBTTagCompound compound) {
        UUID uuid;
        super.func_189515_b(compound);
        UUID uUID = uuid = this.target == null ? this.targetUuid : this.target.func_110124_au();
        if (uuid != null) {
            compound.func_186854_a("TargetUuid", uuid);
        }
        return compound;
    }

    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }

    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 5, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
}

