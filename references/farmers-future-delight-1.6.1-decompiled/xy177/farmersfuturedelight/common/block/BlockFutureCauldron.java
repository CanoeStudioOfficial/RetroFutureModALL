/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCauldron
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockFutureCauldron
extends BlockCauldron {
    private final Content content;

    public BlockFutureCauldron(String name, Content content) {
        this.content = content;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149711_c(2.0f);
        this.func_149752_b(2.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)field_176591_a, (Comparable)Integer.valueOf(content == Content.LAVA ? 3 : 1)));
        if (content == Content.LAVA) {
            this.func_149715_a(1.0f);
        }
    }

    public Content getContent() {
        return this.content;
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack filled;
        if (!FFDConfig.modernCauldronFeatures || player.func_184586_b(hand).func_77973_b() != Items.field_151133_ar) {
            return false;
        }
        if (this.content == Content.POWDER_SNOW && (Integer)state.func_177229_b((IProperty)field_176591_a) < 3) {
            return true;
        }
        ItemStack itemStack = filled = this.content == Content.LAVA ? new ItemStack(Items.field_151129_at) : FFDItems.effectiveStack(FFDItems.POWDER_SNOW_BUCKET);
        if (filled.func_190926_b()) {
            return false;
        }
        if (!world.field_72995_K) {
            BlockFutureCauldron.replaceHeldBucket(player, hand, filled);
            player.func_71029_a(StatList.field_188078_L);
            world.func_180501_a(pos, Blocks.field_150383_bp.func_176223_P(), 3);
            world.func_175666_e(pos, (Block)Blocks.field_150383_bp);
            world.func_184133_a(null, pos, this.content == Content.LAVA ? SoundEvents.field_187633_N : FFDSounds.BUCKET_FILL_POWDER_SNOW, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        return true;
    }

    private static void replaceHeldBucket(EntityPlayer player, EnumHand hand, ItemStack filled) {
        if (player.field_71075_bZ.field_75098_d) {
            return;
        }
        ItemStack empty = player.func_184586_b(hand);
        empty.func_190918_g(1);
        if (empty.func_190926_b()) {
            player.func_184611_a(hand, filled);
        } else if (!player.field_71071_by.func_70441_a(filled)) {
            player.func_71019_a(filled, false);
        }
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        double contentHeight;
        double d = contentHeight = this.content == Content.LAVA ? 0.9375 : (6.0 + 3.0 * (double)((Integer)state.func_177229_b((IProperty)field_176591_a)).intValue()) / 16.0;
        if (entity.func_174813_aQ().field_72338_b > (double)pos.func_177956_o() + contentHeight) {
            return;
        }
        if (this.content == Content.LAVA) {
            entity.func_70015_d(15);
            entity.func_70097_a(DamageSource.field_76371_c, 4.0f);
            entity.getEntityData().func_74768_a("ffdTicksFrozen", 0);
        } else if (!world.field_72995_K && entity.func_70027_ad()) {
            entity.func_70066_B();
            int waterLevel = (Integer)state.func_177229_b((IProperty)field_176591_a) - 1;
            world.func_180501_a(pos, waterLevel <= 0 ? Blocks.field_150383_bp.func_176223_P() : Blocks.field_150383_bp.func_176223_P().func_177226_a((IProperty)field_176591_a, (Comparable)Integer.valueOf(waterLevel)), 3);
            world.func_175666_e(pos, (Block)Blocks.field_150383_bp);
        }
    }

    public boolean canReceiveDrip(IBlockState state, boolean water) {
        return false;
    }

    public boolean receiveDrip(World world, BlockPos pos, IBlockState state, boolean water) {
        if (!this.canReceiveDrip(state, water)) {
            return false;
        }
        world.func_180501_a(pos, state.func_177226_a((IProperty)field_176591_a, (Comparable)Integer.valueOf((Integer)state.func_177229_b((IProperty)field_176591_a) + 1)), 3);
        return true;
    }

    public void func_176224_k(World world, BlockPos pos) {
        if (!FFDConfig.modernCauldronFeatures || this.content != Content.POWDER_SNOW || world.field_73012_v.nextFloat() >= FFDConfig.cauldronSnowFillChance) {
            return;
        }
        float temperature = world.func_180494_b(pos).func_180626_a(pos);
        if (world.func_72959_q().func_76939_a(temperature, pos.func_177956_o()) >= 0.15f) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        int level = (Integer)state.func_177229_b((IProperty)field_176591_a);
        if (level < 3) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)field_176591_a, (Comparable)Integer.valueOf(level + 1)), 2);
            world.func_175666_e(pos, (Block)this);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Items.field_151066_bu;
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(Items.field_151066_bu);
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        return this.content == Content.LAVA ? 3 : (Integer)state.func_177229_b((IProperty)field_176591_a);
    }

    public static enum Content {
        LAVA,
        POWDER_SNOW;

    }
}

