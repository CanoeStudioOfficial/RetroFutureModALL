/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.BlockSign
 *  net.minecraft.block.BlockStandingSign
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketBlockChange
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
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

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockRenderLayer;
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
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDSignText;
import xy177.farmersfuturedelight.common.block.IBlockWoodSign;
import xy177.farmersfuturedelight.common.item.ItemHangingSign;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityHangingSign;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public class BlockHangingSign
extends BlockSign
implements IBlockWoodSign {
    public static final PropertyBool ATTACHED = PropertyBool.func_177716_a((String)"attached");
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    private static final AxisAlignedBB BOARD = new AxisAlignedBB(0.0625, 0.0, 0.4375, 0.9375, 0.625, 0.5625);
    private static final AxisAlignedBB BEAM = new AxisAlignedBB(0.0, 0.875, 0.375, 1.0, 1.0, 0.625);
    private static final AxisAlignedBB DIAGONAL = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125);
    private final String woodName;
    private final boolean wall;

    public BlockHangingSign(String woodName, SoundType sound) {
        this(woodName, false, sound);
    }

    private BlockHangingSign(String woodName, boolean wall, SoundType sound) {
        this.woodName = woodName;
        this.wall = wall;
        String name = woodName + (wall ? "_wall_hanging_sign" : "_hanging_sign");
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + woodName + "_hanging_sign");
        this.func_149711_c(1.0f);
        this.func_149672_a(sound);
        IBlockState state = this.field_176227_L.func_177621_b();
        this.func_180632_j(wall ? state.func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH) : state.func_177226_a((IProperty)BlockStandingSign.field_176413_a, (Comparable)Integer.valueOf(8)).func_177226_a((IProperty)ATTACHED, (Comparable)Boolean.valueOf(false)));
    }

    @Override
    public String getWoodName() {
        return this.woodName;
    }

    public boolean isWall() {
        return this.wall;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{BlockStandingSign.field_176413_a, ATTACHED});
    }

    public IBlockState func_176203_a(int meta) {
        return this.wall ? this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))) : this.func_176223_P().func_177226_a((IProperty)BlockStandingSign.field_176413_a, (Comparable)Integer.valueOf(meta & 0xF));
    }

    public int func_176201_c(IBlockState state) {
        return this.wall ? ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() : ((Integer)state.func_177229_b((IProperty)BlockStandingSign.field_176413_a)).intValue();
    }

    public int rotationSegment(IBlockState state) {
        return this.wall ? this.func_176201_c(state) * 4 : this.func_176201_c(state);
    }

    public EnumFacing facing(IBlockState state) {
        return EnumFacing.func_176731_b((int)((this.rotationSegment(state) + 2) / 4 & 3));
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        if (this.wall) {
            return state;
        }
        TileEntity tile = world.func_175625_s(pos);
        return state.func_177226_a((IProperty)ATTACHED, (Comparable)Boolean.valueOf(tile instanceof TileEntityHangingSign && ((TileEntityHangingSign)tile).isAttached()));
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return this.wall ? state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING))) : state.func_177226_a((IProperty)BlockStandingSign.field_176413_a, (Comparable)Integer.valueOf(rotation.func_185833_a(this.rotationSegment(state), 16)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return this.wall ? state.func_177226_a((IProperty)FACING, (Comparable)mirror.func_185803_b((EnumFacing)state.func_177229_b((IProperty)FACING))) : state.func_177226_a((IProperty)BlockStandingSign.field_176413_a, (Comparable)Integer.valueOf(mirror.func_185802_a(this.rotationSegment(state), 16)));
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean func_190946_v(IBlockState state) {
        return false;
    }

    public TileEntity func_149915_a(World world, int meta) {
        return new TileEntityHangingSign();
    }

    public boolean canSurvive(IBlockState state, World world, BlockPos pos) {
        if (this.wall) {
            EnumFacing edge = this.facing(state).func_176746_e();
            return this.wallSupport(state, world, pos, edge) || this.wallSupport(state, world, pos, edge.func_176734_d());
        }
        BlockPos above = pos.func_177984_a();
        IBlockState support = world.func_180495_p(above);
        if (support.func_177230_c() instanceof BlockHangingSign) {
            return true;
        }
        BlockFaceShape face = support.func_193401_d((IBlockAccess)world, above, EnumFacing.DOWN);
        if (face == BlockFaceShape.SOLID || face == BlockFaceShape.CENTER || face == BlockFaceShape.CENTER_BIG) {
            return true;
        }
        AxisAlignedBB bounds = support.func_185890_d((IBlockAccess)world, above);
        return bounds != null && bounds.field_72338_b <= 0.0 && bounds.field_72340_a <= 0.4375 && bounds.field_72336_d >= 0.5625 && bounds.field_72339_c <= 0.4375 && bounds.field_72334_f >= 0.5625;
    }

    public boolean useCenterChain(World world, BlockPos pos, EnumFacing facing, boolean sneaking) {
        if (sneaking) {
            return true;
        }
        BlockPos above = pos.func_177984_a();
        IBlockState support = world.func_180495_p(above);
        if (support.func_177230_c() instanceof BlockHangingSign) {
            BlockHangingSign other = (BlockHangingSign)support.func_177230_c();
            return (other.rotationSegment(support) & 3) != 0 || other.facing(support).func_176740_k() != facing.func_176740_k();
        }
        return support.func_193401_d((IBlockAccess)world, above, EnumFacing.DOWN) != BlockFaceShape.SOLID;
    }

    private boolean wallSupport(IBlockState state, World world, BlockPos pos, EnumFacing edge) {
        BlockPos anchor = pos.func_177972_a(edge);
        IBlockState support = world.func_180495_p(anchor);
        if (support.func_177230_c() instanceof BlockHangingSign) {
            BlockHangingSign other = (BlockHangingSign)support.func_177230_c();
            return other.wall && other.facing(support).func_176740_k() == this.facing(state).func_176740_k();
        }
        return support.func_193401_d((IBlockAccess)world, anchor, edge.func_176734_d()) == BlockFaceShape.SOLID;
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block neighbor, BlockPos fromPos) {
        if (!world.field_72995_K && !this.canSurvive(state, world, pos)) {
            this.func_176226_b(world, pos, state, 0);
            FFDGameplayHooks.setBlockToAirRestoringFluid(world, pos);
        } else {
            WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
        }
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        AxisAlignedBB board = this.align(BOARD, state);
        if (this.wall) {
            return board.func_111270_a(this.align(BEAM, state));
        }
        return (this.rotationSegment(state) & 3) == 0 ? board : DIAGONAL;
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.wall ? this.align(BEAM, state) : field_185506_k;
    }

    @Nullable
    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        if (!this.wall) {
            return super.func_180636_a(state, world, pos, start, end);
        }
        RayTraceResult beam = this.func_185503_a(pos, start, end, this.align(BEAM, state));
        RayTraceResult board = this.func_185503_a(pos, start, end, this.align(BOARD, state));
        return beam == null || board != null && board.field_72307_f.func_72436_e(start) < beam.field_72307_f.func_72436_e(start) ? board : beam;
    }

    private AxisAlignedBB align(AxisAlignedBB box, IBlockState state) {
        return this.facing(state).func_176740_k() == EnumFacing.Axis.Z ? box : new AxisAlignedBB(box.field_72339_c, box.field_72338_b, box.field_72340_a, box.field_72334_f, box.field_72337_e, box.field_72336_d);
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        if (player.func_184586_b(hand).func_77973_b() instanceof ItemHangingSign && (this.wall ? side.func_176740_k() != this.facing(state).func_176740_k() : side == EnumFacing.DOWN)) {
            return false;
        }
        if (!world.field_72995_K && world.func_175625_s(pos) instanceof TileEntityHangingSign) {
            TileEntityHangingSign sign = (TileEntityHangingSign)world.func_175625_s(pos);
            if (FFDSignText.isWaxed(sign)) {
                world.func_184133_a(null, pos, FFDSounds.SIGN_WAXED_INTERACT_FAIL, SoundCategory.BLOCKS, 1.0f, 1.0f);
            } else if (player.field_71075_bZ.field_75099_e && (sign.func_145911_b() == null || sign.func_145911_b() == player || !sign.func_145911_b().func_70089_S() || sign.func_145911_b().func_174818_b(pos) > 64.0)) {
                BlockHangingSign.openEditor(player, sign);
            }
        }
        return true;
    }

    public static void openEditor(EntityPlayer player, TileEntityHangingSign sign) {
        if (!(player instanceof EntityPlayerMP) || ((EntityPlayerMP)player).field_71135_a == null) {
            return;
        }
        ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(player.field_70170_p, sign.func_174877_v()));
        player.func_175141_a((TileEntitySign)sign);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_111206_d((String)("farmers_future_delight:" + this.woodName + "_hanging_sign"));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(this.func_180660_a(state, world.field_73012_v, 0));
    }

    public static final class Wall
    extends BlockHangingSign {
        public Wall(String woodName, SoundType sound) {
            super(woodName, true, sound);
        }

        @Override
        protected BlockStateContainer func_180661_e() {
            return new BlockStateContainer((Block)this, new IProperty[]{FACING});
        }
    }
}

