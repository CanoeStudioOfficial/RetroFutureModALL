/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mezz.jei.api.gui.IDrawable
 *  mezz.jei.api.gui.IDrawableAnimated
 *  mezz.jei.api.ingredients.IIngredients
 *  mezz.jei.api.ingredients.VanillaTypes
 *  mezz.jei.api.recipe.IRecipeWrapper
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.inventory.GuiInventory
 *  net.minecraft.client.renderer.BannerTextures
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.BannerPattern
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 */
package xy177.farmersfuturedelight.compat.jei;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.BannerTextures;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.BannerPattern;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import xy177.farmersfuturedelight.compat.jei.FFDJeiRecipes;

public final class FFDJeiRecipe
implements IRecipeWrapper {
    final List<List<ItemStack>> inputs = new ArrayList<List<ItemStack>>();
    final List<List<ItemStack>> outputs = new ArrayList<List<ItemStack>>();
    final List<String> rows = new ArrayList<String>();
    int headerStart = -1;
    boolean armorTrim;
    String heading = "";
    BannerPattern bannerPattern;
    VillagerRegistry.VillagerProfession profession;
    int career;
    int seconds;
    int processingTime;
    IDrawableAnimated cookingProgress;
    IDrawable tradeArrow;
    float experience;
    double chance = -1.0;
    private EntityVillager displayedVillager;

    public FFDJeiRecipe input(ItemStack stack) {
        this.inputs.add(stack.func_190926_b() ? Collections.emptyList() : Collections.singletonList(stack.func_77946_l()));
        return this;
    }

    public FFDJeiRecipe output(ItemStack stack) {
        this.outputs.add(stack.func_190926_b() ? Collections.emptyList() : Collections.singletonList(stack.func_77946_l()));
        return this;
    }

    public void getIngredients(IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, this.inputs);
        ingredients.setOutputLists(VanillaTypes.ITEM, this.outputs);
    }

    public void drawInfo(Minecraft minecraft, int width, int height, int mouseX, int mouseY) {
        ResourceLocation texture;
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        if (this.cookingProgress != null) {
            this.cookingProgress.draw(minecraft, 26, height == 44 ? 7 : 17);
        }
        if (this.bannerPattern != null && (texture = BannerTextures.field_178466_c.func_187478_a("ffd_jei_" + this.bannerPattern.func_190993_b(), Arrays.asList(BannerPattern.BASE, this.bannerPattern), Arrays.asList(EnumDyeColor.WHITE, EnumDyeColor.BLACK))) != null) {
            GlStateManager.func_179140_f();
            minecraft.func_110434_K().func_110577_a(texture);
            Gui.func_152125_a((int)94, (int)8, (float)1.0f, (float)1.0f, (int)20, (int)40, (int)20, (int)40, (float)64.0f, (float)64.0f);
        }
        if (this.profession != null && minecraft.field_71441_e != null) {
            if (this.displayedVillager == null || this.displayedVillager.field_70170_p != minecraft.field_71441_e) {
                this.displayedVillager = new EntityVillager((World)minecraft.field_71441_e);
                this.displayedVillager.setProfession(this.profession);
                ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)this.displayedVillager, (Object)(this.career + 1), (String)"field_175563_bv");
                String id = String.valueOf(this.profession.getRegistryName());
                if (id.startsWith("minecraft:") || "farmers_future_delight:mason".equals(id)) {
                    NBTTagCompound state = new NBTTagCompound();
                    state.func_74757_a("modern", true);
                    state.func_74778_a("type", "plains");
                    state.func_74778_a("profession", FFDJeiRecipes.modernCareer(this.profession.getCareer(this.career).getName()));
                    state.func_74768_a("level", 1);
                    this.displayedVillager.getEntityData().func_74782_a("farmers_future_delight:villager_client_state", (NBTBase)state);
                }
            }
            GuiInventory.func_147046_a((int)24, (int)56, (int)18, (float)0.0f, (float)0.0f, (EntityLivingBase)this.displayedVillager);
            GlStateManager.func_179140_f();
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
        if (!this.heading.isEmpty()) {
            int left = this.headerStart < 0 ? 2 : 5 + (this.inputs.size() - this.headerStart) * 20;
            minecraft.field_71466_p.func_78276_b(minecraft.field_71466_p.func_78269_a(this.heading, width - left - 2), left, 4, 0x404040);
        }
        for (int index = 0; index < this.rows.size(); ++index) {
            if (this.tradeArrow != null) {
                GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                this.tradeArrow.draw(minecraft, 67, 22 + index * 23);
            }
            String[] lines = this.rows.get(index).split("\n");
            for (int line = 0; line < lines.length; ++line) {
                minecraft.field_71466_p.func_78276_b(lines[line], 118, 23 + index * 23 + line * 10, 0x606060);
            }
        }
        if (this.seconds > 0) {
            String time = I18n.func_135052_a((String)"jei.farmers_future_delight.cooking_time", (Object[])new Object[]{this.seconds});
            minecraft.field_71466_p.func_78276_b(time, Math.max(0, width - minecraft.field_71466_p.func_78256_a(time)), height - 10, 0x808080);
        }
        if (this.experience > 0.0f) {
            String text = I18n.func_135052_a((String)"gui.jei.category.smelting.experience", (Object[])new Object[]{Float.valueOf(this.experience)});
            minecraft.field_71466_p.func_78276_b(text, Math.max(0, width - minecraft.field_71466_p.func_78256_a(text)), 0, 0x808080);
        }
        if (this.chance >= 0.0) {
            minecraft.field_71466_p.func_78276_b(I18n.func_135052_a((String)"jei.farmers_future_delight.compost_chance", (Object[])new Object[]{String.format(Locale.ROOT, "%.0f", this.chance * 100.0)}), 24, 5, 0x404040);
        }
    }
}

