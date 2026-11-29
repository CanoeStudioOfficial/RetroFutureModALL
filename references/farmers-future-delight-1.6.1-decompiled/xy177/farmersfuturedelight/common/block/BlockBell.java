/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BellAttachment;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.tile.TileEntityBell;

public class BlockBell
extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyEnum<BellAttachment> ATTACHMENT = PropertyEnum.func_177709_a((String)"attachment", BellAttachment.class);
    public static final PropertyBool POWERED = PropertyBool.func_177716_a((String)"powered");

    public BlockBell() {
        super(Material.field_151573_f);
        this.setRegistryName("farmers_future_delight", "bell");
        this.func_149663_c("farmers_future_delight.bell");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(5.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a(ATTACHMENT, (Comparable)((Object)BellAttachment.FLOOR)).func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(false)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{FACING, ATTACHMENT, POWERED});
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityBell();
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ, int metadata, EntityLivingBase placer) {
        return this.placementState(world, pos, side, placer.func_174811_aO());
    }

    private IBlockState placementState(World world, BlockPos pos, EnumFacing side, EnumFacing facing) {
        BellAttachment fallback;
        BellAttachment attachment;
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            attachment = side == EnumFacing.DOWN ? BellAttachment.CEILING : BellAttachment.FLOOR;
        } else {
            facing = side.func_176734_d();
            boolean attachedForward = BlockBell.isSolidSupport(world, pos.func_177972_a(facing), facing.func_176734_d());
            boolean attachedBackward = BlockBell.isSolidSupport(world, pos.func_177972_a(facing.func_176734_d()), facing);
            attachment = attachedForward && attachedBackward ? BellAttachment.DOUBLE_WALL : BellAttachment.SINGLE_WALL;
        }
        IBlockState state = this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)facing).func_177226_a(ATTACHMENT, (Comparable)((Object)attachment));
        if (BlockBell.canSurviveAt(world, pos, state)) {
            return state;
        }
        if (side.func_176740_k() != EnumFacing.Axis.Y && BlockBell.canSurviveAt(world, pos, state = state.func_177226_a(ATTACHMENT, (Comparable)((Object)(fallback = BlockBell.isSolidSupport(world, pos.func_177977_b(), EnumFacing.UP) ? BellAttachment.FLOOR : BellAttachment.CEILING))))) {
            return state;
        }
        return null;
    }

    public IBlockState func_176203_a(int metadata) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(metadata & 3))).func_177226_a(ATTACHMENT, (Comparable)((Object)BellAttachment.values()[metadata >> 2 & 3]));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((BellAttachment)((Object)state.func_177229_b(ATTACHMENT))).ordinal() << 2;
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        for (EnumFacing facing : EnumFacing.values()) {
            if (!BlockBell.isSolidSupport(world, pos.func_177972_a(facing), facing.func_176734_d())) continue;
            return true;
        }
        return false;
    }

    public boolean func_176198_a(World world, BlockPos pos, EnumFacing side) {
        return this.placementState(world, pos, side, EnumFacing.NORTH) != null;
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        this.updatePower(world, pos, state);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block neighborBlock, BlockPos neighborPos) {
        block8: {
            block7: {
                BellAttachment attachment = (BellAttachment)((Object)state.func_177229_b(ATTACHMENT));
                if (attachment != BellAttachment.SINGLE_WALL && attachment != BellAttachment.DOUBLE_WALL) break block7;
                EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)FACING);
                boolean forward = BlockBell.isSolidSupport(world, pos.func_177972_a(facing), facing.func_176734_d());
                boolean backward = BlockBell.isSolidSupport(world, pos.func_177972_a(facing.func_176734_d()), facing);
                if (attachment == BellAttachment.DOUBLE_WALL) {
                    if (forward && backward) {
                        this.updatePower(world, pos, state);
                        return;
                    }
                    if (!forward && !backward) {
                        this.removeUnsupported(world, pos, state);
                        return;
                    }
                    state = state.func_177226_a(ATTACHMENT, (Comparable)((Object)BellAttachment.SINGLE_WALL)).func_177226_a((IProperty)FACING, (Comparable)(forward ? facing : facing.func_176734_d()));
                    world.func_180501_a(pos, state, 3);
                    break block8;
                } else {
                    if (!forward) {
                        this.removeUnsupported(world, pos, state);
                        return;
                    }
                    if (backward) {
                        state = state.func_177226_a(ATTACHMENT, (Comparable)((Object)BellAttachment.DOUBLE_WALL));
                        world.func_180501_a(pos, state, 3);
                    }
                }
                break block8;
            }
            if (!BlockBell.canSurviveAt(world, pos, state)) {
                this.removeUnsupported(world, pos, state);
                return;
            }
        }
        this.updatePower(world, pos, state);
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        boolean hit = this.onHit(world, pos, state, face, hitY);
        if (hit && !world.field_72995_K) {
            player.func_71029_a(FFDStats.BELL_RING);
        }
        return hit;
    }

    public boolean onHit(World world, BlockPos pos, IBlockState state, EnumFacing face, double hitY) {
        if (face == null || !BlockBell.isProperHit(state, face, hitY)) {
            return false;
        }
        this.ring(world, pos, face);
        return true;
    }

    public boolean func_189539_a(IBlockState state, World world, BlockPos pos, int eventId, int eventParameter) {
        super.func_189539_a(state, world, pos, eventId, eventParameter);
        TileEntity tile = world.func_175625_s(pos);
        return tile != null && tile.func_145842_c(eventId, eventParameter);
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public void func_180652_a(World world, BlockPos pos, Explosion explosion) {
        if (!world.field_72995_K) {
            this.ring(world, pos, null);
        }
    }

    public void ring(World world, BlockPos pos, EnumFacing direction) {
        if (world.field_72995_K) {
            return;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityBell)) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        EnumFacing hitDirection = direction == null ? (EnumFacing)state.func_177229_b((IProperty)FACING) : direction;
        ((TileEntityBell)tile).ring(hitDirection);
        world.func_184133_a(null, pos, FFDSounds.BELL_USE, SoundCategory.BLOCKS, 2.0f, 1.0f);
    }

    public void updatePower(World world, BlockPos pos, IBlockState state) {
        boolean wasPowered;
        if (world.field_72995_K) {
            return;
        }
        boolean powered = world.func_175640_z(pos);
        TileEntity tile = world.func_175625_s(pos);
        boolean bl = wasPowered = tile instanceof TileEntityBell ? ((TileEntityBell)tile).isPowered() : ((Boolean)state.func_177229_b((IProperty)POWERED)).booleanValue();
        if (powered != wasPowered) {
            if (tile instanceof TileEntityBell) {
                ((TileEntityBell)tile).setPowered(powered);
            }
            if (powered) {
                this.ring(world, pos, (EnumFacing)state.func_177229_b((IProperty)FACING));
            }
            world.func_180501_a(pos, state.func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(powered)), 3);
        }
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityBell ? state.func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(((TileEntityBell)tile).isPowered())) : state;
    }

    private static boolean isProperHit(IBlockState state, EnumFacing side, double hitY) {
        if (side.func_176740_k() == EnumFacing.Axis.Y || hitY > (double)0.8124f) {
            return false;
        }
        EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)FACING);
        BellAttachment attachment = (BellAttachment)((Object)state.func_177229_b(ATTACHMENT));
        if (attachment == BellAttachment.FLOOR) {
            return facing.func_176740_k() == side.func_176740_k();
        }
        if (attachment == BellAttachment.SINGLE_WALL || attachment == BellAttachment.DOUBLE_WALL) {
            return facing.func_176740_k() != side.func_176740_k();
        }
        return attachment == BellAttachment.CEILING;
    }

    private static boolean canSurviveAt(World world, BlockPos pos, IBlockState state) {
        BellAttachment attachment = (BellAttachment)((Object)state.func_177229_b(ATTACHMENT));
        if (attachment == BellAttachment.FLOOR) {
            return BlockBell.isSolidSupport(world, pos.func_177977_b(), EnumFacing.UP);
        }
        if (attachment == BellAttachment.CEILING) {
            return BlockBell.isSolidSupport(world, pos.func_177984_a(), EnumFacing.DOWN);
        }
        return BlockBell.isSolidSupport(world, pos.func_177972_a((EnumFacing)state.func_177229_b((IProperty)FACING)), ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176734_d());
    }

    private void removeUnsupported(World world, BlockPos pos, IBlockState state) {
        this.func_176226_b(world, pos, state, 0);
        world.func_175698_g(pos);
    }

    private static boolean isSolidSupport(World world, BlockPos pos, EnumFacing side) {
        return world.func_180495_p(pos).isSideSolid((IBlockAccess)world, pos, side);
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        List<AxisAlignedBB> shapes = BlockBell.shapes(state);
        AxisAlignedBB bounds = shapes.get(0);
        for (int index = 1; index < shapes.size(); ++index) {
            bounds = bounds.func_111270_a(shapes.get(index));
        }
        return bounds;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, Entity entity, boolean actualState) {
        for (AxisAlignedBB shape : BlockBell.shapes(state)) {
            BlockBell.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)shape);
        }
    }

    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult closest = null;
        double distance = Double.MAX_VALUE;
        for (AxisAlignedBB shape : BlockBell.shapes(state)) {
            RayTraceResult hit = this.func_185503_a(pos, start, end, shape);
            if (hit == null || !(start.func_72436_e(hit.field_72307_f) < distance)) continue;
            closest = hit;
            distance = start.func_72436_e(hit.field_72307_f);
        }
        return closest;
    }

    private static List<AxisAlignedBB> shapes(IBlockState state) {
        ArrayList<AxisAlignedBB> shapes = new ArrayList<AxisAlignedBB>();
        BellAttachment attachment = (BellAttachment)((Object)state.func_177229_b(ATTACHMENT));
        EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)FACING);
        if (attachment == BellAttachment.FLOOR) {
            shapes.add(facing.func_176740_k() == EnumFacing.Axis.Z ? BlockBell.box(0, 0, 4, 16, 16, 12) : BlockBell.box(4, 0, 0, 12, 16, 16));
            return shapes;
        }
        shapes.add(BlockBell.box(5, 6, 5, 11, 13, 11));
        shapes.add(BlockBell.box(4, 4, 4, 12, 6, 12));
        if (attachment == BellAttachment.CEILING) {
            shapes.add(BlockBell.box(7, 13, 7, 9, 16, 9));
        } else if (attachment == BellAttachment.DOUBLE_WALL) {
            shapes.add(facing.func_176740_k() == EnumFacing.Axis.Z ? BlockBell.box(7, 13, 0, 9, 15, 16) : BlockBell.box(0, 13, 7, 16, 15, 9));
        } else if (facing == EnumFacing.NORTH) {
            shapes.add(BlockBell.box(7, 13, 0, 9, 15, 13));
        } else if (facing == EnumFacing.SOUTH) {
            shapes.add(BlockBell.box(7, 13, 3, 9, 15, 16));
        } else if (facing == EnumFacing.WEST) {
            shapes.add(BlockBell.box(0, 13, 7, 13, 15, 9));
        } else {
            shapes.add(BlockBell.box(3, 13, 7, 16, 15, 9));
        }
        return shapes;
    }

    private static AxisAlignedBB box(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        return new AxisAlignedBB((double)minX / 16.0, (double)minY / 16.0, (double)minZ / 16.0, (double)maxX / 16.0, (double)maxY / 16.0, (double)maxZ / 16.0);
    }
}

