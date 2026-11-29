/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public final class BlockPinkPetals
extends BlockBush
implements IGrowable {
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    public static final PropertyInteger AMOUNT = PropertyInteger.func_177719_a((String)"flower_amount", (int)1, (int)4);
    private static final AxisAlignedBB[][] SHAPES = BlockPinkPetals.makeShapes();

    public BlockPinkPetals() {
        this.setRegistryName("farmers_future_delight", "pink_petals");
        this.func_149663_c("farmers_future_delight.pink_petals");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149675_a(false);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)AMOUNT, (Comparable)Integer.valueOf(1)));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing face, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return false;
    }

    protected boolean func_185514_i(IBlockState state) {
        return super.func_185514_i(state) || FFDLushCaveBlockProvider.get().isMossBlock(state) || FFDLushCaveBlockProvider.get().isRootedDirt(state);
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return this.func_185514_i(world.func_180495_p(pos.func_177977_b())) || super.func_180671_f(world, pos, state);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPES[((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b()][(Integer)state.func_177229_b((IProperty)AMOUNT) - 1];
    }

    public int quantityDropped(IBlockState state, int fortune, Random random) {
        return (Integer)state.func_177229_b((IProperty)AMOUNT);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean client) {
        return true;
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return true;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        int amount = (Integer)state.func_177229_b((IProperty)AMOUNT);
        if (amount == 4) {
            BlockPinkPetals.func_180635_a((World)world, (BlockPos)pos, (ItemStack)new ItemStack((Block)this));
        } else {
            world.func_180501_a(pos, state.func_177226_a((IProperty)AMOUNT, (Comparable)Integer.valueOf(amount + 1)), 3);
        }
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{FACING, AMOUNT});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3))).func_177226_a((IProperty)AMOUNT, (Comparable)Integer.valueOf((meta >> 2 & 3) + 1));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | (Integer)state.func_177229_b((IProperty)AMOUNT) - 1 << 2;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_177226_a((IProperty)FACING, (Comparable)mirror.func_185803_b((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    private static AxisAlignedBB[][] makeShapes() {
        AxisAlignedBB[][] shapes = new AxisAlignedBB[4][4];
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            int rotation = facing.func_176736_b() + 2 & 3;
            AxisAlignedBB box = null;
            for (int segment = 0; segment < 4; ++segment) {
                int quadrant = segment + rotation & 3;
                double east = quadrant == 1 || quadrant == 2 ? 0.5 : 0.0;
                double south = quadrant >= 2 ? 0.5 : 0.0;
                AxisAlignedBB next = new AxisAlignedBB(east, 0.0, south, east + 0.5, 0.1875, south + 0.5);
                shapes[facing.func_176736_b()][segment] = box = box == null ? next : box.func_111270_a(next);
            }
        }
        return shapes;
    }
}

