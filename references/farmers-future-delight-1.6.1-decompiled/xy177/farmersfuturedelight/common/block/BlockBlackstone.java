/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockButtonStone
 *  net.minecraft.block.BlockPressurePlate
 *  net.minecraft.block.BlockPressurePlate$Sensitivity
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockButtonStone;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;

public class BlockBlackstone
extends BlockFutureStone {
    public BlockBlackstone(String name, float hardness, SoundType sound) {
        super(name, hardness, 6.0f, sound);
        this.setMapColor(MapColor.field_151646_E);
    }

    public static final class PressurePlate
    extends BlockPressurePlate {
        public PressurePlate() {
            super(Material.field_151576_e, BlockPressurePlate.Sensitivity.MOBS);
            this.setRegistryName("farmers_future_delight", "polished_blackstone_pressure_plate");
            this.func_149663_c("farmers_future_delight.polished_blackstone_pressure_plate");
            this.func_149647_a(FFDCreativeTab.INSTANCE);
            this.func_149711_c(0.5f);
        }

        public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
            return MapColor.field_151646_E;
        }
    }

    public static final class Button
    extends BlockButtonStone {
        public Button() {
            this.setRegistryName("farmers_future_delight", "polished_blackstone_button");
            this.func_149663_c("farmers_future_delight.polished_blackstone_button");
            this.func_149647_a(FFDCreativeTab.INSTANCE);
            this.func_149711_c(0.5f);
        }
    }

    public static final class Gilded
    extends BlockBlackstone {
        public Gilded(SoundType sound) {
            super("gilded_blackstone", 1.5f, sound);
        }

        public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
            Random random = world instanceof World ? ((World)world).field_73012_v : new Random();
            EntityPlayer player = (EntityPlayer)this.harvesters.get();
            if (player != null && EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185306_r, (ItemStack)player.func_184614_ca()) > 0) {
                drops.add((Object)new ItemStack((Block)this));
                return;
            }
            float chance = fortune >= 3 ? 1.0f : (fortune == 2 ? 0.25f : (fortune == 1 ? 0.14285715f : 0.1f));
            drops.add((Object)(random.nextFloat() < chance ? new ItemStack(Items.field_151074_bl, 2 + random.nextInt(4)) : new ItemStack((Block)this)));
        }

        public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
            return true;
        }
    }
}

