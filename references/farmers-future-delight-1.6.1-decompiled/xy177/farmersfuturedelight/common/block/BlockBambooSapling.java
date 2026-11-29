/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.material.MaterialLogic
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialLogic;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockBamboo;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockBambooSapling
extends BlockBush
implements IGrowable {
    private static final Material SHOOT_MATERIAL = new MaterialLogic(MapColor.field_151663_o){

        public boolean func_76217_h() {
            return true;
        }
    };
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.75, 0.75);

    public BlockBambooSapling() {
        super(SHOOT_MATERIAL);
        this.setRegistryName("farmers_future_delight", "bamboo_sapling");
        this.func_149663_c("farmers_future_delight.bamboo_sapling");
        this.func_149711_c(1.0f);
        this.func_149713_g(0);
        this.func_149672_a(FFDSounds.BAMBOO_SAPLING);
        this.func_149675_a(true);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos) == null && this.func_180671_f(world, pos, this.func_176223_P());
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return BlockBamboo.supportsBamboo(world.func_180495_p(pos.func_177977_b()));
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, block, fromPos);
        if (world.func_180495_p(pos).func_177230_c() == this && world.func_180495_p(pos.func_177984_a()).func_177230_c() == FFDBlocks.BAMBOO) {
            world.func_180501_a(pos, FFDBlocks.BAMBOO.func_176223_P(), 3);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (random.nextInt(3) == 0 && this.func_176473_a(world, pos, state, false) && world.func_175671_l(pos.func_177984_a()) >= 9 && ForgeHooks.onCropsGrowPre((World)world, (BlockPos)pos, (IBlockState)state, (boolean)true)) {
            this.func_176474_b(world, random, pos, state);
            ForgeHooks.onCropsGrowPost((World)world, (BlockPos)pos, (IBlockState)state, (IBlockState)world.func_180495_p(pos));
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return world.func_175623_d(pos.func_177984_a()) && !FFDHeightHooks.isOutsideBuildHeight(world, pos.func_177984_a());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return true;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        world.func_180501_a(pos.func_177984_a(), FFDBlocks.BAMBOO.func_176223_P().func_177226_a(BlockBamboo.LEAVES, (Comparable)((Object)BlockBamboo.Leaves.SMALL)), 3);
    }

    public float func_180647_a(IBlockState state, EntityPlayer player, World world, BlockPos pos) {
        return player.func_184614_ca().func_77973_b() instanceof ItemSword ? 1.0f : super.func_180647_a(state, player, world, pos);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return FFDItems.effectiveItem(FFDItems.BAMBOO);
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.BAMBOO);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE.func_191194_a(state.func_191059_e(world, pos));
    }

    public AxisAlignedBB func_180640_a(IBlockState state, World world, BlockPos pos) {
        return this.func_185496_a(state, (IBlockAccess)world, pos).func_186670_a(pos);
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

