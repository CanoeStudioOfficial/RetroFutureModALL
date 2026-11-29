/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.client.renderer.texture.ITextureObject
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.client.renderer.texture.TextureUtil
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  org.apache.commons.lang3.tuple.Pair
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.client.render;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.ArmorTrims;
import xy177.farmersfuturedelight.client.ArmorTrimTextures;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;

public final class ArmorTrimRenderer {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Armor Trims");
    private static final Map<Item, EquipmentMask> MASKS = new HashMap<Item, EquipmentMask>();
    private static final Map<Pair<ResourceLocation, ResourceLocation>, ResourceLocation> TEXTURES = new HashMap<Pair<ResourceLocation, ResourceLocation>, ResourceLocation>();

    private ArmorTrimRenderer() {
    }

    public static void registerEquipmentMask(Item item, EquipmentMask mask) {
        MASKS.put(Objects.requireNonNull(item, "item"), Objects.requireNonNull(mask, "mask"));
    }

    public static void render(EntityEquipmentSlot slot, ModelBase model, Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        Pair key;
        ResourceLocation id;
        ResourceLocation mask;
        if (!(entity instanceof EntityLivingBase)) {
            return;
        }
        ItemStack stack = ((EntityLivingBase)entity).func_184582_a(slot);
        ArmorTrims.Armor armor = ArmorTrims.getArmor(stack);
        if (armor == null || armor.slot != slot || !stack.func_77942_o()) {
            return;
        }
        ArmorTrims.Trim trim = ArmorTrims.getTrim(stack);
        if (trim == null) {
            return;
        }
        ArmorTrims.Material material = ArmorTrims.getMaterial(trim.material);
        if (material == null) {
            return;
        }
        EquipmentMask registered = MASKS.get(stack.func_77973_b());
        if (registered != null) {
            mask = registered.getMask(stack, trim.pattern, slot, model);
        } else if (model instanceof ModelBiped && FFDArmorTrims.getTemplate(trim.pattern) != null) {
            String layer = slot == EntityEquipmentSlot.LEGS ? "humanoid_leggings" : "humanoid";
            mask = ArmorTrimTextures.texture("trims/entity/" + layer + "/" + trim.pattern.func_110623_a());
        } else {
            mask = null;
        }
        if (mask == null) {
            return;
        }
        ResourceLocation palette = material.paletteFor(armor);
        TextureManager textures = Minecraft.func_71410_x().func_110434_K();
        if (!(textures.func_110581_b(id = TEXTURES.computeIfAbsent((Pair<ResourceLocation, ResourceLocation>)(key = Pair.of((Object)mask, (Object)palette)), pair -> {
            ResourceLocation location = new ResourceLocation("farmers_future_delight", "dynamic/armor_trims/" + TEXTURES.size());
            textures.func_110579_a(location, (ITextureObject)new TrimTexture((ResourceLocation)pair.getLeft(), (ResourceLocation)pair.getRight()));
            return location;
        })) instanceof TrimTexture)) {
            return;
        }
        textures.func_110577_a(id);
        model.func_78088_a(entity, limbSwing, limbSwingAmount, age, yaw, pitch, scale);
    }

    private static final class TrimTexture
    extends AbstractTexture {
        private final ResourceLocation mask;
        private final ResourceLocation palette;

        private TrimTexture(ResourceLocation mask, ResourceLocation palette) {
            this.mask = mask;
            this.palette = palette;
        }

        public void func_110551_a(IResourceManager resources) {
            this.func_147631_c();
            try {
                BufferedImage image = ArmorTrimTextures.colorize(resources, this.mask, this.palette);
                TextureUtil.func_110989_a((int)this.func_110552_b(), (BufferedImage)image, (boolean)false, (boolean)false);
            }
            catch (IOException error) {
                LOGGER.warn("Cannot load armor trim mask {} with palette {}", (Object)this.mask, (Object)this.palette, (Object)error);
                TextureUtil.func_110989_a((int)this.func_110552_b(), (BufferedImage)new BufferedImage(1, 1, 2), (boolean)false, (boolean)false);
            }
        }
    }

    public static interface EquipmentMask {
        @Nullable
        public ResourceLocation getMask(ItemStack var1, ResourceLocation var2, EntityEquipmentSlot var3, ModelBase var4);
    }
}

