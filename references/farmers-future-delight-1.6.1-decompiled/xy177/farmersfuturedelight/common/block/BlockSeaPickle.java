/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.ArrayList;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockCoralBlock;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class BlockSeaPickle
extends BlockBush
implements IGrowable,
IWaterloggableBlock {
    public static final PropertyInteger PICKLES = PropertyInteger.func_177719_a((String)"pickles", (int)1, (int)4);
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB[] PICKLE_AABBS = new AxisAlignedBB[]{new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 0.375, 0.625), new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.375, 0.8125), new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.375, 0.875), new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.4375, 0.875)};

    public BlockSeaPickle() {
        super(Material.field_151586_h);
        this.setRegistryName("farmers_future_delight", "sea_pickle");
        this.func_149663_c("farmers_future_delight.sea_pickle");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185859_l);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)PICKLES, (Comparable)Integer.valueOf(1)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(true)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, PICKLES, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? Material.field_151586_h : Material.field_151585_k;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return state.func_177230_c() instanceof BlockSeaPickle && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return BlockSeaPickle.isWaterlogged(state);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public IBlockState getPlacementState(World world, BlockPos pos) {
        boolean waterlogged = WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos);
        return this.func_176223_P().func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged)).func_177226_a((IProperty)PICKLES, (Comparable)Integer.valueOf(1));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.getPlacementState(world, pos);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        IBlockState current = world.func_180495_p(pos);
        return FFDItems.isSeaPickleEnabled() && (current.func_185904_a() == Material.field_151586_h || current.func_177230_c().func_176200_f((IBlockAccess)world, pos)) && this.canStayOn(world, pos.func_177977_b());
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return this.canStayOn(world, pos.func_177977_b());
    }

    private boolean canStayOn(World world, BlockPos supportPos) {
        IBlockState support = world.func_180495_p(supportPos);
        return support.isSideSolid((IBlockAccess)world, supportPos, EnumFacing.UP) || support.func_177230_c().canPlaceTorchOnTop(support, (IBlockAccess)world, supportPos) || BlockSeaPickle.hasTopCollisionFace(world, supportPos, support);
    }

    private static boolean hasTopCollisionFace(World world, BlockPos pos, IBlockState state) {
        double top = (double)pos.func_177956_o() + 1.0;
        AxisAlignedBB slice = new AxisAlignedBB((double)pos.func_177958_n(), top - 1.0E-4, (double)pos.func_177952_p(), (double)pos.func_177958_n() + 1.0, top + 1.0E-4, (double)pos.func_177952_p() + 1.0);
        ArrayList boxes = new ArrayList();
        state.func_177230_c().func_185477_a(state, world, pos, slice, boxes, null, false);
        for (AxisAlignedBB box : boxes) {
            if (!(box.field_72337_e >= top) || !(box.field_72336_d > box.field_72340_a) || !(box.field_72334_f > box.field_72339_c)) continue;
            return true;
        }
        return false;
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        if (world.func_180495_p(pos).func_177230_c() == this) {
            WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
        }
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        super.func_180650_b(world, pos, state, random);
        if (world.func_180495_p(pos).func_177230_c() == this && BlockSeaPickle.isWaterlogged(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    protected void func_176475_e(World world, BlockPos pos, IBlockState state) {
        if (!this.func_180671_f(world, pos, state)) {
            if (FFDItems.isSeaPickleEnabled()) {
                this.func_176226_b(world, pos, state, 0);
            }
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return PICKLE_AABBS[(Integer)state.func_177229_b((IProperty)PICKLES) - 1];
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.func_185496_a(state, world, pos);
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public int func_149750_m(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 3 + 3 * (Integer)state.func_177229_b((IProperty)PICKLES) : 0;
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

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (((Boolean)state.func_177229_b((IProperty)WATERLOGGED)).booleanValue() && world.func_180495_p(pos.func_177972_a(side)).func_185904_a() == Material.field_151586_h) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return FFDItems.isSeaPickleEnabled() ? FFDItems.SEA_PICKLE : Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public int quantityDropped(IBlockState state, int fortune, Random random) {
        return FFDItems.isSeaPickleEnabled() ? (Integer)state.func_177229_b((IProperty)PICKLES) : 0;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (FFDItems.isSeaPickleEnabled()) {
            drops.add((Object)FFDItems.effectiveStack(FFDItems.SEA_PICKLE, (Integer)state.func_177229_b((IProperty)PICKLES)));
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isSeaPickleEnabled() && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false && BlockSeaPickle.isValidSeaPickleBed(world, pos);
    }

    public boolean func_180670_a(World world, Random rand, BlockPos pos, IBlockState state) {
        return FFDItems.isSeaPickleEnabled();
    }

    public void func_176474_b(World world, Random rand, BlockPos pos, IBlockState state) {
        int zSpan = 1;
        int zOffset = 0;
        int xStart = pos.func_177958_n() - 2;
        for (int x = 0; x < 5; ++x) {
            for (int z = 0; z < zSpan; ++z) {
                for (int y = pos.func_177956_o() - 1; y <= pos.func_177956_o(); ++y) {
                    BlockPos candidate = new BlockPos(xStart + x, y, pos.func_177952_p() - zOffset + z);
                    if (candidate.equals((Object)pos) || rand.nextInt(FFDConfig.seaPickleSpreadChanceRoll) != 0 || world.func_180495_p(candidate).func_177230_c() != Blocks.field_150355_j || !BlockSeaPickle.isValidSeaPickleBed(world, candidate)) continue;
                    world.func_180501_a(candidate, this.func_176223_P().func_177226_a((IProperty)PICKLES, (Comparable)Integer.valueOf(rand.nextInt(4) + 1)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(true)), 3);
                }
            }
            if (x < 2) {
                zSpan += 2;
                ++zOffset;
                continue;
            }
            zSpan -= 2;
            --zOffset;
        }
        world.func_180501_a(pos, state.func_177226_a((IProperty)PICKLES, (Comparable)Integer.valueOf(4)), 2);
    }

    public static boolean isValidSeaPickleBed(World world, BlockPos pos) {
        IBlockState support = world.func_180495_p(pos.func_177977_b());
        for (BlockCoralBlock coral : FFDBlocks.CORAL_BLOCKS) {
            IBlockState effective = BlockSeaPickle.effectiveCoralState(coral);
            if (effective == null || !BlockSeaPickle.sameBlockVariant(support, effective)) continue;
            return true;
        }
        return false;
    }

    private static IBlockState effectiveCoralState(Block local) {
        if (FFDItems.isBlockRegistered(local)) {
            return local.func_176223_P();
        }
        ResourceLocation registryName = local.getRegistryName();
        return registryName == null ? null : FFDCompat.getExternalBlockState(FFDCompat.Feature.CORAL, registryName.func_110623_a());
    }

    private static boolean sameBlockVariant(IBlockState first, IBlockState second) {
        Block block = first.func_177230_c();
        return block == second.func_177230_c() && block.func_176201_c(first) == block.func_176201_c(second);
    }

    public static boolean isSeaPickleBiome(Biome biome) {
        String path;
        if (!BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN) || biome.func_185353_n() < 0.5f) {
            return false;
        }
        return biome.getRegistryName() == null || !(path = biome.getRegistryName().func_110623_a()).contains("cold") && !path.contains("frozen");
    }

    public int func_176201_c(IBlockState state) {
        int meta = (Integer)state.func_177229_b((IProperty)PICKLES) - 1;
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? meta | 4 : meta;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)PICKLES, (Comparable)Integer.valueOf((meta & 3) + 1)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 4) != 0));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.SEA_PICKLE);
    }
}

