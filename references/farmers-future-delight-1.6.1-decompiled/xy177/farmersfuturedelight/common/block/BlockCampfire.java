/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 *  net.minecraftforge.fluids.FluidRegistry
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.fluids.FluidRegistry;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedApiAccess;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.tile.TileEntityCampfire;

public class BlockCampfire
extends BlockContainer
implements IWaterloggableBlock {
    private final boolean soul;
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool LIT = PropertyBool.func_177716_a((String)"lit");
    public static final PropertyBool SIGNAL_FIRE = PropertyBool.func_177716_a((String)"signal_fire");
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.4375, 1.0);

    public BlockCampfire() {
        this(false);
    }

    public BlockCampfire(boolean soul) {
        super(Material.field_151576_e);
        this.soul = soul;
        String name = soul ? "soul_campfire" : "campfire";
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.0f);
        this.func_149752_b(0.6666667f);
        this.func_149715_a(0.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.setHarvestLevel("axe", 0);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(true)).func_177226_a((IProperty)SIGNAL_FIRE, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityCampfire();
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity) {
        return BlockCampfire.isLit(state, world, pos) ? PathNodeType.DAMAGE_FIRE : null;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return face == EnumFacing.DOWN ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, @Nullable Entity entity, boolean actualState) {
        BlockCampfire.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)SHAPE);
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!world.field_72995_K && !entity.func_70045_F() && BlockCampfire.isLit(state, (IBlockAccess)world, pos) && entity instanceof EntityLivingBase) {
            entity.func_70097_a(DamageSource.field_190095_e, this.soul ? 2.0f : 1.0f);
        }
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        TileEntity tile = world.func_175625_s(pos);
        ItemStack held = player.func_184586_b(hand);
        if (tile instanceof TileEntityCampfire && !held.func_190926_b() && WorkstationRecipes.find(WorkstationRecipes.Type.CAMPFIRE_COOKING, Collections.singletonList(held)) != null) {
            if (!world.field_72995_K && player.func_175151_a(pos, facing, held)) {
                boolean placed = ((TileEntityCampfire)tile).placeFood(player, held);
                if (placed) {
                    player.func_71029_a(FFDStats.CAMPFIRE_INTERACTION);
                }
                return placed;
            }
            return true;
        }
        boolean waterlogged = BlockCampfire.hasContainedFluid((IBlockAccess)world, pos);
        if (!(((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue() || waterlogged || held.func_77973_b() != Items.field_151033_d && held.func_77973_b() != Items.field_151059_bz)) {
            if (!world.field_72995_K && player.func_175151_a(pos, facing, held)) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(true)), 11);
                world.func_184133_a(null, pos, held.func_77973_b() == Items.field_151033_d ? SoundEvents.field_187649_bu : SoundEvents.field_187616_bj, SoundCategory.BLOCKS, 1.0f, held.func_77973_b() == Items.field_151033_d ? world.field_73012_v.nextFloat() * 0.4f + 0.8f : (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.2f + 1.0f);
                if (held.func_77973_b() == Items.field_151033_d) {
                    held.func_77972_a(1, (EntityLivingBase)player);
                } else if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                player.func_71029_a(FFDStats.CAMPFIRE_INTERACTION);
            }
            return true;
        }
        if (((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue() && !waterlogged && !held.func_190926_b() && held.func_77973_b().getToolClasses(held).contains("shovel")) {
            if (player.func_175151_a(pos, facing, held)) {
                if (!world.field_72995_K) {
                    world.func_180498_a(null, 1009, pos, 0);
                }
                if (tile instanceof TileEntityCampfire) {
                    ((TileEntityCampfire)tile).extinguish();
                }
                world.func_180501_a(pos, state.func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(false)), 3);
                if (!world.field_72995_K) {
                    held.func_77972_a(1, (EntityLivingBase)player);
                    player.func_71029_a(FFDStats.CAMPFIRE_INTERACTION);
                }
            }
            return true;
        }
        return false;
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int metadata, EntityLivingBase placer) {
        boolean water = WaterloggedBlockApi.containsWater((IBlockAccess)world, pos) || FFDFluidloggedApiAccess.getFluid((IBlockAccess)world, pos) == FluidRegistry.WATER;
        boolean smoke = world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150407_cf;
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO()).func_177226_a((IProperty)SIGNAL_FIRE, (Comparable)Boolean.valueOf(smoke)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(water)).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(!water));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (!world.field_72995_K) {
            WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
        }
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return state.func_177226_a((IProperty)SIGNAL_FIRE, (Comparable)Boolean.valueOf(world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150407_cf));
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_180653_a(world, pos, state, 1.0f, 0);
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityCampfire) {
            ((TileEntityCampfire)tile).dropContents();
        }
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityCampfire) {
            ((TileEntityCampfire)tile).dropContents();
        }
        super.func_180663_b(world, pos, state);
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!BlockCampfire.isLit(state, (IBlockAccess)world, pos)) {
            return;
        }
        if (!this.soul && random.nextInt(5) == 0) {
            world.func_175688_a(EnumParticleTypes.LAVA, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, (double)(random.nextFloat() / 2.0f), 5.0E-5, (double)(random.nextFloat() / 2.0f), new int[0]);
        }
        if (random.nextInt(10) == 0) {
            world.func_184134_a((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, FFDSounds.CAMPFIRE_CRACKLE, SoundCategory.BLOCKS, 0.5f + random.nextFloat(), 0.6f + random.nextFloat() * 0.7f, false);
        }
    }

    public static void makeSmokeParticles(World world, BlockPos pos, boolean signalFire, boolean smoking) {
        if (!world.field_72995_K) {
            return;
        }
        Random random = world.field_73012_v;
        FarmerFutureDelight.proxy.spawnCampfireSmoke(world, (double)pos.func_177958_n() + 0.5 + random.nextDouble() / 3.0 * (double)(random.nextBoolean() ? 1 : -1), (double)pos.func_177956_o() + random.nextDouble() + random.nextDouble(), (double)pos.func_177952_p() + 0.5 + random.nextDouble() / 3.0 * (double)(random.nextBoolean() ? 1 : -1), signalFire);
        if (smoking) {
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)pos.func_177958_n() + 0.5 + random.nextDouble() / 4.0 * (double)(random.nextBoolean() ? 1 : -1), (double)pos.func_177956_o() + 0.4, (double)pos.func_177952_p() + 0.5 + random.nextDouble() / 4.0 * (double)(random.nextBoolean() ? 1 : -1), 0.0, 0.005, 0.0, new int[0]);
        }
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public int getLightValue(IBlockState state, IBlockAccess world, BlockPos pos) {
        return BlockCampfire.isLit(state, world, pos) ? (this.soul ? 10 : 15) : 0;
    }

    public static boolean isLit(IBlockState state, IBlockAccess world, BlockPos pos) {
        return state.func_177230_c() instanceof BlockCampfire && (Boolean)state.func_177229_b((IProperty)LIT) != false && !BlockCampfire.hasContainedFluid(world, pos);
    }

    public static boolean hasContainedFluid(IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.isWaterlogged(world, pos) || FFDFluidloggedApiAccess.getFluid(world, pos) != null;
    }

    public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player) {
        return true;
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack((Block)this);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return this.soul ? FFDItems.effectiveStack(FFDItems.SOUL_SOIL).func_77973_b() : Items.field_151044_h;
    }

    public int func_180651_a(IBlockState state) {
        return this.soul ? FFDItems.effectiveStack(FFDItems.SOUL_SOIL).func_77960_j() : 1;
    }

    public int func_149745_a(Random random) {
        return this.soul ? 1 : 2;
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack((Block)this);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged)).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(!waterlogged && (Boolean)state.func_177229_b((IProperty)LIT) != false));
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    public Material func_149688_o(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? Material.field_151586_h : Material.field_151576_e;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((Boolean)state.func_177229_b((IProperty)LIT) != false ? 4 : 0) | ((Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 8 : 0);
    }

    public IBlockState func_176203_a(int metadata) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(metadata & 3))).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf((metadata & 4) != 0 && (metadata & 8) == 0)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((metadata & 8) != 0));
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{FACING, LIT, SIGNAL_FIRE, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }
}

