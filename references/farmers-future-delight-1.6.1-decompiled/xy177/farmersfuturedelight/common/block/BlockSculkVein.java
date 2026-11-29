/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockSculkVein
extends Block {
    private static final EnumFacing[] FACES = EnumFacing.field_82609_l;
    private static final PropertyBool[] ATTACHED = (PropertyBool[])Arrays.stream(FACES).map(face -> PropertyBool.func_177716_a((String)face.func_176610_l())).toArray(PropertyBool[]::new);
    private static final PropertyBool WET = WaterloggedBlockApi.UNIVERSAL_WATERLOGGED;
    private static final AxisAlignedBB[] SHAPES = new AxisAlignedBB[]{new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0), new AxisAlignedBB(0.0, 0.9375, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625), new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0), new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0)};
    private final int highBits;

    public BlockSculkVein(int variant) {
        super(Material.field_151582_l, MapColor.field_151646_E);
        this.highBits = variant << 4;
        this.func_180632_j(BlockSculkVein.faces(this.field_176227_L.func_177621_b(), 0).func_177226_a((IProperty)WET, (Comparable)Boolean.valueOf(false)));
        this.setRegistryName("farmers_future_delight", variant == 0 ? "sculk_vein" : "sculk_vein_" + variant);
        this.func_149663_c("farmers_future_delight.sculk_vein");
        if (variant == 0) {
            this.func_149647_a(FFDCreativeTab.INSTANCE);
        }
        this.func_149711_c(0.2f);
        this.func_149752_b(0.33333334f);
        this.func_149672_a(FFDSounds.SCULK_VEIN);
        this.setHarvestLevel("hoe", 0);
        this.func_149713_g(0);
        this.field_149783_u = true;
    }

    protected BlockStateContainer func_180661_e() {
        PropertyBool[] properties = new PropertyBool[]{ATTACHED[0], ATTACHED[1], ATTACHED[2], ATTACHED[3], WET};
        return new ExtendedBlockState((Block)this, (IProperty[])properties, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState func_176203_a(int meta) {
        return BlockSculkVein.faces(this.func_176223_P(), meta);
    }

    public int func_176201_c(IBlockState state) {
        return BlockSculkVein.mask(state) & 0xF;
    }

    private static IBlockState faces(IBlockState state, int mask) {
        for (int index = 0; index < 4; ++index) {
            state = state.func_177226_a((IProperty)ATTACHED[index], (Comparable)Boolean.valueOf((mask & 1 << index) != 0));
        }
        return state;
    }

    public static int bit(EnumFacing face) {
        return 1 << face.func_176745_a();
    }

    public static int mask(IBlockState state) {
        if (!(state.func_177230_c() instanceof BlockSculkVein)) {
            return 0;
        }
        int mask = ((BlockSculkVein)state.func_177230_c()).highBits;
        for (int index = 0; index < 4; ++index) {
            if (!((Boolean)state.func_177229_b((IProperty)ATTACHED[index])).booleanValue()) continue;
            mask |= 1 << index;
        }
        return mask;
    }

    public static IBlockState stateFor(int mask, boolean wet) {
        IBlockState state = FFDBlocks.SCULK_VEINS[(mask & 0x3F) >>> 4].func_176203_a(mask);
        IBlockState waterlogged = wet ? WaterloggedBlockApi.withWaterlogged(state, true) : null;
        return waterlogged == null ? state : waterlogged;
    }

    public static boolean isSourceWater(IBlockState state) {
        return (state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    public static boolean hasSupport(IBlockAccess world, BlockPos pos, EnumFacing face) {
        EnumFacing side;
        BlockPos support = pos.func_177972_a(face);
        IBlockState state = world.func_180495_p(support);
        return state.isSideSolid(world, support, side = face.func_176734_d()) || state.func_193401_d(world, support, side) == BlockFaceShape.SOLID;
    }

    public static boolean growFace(World world, BlockPos pos, EnumFacing face, boolean replacePlants) {
        if (!world.func_175668_a(pos, false) || !world.func_175668_a(pos.func_177972_a(face), false)) {
            return false;
        }
        IBlockState old = world.func_180495_p(pos);
        int mask = BlockSculkVein.mask(old);
        if ((mask & BlockSculkVein.bit(face)) != 0 || !BlockSculkVein.hasSupport((IBlockAccess)world, pos, face)) {
            return false;
        }
        boolean vein = old.func_177230_c() instanceof BlockSculkVein;
        boolean source = BlockSculkVein.isSourceWater(old);
        if (!(vein || source || old.func_185904_a() == Material.field_151579_a || replacePlants && !old.func_185904_a().func_76224_d() && old.func_185904_a() != Material.field_151581_o && !WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos) && old.func_177230_c().func_176200_f((IBlockAccess)world, pos))) {
            return false;
        }
        return world.func_180501_a(pos, BlockSculkVein.stateFor(mask | BlockSculkVein.bit(face), source || vein && WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)), 3);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_185904_a().func_76224_d() && !BlockSculkVein.isSourceWater(state)) {
            return false;
        }
        if (!state.func_177230_c().func_176200_f((IBlockAccess)world, pos) && !BlockSculkVein.isSourceWater(state)) {
            return false;
        }
        int mask = BlockSculkVein.mask(state);
        for (EnumFacing face : FACES) {
            if ((mask & BlockSculkVein.bit(face)) != 0 || !BlockSculkVein.hasSupport((IBlockAccess)world, pos, face)) continue;
            return true;
        }
        return false;
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        IBlockState current = world.func_180495_p(pos);
        int mask = BlockSculkVein.mask(current);
        EnumFacing[] ordered = (EnumFacing[])FACES.clone();
        Vec3d look = placer.func_70040_Z();
        Arrays.sort(ordered, Comparator.comparingDouble(face -> -look.func_72430_b(new Vec3d(face.func_176730_m()))));
        EnumFacing support = side.func_176734_d();
        if ((mask & BlockSculkVein.bit(support)) != 0 || !BlockSculkVein.hasSupport((IBlockAccess)world, pos, support)) {
            support = null;
            for (EnumFacing face2 : ordered) {
                if ((mask & BlockSculkVein.bit(face2)) != 0 || !BlockSculkVein.hasSupport((IBlockAccess)world, pos, face2)) continue;
                support = face2;
                break;
            }
        }
        return support == null ? current : BlockSculkVein.stateFor(mask | BlockSculkVein.bit(support), BlockSculkVein.isSourceWater(current) || current.func_177230_c() instanceof BlockSculkVein && WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        int mask;
        if (world.field_72995_K) {
            return;
        }
        int valid = mask = BlockSculkVein.mask(state);
        for (EnumFacing face : FACES) {
            if ((mask & BlockSculkVein.bit(face)) == 0 || !world.func_175667_e(pos.func_177972_a(face)) || BlockSculkVein.hasSupport((IBlockAccess)world, pos, face)) continue;
            valid &= ~BlockSculkVein.bit(face);
        }
        if (valid == 0) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        } else if (valid != mask) {
            world.func_180501_a(pos, BlockSculkVein.stateFor(valid, WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)), 3);
        }
        Block current = world.func_180495_p(pos).func_177230_c();
        if (current instanceof BlockSculkVein) {
            WaterloggedBlockApi.onNeighborChanged(world, pos, current);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        WaterloggedBlockApi.restoreFluid(world, pos, world.func_180495_p(pos), 3);
        this.func_180652_a(world, pos, explosion);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack(FFDItems.SCULK_VEIN, Integer.bitCount(BlockSculkVein.mask(state)));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(FFDItems.SCULK_VEIN);
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        int result = 0;
        int mask = BlockSculkVein.mask(state);
        for (EnumFacing face : FACES) {
            if ((mask & BlockSculkVein.bit(face)) == 0) continue;
            result |= BlockSculkVein.bit(rotation.func_185831_a(face));
        }
        return BlockSculkVein.stateFor(result, (Boolean)state.func_177229_b((IProperty)WET));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        int result = 0;
        int mask = BlockSculkVein.mask(state);
        for (EnumFacing face : FACES) {
            if ((mask & BlockSculkVein.bit(face)) == 0) continue;
            result |= BlockSculkVein.bit(mirror.func_185803_b(face));
        }
        return BlockSculkVein.stateFor(result, (Boolean)state.func_177229_b((IProperty)WET));
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        int mask = BlockSculkVein.mask(state);
        AxisAlignedBB bounds = null;
        for (int face = 0; face < SHAPES.length; ++face) {
            if ((mask & 1 << face) == 0) continue;
            bounds = bounds == null ? SHAPES[face] : bounds.func_111270_a(SHAPES[face]);
        }
        return bounds == null ? field_185505_j : bounds;
    }

    @Nullable
    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        int mask = BlockSculkVein.mask(state);
        if (mask == 0) {
            return this.func_185503_a(pos, start, end, field_185505_j);
        }
        RayTraceResult closest = null;
        double distance = Double.POSITIVE_INFINITY;
        for (int face = 0; face < SHAPES.length; ++face) {
            RayTraceResult hit;
            if ((mask & 1 << face) == 0 || (hit = this.func_185503_a(pos, start, end, SHAPES[face])) == null || !(hit.field_72307_f.func_72436_e(start) < distance)) continue;
            closest = hit;
            distance = hit.field_72307_f.func_72436_e(start);
        }
        return closest;
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT && WaterloggedBlockApi.isWaterlogged(state);
    }
}

