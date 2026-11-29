/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.tile;

import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSculkShrieker;
import xy177.farmersfuturedelight.common.entity.EntityWarden;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.potion.PotionDarkness;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.common.vibration.FFDWardenWarning;
import xy177.farmersfuturedelight.common.vibration.SculkVibrationQueue;

public final class TileEntitySculkShrieker
extends TileEntity
implements ITickable,
FFDVibrations.Receiver {
    private final SculkVibrationQueue vibrations = new SculkVibrationQueue();
    private long shriekEnds;
    private int warning;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState previous, IBlockState replacement) {
        return previous.func_177230_c() != replacement.func_177230_c();
    }

    public void onLoad() {
        FFDVibrations.track(this.field_145850_b, this);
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
        return 8;
    }

    @Override
    public boolean accepts(FFDVibrations.Event event, int frequency, BlockPos origin, @Nullable Entity source) {
        return event == FFDVibrations.Event.SENSOR_CLICK && !this.func_145837_r() && this.shriekEnds == 0L && this.vibrations.canReceive() && FFDWardenWarning.eligible(FFDWardenWarning.player(source));
    }

    @Override
    public void offer(FFDVibrations.Event event, int frequency, Vec3d origin, @Nullable Entity source, float distance, long tick) {
        EntityPlayerMP player = FFDWardenWarning.player(source);
        if (player != null) {
            this.vibrations.offer(event, frequency, origin, (Entity)player, distance, tick);
            this.func_70296_d();
        }
    }

    public void onStep(Entity entity) {
        this.tryShriek(FFDWardenWarning.player(entity));
    }

    private void tryShriek(@Nullable EntityPlayerMP player) {
        if (!(this.field_145850_b instanceof WorldServer) || !FFDWardenWarning.eligible(player) || player.field_70170_p != this.field_145850_b) {
            return;
        }
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() != FFDBlocks.SCULK_SHRIEKER || ((Boolean)state.func_177229_b((IProperty)BlockSculkShrieker.SHRIEKING)).booleanValue()) {
            return;
        }
        boolean responds = this.canRespond(state);
        int n = this.warning = responds ? FFDWardenWarning.warn((WorldServer)this.field_145850_b, this.field_174879_c, player) : 0;
        if (responds && this.warning == 0) {
            return;
        }
        this.shriekEnds = this.field_145850_b.func_82737_E() + 90L;
        this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockSculkShrieker.SHRIEKING, (Comparable)Boolean.valueOf(true)), 2);
        FFDNetwork.sendSculkParticles(this.field_145850_b, this.field_174879_c, -2);
        if (!WaterloggedBlockApi.isWaterlogged((IBlockAccess)this.field_145850_b, this.field_174879_c)) {
            this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.SCULK_SHRIEK, SoundCategory.BLOCKS, 2.0f, 0.6f + this.field_145850_b.field_73012_v.nextFloat() * 0.4f);
        }
        FFDVibrations.emit(this.field_145850_b, FFDVibrations.Event.SHRIEK, this.field_174879_c, (Entity)player, state);
        this.func_70296_d();
    }

    public void func_73660_a() {
        if (!(this.field_145850_b instanceof WorldServer)) {
            return;
        }
        WorldServer server = (WorldServer)this.field_145850_b;
        if (this.shriekEnds != 0L && this.field_145850_b.func_82737_E() >= this.shriekEnds) {
            this.shriekEnds = 0L;
            IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state.func_177230_c() != FFDBlocks.SCULK_SHRIEKER) {
                return;
            }
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockSculkShrieker.SHRIEKING, (Comparable)Boolean.valueOf(false)), 3);
            this.respond(state);
        }
        if (this.vibrations.isPending()) {
            SculkVibrationQueue.Signal signal = this.vibrations.tick(server, this.field_174879_c);
            if (signal != null) {
                this.tryShriek(FFDWardenWarning.player(signal.source(server)));
            }
            this.func_70296_d();
        }
    }

    public void respond(IBlockState state) {
        int level = this.warning;
        this.warning = 0;
        this.func_70296_d();
        if (!(this.field_145850_b instanceof WorldServer) || level == 0 || !this.canRespond(state)) {
            return;
        }
        WorldServer server = (WorldServer)this.field_145850_b;
        if (level < 4 || !EntityWarden.tryEmerge(server, this.field_174879_c)) {
            SoundEvent sound = level == 1 ? FFDSounds.WARDEN_NEARBY_CLOSE : (level == 2 ? FFDSounds.WARDEN_NEARBY_CLOSER : FFDSounds.WARDEN_NEARBY_CLOSEST);
            BlockPos soundPos = this.field_174879_c.func_177982_a(this.field_145850_b.field_73012_v.nextInt(21) - 10, this.field_145850_b.field_73012_v.nextInt(21) - 10, this.field_145850_b.field_73012_v.nextInt(21) - 10);
            this.field_145850_b.func_184133_a(null, soundPos, sound, SoundCategory.HOSTILE, 5.0f, 1.0f);
        }
        PotionDarkness.applyAround(server, FFDVibrations.center(this.field_174879_c), null, 40);
    }

    private boolean canRespond(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)BlockSculkShrieker.CAN_SUMMON) != false && this.field_145850_b.func_175659_aa() != EnumDifficulty.PEACEFUL && this.field_145850_b.func_82736_K().func_82766_b("minecraft:spawn_wardens");
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        tag.func_74772_a("ShriekEnds", this.shriekEnds);
        tag.func_74768_a("Warning", this.warning);
        tag.func_74782_a("Vibrations", (NBTBase)this.vibrations.write());
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.shriekEnds = tag.func_74763_f("ShriekEnds");
        this.warning = MathHelper.func_76125_a((int)tag.func_74762_e("Warning"), (int)0, (int)4);
        this.vibrations.read(tag.func_74775_l("Vibrations"));
    }
}

