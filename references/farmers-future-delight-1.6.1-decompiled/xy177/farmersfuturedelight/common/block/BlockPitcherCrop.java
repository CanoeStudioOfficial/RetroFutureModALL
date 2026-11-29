/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCrops
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.common.IPlantable
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class BlockPitcherCrop
extends BlockCrops {
    public static final PropertyEnum<BlockDoublePlant.EnumBlockHalf> HALF = PropertyEnum.func_177709_a((String)"half", BlockDoublePlant.EnumBlockHalf.class);
    private static final PropertyInteger STAGE = PropertyInteger.func_177719_a((String)"age", (int)0, (int)4);
    private static final int TALL_AGE = 3;
    private static final AxisAlignedBB BULB = BlockPitcherCrop.column(6, -1, 3);
    private static final AxisAlignedBB STEM = BlockPitcherCrop.column(10, -1, 5);
    private static final AxisAlignedBB[] LOWER_SHAPES = new AxisAlignedBB[]{BULB, BlockPitcherCrop.column(10, -1, 14), BlockPitcherCrop.column(10, -1, 16), BlockPitcherCrop.column(10, -1, 16), BlockPitcherCrop.column(10, -1, 16)};
    private static final AxisAlignedBB[] UPPER_SHAPES = new AxisAlignedBB[]{field_185506_k, field_185506_k, field_185506_k, BlockPitcherCrop.column(10, 0, 11), BlockPitcherCrop.column(10, 0, 15)};

    public BlockPitcherCrop() {
        this.setRegistryName("farmers_future_delight", "pitcher_crop");
        this.func_149663_c("farmers_future_delight.pitcher_plant");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)STAGE, (Comparable)Integer.valueOf(0)).func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER));
    }

    static AxisAlignedBB column(int width, int bottom, int top) {
        double inset = (double)(16 - width) / 32.0;
        return new AxisAlignedBB(inset, (double)bottom / 16.0, inset, 1.0 - inset, (double)top / 16.0, 1.0 - inset);
    }

    static boolean isHalf(IBlockState state, Block block, BlockDoublePlant.EnumBlockHalf half) {
        return state.func_177230_c() == block && state.func_177229_b(HALF) == half;
    }

    protected PropertyInteger func_185524_e() {
        return STAGE;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{STAGE, HALF});
    }

    public int func_185526_g() {
        return 4;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_185528_e(Math.min(meta & 7, this.func_185526_g())).func_177226_a(HALF, (Comparable)((meta & 8) == 0 ? BlockDoublePlant.EnumBlockHalf.LOWER : BlockDoublePlant.EnumBlockHalf.UPPER));
    }

    public int func_176201_c(IBlockState state) {
        return this.func_185527_x(state) | (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? 8 : 0);
    }

    protected Item func_149866_i() {
        return FFDItems.PITCHER_POD;
    }

    protected Item func_149865_P() {
        return FFDItems.PITCHER_PLANT;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        AxisAlignedBB shape = (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER ? LOWER_SHAPES : UPPER_SHAPES)[this.func_185527_x(state)];
        return shape == field_185506_k ? field_185505_j : shape;
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            return field_185506_k;
        }
        return this.func_185527_x(state) == 0 ? BULB : STEM;
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            IBlockState below = world.func_180495_p(pos.func_177977_b());
            return BlockPitcherCrop.isHalf(below, (Block)this, BlockDoublePlant.EnumBlockHalf.LOWER) && this.func_185527_x(below) >= 3;
        }
        IBlockState soil = world.func_180495_p(pos.func_177977_b());
        return !(world.func_175699_k(pos) < 8 && !world.func_175678_i(pos) || !soil.func_177230_c().canSustainPlant(soil, (IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this) || this.func_185527_x(state) >= 3 && !BlockPitcherCrop.isHalf(world.func_180495_p(pos.func_177984_a()), (Block)this, BlockDoublePlant.EnumBlockHalf.UPPER));
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (state.func_177229_b(HALF) != BlockDoublePlant.EnumBlockHalf.LOWER) {
            return;
        }
        if (!this.func_180671_f(world, pos, state)) {
            world.func_175655_b(pos, true);
            return;
        }
        int age = this.func_185527_x(state);
        if (!this.canAdvance(world, pos, age)) {
            return;
        }
        float speed = BlockPitcherCrop.func_180672_a((Block)this, (World)world, (BlockPos)pos);
        if (ForgeHooks.onCropsGrowPre((World)world, (BlockPos)pos, (IBlockState)state, (random.nextInt((int)(25.0f / speed) + 1) == 0 ? 1 : 0) != 0) && this.advance(world, pos, state)) {
            ForgeHooks.onCropsGrowPost((World)world, (BlockPos)pos, (IBlockState)state, (IBlockState)world.func_180495_p(pos));
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean client) {
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER && !BlockPitcherCrop.isHalf(state = world.func_180495_p(pos = pos.func_177977_b()), (Block)this, BlockDoublePlant.EnumBlockHalf.LOWER)) {
            return false;
        }
        return this.canAdvance(world, pos, this.func_185527_x(state));
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            pos = pos.func_177977_b();
            state = world.func_180495_p(pos);
        }
        if (BlockPitcherCrop.isHalf(state, (Block)this, BlockDoublePlant.EnumBlockHalf.LOWER) && this.canAdvance(world, pos, this.func_185527_x(state))) {
            this.advance(world, pos, state);
        }
    }

    private boolean canAdvance(World world, BlockPos pos, int age) {
        if (age >= this.func_185526_g() || pos.func_177956_o() + 1 >= world.func_72800_K() || world.func_175699_k(pos) < 8 && !world.func_175678_i(pos)) {
            return false;
        }
        if (age + 1 < 3) {
            return true;
        }
        return world.func_175623_d(pos.func_177984_a()) || BlockPitcherCrop.isHalf(world.func_180495_p(pos.func_177984_a()), (Block)this, BlockDoublePlant.EnumBlockHalf.UPPER);
    }

    private boolean advance(World world, BlockPos pos, IBlockState old) {
        int age = this.func_185527_x(old) + 1;
        IBlockState grown = old.func_177226_a((IProperty)STAGE, (Comparable)Integer.valueOf(age));
        if (!world.func_180501_a(pos, grown, 2)) {
            return false;
        }
        if (age >= 3) {
            world.func_180501_a(pos.func_177984_a(), grown.func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER), 3);
        }
        return true;
    }

    public void func_176208_a(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d && state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER && BlockPitcherCrop.isHalf(world.func_180495_p(pos.func_177977_b()), (Block)this, BlockDoublePlant.EnumBlockHalf.LOWER)) {
            world.func_175698_g(pos.func_177977_b());
        }
        super.func_176208_a(world, pos, state, player);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            drops.add((Object)new ItemStack(this.func_185525_y(state) ? this.func_149865_P() : this.func_149866_i()));
        }
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!world.field_72995_K && entity instanceof EntityRavager && ForgeEventFactory.getMobGriefingEvent((World)world, (Entity)entity)) {
            world.func_175655_b(pos, true);
        }
    }
}

