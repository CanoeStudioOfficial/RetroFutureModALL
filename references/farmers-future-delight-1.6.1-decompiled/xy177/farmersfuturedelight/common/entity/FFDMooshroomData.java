/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.potion.PotionUtils
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.Collections;
import java.util.UUID;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import xy177.farmersfuturedelight.common.item.ItemSuspiciousStew;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSuspiciousStewIngredients;

public final class FFDMooshroomData {
    public static final String BROWN_TAG = "FFDBrownMooshroom";
    private static final String STEW_TAG = "FFDMooshroomStew";
    private static final String LIGHTNING_TAG = "FFDMooshroomLightning";

    private FFDMooshroomData() {
    }

    public static boolean isBrown(EntityMooshroom entity) {
        return entity.getEntityData().func_74767_n(BROWN_TAG);
    }

    public static void setBrown(EntityMooshroom entity, boolean brown) {
        entity.getEntityData().func_74757_a(BROWN_TAG, brown);
    }

    public static boolean wasStruckBy(EntityMooshroom entity, UUID lightningId) {
        NBTTagCompound data = entity.getEntityData();
        String id = lightningId.toString();
        if (id.equals(data.func_74779_i(LIGHTNING_TAG))) {
            return true;
        }
        data.func_74778_a(LIGHTNING_TAG, id);
        return false;
    }

    public static PotionEffect getStewEffect(EntityMooshroom entity) {
        NBTTagCompound data = entity.getEntityData();
        if (!data.func_150297_b(STEW_TAG, 10)) {
            return null;
        }
        NBTTagCompound effectTag = data.func_74775_l(STEW_TAG);
        Potion effect = Potion.func_180142_b((String)effectTag.func_74779_i("EffectId"));
        int duration = effectTag.func_74762_e("Duration");
        return effect == null || duration <= 0 ? null : new PotionEffect(effect, duration);
    }

    public static void setStewEffect(EntityMooshroom entity, PotionEffect effect) {
        NBTTagCompound effectTag = new NBTTagCompound();
        effectTag.func_74778_a("EffectId", effect.func_188419_a().getRegistryName().toString());
        effectTag.func_74768_a("Duration", effect.func_76459_b());
        entity.getEntityData().func_74782_a(STEW_TAG, (NBTBase)effectTag);
    }

    public static void clearStewEffect(EntityMooshroom entity) {
        entity.getEntityData().func_82580_o(STEW_TAG);
    }

    public static PotionEffect getFlowerEffect(ItemStack stack) {
        return FFDSuspiciousStewIngredients.getEffect(stack);
    }

    public static ItemStack createStew(PotionEffect effect) {
        Item item = FFDItems.effectiveItem(FFDItems.SUSPICIOUS_STEW);
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        if (item == FFDItems.SUSPICIOUS_STEW) {
            return ((ItemSuspiciousStew)item).createStack(effect.func_188419_a(), effect.func_76459_b());
        }
        return PotionUtils.func_185184_a((ItemStack)new ItemStack(item), Collections.singletonList(effect));
    }
}

