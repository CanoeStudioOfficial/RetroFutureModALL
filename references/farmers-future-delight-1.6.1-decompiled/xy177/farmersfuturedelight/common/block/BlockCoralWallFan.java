/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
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
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockCoralWallFan
extends Block
implements IWaterloggableBlock {
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB NORTH_AABB = new AxisAlignedBB(0.0, 0.25, 0.3125, 1.0, 0.75, 1.0);
    private static final AxisAlignedBB SOUTH_AABB = new AxisAlignedBB(0.0, 0.25, 0.0, 1.0, 0.75, 0.6875);
    private static final AxisAlignedBB WEST_AABB = new AxisAlignedBB(0.3125, 0.25, 0.0, 1.0, 0.75, 1.0);
    private static final AxisAlignedBB EAST_AABB = new AxisAlignedBB(0.0, 0.25, 0.0, 0.6875, 0.75, 1.0);
    private final int coralIndex;
    private final BlockCoralWallFan deadVariant;

    public BlockCoralWallFan(String name, int coralIndex, BlockCoralWallFan deadVariant) {
        super(Material.field_151576_e, BlockCoralWallFan.mapColor(coralIndex, deadVariant != null));
        this.coralIndex = coralIndex;
        this.deadVariant = deadVariant;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149711_c(0.0f);
        this.func_149672_a(deadVariant == null ? SoundType.field_185851_d : FFDSounds.WET_GRASS);
        if (deadVariant == null) {
            this.setHarvestLevel("pickaxe", 0);
        }
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(true)));
    }

    private static MapColor mapColor(int coralIndex, boolean alive) {
        if (!alive) {
            return MapColor.field_151670_w;
        }
        switch (coralIndex) {
            case 0: {
                return MapColor.field_151649_A;
            }
            case 1: {
                return MapColor.field_151671_v;
            }
            case 2: {
                return MapColor.field_151678_z;
            }
            case 3: {
                return MapColor.field_151645_D;
            }
            case 4: {
                return MapColor.field_151673_t;
            }
        }
        return MapColor.field_151670_w;
    }

    public boolean isAlive() {
        return this.deadVariant != null;
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, FACING, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 4 : 0);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 4) != 0));
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : Material.field_151576_e;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        EnumFacing horizontal = facing.func_176740_k().func_176722_c() ? facing : placer.func_174811_aO();
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)horizontal).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            if (!BlockCoralWallFan.canAttach((IBlockAccess)world, pos, facing)) continue;
            return true;
        }
        return false;
    }

    public boolean func_176198_a(World world, BlockPos pos, EnumFacing side) {
        return side.func_176740_k().func_176722_c() && BlockCoralWallFan.canAttach((IBlockAccess)world, pos, side);
    }

    private static boolean canAttach(IBlockAccess world, BlockPos pos, EnumFacing facing) {
        BlockPos support = pos.func_177972_a(facing.func_176734_d());
        return world.func_180495_p(support).isSideSolid(world, support, facing);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
        this.scheduleDeath(world, pos, state);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        if (!BlockCoralWallFan.canAttach((IBlockAccess)world, pos, (EnumFacing)state.func_177229_b((IProperty)FACING))) {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
            return;
        }
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
        this.scheduleDeath(world, pos, state);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        if (this.isAlive() && !BlockCoralWallFan.hasWater((IBlockAccess)world, pos, state)) {
            world.func_180501_a(pos, this.deadVariant.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, state.func_177229_b((IProperty)FACING)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)), 2);
            return;
        }
        if (this.isWaterloggedState(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public void scheduleDeath(World world, BlockPos pos) {
        if (!world.field_72995_K) {
            this.scheduleDeath(world, pos, world.func_180495_p(pos));
        }
    }

    private void scheduleDeath(World world, BlockPos pos, IBlockState state) {
        if (this.isAlive() && state.func_177230_c() == this && !BlockCoralWallFan.hasWater((IBlockAccess)world, pos, state)) {
            world.func_175684_a(pos, (Block)this, 60 + world.field_73012_v.nextInt(40));
        }
    }

    private static boolean hasWater(IBlockAccess world, BlockPos pos, IBlockState state) {
        if (WaterloggedBlockApi.isWaterlogged(state)) {
            return true;
        }
        for (EnumFacing facing : EnumFacing.values()) {
            if (!WaterloggedBlockApi.containsWater(world, pos.func_177972_a(facing))) continue;
            return true;
        }
        return false;
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_180653_a(world, pos, state, 1.0f, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return FFDItems.effectiveStack(this.isAlive() ? FFDItems.CORAL_FAN_ITEMS[this.coralIndex] : FFDItems.DEAD_CORAL_FAN_ITEMS[this.coralIndex]);
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return this.func_180643_i(state);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)FACING)) {
            case SOUTH: {
                return SOUTH_AABB;
            }
            case WEST: {
                return WEST_AABB;
            }
            case EAST: {
                return EAST_AABB;
            }
        }
        return NORTH_AABB;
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

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (this.isWaterloggedState(state) && WaterloggedBlockApi.containsWater(world, pos.func_177972_a(side))) {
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
        return this.isAlive() ? EnumPushReaction.DESTROY : EnumPushReaction.NORMAL;
    }
}

