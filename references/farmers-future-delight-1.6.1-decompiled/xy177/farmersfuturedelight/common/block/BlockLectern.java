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
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.SoundCategory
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
import java.util.Random;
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
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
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
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.tile.TileEntityLectern;

public class BlockLectern
extends BlockContainer {
    private static final AxisAlignedBB BASE = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);
    private static final AxisAlignedBB POST = new AxisAlignedBB(0.25, 0.125, 0.25, 0.75, 0.875, 0.75);
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool HAS_BOOK = PropertyBool.func_177716_a((String)"has_book");
    public static final PropertyBool POWERED = PropertyBool.func_177716_a((String)"powered");

    public BlockLectern() {
        super(Material.field_151575_d);
        this.setRegistryName("farmers_future_delight", "lectern");
        this.func_149663_c("farmers_future_delight.lectern");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.5f);
        this.func_149752_b(2.5f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)HAS_BOOK, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(false)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{FACING, HAS_BOOK, POWERED});
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityLectern();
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

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.125, 1.0);
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, Entity entity, boolean actualState) {
        BlockLectern.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)BASE);
        BlockLectern.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)POST);
    }

    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult closest = this.func_185503_a(pos, start, end, BASE);
        AxisAlignedBB[] shapes = new AxisAlignedBB[]{POST, new AxisAlignedBB(0.0, 0.625, 0.0625, 1.0, 0.875, 0.3333333125), new AxisAlignedBB(0.0, 0.75, 0.3333333125, 1.0, 1.0, 0.6041666875), new AxisAlignedBB(0.0, 0.875, 0.6041666875, 1.0, 1.125, 0.875)};
        EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)FACING);
        for (AxisAlignedBB shape : shapes) {
            AxisAlignedBB rotated = facing == EnumFacing.EAST ? new AxisAlignedBB(1.0 - shape.field_72334_f, shape.field_72338_b, shape.field_72340_a, 1.0 - shape.field_72339_c, shape.field_72337_e, shape.field_72336_d) : (facing == EnumFacing.SOUTH ? new AxisAlignedBB(1.0 - shape.field_72336_d, shape.field_72338_b, 1.0 - shape.field_72334_f, 1.0 - shape.field_72340_a, shape.field_72337_e, 1.0 - shape.field_72339_c) : (facing == EnumFacing.WEST ? new AxisAlignedBB(shape.field_72339_c, shape.field_72338_b, 1.0 - shape.field_72336_d, shape.field_72334_f, shape.field_72337_e, 1.0 - shape.field_72340_a) : shape));
            RayTraceResult hit = this.func_185503_a(pos, start, end, rotated);
            if (hit == null || closest != null && !(start.func_72436_e(hit.field_72307_f) < start.func_72436_e(closest.field_72307_f))) continue;
            closest = hit;
        }
        return closest;
    }

    public IBlockState func_176203_a(int metadata) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(metadata & 3))).func_177226_a((IProperty)HAS_BOOK, (Comparable)Boolean.valueOf((metadata & 4) != 0)).func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf((metadata & 8) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((Boolean)state.func_177229_b((IProperty)HAS_BOOK) != false ? 4 : 0) | ((Boolean)state.func_177229_b((IProperty)POWERED) != false ? 8 : 0);
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int metadata, EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return (Boolean)state.func_177229_b((IProperty)HAS_BOOK) != false || BlockLectern.isBook(player.func_184586_b(hand));
        }
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityLectern)) {
            return false;
        }
        TileEntityLectern lectern = (TileEntityLectern)tile;
        ItemStack held = player.func_184586_b(hand);
        if (!((Boolean)state.func_177229_b((IProperty)HAS_BOOK)).booleanValue() && BlockLectern.isBook(held)) {
            ItemStack book = held.func_77946_l();
            book.func_190920_e(1);
            lectern.setBook(book, player);
            if (!player.field_71075_bZ.field_75098_d) {
                held.func_190918_g(1);
            }
            world.func_184133_a(null, pos, FFDSounds.BOOK_PUT, SoundCategory.BLOCKS, 1.0f, 1.0f);
            player.func_71029_a(FFDStats.LECTERN_INTERACTION);
            return true;
        }
        if (((Boolean)state.func_177229_b((IProperty)HAS_BOOK)).booleanValue()) {
            player.openGui((Object)FarmerFutureDelight.instance, 5, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            player.func_71029_a(FFDStats.LECTERN_INTERACTION);
            return true;
        }
        return false;
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityLectern ? ((TileEntityLectern)tile).getRedstoneSignal() : 0;
    }

    public boolean func_149744_f(IBlockState state) {
        return true;
    }

    public int func_180656_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return (Boolean)state.func_177229_b((IProperty)POWERED) != false ? 15 : 0;
    }

    public int func_176211_b(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return side == EnumFacing.UP && (Boolean)state.func_177229_b((IProperty)POWERED) != false ? 15 : 0;
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && ((Boolean)state.func_177229_b((IProperty)POWERED)).booleanValue()) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(false)), 3);
            world.func_175685_c(pos.func_177977_b(), (Block)this, false);
        }
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        ItemStack book;
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityLectern && !(book = ((TileEntityLectern)tile).removeBook(false)).func_190926_b()) {
            BlockLectern.func_180635_a((World)world, (BlockPos)pos, (ItemStack)book);
        }
        super.func_180663_b(world, pos, state);
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing side) {
        return side == EnumFacing.DOWN ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    private static boolean isBook(ItemStack stack) {
        return !stack.func_190926_b() && (stack.func_77973_b() == Items.field_151099_bA || stack.func_77973_b() == Items.field_151164_bB);
    }
}

