package com.canoestudio.retrofuturecore.compat.jei;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import com.canoestudio.retrofuturecore.api.WorkstationRecipes;
import com.canoestudio.retrofuturecore.api.ArmorTrims;
import com.canoestudio.retrofuturecore.client.GuiLoom;
import com.canoestudio.retrofuturecore.client.GuiSmithingTable;
import com.canoestudio.retrofuturecore.common.inventory.ContainerCookingFurnace;
import com.canoestudio.retrofuturecore.common.inventory.ContainerSmithingTable;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

@JEIPlugin
public final class RFCJeiPlugin implements IModPlugin {
    private final Map<String, RFCJeiCategory> categories = new LinkedHashMap<>();

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        categories.clear();
        category(registration, "smithing", RFCBlocks.SMITHING_TABLE);
        category(registration, "smoking", RFCBlocks.SMOKER);
        category(registration, "blasting", RFCBlocks.BLAST_FURNACE);
        category(registration, "campfire_cooking", RFCItems.isBlockRegistered(RFCBlocks.CAMPFIRE)
                ? RFCBlocks.CAMPFIRE : RFCBlocks.SOUL_CAMPFIRE);
        category(registration, "stonecutting", RFCBlocks.STONECUTTER);
        category(registration, "composting", RFCBlocks.COMPOSTER);
        category(registration, "loom", RFCBlocks.LOOM);
        RFCJeiCategory trades = new RFCJeiCategory(registration.getJeiHelpers().getGuiHelper(),
                "trades", new ItemStack(Items.EMERALD));
        categories.put("trades", trades);
        RFCJeiCategory professions = new RFCJeiCategory(registration.getJeiHelpers().getGuiHelper(),
                "professions", new ItemStack(Items.EMERALD));
        categories.put("professions", professions);
        registration.addRecipeCategories(categories.values().toArray(new RFCJeiCategory[0]));
    }

    private void category(IRecipeCategoryRegistration registration, String name, Block block) {
        if (RFCItems.isBlockRegistered(block)) {
            categories.put(name, new RFCJeiCategory(registration.getJeiHelpers().getGuiHelper(), name,
                    new ItemStack(block)));
        }
    }

    @Override
    public void register(IModRegistry registry) {
        mezz.jei.api.recipe.IStackHelper stacks = registry.getJeiHelpers().getStackHelper();
        register(registry, "smoking", RFCJeiRecipes.workstation(WorkstationRecipes.Type.SMOKING, stacks), RFCBlocks.SMOKER);
        register(registry, "blasting", RFCJeiRecipes.workstation(WorkstationRecipes.Type.BLASTING, stacks), RFCBlocks.BLAST_FURNACE);
        register(registry, "campfire_cooking", RFCJeiRecipes.workstation(WorkstationRecipes.Type.CAMPFIRE_COOKING, stacks),
                RFCItems.isBlockRegistered(RFCBlocks.CAMPFIRE) ? RFCBlocks.CAMPFIRE : RFCBlocks.SOUL_CAMPFIRE);
        if (categories.containsKey("campfire_cooking") && RFCItems.isItemRegistered(RFCItems.CAMPFIRE)
                && RFCItems.isItemRegistered(RFCItems.SOUL_CAMPFIRE)) {
            registry.addRecipeCatalyst(new ItemStack(RFCItems.SOUL_CAMPFIRE), uid("campfire_cooking"));
        }
        register(registry, "stonecutting", RFCJeiRecipes.workstation(WorkstationRecipes.Type.STONECUTTING, stacks), RFCBlocks.STONECUTTER);
        register(registry, "smithing", RFCJeiRecipes.workstation(WorkstationRecipes.Type.SMITHING, stacks), RFCBlocks.SMITHING_TABLE);
        register(registry, "composting", RFCJeiRecipes.composting(), RFCBlocks.COMPOSTER);
        register(registry, "loom", RFCJeiRecipes.loom(), RFCBlocks.LOOM);
        register(registry, "trades", RFCJeiRecipes.trades(), null);
        register(registry, "professions", RFCJeiRecipes.professions(), null);
        for (ArmorTrims.Template template : ArmorTrims.getTemplates()) {
            registry.addIngredientInfo(new ItemStack(template.item),
                    VanillaTypes.ITEM, template.sourceTranslationKey);
        }
        if (categories.containsKey("smoking")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(new CookingTransfer(true, false));
            registry.addRecipeCatalyst(new ItemStack(RFCBlocks.SMOKER), "minecraft.fuel");
        }
        if (categories.containsKey("blasting")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(new CookingTransfer(false, false));
            registry.addRecipeCatalyst(new ItemStack(RFCBlocks.BLAST_FURNACE), "minecraft.fuel");
        }
        if (categories.containsKey("smoking") || categories.containsKey("blasting")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(new CookingTransfer(false, true));
        }
        if (categories.containsKey("smithing")) {
            registry.getRecipeTransferRegistry().addRecipeTransferHandler(ContainerSmithingTable.class,
                    uid("smithing"), 0, 3, 4, 36);
            registry.addRecipeClickArea(GuiSmithingTable.class, 65, 46, 28, 21, uid("smithing"));
        }
        if (categories.containsKey("loom")) {
            registry.addRecipeClickArea(GuiLoom.class, 138, 8, 26, 42, uid("loom"));
        }
    }

    private void register(IModRegistry registry, String name, List<RFCJeiRecipe> recipes, Block catalyst) {
        if (!categories.containsKey(name)) return;
        registry.addRecipes(recipes, uid(name));
        if (catalyst != null) registry.addRecipeCatalyst(new ItemStack(catalyst), uid(name));
    }

    private static String uid(String name) {
        return "retrofuturecore:" + name;
    }

    private static final class CookingTransfer implements IRecipeTransferInfo<ContainerCookingFurnace> {
        private final boolean smoking;
        private final boolean fuel;

        private CookingTransfer(boolean smoking, boolean fuel) {
            this.smoking = smoking;
            this.fuel = fuel;
        }

        @Override
        public Class<ContainerCookingFurnace> getContainerClass() {
            return ContainerCookingFurnace.class;
        }

        @Override
        public String getRecipeCategoryUid() {
            return fuel ? "minecraft.fuel" : uid(smoking ? "smoking" : "blasting");
        }

        @Override
        public boolean canHandle(ContainerCookingFurnace container) {
            return fuel || container.getFurnace().isSmoking() == smoking;
        }

        @Override
        public List<Slot> getRecipeSlots(ContainerCookingFurnace container) {
            return java.util.Collections.singletonList(container.getSlot(fuel ? 1 : 0));
        }

        @Override
        public List<Slot> getInventorySlots(ContainerCookingFurnace container) {
            return new ArrayList<>(container.inventorySlots.subList(3, 39));
        }
    }
}
