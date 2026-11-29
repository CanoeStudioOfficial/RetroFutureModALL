/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.MobEffects
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemTurtleHelmet
extends ItemArmor {
    public ItemTurtleHelmet(ItemArmor.ArmorMaterial material) {
        super(material, 0, EntityEquipmentSlot.HEAD);
    }

    public void onArmorTick(World world, EntityPlayer player, ItemStack itemStack) {
        if (!player.func_70055_a(Material.field_151586_h)) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76427_o, 200, 0, false, false));
        }
    }

    public boolean func_82789_a(ItemStack toRepair, ItemStack repair) {
        Item scute = FFDItems.effectiveItem(FFDItems.TURTLE_SCUTE);
        return scute != null && repair.func_77973_b() == scute || super.func_82789_a(toRepair, repair);
    }

    public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
        return "farmers_future_delight:textures/models/armor/turtle_scute_layer_1.png";
    }
}

