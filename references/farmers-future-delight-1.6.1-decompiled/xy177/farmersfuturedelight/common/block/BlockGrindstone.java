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
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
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
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.tile.TileEntityGrindstone;

public class BlockGrindstone
extends BlockContainer {
    private static final AxisAlignedBB[][] SHAPES = BlockGrindstone.createShapes();
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyEnum<Face> FACE = PropertyEnum.func_177709_a((String)"face", Face.class);

    public BlockGrindstone() {
        super(Material.field_151576_e);
        this.setRegistryName("farmers_future_delight", "grindstone");
        this.func_149663_c("farmers_future_delight.grindstone");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.0f);
        this.func_149752_b(2.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a(FACE, (Comparable)((Object)Face.FLOOR)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{FACING, FACE});
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityGrindstone();
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        AxisAlignedBB[] parts = BlockGrindstone.shapes(state);
        AxisAlignedBB bounds = parts[0];
        for (int index = 1; index < parts.length; ++index) {
            bounds = bounds.func_111270_a(parts[index]);
        }
        return bounds;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, Entity entity, boolean actualState) {
        for (AxisAlignedBB part : BlockGrindstone.shapes(state)) {
            BlockGrindstone.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)part);
        }
    }

    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult closest = null;
        for (AxisAlignedBB part : BlockGrindstone.shapes(state)) {
            RayTraceResult hit = this.func_185503_a(pos, start, end, part);
            if (hit == null || closest != null && !(start.func_72436_e(hit.field_72307_f) < start.func_72436_e(closest.field_72307_f))) continue;
            closest = hit;
        }
        return closest;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }

    private static AxisAlignedBB[] shapes(IBlockState state) {
        return SHAPES[((Face)((Object)state.func_177229_b(FACE))).ordinal() * 4 + ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b()];
    }

    private static AxisAlignedBB[][] createShapes() {
        AxisAlignedBB[] north = new AxisAlignedBB[]{new AxisAlignedBB(4.0, 2.0, 0.0, 12.0, 14.0, 12.0), new AxisAlignedBB(2.0, 6.0, 7.0, 4.0, 10.0, 16.0), new AxisAlignedBB(2.0, 5.0, 3.0, 4.0, 11.0, 9.0), new AxisAlignedBB(12.0, 6.0, 7.0, 14.0, 10.0, 16.0), new AxisAlignedBB(12.0, 5.0, 3.0, 14.0, 11.0, 9.0)};
        AxisAlignedBB[][] result = new AxisAlignedBB[12][];
        for (Face face : Face.values()) {
            for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
                AxisAlignedBB[] parts = new AxisAlignedBB[north.length];
                for (int index = 0; index < north.length; ++index) {
                    AxisAlignedBB part;
                    AxisAlignedBB original = north[index];
                    AxisAlignedBB axisAlignedBB = face == Face.FLOOR ? new AxisAlignedBB(original.field_72340_a, 16.0 - original.field_72334_f, original.field_72338_b, original.field_72336_d, 16.0 - original.field_72339_c, original.field_72337_e) : (part = face == Face.CEILING ? new AxisAlignedBB(original.field_72340_a, original.field_72339_c, 16.0 - original.field_72337_e, original.field_72336_d, original.field_72334_f, 16.0 - original.field_72338_b) : original);
                    if (facing == EnumFacing.EAST) {
                        part = new AxisAlignedBB(16.0 - part.field_72334_f, part.field_72338_b, part.field_72340_a, 16.0 - part.field_72339_c, part.field_72337_e, part.field_72336_d);
                    } else if (facing == EnumFacing.SOUTH) {
                        part = new AxisAlignedBB(16.0 - part.field_72336_d, part.field_72338_b, 16.0 - part.field_72334_f, 16.0 - part.field_72340_a, part.field_72337_e, 16.0 - part.field_72339_c);
                    } else if (facing == EnumFacing.WEST) {
                        part = new AxisAlignedBB(part.field_72339_c, part.field_72338_b, 16.0 - part.field_72336_d, part.field_72334_f, part.field_72337_e, 16.0 - part.field_72340_a);
                    }
                    parts[index] = new AxisAlignedBB(part.field_72340_a / 16.0, part.field_72338_b / 16.0, part.field_72339_c / 16.0, part.field_72336_d / 16.0, part.field_72337_e / 16.0, part.field_72334_f / 16.0);
                }
                result[face.ordinal() * 4 + facing.func_176736_b()] = parts;
            }
        }
        return result;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!world.field_72995_K) {
            player.openGui((Object)FarmerFutureDelight.instance, 2, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            player.func_71029_a(FFDStats.GRINDSTONE_INTERACTION);
        }
        return true;
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int metadata, EntityLivingBase placer) {
        Face face = facing == EnumFacing.UP ? Face.FLOOR : (facing == EnumFacing.DOWN ? Face.CEILING : Face.WALL);
        return this.func_176223_P().func_177226_a(FACE, (Comparable)((Object)face)).func_177226_a((IProperty)FACING, (Comparable)(face == Face.WALL ? facing : placer.func_174811_aO()));
    }

    public IBlockState func_176203_a(int metadata) {
        Face[] faces = Face.values();
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(metadata & 3))).func_177226_a(FACE, (Comparable)((Object)faces[(metadata >> 2) % faces.length]));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((Face)((Object)state.func_177229_b(FACE))).ordinal() << 2;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.func_175625_s(pos);
        if (!world.field_72995_K && tile instanceof TileEntityGrindstone) {
            ((TileEntityGrindstone)tile).dropContents();
        }
        super.func_180663_b(world, pos, state);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return super.func_176196_c(world, pos);
    }

    public boolean func_176198_a(World world, BlockPos pos, EnumFacing side) {
        return this.func_176196_c(world, pos);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos neighborPos) {
    }

    public int func_180651_a(IBlockState state) {
        return 0;
    }

    public static enum Face implements IStringSerializable
    {
        FLOOR,
        WALL,
        CEILING;


        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}

