/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockPumpkin
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNoFacePumpkin
extends Block {
    public BlockNoFacePumpkin() {
        super(Material.field_151572_C, MapColor.field_151676_q);
        this.setRegistryName("farmers_future_delight", "pumpkin");
        this.func_149663_c("farmers_future_delight.pumpkin");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        EnumFacing direction;
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() != Items.field_151097_aZ || !player.func_175151_a(pos, facing, stack) || !world.func_175660_a(player, pos)) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        EnumFacing enumFacing = direction = facing.func_176740_k() == EnumFacing.Axis.Y ? player.func_174811_aO().func_176734_d() : facing;
        if (!world.func_180501_a(pos, Blocks.field_150423_aK.func_176223_P().func_177226_a((IProperty)BlockPumpkin.field_185512_D, (Comparable)direction), 11)) {
            return false;
        }
        world.func_184133_a(null, pos, FFDSounds.PUMPKIN_CARVE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        EntityItem seeds = new EntityItem(world, (double)pos.func_177958_n() + 0.5 + (double)direction.func_82601_c() * 0.65, (double)pos.func_177956_o() + 0.1, (double)pos.func_177952_p() + 0.5 + (double)direction.func_82599_e() * 0.65, new ItemStack(Items.field_151080_bb, 4));
        seeds.field_70159_w = (double)direction.func_82601_c() * 0.05 + world.field_73012_v.nextDouble() * 0.02;
        seeds.field_70181_x = 0.05;
        seeds.field_70179_y = (double)direction.func_82599_e() * 0.05 + world.field_73012_v.nextDouble() * 0.02;
        world.func_72838_d((Entity)seeds);
        stack.func_77972_a(1, (EntityLivingBase)player);
        player.func_71029_a(StatList.func_188057_b((Item)Items.field_151097_aZ));
        return true;
    }
}

