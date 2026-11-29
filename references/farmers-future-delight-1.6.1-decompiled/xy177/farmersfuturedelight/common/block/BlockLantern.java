/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCauldron
 *  net.minecraft.block.BlockFenceGate
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockSnow
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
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
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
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

public class BlockLantern
extends Block
implements IWaterloggableBlock {
    public static final PropertyBool HANGING = PropertyBool.func_177716_a((String)"hanging");
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB BODY = new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.4375, 0.6875);
    private static final AxisAlignedBB HANDLE = new AxisAlignedBB(0.375, 0.4375, 0.375, 0.625, 0.5625, 0.625);

    public BlockLantern() {
        this(false);
    }

    public BlockLantern(boolean soul) {
        super(Material.field_151573_f);
        String name = soul ? "soul_lantern" : "lantern";
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)HANGING, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
        this.func_149711_c(3.5f);
        this.func_149752_b(1.1666666f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149715_a(soul ? 0.6666667f : 1.0f);
        this.func_149713_g(0);
        this.func_149672_a(FFDSounds.LANTERN);
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        boolean hanging;
        boolean bl = hanging = facing == EnumFacing.DOWN || facing.func_176740_k() != EnumFacing.Axis.Y && placer.field_70125_A < 0.0f;
        if (!this.canStay(world, pos, hanging)) {
            hanging = !hanging;
        }
        return this.func_176223_P().func_177226_a((IProperty)HANGING, (Comparable)Boolean.valueOf(hanging)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return this.canStay(world, pos, false) || this.canStay(world, pos, true);
    }

    public boolean canStay(World world, BlockPos pos, boolean hanging) {
        EnumFacing face = hanging ? EnumFacing.DOWN : EnumFacing.UP;
        BlockPos support = pos.func_177972_a(face.func_176734_d());
        IBlockState state = world.func_180495_p(support);
        if (state.func_177230_c() instanceof BlockLeaves || hanging && (state.func_177230_c() instanceof BlockFenceGate || state.func_177230_c() instanceof BlockCauldron)) {
            return false;
        }
        if (state.func_177230_c() instanceof BlockSnow) {
            return hanging || (Integer)state.func_177229_b((IProperty)BlockSnow.field_176315_a) == 8;
        }
        BlockFaceShape shape = state.func_193401_d((IBlockAccess)world, support, face);
        if (shape == BlockFaceShape.SOLID || shape == BlockFaceShape.CENTER_SMALL || shape == BlockFaceShape.CENTER || shape == BlockFaceShape.CENTER_BIG) {
            return true;
        }
        ArrayList boxes = new ArrayList();
        state.func_185908_a(world, support, field_185505_j.func_186670_a(support), boxes, null, false);
        ArrayList<AxisAlignedBB> surfaces = new ArrayList<AxisAlignedBB>();
        TreeSet<Double> boundariesX = new TreeSet<Double>();
        TreeSet<Double> boundariesZ = new TreeSet<Double>();
        double minimumX = (double)support.func_177958_n() + 0.4375;
        double maximumX = (double)support.func_177958_n() + 0.5625;
        double minimumZ = (double)support.func_177952_p() + 0.4375;
        double maximumZ = (double)support.func_177952_p() + 0.5625;
        double plane = (double)support.func_177956_o() + (hanging ? 0.0 : 1.0);
        boundariesX.add(minimumX);
        boundariesX.add(maximumX);
        boundariesZ.add(minimumZ);
        boundariesZ.add(maximumZ);
        for (AxisAlignedBB box : boxes) {
            if (box.field_72338_b > plane || box.field_72337_e < plane || box.field_72340_a >= maximumX || box.field_72336_d <= minimumX || box.field_72339_c >= maximumZ || box.field_72334_f <= minimumZ) continue;
            surfaces.add(box);
            boundariesX.add(Math.max(minimumX, box.field_72340_a));
            boundariesX.add(Math.min(maximumX, box.field_72336_d));
            boundariesZ.add(Math.max(minimumZ, box.field_72339_c));
            boundariesZ.add(Math.min(maximumZ, box.field_72334_f));
        }
        Double[] columns = boundariesX.toArray(new Double[0]);
        Double[] rows = boundariesZ.toArray(new Double[0]);
        for (int column = 1; column < columns.length; ++column) {
            for (int row = 1; row < rows.length; ++row) {
                double centerX = (columns[column - 1] + columns[column]) * 0.5;
                double centerZ = (rows[row - 1] + rows[row]) * 0.5;
                boolean supported = false;
                for (AxisAlignedBB surface : surfaces) {
                    if (!(centerX >= surface.field_72340_a) || !(centerX <= surface.field_72336_d) || !(centerZ >= surface.field_72339_c) || !(centerZ <= surface.field_72334_f)) continue;
                    supported = true;
                    break;
                }
                if (supported) continue;
                return false;
            }
        }
        return true;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return BODY.func_111270_a(HANDLE).func_72317_d(0.0, (Boolean)state.func_177229_b((IProperty)HANGING) != false ? 0.0625 : 0.0, 0.0);
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, Entity entity, boolean actualState) {
        double offset = (Boolean)state.func_177229_b((IProperty)HANGING) != false ? 0.0625 : 0.0;
        BlockLantern.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, collidingBoxes, (AxisAlignedBB)BODY.func_72317_d(0.0, offset, 0.0));
        BlockLantern.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, collidingBoxes, (AxisAlignedBB)HANDLE.func_72317_d(0.0, offset, 0.0));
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

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)HANGING, (Comparable)Boolean.valueOf((meta & 1) != 0)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 2) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return ((Boolean)state.func_177229_b((IProperty)HANGING) != false ? 1 : 0) | ((Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 2 : 0);
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{HANGING, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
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

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        if (!this.canStay(world, pos, (Boolean)state.func_177229_b((IProperty)HANGING))) {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
            return;
        }
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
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
}

