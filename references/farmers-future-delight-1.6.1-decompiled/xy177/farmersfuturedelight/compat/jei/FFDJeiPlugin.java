/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mezz.jei.api.IModPlugin
 *  mezz.jei.api.IModRegistry
 *  mezz.jei.api.JEIPlugin
 *  mezz.jei.api.ingredients.VanillaTypes
 *  mezz.jei.api.recipe.IRecipeCategory
 *  mezz.jei.api.recipe.IRecipeCategoryRegistration
 *  mezz.jei.api.recipe.IStackHelper
 *  mezz.jei.api.recipe.transfer.IRecipeTransferInfo
 *  net.minecraft.block.Block
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.compat.jei;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.IStackHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.client.GuiLoom;
import xy177.farmersfuturedelight.client.GuiSmithingTable;
import xy177.farmersfuturedelight.common.inventory.ContainerCookingFurnace;
import xy177.farmersfuturedelight.common.inventory.ContainerSmithingTable;
import xy177.farmersfuturedelight.common.item.ItemArmorTrimTemplate;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.compat.jei.FFDJeiCategory;
import xy177.farmersfuturedelight.compat.jei.FFDJeiRecipe;
import xy177.farmersfuturedelight.compat.jei.FFDJeiRecipes;

@JEIPlugin
public final class FFDJeiPlugin
implements IModPlugin {
    private final Map<String, FFDJeiCategory> categories = new LinkedHashMap<String, FFDJeiCategory>();

    public void registerCategories(IRecipeCategoryRegistration registration) {
        this.categories.clear();
        this.category(registration, "smithing", FFDBlocks.SMITHING_TABLE);
        this.category(registration, "smoking", (Block)FFDBlocks.SMOKER);
        this.category(registration, "blasting", (Block)FFDBlocks.BLAST_FURNACE);
        this.category(registration, "campfire_cooking", (Block)(FFDItems.isBlockRegistered((Block)FFDBlocks.CAMPFIRE) ? FFDBlocks.CAMPFIRE : FFDBlocks.SOUL_CAMPFIRE));
        this.category(registration, "stonecutting", (Block)FFDBlocks.STONECUTTER);
        this.category(registration, "composting", (Block)FFDBlocks.COMPOSTER);
        this.category(registration, "loom", FFDBlocks.LOOM);
        FFDJeiCategory trades = new FFDJeiCategory(registration.getJeiHelpers().getGuiHelper(), "trades", new ItemStack(Items.field_151166_bC));
        this.categories.put("trades", trades);
        FFDJeiCategory professions = new FFDJeiCategory(registration.getJeiHelpers().getGuiHelper(), "professions", new ItemStack(Items.field_151166_bC));
        this.categories.put("professions", professions);
        registration.addRecipeCategories((IRecipeCategory[])this.categories.values().toArray(new FFDJeiCategory[0]));
    }

    private void category(IRecipeCategoryRegistration registration, String name, Block block) {
        if (FFDItems.isBlockRegistered(block)) {
            this.categories.put(name, new FFDJeiCategory(registration.getJeiHelpers().getGuiHelper(), name, new ItemStack(block)));
        }
    }

    public void register(IModRegistry registry) {
        IStackHelper stacks = registry.getJeiHelpers().getStackHelper();
        this.register(registry, "smoking", FFDJeiRecipes.workstation(WorkstationRecipes.Type.SMOKING, stacks), (Block)FFDBlocks.SMOKER);
        this.register(registry, "blasting", FFDJeiRecipes.workstation(WorkstationRecipes.Type.BLASTING, stacks), (Block)FFDBlocks.BLAST_FURNACE);
        this.register(registry, "campfire_cooking", FFDJeiRecipes.workstation(WorkstationRecipes.Type.CAMPFIRE_COOKING, stacks), (Block)(FFDItems.isBlockRegistered((Block)FFDBlocks.CAMPFIRE) ? FFDBlocks.CAMPFIRE : FFDBlocks.SOUL_CAMPFIRE));
        if (this.categories.containsKey("campfire_cooking") && FFDItems.isItemRegistered(FFDItems.CAMPFIRE) && FFDItems.isItemRegistered(FFDItems.SOUL_CAMPFIRE)) {
            registry.addRecipeCatalyst((Object)new ItemStack(FFDItems.SOUL_CAMPFIRE), new String[]{FFDJeiPlugin.uid("campfire_cooking")});
        }
        this.register(registry, "stonecutting", FFDJeiRecipes.workstation(WorkstationRecipes.Type.STONECUTTING, stacks), (Block)FFDBlocks.STONECUTTER);
        this.register(registry, "smithing", FFDJeiRecipes.workstation(WorkstationRecipes.Type.SMITHING, stacks), FFDBlocks.SMITHING_TABLE);
        this.register(registry, "composting", FFDJeiRecipes.composting(), (Block)FFDBlocks.COMPOSTER);
        this.register(registry, "loom", FFDJeiRecipes.loom(), FFDBlocks.LOOM);
        this.register(registry, "trades", FFDJeiRecipes.trades(), null);
        this.register(registry, "professions", FFDJeiRecipes.professions(), null);
        for (ItemArmorTrimTemplate item : FFDArmorTrims.items()) {
            FFDArmorTrims.Template template = FFDArmorTrims.getTemplate(item.pattern);
            registry.addIngredientInfo((Object)new ItemStack((Item)item), VanillaTypes.ITEM, new String[]{"jei.farmers_future_delight.armor_trim.source." + template.source});
        }
        if (this.categories.containsKey("smoking")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferInfo)new CookingTransfer(true, false));
            registry.addRecipeCatalyst((Object)new ItemStack((Block)FFDBlocks.SMOKER), new String[]{"minecraft.fuel"});
        }
        if (this.categories.containsKey("blasting")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferInfo)new CookingTransfer(false, false));
            registry.addRecipeCatalyst((Object)new ItemStack((Block)FFDBlocks.BLAST_FURNACE), new String[]{"minecraft.fuel"});
        }
        if (this.categories.containsKey("smoking") || this.categories.containsKey("blasting")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferInfo)new CookingTransfer(false, true));
        }
        if (this.categories.containsKey("smithing")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(ContainerSmithingTable.class, FFDJeiPlugin.uid("smithing"), 0, 3, 4, 36);
            registry.addRecipeClickArea(GuiSmithingTable.class, 65, 46, 28, 21, new String[]{FFDJeiPlugin.uid("smithing")});
        }
        if (this.categories.containsKey("loom")) {
            registry.addRecipeClickArea(GuiLoom.class, 138, 8, 26, 42, new String[]{FFDJeiPlugin.uid("loom")});
        }
    }

    private void register(IModRegistry registry, String name, List<FFDJeiRecipe> recipes, Block catalyst) {
        if (!this.categories.containsKey(name)) {
            return;
        }
        registry.addRecipes(recipes, FFDJeiPlugin.uid(name));
        if (catalyst != null) {
            registry.addRecipeCatalyst((Object)new ItemStack(catalyst), new String[]{FFDJeiPlugin.uid(name)});
        }
    }

    private static String uid(String name) {
        return "farmers_future_delight:" + name;
    }

    private static final class CookingTransfer
    implements IRecipeTransferInfo<ContainerCookingFurnace> {
        private final boolean smoking;
        private final boolean fuel;

        private CookingTransfer(boolean smoking, boolean fuel) {
            this.smoking = smoking;
            this.fuel = fuel;
        }

        public Class<ContainerCookingFurnace> getContainerClass() {
            return ContainerCookingFurnace.class;
        }

        public String getRecipeCategoryUid() {
            return this.fuel ? "minecraft.fuel" : FFDJeiPlugin.uid(this.smoking ? "smoking" : "blasting");
        }

        public boolean canHandle(ContainerCookingFurnace container) {
            return this.fuel || container.getFurnace().isSmoking() == this.smoking;
        }

        public List<Slot> getRecipeSlots(ContainerCookingFurnace container) {
            return Collections.singletonList(container.func_75139_a(this.fuel ? 1 : 0));
        }

        public List<Slot> getInventorySlots(ContainerCookingFurnace container) {
            return new ArrayList<Slot>(container.field_75151_b.subList(3, 39));
        }
    }
}

