/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFalling
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockSnow
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockScaffolding
extends BlockFalling
implements IWaterloggableBlock {
    public static final PropertyInteger DISTANCE = PropertyInteger.func_177719_a((String)"distance", (int)0, (int)7);
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    public static final PropertyBool BOTTOM = PropertyBool.func_177716_a((String)"bottom");
    private static final AxisAlignedBB TOP = new AxisAlignedBB(0.0, 0.875, 0.0, 1.0, 1.0, 1.0);
    private static final AxisAlignedBB BOTTOM_PLATE = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);
    private static final AxisAlignedBB[] LEGS = new AxisAlignedBB[]{new AxisAlignedBB(0.0, 0.0, 0.0, 0.125, 1.0, 0.125), new AxisAlignedBB(0.875, 0.0, 0.0, 1.0, 1.0, 0.125), new AxisAlignedBB(0.0, 0.0, 0.875, 0.125, 1.0, 1.0), new AxisAlignedBB(0.875, 0.0, 0.875, 1.0, 1.0, 1.0)};

    public BlockScaffolding() {
        super(Material.field_151594_q);
        this.setRegistryName("farmers_future_delight", "scaffolding");
        this.func_149663_c("farmers_future_delight.scaffolding");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149713_g(0);
        this.func_149672_a(FFDSounds.SCAFFOLDING);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DISTANCE, (Comparable)Integer.valueOf(7)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)BOTTOM, (Comparable)Boolean.valueOf(false)));
    }

    public static int distance(IBlockAccess world, BlockPos pos) {
        EnumFacing direction;
        IBlockState neighbor;
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        int distance = 7;
        if (below.func_177230_c() instanceof BlockScaffolding) {
            distance = (Integer)below.func_177229_b((IProperty)DISTANCE);
        } else if (!(below.func_177230_c() instanceof BlockLeaves) && (below.func_177230_c() instanceof BlockSnow ? (Integer)below.func_177229_b((IProperty)BlockSnow.field_176315_a) == 8 : below.func_193401_d(world, pos.func_177977_b(), EnumFacing.UP) == BlockFaceShape.SOLID)) {
            return 0;
        }
        Iterator iterator = EnumFacing.Plane.HORIZONTAL.iterator();
        while (iterator.hasNext() && (!((neighbor = world.func_180495_p(pos.func_177972_a(direction = (EnumFacing)iterator.next()))).func_177230_c() instanceof BlockScaffolding) || (distance = Math.min(distance, (Integer)neighbor.func_177229_b((IProperty)DISTANCE) + 1)) != 1)) {
        }
        return distance;
    }

    private boolean bottom(IBlockAccess world, BlockPos pos, int distance) {
        return distance > 0 && world.func_180495_p(pos.func_177977_b()).func_177230_c() != this;
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return state.func_177226_a((IProperty)BOTTOM, (Comparable)Boolean.valueOf(this.bottom(world, pos, (Integer)state.func_177229_b((IProperty)DISTANCE))));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return BlockScaffolding.distance((IBlockAccess)world, pos) < 7;
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        int distance = BlockScaffolding.distance((IBlockAccess)world, pos);
        return this.func_176223_P().func_177226_a((IProperty)DISTANCE, (Comparable)Integer.valueOf(distance)).func_177226_a((IProperty)BOTTOM, (Comparable)Boolean.valueOf(this.bottom((IBlockAccess)world, pos, distance))).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        world.func_175684_a(pos, (Block)this, 1);
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        world.func_175684_a(pos, (Block)this, 1);
        world.func_175704_b(pos, pos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        int distance = BlockScaffolding.distance((IBlockAccess)world, pos);
        if (distance == 7) {
            if ((Integer)state.func_177229_b((IProperty)DISTANCE) == 7) {
                IBlockState falling = state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)BOTTOM, (Comparable)Boolean.valueOf(this.bottom((IBlockAccess)world, pos, distance)));
                EntityFallingBlock entity = new EntityFallingBlock(world, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, falling);
                entity.field_145812_b = 1;
                WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
                world.func_72838_d((Entity)entity);
            } else {
                world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
                this.func_176226_b(world, pos, state, 0);
                WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
            }
            return;
        }
        IBlockState updated = state.func_177226_a((IProperty)DISTANCE, (Comparable)Integer.valueOf(distance)).func_177226_a((IProperty)BOTTOM, (Comparable)Boolean.valueOf(this.bottom((IBlockAccess)world, pos, distance)));
        if (updated != state) {
            world.func_180501_a(pos, updated, 3);
        }
        if (this.isWaterloggedState(updated)) {
            WaterloggedBlockApi.updateTick(world, pos, updated);
        }
    }

    public void func_176502_a_(World world, BlockPos pos, IBlockState falling, IBlockState replaced) {
        boolean water = replaced.func_185904_a() == Material.field_151586_h && replaced.func_177227_a().contains(BlockLiquid.field_176367_b) && (Integer)replaced.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
        int distance = BlockScaffolding.distance((IBlockAccess)world, pos);
        world.func_180501_a(pos, falling.func_177226_a((IProperty)DISTANCE, (Comparable)Integer.valueOf(distance)).func_177226_a((IProperty)BOTTOM, (Comparable)Boolean.valueOf(this.bottom((IBlockAccess)world, pos, distance))).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(water)), 3);
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB query, List<AxisAlignedBB> boxes, Entity entity, boolean actual) {
        double feet;
        double d = feet = entity == null ? Double.POSITIVE_INFINITY : entity.func_174813_aQ().field_72338_b;
        if (feet >= (double)pos.func_177956_o() + 1.0 - 1.0E-5 && (entity == null || !entity.func_70093_af())) {
            BlockScaffolding.func_185492_a((BlockPos)pos, (AxisAlignedBB)query, boxes, (AxisAlignedBB)TOP);
            for (AxisAlignedBB leg : LEGS) {
                BlockScaffolding.func_185492_a((BlockPos)pos, (AxisAlignedBB)query, boxes, (AxisAlignedBB)leg);
            }
        } else if ((Integer)state.func_177229_b((IProperty)DISTANCE) != 0 && this.bottom((IBlockAccess)world, pos, (Integer)state.func_177229_b((IProperty)DISTANCE)) && feet >= (double)pos.func_177956_o() - 1.0E-5) {
            BlockScaffolding.func_185492_a((BlockPos)pos, (AxisAlignedBB)query, boxes, (AxisAlignedBB)BOTTOM_PLATE);
        }
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
    }

    public List<AxisAlignedBB> outline(IBlockState state, IBlockAccess world, BlockPos pos, boolean holding) {
        if (holding) {
            return Collections.singletonList(field_185505_j);
        }
        ArrayList<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
        boxes.add(TOP);
        Collections.addAll(boxes, LEGS);
        if (this.bottom(world, pos, (Integer)state.func_177229_b((IProperty)DISTANCE))) {
            boxes.add(BOTTOM_PLATE);
        }
        return boxes;
    }

    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult nearest = null;
        for (AxisAlignedBB box : this.outline(state, (IBlockAccess)world, pos, world.field_72995_K && FarmerFutureDelight.proxy.isHoldingScaffolding())) {
            RayTraceResult hit = this.func_185503_a(pos, start, end, box);
            if (hit == null || nearest != null && !(start.func_72436_e(hit.field_72307_f) < start.func_72436_e(nearest.field_72307_f))) continue;
            nearest = hit;
        }
        RayTraceResult interaction = super.func_180636_a(state, world, pos, start, end);
        return nearest != null && interaction != null && start.func_72436_e(interaction.field_72307_f) < start.func_72436_e(nearest.field_72307_f) ? new RayTraceResult(nearest.field_72307_f, interaction.field_178784_b, pos) : nearest;
    }

    public boolean isLadder(IBlockState state, IBlockAccess world, BlockPos pos, EntityLivingBase entity) {
        return true;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
        return MapColor.field_151658_d;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public int func_180651_a(IBlockState state) {
        return 0;
    }

    public int getFlammability(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return this.isWaterloggedState(world.func_180495_p(pos)) ? 0 : 60;
    }

    public int getFireSpreadSpeed(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return this.isWaterloggedState(world.func_180495_p(pos)) ? 0 : 60;
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{DISTANCE, WATERLOGGED, BOTTOM}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DISTANCE, (Comparable)Integer.valueOf(meta & 7)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 8) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)DISTANCE) | (this.isWaterloggedState(state) ? 8 : 0);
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

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean harvest) {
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

