/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBanner
 *  net.minecraft.block.BlockBasePressurePlate
 *  net.minecraft.block.BlockFenceGate
 *  net.minecraft.block.BlockPane
 *  net.minecraft.block.BlockSign
 *  net.minecraft.block.BlockStairs
 *  net.minecraft.block.BlockStairs$EnumHalf
 *  net.minecraft.block.BlockStairs$EnumShape
 *  net.minecraft.block.BlockTorch
 *  net.minecraft.block.BlockTripWire
 *  net.minecraft.block.BlockWall
 *  net.minecraft.block.SoundType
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
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.Mirror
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

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockWall;
import net.minecraft.block.SoundType;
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
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;
import xy177.farmersfuturedelight.common.block.FFDLegacyWall;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class BlockModernWall
extends BlockFutureStone
implements IWaterloggableBlock {
    public static final PropertyBool UP = PropertyBool.func_177716_a((String)"up");
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    public static final PropertyEnum<Side> NORTH = PropertyEnum.func_177709_a((String)"north", Side.class);
    public static final PropertyEnum<Side> EAST = PropertyEnum.func_177709_a((String)"east", Side.class);
    public static final PropertyEnum<Side> SOUTH = PropertyEnum.func_177709_a((String)"south", Side.class);
    public static final PropertyEnum<Side> WEST = PropertyEnum.func_177709_a((String)"west", Side.class);

    public BlockModernWall(String name, IBlockState base, float hardness, float resistance) {
        super(name, hardness, resistance, SoundType.field_185851_d);
        this.setMapColor(base.func_185909_g(null, BlockPos.field_177992_a));
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)UP, (Comparable)Boolean.valueOf(true)).func_177226_a(NORTH, (Comparable)((Object)Side.NONE)).func_177226_a(EAST, (Comparable)((Object)Side.NONE)).func_177226_a(SOUTH, (Comparable)((Object)Side.NONE)).func_177226_a(WEST, (Comparable)((Object)Side.NONE)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
        this.field_149783_u = true;
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{UP, NORTH, EAST, SOUTH, WEST, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 1 : 0;
    }

    public int func_180651_a(IBlockState state) {
        return 0;
    }

    private static PropertyEnum<Side> property(EnumFacing facing) {
        switch (facing) {
            case NORTH: {
                return NORTH;
            }
            case SOUTH: {
                return SOUTH;
            }
            case EAST: {
                return EAST;
            }
        }
        return WEST;
    }

    private static boolean connects(IBlockAccess world, BlockPos pos, EnumFacing facing) {
        BlockPos other = pos.func_177972_a(facing);
        IBlockState state = world.func_180495_p(other);
        Block block = state.func_177230_c();
        if (block instanceof BlockModernWall || block instanceof BlockWall || block instanceof BlockPane) {
            return true;
        }
        if (block instanceof BlockFenceGate) {
            return ((EnumFacing)state.func_177229_b((IProperty)BlockFenceGate.field_185512_D)).func_176740_k() != facing.func_176740_k();
        }
        return block.canBeConnectedTo(world, other, facing.func_176734_d()) || !BlockModernWall.func_193382_c((Block)block) && block != Blocks.field_180401_cv && block != Blocks.field_150440_ba && block != Blocks.field_150423_aK && block != Blocks.field_150428_aP && state.func_193401_d(world, other, facing.func_176734_d()) == BlockFaceShape.SOLID;
    }

    public boolean canBeConnectedTo(IBlockAccess world, BlockPos pos, EnumFacing facing) {
        return facing.func_176740_k().func_176722_c();
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        int ceiling;
        int n = ceiling = world instanceof World ? FFDHeightHooks.maxYExclusive((World)world) : 320;
        if (pos.func_177956_o() >= ceiling) {
            return state;
        }
        ArrayList<IBlockState> column = new ArrayList<IBlockState>();
        BlockPos top = pos.func_177984_a();
        IBlockState above = world.func_180495_p(top);
        while (top.func_177956_o() < ceiling && above.func_177230_c() instanceof BlockModernWall) {
            column.add(above);
            top = top.func_177984_a();
            above = world.func_180495_p(top);
        }
        if (top.func_177956_o() >= ceiling) {
            above = Blocks.field_150350_a.func_176223_P();
        }
        if (above.func_177230_c() instanceof BlockWall) {
            above = above.func_185899_b(world, top);
        }
        for (int index = column.size() - 1; index >= 0; --index) {
            top = top.func_177977_b();
            above = ((BlockModernWall)((IBlockState)column.get(index)).func_177230_c()).connectedState((IBlockState)column.get(index), world, top, above);
        }
        return this.connectedState(state, world, pos, above);
    }

    private IBlockState connectedState(IBlockState state, IBlockAccess world, BlockPos pos, IBlockState above) {
        boolean west;
        BlockPos abovePos = pos.func_177984_a();
        int legacyLayout = FFDLegacyWall.isLegacyWall(above.func_177230_c()) ? FFDLegacyWall.layout(above, world, abovePos) : 0;
        List<AxisAlignedBB> boxes = legacyLayout != 0 ? FFDLegacyWall.boxes(legacyLayout, true) : BlockModernWall.bottomShape(above, world, abovePos);
        for (EnumFacing direction : EnumFacing.field_176754_o) {
            Side side = BlockModernWall.connects(world, pos, direction) ? (BlockModernWall.covered(boxes, BlockModernWall.arm(direction, 0.4375, 0.5625, 0.5625, 1.0)) ? Side.TALL : Side.LOW) : Side.NONE;
            state = state.func_177226_a(BlockModernWall.property(direction), (Comparable)((Object)side));
        }
        boolean north = state.func_177229_b(NORTH) == Side.NONE;
        boolean south = state.func_177229_b(SOUTH) == Side.NONE;
        boolean east = state.func_177229_b(EAST) == Side.NONE;
        boolean bl = west = state.func_177229_b(WEST) == Side.NONE;
        boolean postAbove = legacyLayout != 0 ? FFDLegacyWall.hasPost(legacyLayout) : above.func_177230_c() instanceof BlockModernWall && (Boolean)above.func_177229_b((IProperty)UP) != false || above.func_177230_c() instanceof BlockWall && (Boolean)above.func_177229_b((IProperty)BlockWall.field_176256_a) != false;
        boolean corner = north && south && east && west || north != south || east != west;
        boolean tallPair = state.func_177229_b(NORTH) == Side.TALL && state.func_177229_b(SOUTH) == Side.TALL || state.func_177229_b(EAST) == Side.TALL && state.func_177229_b(WEST) == Side.TALL;
        Block top = above.func_177230_c();
        boolean override = top instanceof BlockTorch || top instanceof BlockTripWire || top instanceof BlockSign || top instanceof BlockBanner || top instanceof BlockBasePressurePlate;
        boolean post = postAbove || corner || !tallPair && (override || BlockModernWall.covered(boxes, new AxisAlignedBB(0.4375, 0.0, 0.4375, 0.5625, 1.0, 0.5625)));
        return state.func_177226_a((IProperty)UP, (Comparable)Boolean.valueOf(post));
    }

    static List<AxisAlignedBB> bottomShape(IBlockState state, IBlockAccess world, BlockPos pos) {
        ArrayList<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
        if (state.func_177230_c() instanceof BlockModernWall) {
            return BlockModernWall.shape(state, true);
        }
        if (world instanceof World) {
            state.func_185908_a((World)world, pos, new AxisAlignedBB(pos), boxes, null, false);
            ArrayList<AxisAlignedBB> relative = new ArrayList<AxisAlignedBB>();
            for (AxisAlignedBB box : boxes) {
                relative.add(box.func_72317_d((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p())));
            }
            return relative;
        }
        if (state.func_177230_c() instanceof BlockStairs) {
            if ((state = state.func_185899_b(world, pos)).func_177229_b((IProperty)BlockStairs.field_176308_b) == BlockStairs.EnumHalf.BOTTOM) {
                boxes.add(field_185505_j);
            } else {
                EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockStairs.field_176309_a);
                BlockStairs.EnumShape type = (BlockStairs.EnumShape)state.func_177229_b((IProperty)BlockStairs.field_176310_M);
                AxisAlignedBB half = BlockModernWall.arm(facing, 0.0, 1.0, 0.5, 0.5);
                if (type == BlockStairs.EnumShape.STRAIGHT || type == BlockStairs.EnumShape.INNER_LEFT || type == BlockStairs.EnumShape.INNER_RIGHT) {
                    boxes.add(half);
                }
                if (type != BlockStairs.EnumShape.STRAIGHT) {
                    boolean left = type == BlockStairs.EnumShape.OUTER_LEFT || type == BlockStairs.EnumShape.INNER_LEFT;
                    AxisAlignedBB lateral = BlockModernWall.arm(left ? facing.func_176735_f() : facing.func_176746_e(), 0.0, 1.0, 0.5, 0.5);
                    AxisAlignedBB longitudinal = type == BlockStairs.EnumShape.INNER_LEFT || type == BlockStairs.EnumShape.INNER_RIGHT ? BlockModernWall.arm(facing.func_176734_d(), 0.0, 1.0, 0.5, 0.5) : half;
                    boxes.add(lateral.func_191500_a(longitudinal));
                }
            }
        } else {
            AxisAlignedBB box = state.func_185890_d(world, pos);
            if (box != null) {
                boxes.add(box);
            }
        }
        return boxes;
    }

    static boolean covered(List<AxisAlignedBB> boxes, AxisAlignedBB test) {
        ArrayList<AxisAlignedBB> remaining = new ArrayList<AxisAlignedBB>();
        remaining.add(test);
        for (AxisAlignedBB box : boxes) {
            if (box.field_72338_b > 0.0 || box.field_72337_e <= 0.0) continue;
            ArrayList<AxisAlignedBB> next = new ArrayList<AxisAlignedBB>();
            for (AxisAlignedBB area : remaining) {
                double minX = Math.max(area.field_72340_a, box.field_72340_a);
                double maxX = Math.min(area.field_72336_d, box.field_72336_d);
                double minZ = Math.max(area.field_72339_c, box.field_72339_c);
                double maxZ = Math.min(area.field_72334_f, box.field_72334_f);
                if (minX >= maxX || minZ >= maxZ) {
                    next.add(area);
                    continue;
                }
                if (area.field_72340_a < minX) {
                    next.add(new AxisAlignedBB(area.field_72340_a, 0.0, area.field_72339_c, minX, 1.0, area.field_72334_f));
                }
                if (maxX < area.field_72336_d) {
                    next.add(new AxisAlignedBB(maxX, 0.0, area.field_72339_c, area.field_72336_d, 1.0, area.field_72334_f));
                }
                if (area.field_72339_c < minZ) {
                    next.add(new AxisAlignedBB(minX, 0.0, area.field_72339_c, maxX, 1.0, minZ));
                }
                if (!(maxZ < area.field_72334_f)) continue;
                next.add(new AxisAlignedBB(minX, 0.0, maxZ, maxX, 1.0, area.field_72334_f));
            }
            remaining = next;
            if (!remaining.isEmpty()) continue;
            return true;
        }
        return false;
    }

    static AxisAlignedBB arm(EnumFacing facing, double min, double max, double reach, double height) {
        switch (facing) {
            case NORTH: {
                return new AxisAlignedBB(min, 0.0, 0.0, max, height, reach);
            }
            case SOUTH: {
                return new AxisAlignedBB(min, 0.0, 1.0 - reach, max, height, 1.0);
            }
            case EAST: {
                return new AxisAlignedBB(1.0 - reach, 0.0, min, 1.0, height, max);
            }
        }
        return new AxisAlignedBB(0.0, 0.0, min, reach, height, max);
    }

    private static List<AxisAlignedBB> shape(IBlockState state, boolean collision) {
        ArrayList<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
        if (((Boolean)state.func_177229_b((IProperty)UP)).booleanValue()) {
            boxes.add(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, collision ? 1.5 : 1.0, 0.75));
        }
        for (EnumFacing direction : EnumFacing.field_176754_o) {
            Side side = (Side)((Object)state.func_177229_b(BlockModernWall.property(direction)));
            if (side == Side.NONE) continue;
            boxes.add(BlockModernWall.arm(direction, 0.3125, 0.6875, 0.6875, collision ? 1.5 : (side == Side.TALL ? 1.0 : 0.875)));
        }
        return boxes;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        IBlockState rotated = state;
        for (EnumFacing direction : EnumFacing.field_176754_o) {
            rotated = rotated.func_177226_a(BlockModernWall.property(rotation.func_185831_a(direction)), state.func_177229_b(BlockModernWall.property(direction)));
        }
        return rotated;
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        IBlockState mirrored = state;
        for (EnumFacing direction : EnumFacing.field_176754_o) {
            mirrored = mirrored.func_177226_a(BlockModernWall.property(mirror.func_185803_b(direction)), state.func_177229_b(BlockModernWall.property(direction)));
        }
        return mirrored;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return face.func_176740_k().func_176722_c() ? BlockFaceShape.MIDDLE_POLE_THICK : BlockFaceShape.CENTER_BIG;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        AxisAlignedBB bounds = null;
        for (AxisAlignedBB box : BlockModernWall.shape(this.func_176221_a(state, world, pos), false)) {
            bounds = bounds == null ? box : bounds.func_111270_a(box);
        }
        return bounds == null ? field_185506_k : bounds;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB query, List<AxisAlignedBB> result, @Nullable Entity entity, boolean actual) {
        for (AxisAlignedBB box : BlockModernWall.shape(actual ? state : this.func_176221_a(state, (IBlockAccess)world, pos), true)) {
            BlockModernWall.func_185492_a((BlockPos)pos, (AxisAlignedBB)query, result, (AxisAlignedBB)box);
        }
    }

    @Nullable
    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult nearest = null;
        for (AxisAlignedBB box : BlockModernWall.shape(this.func_176221_a(state, (IBlockAccess)world, pos), false)) {
            RayTraceResult hit = this.func_185503_a(pos, start, end, box);
            if (hit == null || nearest != null && !(start.func_72436_e(hit.field_72307_f) < start.func_72436_e(nearest.field_72307_f))) continue;
            nearest = hit;
        }
        return nearest;
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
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
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos from) {
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (this.isWaterloggedState(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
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

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public static enum Side implements IStringSerializable
    {
        NONE,
        LOW,
        TALL;


        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}

