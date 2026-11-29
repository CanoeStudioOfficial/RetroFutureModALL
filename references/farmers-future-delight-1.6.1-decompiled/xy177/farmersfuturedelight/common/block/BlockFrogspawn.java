/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.entity.EntityTadpole;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockFrogspawn
extends Block {
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.09375, 1.0);

    public BlockFrogspawn() {
        super(Material.field_151585_k);
        this.setRegistryName("farmers_future_delight", "frogspawn");
        this.func_149663_c("farmers_future_delight.frogspawn");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149713_g(0);
        this.func_149672_a(FFDSounds.FROGSPAWN);
    }

    private boolean canStay(World world, BlockPos pos) {
        return WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos.func_177977_b());
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return world.func_175623_d(pos) && this.canStay(world, pos);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (!world.field_72995_K) {
            world.func_175684_a(pos, (Block)this, 3600 + world.field_73012_v.nextInt(8400));
        }
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos from) {
        if (!world.field_72995_K && !this.canStay(world, pos)) {
            world.func_175655_b(pos, false);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        boolean hatch = this.canStay(world, pos);
        world.func_175655_b(pos, false);
        if (!hatch) {
            return;
        }
        world.func_184133_a(null, pos, FFDSounds.FROGSPAWN_HATCH, SoundCategory.BLOCKS, 1.0f, 1.0f);
        int count = 2 + random.nextInt(4);
        for (int index = 0; index < count; ++index) {
            EntityTadpole tadpole = new EntityTadpole(world);
            double spawnX = (double)pos.func_177958_n() + MathHelper.func_151237_a((double)random.nextDouble(), (double)0.2f, (double)0.7999999970197678);
            double spawnZ = (double)pos.func_177952_p() + MathHelper.func_151237_a((double)random.nextDouble(), (double)0.2f, (double)0.7999999970197678);
            tadpole.func_70012_b(spawnX, (double)pos.func_177956_o() - 0.5, spawnZ, 1 + random.nextInt(360), 0.0f);
            tadpole.func_110163_bv();
            world.func_72838_d((Entity)tadpole);
        }
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!world.field_72995_K && entity instanceof EntityFallingBlock) {
            world.func_175655_b(pos, false);
        }
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Items.field_190931_a;
    }

    protected boolean func_149700_E() {
        return false;
    }
}

