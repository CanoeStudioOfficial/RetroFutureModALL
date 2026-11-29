/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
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
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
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
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockIronChain
extends Block
implements IWaterloggableBlock {
    public static final PropertyEnum<EnumFacing.Axis> AXIS = PropertyEnum.func_177709_a((String)"axis", EnumFacing.Axis.class);
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB SHAPE_X = new AxisAlignedBB(0.0, 0.40625, 0.40625, 1.0, 0.59375, 0.59375);
    private static final AxisAlignedBB SHAPE_Y = new AxisAlignedBB(0.40625, 0.0, 0.40625, 0.59375, 1.0, 0.59375);
    private static final AxisAlignedBB SHAPE_Z = new AxisAlignedBB(0.40625, 0.40625, 0.0, 0.59375, 0.59375, 1.0);

    public BlockIronChain() {
        super(Material.field_151573_f);
        this.setRegistryName("farmers_future_delight", "iron_chain");
        this.func_149663_c("farmers_future_delight.iron_chain");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(AXIS, (Comparable)EnumFacing.Axis.Y).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
        this.func_149711_c(5.0f);
        this.func_149752_b(2.0f);
        this.func_149672_a(FFDSounds.CHAIN);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149713_g(0);
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a(AXIS, (Comparable)facing.func_176740_k()).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.containsWater((IBlockAccess)world, pos)));
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        switch ((EnumFacing.Axis)state.func_177229_b(AXIS)) {
            case X: {
                return SHAPE_X;
            }
            case Z: {
                return SHAPE_Z;
            }
        }
        return SHAPE_Y;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public IBlockState func_176203_a(int meta) {
        switch (meta & 3) {
            case 0: {
                return this.func_176223_P().func_177226_a(AXIS, (Comparable)EnumFacing.Axis.X).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 4) != 0));
            }
            case 2: {
                return this.func_176223_P().func_177226_a(AXIS, (Comparable)EnumFacing.Axis.Z).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 4) != 0));
            }
        }
        return this.func_176223_P().func_177226_a(AXIS, (Comparable)EnumFacing.Axis.Y).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 4) != 0));
    }

    public int func_176201_c(IBlockState state) {
        int meta;
        switch ((EnumFacing.Axis)state.func_177229_b(AXIS)) {
            case X: {
                meta = 0;
                break;
            }
            case Z: {
                meta = 2;
                break;
            }
            default: {
                meta = 1;
            }
        }
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? meta | 4 : meta;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        EnumFacing.Axis axis = (EnumFacing.Axis)state.func_177229_b(AXIS);
        if (axis == EnumFacing.Axis.Y || rotation == Rotation.NONE || rotation == Rotation.CLOCKWISE_180) {
            return state;
        }
        return state.func_177226_a(AXIS, (Comparable)(axis == EnumFacing.Axis.X ? EnumFacing.Axis.Z : EnumFacing.Axis.X));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state;
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{AXIS, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : super.func_149688_o(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        super.func_180650_b(world, pos, state, random);
        if (this.isWaterloggedState(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_176226_b(world, pos, state, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (this.isWaterloggedState(state) && WaterloggedBlockApi.containsWater(world, pos.func_177972_a(side))) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }
}

