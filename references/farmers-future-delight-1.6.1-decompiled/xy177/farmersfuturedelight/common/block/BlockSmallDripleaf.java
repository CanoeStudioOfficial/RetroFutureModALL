/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.DripleafPlacement;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockSmallDripleaf
extends Block
implements IGrowable,
IWaterloggableBlock {
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyEnum<BlockDoublePlant.EnumBlockHalf> HALF = BlockDoublePlant.field_176492_b;
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.8125, 0.875);

    public BlockSmallDripleaf() {
        super(Material.field_151585_k);
        this.setRegistryName("farmers_future_delight", "small_dripleaf");
        this.func_149663_c("farmers_future_delight.small_dripleaf");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(FFDSounds.SMALL_DRIPLEAF);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, FACING, HALF, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? Material.field_151586_h : Material.field_151585_k;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return state.func_177230_c() instanceof BlockSmallDripleaf && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return BlockSmallDripleaf.isWaterlogged(state);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public int func_176201_c(IBlockState state) {
        int meta = ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b();
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            meta |= 4;
        }
        if (((Boolean)state.func_177229_b((IProperty)WATERLOGGED)).booleanValue()) {
            meta |= 8;
        }
        return meta;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))).func_177226_a(HALF, (Comparable)((meta & 4) == 0 ? BlockDoublePlant.EnumBlockHalf.LOWER : BlockDoublePlant.EnumBlockHalf.UPPER)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 8) != 0));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO().func_176734_d()).func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.containsWater((IBlockAccess)world, pos)));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDItems.isDripleafEnabled() && BlockSmallDripleaf.canPlantReplace(world, pos) && BlockSmallDripleaf.canPlantReplace(world, pos.func_177984_a()) && BlockSmallDripleaf.canStayLower(world, pos, this.func_176223_P().func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.containsWater((IBlockAccess)world, pos))));
    }

    private static boolean canPlantReplace(World world, BlockPos pos) {
        return world.func_175623_d(pos) || WaterloggedBlockApi.containsWater((IBlockAccess)world, pos);
    }

    private static boolean canStayLower(World world, BlockPos pos, IBlockState lower) {
        IBlockState ground = world.func_180495_p(pos.func_177977_b());
        return DripleafPlacement.isSmallDripleafGround(ground) || (Boolean)lower.func_177229_b((IProperty)WATERLOGGED) != false && DripleafPlacement.isBigDripleafGround(ground);
    }

    private static boolean canStay(World world, BlockPos pos, IBlockState state) {
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            IBlockState lower = world.func_180495_p(pos.func_177977_b());
            return lower.func_177230_c() == state.func_177230_c() && lower.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER;
        }
        IBlockState upper = world.func_180495_p(pos.func_177984_a());
        return upper.func_177230_c() == state.func_177230_c() && upper.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER && BlockSmallDripleaf.canStayLower(world, pos, state);
    }

    public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        if (!world.field_72995_K && state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            boolean upperWaterlogged = WaterloggedBlockApi.containsWater((IBlockAccess)world, pos.func_177984_a());
            world.func_180501_a(pos.func_177984_a(), this.func_176223_P().func_177226_a((IProperty)FACING, state.func_177229_b((IProperty)FACING)).func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(upperWaterlogged)), 3);
        }
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        if (!BlockSmallDripleaf.canStay(world, pos, state)) {
            BlockSmallDripleaf.restoreBoth(world, pos, state);
            return;
        }
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        if (!BlockSmallDripleaf.canStay(world, pos, state)) {
            BlockSmallDripleaf.restoreBoth(world, pos, state);
            return;
        }
        if (BlockSmallDripleaf.isWaterlogged(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    private static void restoreBoth(World world, BlockPos pos, IBlockState state) {
        BlockPos lowerPos = state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? pos.func_177977_b() : pos;
        BlockPos upperPos = lowerPos.func_177984_a();
        IBlockState lower = world.func_180495_p(lowerPos);
        IBlockState upper = world.func_180495_p(upperPos);
        if (lower.func_177230_c() instanceof BlockSmallDripleaf) {
            WaterloggedBlockApi.restoreFluid(world, lowerPos, lower, 2);
        }
        if (upper.func_177230_c() instanceof BlockSmallDripleaf) {
            WaterloggedBlockApi.restoreFluid(world, upperPos, upper, 3);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        BlockSmallDripleaf.restoreBoth(world, pos, state);
        return true;
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        BlockSmallDripleaf.restoreBoth(world, pos, state);
        this.func_180652_a(world, pos, explosion);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isDripleafEnabled();
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return FFDItems.isDripleafEnabled();
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        BlockPos lowerPos = state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? pos.func_177977_b() : pos;
        IBlockState lower = world.func_180495_p(lowerPos);
        if (lower.func_177230_c() == this && lower.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            DripleafPlacement.placeWithRandomHeight(world, random, lowerPos, (EnumFacing)lower.func_177229_b((IProperty)FACING));
        }
    }

    public static boolean isValidGround(IBlockState state) {
        return DripleafPlacement.isBigDripleafGround(state);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tile, ItemStack tool) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (!world.field_72995_K && FFDItems.isDripleafEnabled() && tool.func_77973_b() == Items.field_151097_aZ) {
            BlockSmallDripleaf.func_180635_a((World)world, (BlockPos)pos, (ItemStack)FFDItems.effectiveStack(FFDItems.SMALL_DRIPLEAF));
        }
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.SMALL_DRIPLEAF);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return SHAPE;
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

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (((Boolean)state.func_177229_b((IProperty)WATERLOGGED)).booleanValue() && world.func_180495_p(pos.func_177972_a(side)).func_185904_a() == Material.field_151586_h) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    private static boolean isWaterloggedPair(IBlockAccess source, BlockPos pos, IBlockState state) {
        return BlockSmallDripleaf.isWaterlogged(state) || BlockSmallDripleaf.isWaterlogged(source.func_180495_p(pos.func_177977_b())) || BlockSmallDripleaf.isWaterlogged(source.func_180495_p(pos.func_177984_a()));
    }

    public Vec3d func_190949_e(IBlockState state, IBlockAccess source, BlockPos pos) {
        return BlockSmallDripleaf.isWaterloggedPair(source, pos, state) ? Vec3d.field_186680_a : super.func_190949_e(state, source, pos);
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XYZ;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
}

