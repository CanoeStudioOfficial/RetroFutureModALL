/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockTrapDoor
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.world.ExplosionEvent$Detonate
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.world.ExplosionEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.core.FFDBedHooks;

public final class BlockRespawnAnchor
extends BlockFutureStone {
    public static final PropertyInteger CHARGE = PropertyInteger.func_177719_a((String)"charges", (int)0, (int)4);
    private static final ThreadLocal<BlockPos> WATER_PROTECTED_EXPLOSION = new ThreadLocal();
    private static final int[][] OFFSETS = new int[][]{{0, -1}, {-1, 0}, {0, 1}, {1, 0}, {-1, -1}, {1, -1}, {-1, 1}, {1, 1}};

    public BlockRespawnAnchor() {
        super("respawn_anchor", 50.0f, 1200.0f, SoundType.field_185851_d, 3);
        this.func_149752_b(2000.0f);
        this.setMapColor(MapColor.field_151654_J);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)CHARGE, (Comparable)Integer.valueOf(0)));
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.BLOCK;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        int charges = (Integer)state.func_177229_b((IProperty)CHARGE);
        ItemStack held = player.func_184586_b(hand);
        Item fuel = Item.func_150898_a((Block)Blocks.field_150426_aN);
        if (charges < 4 && held.func_77973_b() == fuel) {
            if (!world.field_72995_K) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)CHARGE, (Comparable)Integer.valueOf(charges + 1)), 3);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                world.func_184133_a(null, pos, FFDSounds.RESPAWN_ANCHOR_CHARGE, SoundCategory.BLOCKS, 1.0f, 1.0f);
                if (charges + 1 == 4 && player instanceof EntityPlayerMP) {
                    FFDAdvancements.CHARGE_RESPAWN_ANCHOR.trigger((EntityPlayerMP)player);
                }
            }
            return true;
        }
        if (charges == 0 || charges < 4 && hand == EnumHand.MAIN_HAND && player.func_184592_cb().func_77973_b() == fuel) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        if (world.field_73011_w.getDimension() == -1) {
            if (!FFDBedHooks.isAnchorSpawn(player, pos)) {
                player.func_180473_a(pos, false);
                if (pos.equals((Object)player.getBedLocation(-1)) && !player.isSpawnForced(-1)) {
                    FFDBedHooks.setAnchorSpawn(player, pos);
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("farmers_future_delight.bed.spawn_set", new Object[0]));
                    world.func_184133_a(null, pos, FFDSounds.RESPAWN_ANCHOR_SET_SPAWN, SoundCategory.BLOCKS, 1.0f, 1.0f);
                }
            }
        } else {
            boolean water = WaterloggedBlockApi.containsWater((IBlockAccess)world, pos.func_177984_a());
            for (EnumFacing facing : EnumFacing.field_176754_o) {
                BlockPos adjacent = pos.func_177972_a(facing);
                IBlockState fluid = world.func_180495_p(adjacent);
                if (!WaterloggedBlockApi.isWaterSource((IBlockAccess)world, adjacent) && (fluid.func_185904_a() != Material.field_151586_h || !(fluid.func_177230_c() instanceof BlockLiquid) || ((Integer)fluid.func_177229_b((IProperty)BlockLiquid.field_176367_b) & 7) > 6 || WaterloggedBlockApi.containsWater((IBlockAccess)world, adjacent.func_177977_b()))) continue;
                water = true;
            }
            world.func_175698_g(pos);
            BlockPos previous = WATER_PROTECTED_EXPLOSION.get();
            if (water) {
                WATER_PROTECTED_EXPLOSION.set(pos.func_185334_h());
            }
            try {
                world.func_72885_a(null, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 5.0f, true, true);
            }
            finally {
                if (previous == null) {
                    WATER_PROTECTED_EXPLOSION.remove();
                } else {
                    WATER_PROTECTED_EXPLOSION.set(previous);
                }
            }
        }
        return true;
    }

    public static void protectWaterloggedExplosion(ExplosionEvent.Detonate event) {
        BlockPos pos = WATER_PROTECTED_EXPLOSION.get();
        if (pos != null && event.getExplosion().getPosition().func_186679_c((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5) == 0.0) {
            event.getAffectedBlocks().clear();
        }
    }

    @Nullable
    public static BlockPos safePosition(World world, BlockPos anchor) {
        Vec3d position = BlockRespawnAnchor.safeLocation(world, anchor);
        return position == null ? null : new BlockPos(position);
    }

    @Nullable
    public static Vec3d safeLocation(World world, BlockPos anchor) {
        if (world.field_73011_w.getDimension() != -1) {
            return null;
        }
        IBlockState state = world.func_180495_p(anchor);
        if (!(state.func_177230_c() instanceof BlockRespawnAnchor) || (Integer)state.func_177229_b((IProperty)CHARGE) == 0) {
            return null;
        }
        for (boolean checkDangerous : new boolean[]{true, false}) {
            for (int height : new int[]{0, -1, 1}) {
                for (int[] offset : OFFSETS) {
                    Vec3d position = BlockRespawnAnchor.safe(world, anchor.func_177982_a(offset[0], height, offset[1]), checkDangerous);
                    if (position == null) continue;
                    return position;
                }
            }
            Vec3d position = BlockRespawnAnchor.safe(world, anchor.func_177984_a(), checkDangerous);
            if (position == null) continue;
            return position;
        }
        return null;
    }

    @Nullable
    private static Vec3d safe(World world, BlockPos pos, boolean checkDangerous) {
        double height;
        AxisAlignedBB below;
        if (checkDangerous && BlockRespawnAnchor.dangerous(world.func_180495_p(pos))) {
            return null;
        }
        AxisAlignedBB floor = BlockRespawnAnchor.floor(world, pos);
        AxisAlignedBB axisAlignedBB = below = floor == null ? BlockRespawnAnchor.floor(world, pos.func_177977_b()) : null;
        double d = floor != null ? floor.field_72337_e : (height = below != null ? below.field_72337_e - 1.0 : Double.NEGATIVE_INFINITY);
        if (!Double.isFinite(height) || height >= 1.0 || checkDangerous && height <= 0.0 && BlockRespawnAnchor.dangerous(world.func_180495_p(pos.func_177977_b()))) {
            return null;
        }
        double x = (double)pos.func_177958_n() + 0.5;
        double y = (double)pos.func_177956_o() + height;
        double z = (double)pos.func_177952_p() + 0.5;
        AxisAlignedBB bounds = new AxisAlignedBB(x - 0.3, y, z - 0.3, x + 0.3, y + 1.8, z + 0.3);
        if (!world.func_175723_af().func_177743_a(bounds) || !world.func_184144_a(null, bounds).isEmpty() || world.func_180495_p(pos).func_177230_c() == Blocks.field_150384_bq || world.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150384_bq || world.func_180495_p(pos).func_177230_c() == Blocks.field_185775_db || world.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_185775_db) {
            return null;
        }
        return new Vec3d(x, y, z);
    }

    @Nullable
    private static AxisAlignedBB floor(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c().isLadder(state, (IBlockAccess)world, pos, null) || state.func_177230_c() instanceof BlockTrapDoor && ((Boolean)state.func_177229_b((IProperty)BlockTrapDoor.field_176283_b)).booleanValue()) {
            return null;
        }
        return state.func_185890_d((IBlockAccess)world, pos);
    }

    private static boolean dangerous(IBlockState state) {
        return state.func_185904_a() == Material.field_151587_i || state.func_185904_a() == Material.field_151570_A || state.func_177230_c() == Blocks.field_150480_ab || state.func_177230_c() == Blocks.field_189877_df || state.func_177230_c() instanceof BlockCampfire;
    }

    public static void consume(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockRespawnAnchor && (Integer)state.func_177229_b((IProperty)CHARGE) > 0) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)CHARGE, (Comparable)Integer.valueOf((Integer)state.func_177229_b((IProperty)CHARGE) - 1)), 3);
            world.func_184133_a(null, pos, FFDSounds.RESPAWN_ANCHOR_DEPLETE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if ((Integer)state.func_177229_b((IProperty)CHARGE) == 0) {
            return;
        }
        if (random.nextInt(100) == 0) {
            world.func_184134_a((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, FFDSounds.RESPAWN_ANCHOR_AMBIENT, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
        }
        FarmerFutureDelight.proxy.spawnReversePortalParticle(world, (double)pos.func_177958_n() + 1.0 - random.nextDouble(), (double)pos.func_177956_o() + 1.0, (double)pos.func_177952_p() + 1.0 - random.nextDouble(), (double)random.nextFloat() * 0.04);
    }

    public int getLightValue(IBlockState state, IBlockAccess world, BlockPos pos) {
        int charges = (Integer)state.func_177229_b((IProperty)CHARGE);
        return charges == 0 ? 0 : Math.max(1, charges * 15 / 4);
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        return (Integer)state.func_177229_b((IProperty)CHARGE) * 15 / 4;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{CHARGE});
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)CHARGE);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)CHARGE, (Comparable)Integer.valueOf(Math.min(4, meta)));
    }
}

