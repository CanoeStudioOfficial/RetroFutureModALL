/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.client.render.ModelHorseArmor;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class LayerLeatherHorseArmor
implements LayerRenderer<EntityHorse> {
    private static final DataParameter<ItemStack> ARMOR_STACK = (DataParameter)ObfuscationReflectionHelper.getPrivateValue(EntityHorse.class, null, (String)"HORSE_ARMOR_STACK");
    private static final ResourceLocation LEATHER = new ResourceLocation("farmers_future_delight", "textures/entity/horse/leather_armor.png");
    private static final ResourceLocation NETHERITE = new ResourceLocation("farmers_future_delight", "textures/entity/horse/netherite_armor.png");
    private static final ResourceLocation LEATHER_OVERLAY = new ResourceLocation("farmers_future_delight", "textures/entity/horse/leather_armor_overlay.png");
    private final RenderLivingBase<?> renderer;
    private final ModelHorseArmor model = new ModelHorseArmor();

    public LayerLeatherHorseArmor(RenderLivingBase<?> renderer) {
        this.renderer = renderer;
    }

    public void doRenderLayer(EntityHorse horse, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        ItemStack armor = (ItemStack)horse.func_184212_Q().func_187225_a(ARMOR_STACK);
        if (armor.func_190926_b() || armor.func_77973_b() != FFDItems.LEATHER_HORSE_ARMOR && armor.func_77973_b() != FFDItems.NETHERITE_HORSE_ARMOR) {
            return;
        }
        boolean leather = armor.func_77973_b() == FFDItems.LEATHER_HORSE_ARMOR;
        int color = leather ? ItemLeatherHorseArmor.getColor(armor) : 0xFFFFFF;
        this.model.func_178686_a(this.renderer.func_177087_b());
        GlStateManager.func_179131_c((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(leather ? LEATHER : NETHERITE);
        this.model.func_78086_a((EntityLivingBase)horse, limbSwing, limbSwingAmount, partialTicks);
        this.model.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)horse);
        this.model.func_78088_a((Entity)horse, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        if (leather) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(LEATHER_OVERLAY);
            this.model.func_78088_a((Entity)horse, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        }
    }

    public boolean func_177142_b() {
        return false;
    }
}

