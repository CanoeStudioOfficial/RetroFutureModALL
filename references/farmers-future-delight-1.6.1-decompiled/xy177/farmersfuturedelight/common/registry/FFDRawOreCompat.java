/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  gnu.trove.map.TObjectFloatMap
 *  gnu.trove.map.TObjectIntMap
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.common.registry.GameRegistry
 *  net.minecraftforge.oredict.OreDictionary
 *  net.minecraftforge.oredict.OreIngredient
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import gnu.trove.map.TObjectFloatMap;
import gnu.trove.map.TObjectIntMap;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOreDropHooks;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class FFDRawOreCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Raw Ore Compatibility");
    private static boolean registered;
    private static boolean craftingRecipesRegistered;

    private FFDRawOreCompat() {
    }

    public static void register() {
        if (registered) {
            return;
        }
        registered = true;
        if (Loader.isModLoaded((String)"ic2")) {
            FFDRawOreCompat.registerIc2();
        }
        if (Loader.isModLoaded((String)"mekanism")) {
            FFDRawOreCompat.registerMekanism();
        }
        if (Loader.isModLoaded((String)"thermalexpansion")) {
            FFDRawOreCompat.registerThermalExpansion();
        }
        if (Loader.isModLoaded((String)"extrautils2")) {
            FFDRawOreCompat.registerExtraUtilities();
        }
        if (Loader.isModLoaded((String)"actuallyadditions")) {
            FFDRawOreCompat.registerActuallyAdditions();
        }
        if (Loader.isModLoaded((String)"tconstruct")) {
            FFDRawOreCompat.registerTConstruct();
        }
        if (Loader.isModLoaded((String)"enderio")) {
            FFDRawOreCompat.registerEnderIo();
        }
        if (Loader.isModLoaded((String)"galacticraftcore") || Loader.isModLoaded((String)"galacticraftplanets")) {
            FFDRawOreCompat.registerGalacticraft();
        }
        if (Loader.isModLoaded((String)"advancedrocketry")) {
            FFDRawOreCompat.registerAdvancedRocketry();
        }
        if (Loader.isModLoaded((String)"techguns")) {
            FFDRawOreCompat.registerTechguns();
        }
        if (Loader.isModLoaded((String)"thaumcraft")) {
            FFDRawOreCompat.registerThaumcraft();
        }
        if (Loader.isModLoaded((String)"metallurgy")) {
            FFDRawOreCompat.registerMetallurgy();
        }
        if (Loader.isModLoaded((String)"gregtech")) {
            FFDRawOreCompat.registerGregTech();
        }
        if (Loader.isModLoaded((String)"jer") || Loader.isModLoaded((String)"jeresources")) {
            FFDRawOreCompat.registerJer();
        }
        FFDRawOreCompat.registerCustomRawOreCompatibility();
    }

    public static void registerCraftingRecipes() {
        if (craftingRecipesRegistered) {
            return;
        }
        craftingRecipesRegistered = true;
        if (Loader.isModLoaded((String)"galaxyspace")) {
            FFDRawOreCompat.registerGalaxySpaceRecipe();
        }
        if (Loader.isModLoaded((String)"sakura")) {
            FFDRawOreCompat.registerSakura();
        }
        if (Loader.isModLoaded((String)"croparia")) {
            FFDRawOreCompat.registerCroparia();
        }
        if (Loader.isModLoaded((String)"mysticalagriculture")) {
            FFDRawOreCompat.registerMysticalAgriculture();
        }
    }

    private static void registerExtraUtilities() {
        try {
            Object machine = FFDRawOreCompat.invokeStatic(Class.forName("com.rwtema.extrautils2.api.machine.MachineRegistry"), "getMachine", "extrautils2:crusher");
            if (machine == null) {
                return;
            }
            int added = 0;
            for (int index = 0; index < FFDRawOres.NAMES.length; ++index) {
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[index]) || !FFDRawOreCompat.addExtraUtilitiesCrusherRecipe(machine, new ItemStack(FFDItems.RAW_ORE_ITEMS[index]), FFDRawOreCompat.matchingOres(FFDRawOres.NAMES[index]))) continue;
                ++added;
            }
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                if (!FFDRawOreCompat.addExtraUtilitiesCrusherRecipe(machine, entry.rawStack(), entry.sourceStacks())) continue;
                ++added;
            }
            LOGGER.debug("Registered {} Extra Utilities 2 raw-ore crusher recipes", (Object)added);
        }
        catch (Throwable ignored) {
            LOGGER.debug("Extra Utilities 2 raw-ore compatibility was unavailable", ignored);
        }
    }

    private static boolean addExtraUtilitiesCrusherRecipe(Object machine, ItemStack raw, List<ItemStack> sources) {
        if (raw.func_190926_b() || sources.isEmpty()) {
            return false;
        }
        try {
            Class<?> recipeType = Class.forName("com.rwtema.extrautils2.api.machine.IMachineRecipe");
            Class<?> slotType = Class.forName("com.rwtema.extrautils2.api.machine.MachineSlotItem");
            Class<?> crusherType = Class.forName("com.rwtema.extrautils2.api.machine.XUMachineCrusher");
            Object input = FFDRawOreCompat.staticField(crusherType, "INPUT");
            Object output = FFDRawOreCompat.staticField(crusherType, "OUTPUT");
            Object registry = machine.getClass().getField("recipes_registry").get(machine);
            Iterable recipes = (Iterable)registry;
            Map empty = Collections.emptyMap();
            Method allowInput = recipeType.getMethod("allowInputItem", slotType, ItemStack.class, Map.class, Map.class);
            for (Object recipe : recipes) {
                if (!FFDRawOreCompat.isTrue(allowInput.invoke(recipe, input, raw, empty, empty))) continue;
                return false;
            }
            Method matches = recipeType.getMethod("matches", Map.class, Map.class);
            for (ItemStack source : sources) {
                if (source.func_190926_b() || FFDRawOreCompat.isDenseOre(source)) continue;
                ItemStack candidate = FFDRawOreCompat.copyStack(source, source.func_77976_d());
                Map<Object, ItemStack> inputs = Collections.singletonMap(input, candidate);
                for (Object recipe : recipes) {
                    Map outputs;
                    Object primary;
                    TObjectIntMap amounts;
                    int amount;
                    candidate.func_190920_e(source.func_77976_d());
                    if (!FFDRawOreCompat.isTrue(matches.invoke(recipe, inputs, empty)) || (amount = (amounts = (TObjectIntMap)recipeType.getMethod("getAmountToConsume", Map.class, Map.class).invoke(recipe, inputs, empty)).get(input)) <= 0 || amount > raw.func_77976_d()) continue;
                    candidate.func_190920_e(amount);
                    if (!FFDRawOreCompat.isTrue(matches.invoke(recipe, inputs, empty)) || !((primary = (outputs = (Map)recipeType.getMethod("getItemOutputs", Map.class, Map.class).invoke(recipe, inputs, empty)).get(output)) instanceof ItemStack) || ((ItemStack)primary).func_190926_b()) continue;
                    int energy = (Integer)recipeType.getMethod("getEnergyOutput", Map.class, Map.class).invoke(recipe, inputs, empty);
                    int time = (Integer)recipeType.getMethod("getProcessingTime", Map.class, Map.class).invoke(recipe, inputs, empty);
                    if (energy < 0 || time <= 0) continue;
                    Map fluids = (Map)recipeType.getMethod("getFluidOutputs", Map.class, Map.class).invoke(recipe, inputs, empty);
                    Map containers = (Map)recipeType.getMethod("getContainerItems", Map.class, Map.class).invoke(recipe, inputs, empty);
                    if (!fluids.isEmpty() || containers.values().stream().anyMatch(stack -> stack instanceof ItemStack && !((ItemStack)stack).func_190926_b())) continue;
                    TObjectFloatMap probabilities = (TObjectFloatMap)recipeType.getMethod("getProbabilityModifier", Map.class, Map.class).invoke(recipe, inputs, empty);
                    Object builder = FFDRawOreCompat.invokeStatic(Class.forName("com.rwtema.extrautils2.api.machine.RecipeBuilder"), "newbuilder", machine);
                    FFDRawOreCompat.invoke(builder, "setItemInput", input, raw.func_77946_l(), amount);
                    FFDRawOreCompat.invoke(builder, "setEnergy", energy);
                    FFDRawOreCompat.invoke(builder, "setProcessingTime", time);
                    for (Object slot : (List)machine.getClass().getField("itemOutputs").get(machine)) {
                        Object stack2 = outputs.get(slot);
                        if (!(stack2 instanceof ItemStack) || ((ItemStack)stack2).func_190926_b()) continue;
                        FFDRawOreCompat.invoke(builder, "setItemOutput", slot, ((ItemStack)stack2).func_77946_l());
                        if (probabilities == null || !probabilities.containsKey(slot)) continue;
                        FFDRawOreCompat.invoke(builder, "setProbability", slot, Float.valueOf(probabilities.get(slot)));
                    }
                    Object built = FFDRawOreCompat.invoke(builder, "build", new Object[0]);
                    if (built == null) continue;
                    registry.getClass().getMethod("addRecipe", recipeType).invoke(registry, built);
                    return true;
                }
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Extra Utilities 2 crusher compatibility was unavailable for {}", (Object)raw, (Object)ignored);
        }
        return false;
    }

    private static void registerActuallyAdditions() {
        try {
            Class<?> registry = Class.forName("de.ellpeck.actuallyadditions.mod.recipe.CrusherRecipeRegistry");
            Class<?> api = Class.forName("de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI");
            Method findRecipe = registry.getMethod("getRecipeFromInput", ItemStack.class);
            Method addRecipe = api.getMethod("addCrusherRecipe", ItemStack.class, ItemStack.class, ItemStack.class, Integer.TYPE);
            int added = 0;
            for (int index = 0; index < FFDRawOres.NAMES.length; ++index) {
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[index]) || !FFDRawOreCompat.addActuallyAdditionsCrusherRecipe(findRecipe, addRecipe, new ItemStack(FFDItems.RAW_ORE_ITEMS[index]), FFDRawOreCompat.matchingOres(FFDRawOres.NAMES[index]))) continue;
                ++added;
            }
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                if (!FFDRawOreCompat.addActuallyAdditionsCrusherRecipe(findRecipe, addRecipe, entry.rawStack(), entry.sourceStacks())) continue;
                ++added;
            }
            LOGGER.debug("Registered {} Actually Additions raw-ore crusher recipes", (Object)added);
        }
        catch (Throwable ignored) {
            LOGGER.debug("Actually Additions raw-ore compatibility was unavailable", ignored);
        }
    }

    private static boolean addActuallyAdditionsCrusherRecipe(Method findRecipe, Method addRecipe, ItemStack raw, List<ItemStack> sources) {
        if (raw.func_190926_b() || sources.isEmpty()) {
            return false;
        }
        try {
            if (findRecipe.invoke(null, raw) != null) {
                return false;
            }
            Class<?> recipeType = Class.forName("de.ellpeck.actuallyadditions.api.recipe.CrusherRecipe");
            for (ItemStack source : sources) {
                ItemStack primary;
                Object recipe;
                if (source.func_190926_b() || FFDRawOreCompat.isDenseOre(source) || (recipe = findRecipe.invoke(null, source)) == null || (primary = (ItemStack)recipeType.getMethod("getOutputOne", new Class[0]).invoke(recipe, new Object[0])).func_190926_b()) continue;
                ItemStack secondary = (ItemStack)recipeType.getMethod("getOutputTwo", new Class[0]).invoke(recipe, new Object[0]);
                int chance = (Integer)recipeType.getMethod("getSecondChance", new Class[0]).invoke(recipe, new Object[0]);
                addRecipe.invoke(null, raw.func_77946_l(), primary.func_77946_l(), secondary.func_77946_l(), chance);
                return true;
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Actually Additions crusher compatibility was unavailable for {}", (Object)raw, (Object)ignored);
        }
        return false;
    }

    private static void registerIc2() {
        try {
            ItemStack prill;
            Class<?> recipesClass = Class.forName("ic2.api.recipe.Recipes");
            Object macerator = FFDRawOreCompat.staticField(recipesClass, "macerator");
            Object inputFactory = FFDRawOreCompat.staticField(recipesClass, "inputFactory");
            if (macerator == null || inputFactory == null) {
                return;
            }
            String prefix = Loader.isModLoaded((String)"ic2-classic-spmod") && !Loader.isModLoaded((String)"ic2c_extras") ? "dust" : "crushed";
            boolean iridiumSource = Loader.isModLoaded((String)"iridiumsource");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) continue;
                String name = FFDRawOres.NAMES[i];
                ItemStack raw = new ItemStack(FFDItems.RAW_ORE_ITEMS[i]);
                String rawOutput = iridiumSource && "platinum".equals(name) ? "prillPlatinum" : prefix + FFDRawOres.capitalize(name);
                ItemStack output = FFDRawOreCompat.oreStack(rawOutput, FFDConfig.maceratorRawOutputAmount);
                Object input = FFDRawOreCompat.invoke(inputFactory, "forStack", raw);
                FFDRawOreCompat.addIc2Recipe(macerator, input, output);
                ItemStack ingot = FFDRawOreCompat.refinedStack(name);
                ItemStack dust = FFDRawOreCompat.oreStack("dust" + FFDRawOres.capitalize(name), 1);
                if (ingot.func_190926_b() || dust.func_190926_b()) continue;
                FFDRawOreCompat.addIc2Recipe(macerator, FFDRawOreCompat.invoke(inputFactory, "forStack", ingot), dust);
            }
            if (iridiumSource && FFDItems.isRawOreMaterialEnabled("platinum") && !(prill = FFDRawOreCompat.registryStack("iridiumsource", "prill_platina")).func_190926_b()) {
                FFDRawOreCompat.addIc2Recipe(macerator, FFDRawOreCompat.invoke(inputFactory, "forStack", prill), FFDRawOreCompat.oreStack(prefix + "Platinum", 1));
            }
            FFDRawOreCompat.registerIc2BlastFurnace(recipesClass, inputFactory);
        }
        catch (Throwable ignored) {
            LOGGER.debug("IC2 raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void addIc2Recipe(Object macerator, Object input, ItemStack output) {
        if (input == null || output.func_190926_b()) {
            return;
        }
        FFDRawOreCompat.invoke(macerator, "addRecipe", input, null, false, new ItemStack[]{output});
    }

    private static void registerIc2BlastFurnace(Class<?> recipesClass, Object inputFactory) {
        if (!FFDItems.isItemRegistered(FFDItems.RAW_IRON)) {
            return;
        }
        try {
            Object blastFurnace = FFDRawOreCompat.staticField(recipesClass, "blastfurnace");
            ItemStack rawIron = FFDRawOreCompat.rawStack("iron");
            ItemStack steel = FFDRawOreCompat.oreStack("ingotSteel", FFDConfig.ic2BlastFurnaceSteelOutputAmount);
            ItemStack slag = FFDRawOreCompat.oreStack("itemSlag", FFDConfig.ic2BlastFurnaceSlagOutputAmount);
            if (blastFurnace == null || rawIron.func_190926_b() || steel.func_190926_b() || slag.func_190926_b()) {
                return;
            }
            NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74768_a("fluid", 1);
            nbt.func_74768_a("duration", 6000);
            Object input = FFDRawOreCompat.invoke(inputFactory, "forStack", rawIron);
            FFDRawOreCompat.invoke(blastFurnace, "addRecipe", input, nbt, false, new ItemStack[]{steel, slag});
        }
        catch (Throwable ignored) {
            LOGGER.debug("IC2 blast-furnace raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerMekanism() {
        try {
            Class<?> handler = Class.forName("mekanism.common.recipe.RecipeHandler");
            Object gas = null;
            Class<?> gasStackClass = null;
            try {
                Class<?> gasRegistry = Class.forName("mekanism.api.gas.GasRegistry");
                gas = FFDRawOreCompat.invokeStatic(gasRegistry, "getGas", "hydrogenchloride");
                gasStackClass = Class.forName("mekanism.api.gas.GasStack");
            }
            catch (Throwable ignored) {
                gas = null;
            }
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                Object dissolutionGas;
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) continue;
                String material = FFDRawOres.NAMES[i];
                String name = FFDRawOres.capitalize(material);
                ItemStack raw = new ItemStack(FFDItems.RAW_ORE_ITEMS[i]);
                ItemStack dust = FFDRawOreCompat.oreStack("dust" + name, FFDConfig.enrichmentOutputAmount);
                ItemStack clump = FFDRawOreCompat.oreStack("clump" + name, FFDConfig.purificationOutputAmount);
                ItemStack shard = FFDRawOreCompat.oreStack("shard" + name, FFDConfig.chemicalInjectionChamberOutputAmount);
                if (!dust.func_190926_b()) {
                    FFDRawOreCompat.invokeStatic(handler, "addEnrichmentChamberRecipe", raw, dust);
                }
                if (!clump.func_190926_b()) {
                    FFDRawOreCompat.invokeStatic(handler, "addPurificationChamberRecipe", raw, clump);
                }
                if (!shard.func_190926_b() && gas != null) {
                    FFDRawOreCompat.invokeStatic(handler, "addChemicalInjectionChamberRecipe", raw, gas, shard);
                }
                if (gasStackClass != null && FFDRawOreCompat.isMekanismDissolutionMaterial(material) && (dissolutionGas = FFDRawOreCompat.invokeStatic(Class.forName("mekanism.api.gas.GasRegistry"), "getGas", material)) != null) {
                    Object gasStack = FFDRawOreCompat.newInstance(gasStackClass, dissolutionGas, FFDConfig.chemicalDissolutionChamberMultiple * 1000);
                    FFDRawOreCompat.invokeStatic(handler, "addChemicalDissolutionChamberRecipe", raw, gasStack);
                }
                ItemStack ingot = FFDRawOreCompat.refinedStack(FFDRawOres.NAMES[i]);
                ItemStack ingotDust = FFDRawOreCompat.oreStack("dust" + name, 1);
                if (ingot.func_190926_b() || ingotDust.func_190926_b()) continue;
                FFDRawOreCompat.invokeStatic(handler, "addCrusherRecipe", ingot, ingotDust);
            }
            FFDRawOreCompat.registerMekanismInfuser(handler);
        }
        catch (Throwable ignored) {
            LOGGER.debug("Mekanism raw-ore compatibility was unavailable", ignored);
        }
    }

    private static boolean isMekanismDissolutionMaterial(String name) {
        return "gold".equals(name) || "iron".equals(name) || "copper".equals(name) || "tin".equals(name) || "lead".equals(name) || "silver".equals(name) || "osmium".equals(name);
    }

    private static void registerMekanismInfuser(Class<?> handler) throws Exception {
        ItemStack osmium;
        ItemStack gold;
        Class<?> registry = Class.forName("mekanism.api.infuse.InfuseRegistry");
        Item ingotItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("mekanism", "ingot"));
        Item circuitItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("mekanism", "controlcircuit"));
        if (ingotItem != null && FFDItems.isRawOreMaterialEnabled("gold") && !(gold = FFDRawOreCompat.refinedStack("gold")).func_190926_b()) {
            gold.func_190920_e(3);
            FFDRawOreCompat.invokeStatic(handler, "addMetallurgicInfuserRecipe", FFDRawOreCompat.invokeStatic(registry, "get", "TIN"), 10, gold, new ItemStack(ingotItem, 4, 2));
        }
        if (circuitItem != null && FFDItems.isRawOreMaterialEnabled("osmium") && !(osmium = FFDRawOreCompat.refinedStack("osmium")).func_190926_b()) {
            FFDRawOreCompat.invokeStatic(handler, "addMetallurgicInfuserRecipe", FFDRawOreCompat.invokeStatic(registry, "get", "REDSTONE"), 10, osmium, new ItemStack(circuitItem, 1, 0));
        }
    }

    private static void registerThermalExpansion() {
        try {
            Class<?> pulverizer = Class.forName("cofh.thermalexpansion.util.managers.machine.PulverizerManager");
            Class<?> crucible = Class.forName("cofh.thermalexpansion.util.managers.machine.CrucibleManager");
            Class<?> smelter = Class.forName("cofh.thermalexpansion.util.managers.machine.SmelterManager");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                ItemStack rawBlock;
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) continue;
                String name = FFDRawOres.NAMES[i];
                ItemStack raw = new ItemStack(FFDItems.RAW_ORE_ITEMS[i]);
                String[] products = FFDRawOres.productOreNames(i);
                ItemStack dust = FFDRawOreCompat.oreStack(products[0], FFDConfig.pulverizerOutputAmount);
                ItemStack secondary = FFDRawOreCompat.oreStack(products.length > 1 ? products[1] : products[0], FFDConfig.pulverizerSecondaryOutputAmount);
                if (!dust.func_190926_b() && !FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(pulverizer, "recipeExists", raw))) {
                    FFDRawOreCompat.invokeStatic(pulverizer, "addRecipe", 4000, raw, dust, secondary, 10);
                }
                ItemStack ingot = FFDRawOreCompat.refinedStack(name);
                ItemStack ingotDust = FFDRawOreCompat.oreStack("dust" + FFDRawOres.capitalize(name), 1);
                if (!(ingot.func_190926_b() || ingotDust.func_190926_b() || FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(pulverizer, "recipeExists", ingot)))) {
                    FFDRawOreCompat.invokeStatic(pulverizer, "addRecipe", 4000, ingot, ingotDust, ItemStack.field_190927_a, 0);
                }
                FFDRawOreCompat.registerInductionSmelter(smelter, i, raw, ingot);
                Fluid fluid = FFDRawOreCompat.fluidFor(name);
                if (fluid == null) continue;
                FluidStack rawFluid = new FluidStack(fluid, (int)(FFDConfig.magmaCrucibleOutputMultiple * 288.0f));
                FluidStack blockFluid = new FluidStack(fluid, (int)(FFDConfig.magmaCrucibleOutputMultiple * 2592.0f));
                if (!FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(crucible, "recipeExists", raw))) {
                    FFDRawOreCompat.invokeStatic(crucible, "addRecipe", 16000, raw, rawFluid);
                }
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_BLOCK_ITEMS[i]) || FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(crucible, "recipeExists", rawBlock = new ItemStack(FFDItems.RAW_ORE_BLOCK_ITEMS[i])))) continue;
                FFDRawOreCompat.invokeStatic(crucible, "addRecipe", 16000, rawBlock, blockFluid);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Thermal Expansion raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerInductionSmelter(Class<?> smelter, int index, ItemStack raw, ItemStack refined) {
        if (refined.func_190926_b()) {
            return;
        }
        String[] additives = new String[]{"sand", "itemSlagRich", "itemCinnabar"};
        String[] fallbacks = new String[]{"itemSlagRich", "itemSlag", "itemSlagRich"};
        int[] amounts = new int[]{FFDConfig.inductionSmelterSandOutputAmount, FFDConfig.inductionSmelterRichSlagOutputAmount, FFDConfig.inductionSmelterCinnabarOutputAmount};
        int[] chances = new int[]{20, 75, 75};
        for (int i = 0; i < additives.length; ++i) {
            for (ItemStack additive : OreDictionary.getOres((String)additives[i])) {
                ItemStack output = refined.func_77946_l();
                output.func_190920_e(amounts[i]);
                ItemStack secondary = i == 2 ? FFDRawOreCompat.firstRefinedByproduct(index) : ItemStack.field_190927_a;
                int chance = chances[i];
                if (secondary.func_190926_b()) {
                    secondary = FFDRawOreCompat.oreStack(fallbacks[i], 1);
                } else if (i == 2) {
                    chance = 100;
                }
                if (FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(smelter, "recipeExists", raw, additive))) continue;
                FFDRawOreCompat.invokeStatic(smelter, "addRecipe", 4000, raw, additive, output, secondary, chance);
            }
        }
    }

    private static ItemStack firstRefinedByproduct(int index) {
        String[] products = FFDRawOres.productOreNames(index);
        for (int i = 1; i < products.length; ++i) {
            ItemStack stack;
            if (!products[i].startsWith("dust") || (stack = FFDRawOreCompat.refinedStack(products[i].substring("dust".length()).toLowerCase(Locale.ROOT))).func_190926_b()) continue;
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    private static void registerTConstruct() {
        try {
            Class<?> registry = Class.forName("slimeknights.tconstruct.library.TinkerRegistry");
            Class<?> smeltery = Class.forName("slimeknights.tconstruct.smeltery.TinkerSmeltery");
            Object castIngot = FFDRawOreCompat.staticField(smeltery, "castIngot");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                String name;
                Fluid fluid;
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i]) || (fluid = FFDRawOreCompat.fluidFor(name = FFDRawOres.NAMES[i])) == null) continue;
                ItemStack raw = new ItemStack(FFDItems.RAW_ORE_ITEMS[i]);
                ItemStack ingot = FFDRawOreCompat.refinedStack(name);
                ItemStack ingotBlock = FFDRawOreCompat.refinedBlockStack(name);
                FFDRawOreCompat.registerTinkerMelting(registry, raw, fluid, (int)(FFDConfig.fluidMultiple * 288.0f));
                if (FFDItems.isItemRegistered(FFDItems.RAW_ORE_BLOCK_ITEMS[i])) {
                    FFDRawOreCompat.registerTinkerMelting(registry, new ItemStack(FFDItems.RAW_ORE_BLOCK_ITEMS[i]), fluid, (int)(FFDConfig.fluidMultiple * 2592.0f));
                }
                if (!ingot.func_190926_b()) {
                    FFDRawOreCompat.registerTinkerMelting(registry, ingot, fluid, 144);
                    if (castIngot instanceof ItemStack && FFDRawOreCompat.invokeStatic(registry, "getTableCasting", castIngot, fluid) == null) {
                        FFDRawOreCompat.invokeStatic(registry, "registerTableCasting", ingot, ((ItemStack)castIngot).func_77946_l(), fluid, 144);
                    }
                }
                if (ingotBlock.func_190926_b()) continue;
                FFDRawOreCompat.registerTinkerMelting(registry, ingotBlock, fluid, 1296);
                if (FFDRawOreCompat.invokeStatic(registry, "getBasinCasting", ItemStack.field_190927_a, fluid) != null) continue;
                FFDRawOreCompat.invokeStatic(registry, "registerBasinCasting", ingotBlock, ItemStack.field_190927_a, fluid, 1296);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Tinkers' Construct raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerTinkerMelting(Class<?> registry, ItemStack input, Fluid fluid, int amount) {
        if (input.func_190926_b() || amount <= 0) {
            return;
        }
        if (FFDRawOreCompat.invokeStatic(registry, "getMelting", input) == null) {
            FFDRawOreCompat.invokeStatic(registry, "registerMelting", input, fluid, amount);
        }
        if (!Loader.isModLoaded((String)"tcomplement")) {
            return;
        }
        try {
            Class<?> recipeMatch = Class.forName("slimeknights.mantle.util.RecipeMatch");
            Object match = FFDRawOreCompat.invokeStatic(recipeMatch, "of", input);
            Class<?> meltingRecipe = Class.forName("slimeknights.tconstruct.library.smeltery.MeltingRecipe");
            Object recipe = FFDRawOreCompat.newInstance(meltingRecipe, match, new FluidStack(fluid, amount * 2), fluid.getTemperature());
            Class<?> registryClass = Class.forName("knightminer.tcomplement.library.TCompRegistry");
            if (recipe != null) {
                FFDRawOreCompat.invokeStatic(registryClass, "registerHighOvenOverride", recipe);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Tinkers' Complement raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerEnderIo() {
        try {
            Class<?> managerClass = Class.forName("crazypants.enderio.base.recipe.sagmill.SagMillRecipeManager");
            Class<?> inputClass = Class.forName("crazypants.enderio.base.recipe.RecipeInput");
            Class<?> outputClass = Class.forName("crazypants.enderio.base.recipe.RecipeOutput");
            Class<?> recipeClass = Class.forName("crazypants.enderio.base.recipe.Recipe");
            Class<?> bonusClass = Class.forName("crazypants.enderio.base.recipe.RecipeBonusType");
            Object bonus = FFDRawOreCompat.enumValue(bonusClass, "MULTIPLY_OUTPUT");
            Object level = null;
            Class<?> levelClass = null;
            try {
                levelClass = Class.forName("crazypants.enderio.base.recipe.RecipeLevel");
                level = FFDRawOreCompat.enumValue(levelClass, "IGNORE");
            }
            catch (Throwable ignored) {
                levelClass = null;
            }
            Object manager = FFDRawOreCompat.invokeStatic(managerClass, "getInstance", new Object[0]);
            if (manager == null || bonus == null) {
                return;
            }
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                Object recipe;
                Object primaryOutput;
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) continue;
                String[] productNames = FFDRawOres.productOreNames(i);
                float[] productChances = FFDRawOres.productChances(i);
                ArrayList<Object> recipeOutputs = new ArrayList<Object>();
                ItemStack primary = FFDRawOreCompat.oreStack(productNames[0], Math.max(1, (int)productChances[0]));
                Object object = primaryOutput = primary.func_190926_b() ? null : FFDRawOreCompat.newInstance(outputClass, primary, Float.valueOf(1.0f));
                if (primaryOutput == null) continue;
                recipeOutputs.add(primaryOutput);
                for (int product = 1; product < productNames.length; ++product) {
                    Object secondaryOutput;
                    ItemStack secondary = FFDRawOreCompat.oreStack(productNames[product], 1);
                    Object object2 = secondaryOutput = secondary.func_190926_b() ? null : FFDRawOreCompat.newInstance(outputClass, secondary, Float.valueOf(productChances[product]));
                    if (secondaryOutput == null) continue;
                    recipeOutputs.add(secondaryOutput);
                }
                Object recipeInput = FFDRawOreCompat.newInstance(inputClass, new ItemStack(FFDItems.RAW_ORE_ITEMS[i]));
                if (recipeInput == null) continue;
                Object outputs = Array.newInstance(outputClass, recipeOutputs.size());
                for (int output = 0; output < recipeOutputs.size(); ++output) {
                    Array.set(outputs, output, recipeOutputs.get(output));
                }
                Object object3 = recipe = levelClass == null ? FFDRawOreCompat.newInstance(recipeClass, recipeInput, 2000, bonus, outputs) : FFDRawOreCompat.newInstance(recipeClass, recipeInput, 2000, bonus, level, outputs);
                if (recipe == null) continue;
                FFDRawOreCompat.invoke(manager, "addRecipe", recipe);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Ender IO raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerGalacticraft() {
        try {
            Class<?> compressor = Class.forName("micdoodle8.mods.galacticraft.api.recipe.CompressorRecipes");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                String name = FFDRawOres.NAMES[i];
                if (!FFDItems.isRawOreMaterialEnabled(name)) continue;
                ItemStack ingot = FFDRawOreCompat.refinedStack(name);
                ItemStack compressed = FFDRawOreCompat.oreStack("compressed" + FFDRawOres.capitalize(name), FFDConfig.galacticraftCompressedOutputAmount);
                if (!ingot.func_190926_b() && !compressed.func_190926_b()) {
                    FFDRawOreCompat.invokeStatic(compressor, "addRecipe", compressed, new Object[]{"XX", Character.valueOf('X'), ingot});
                }
                if (!Loader.isModLoaded((String)"ic2")) continue;
                ItemStack plate = FFDRawOreCompat.oreStack("plate" + FFDRawOres.capitalize(name), FFDConfig.galacticraftPlateOutputAmount);
                if (ingot.func_190926_b() || plate.func_190926_b() || plate.func_77973_b().getRegistryName() == null || !"ic2".equals(plate.func_77973_b().getRegistryName().func_110624_b())) continue;
                FFDRawOreCompat.invokeStatic(compressor, "addRecipe", plate, new Object[]{"X", Character.valueOf('X'), ingot});
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Galacticraft raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerGalaxySpaceRecipe() {
        if (!Loader.isModLoaded((String)"galaxyspace") || !FFDItems.isRawOreMaterialEnabled("magnesium")) {
            return;
        }
        ItemStack magnesium = FFDRawOreCompat.refinedStack("magnesium");
        ItemStack machineTiered = FFDRawOreCompat.registryStack("galacticraftcore", "machine_tiered", 1, 8);
        ItemStack basic = FFDRawOreCompat.registryStack("galaxyspace", "gs_basic", 1, 5);
        ItemStack frame = FFDRawOreCompat.registryStack("galaxyspace", "machineframes", 1, 2);
        ItemStack output = FFDRawOreCompat.registryStack("galaxyspace", "modern_storage_module", FFDConfig.galaxySpaceModernStorageModuleOutputAmount, 0);
        if (magnesium.func_190926_b() || machineTiered.func_190926_b() || basic.func_190926_b() || frame.func_190926_b() || output.func_190926_b()) {
            return;
        }
        GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation("farmers_future_delight", "galaxyspace_modern_storage_module"), (ResourceLocation)new ResourceLocation("farmers_future_delight"), (ItemStack)output, (Object[])new Object[]{"ABA", "CDC", "ABA", Character.valueOf('A'), magnesium, Character.valueOf('B'), machineTiered, Character.valueOf('C'), basic, Character.valueOf('D'), frame});
    }

    private static void registerAdvancedRocketry() {
        try {
            Class<?> recipes = Class.forName("zmaster587.libVulpes.recipe.RecipesMachine");
            Object manager = FFDRawOreCompat.invokeStatic(recipes, "getInstance", new Object[0]);
            Class<?> rolling = Class.forName("zmaster587.advancedRocketry.tile.multiblock.machine.TileRollingMachine");
            Class<?> press = Class.forName("zmaster587.advancedRocketry.block.BlockSmallPlatePress");
            Class<?> lathe = Class.forName("zmaster587.advancedRocketry.tile.multiblock.machine.TileLathe");
            for (String name : FFDRawOres.NAMES) {
                if (!FFDItems.isRawOreMaterialEnabled(name)) continue;
                ItemStack refined = FFDRawOreCompat.refinedStack(name);
                ItemStack refinedBlock = FFDRawOreCompat.refinedBlockStack(name);
                ItemStack plate = FFDRawOreCompat.oreStack("plate" + FFDRawOres.capitalize(name), FFDConfig.rollingMachinePlateOutputAmount);
                ItemStack pressedPlate = plate.func_77946_l();
                if (!pressedPlate.func_190926_b()) {
                    pressedPlate.func_190920_e(FFDConfig.smallPlatePressOutputAmount);
                }
                ItemStack rod = FFDRawOreCompat.oreStack("stick" + FFDRawOres.capitalize(name), FFDConfig.latheRodOutputAmount);
                FFDRawOreCompat.addLibVulpesRecipe(manager, rolling, plate, refined, true, 300, 20);
                FFDRawOreCompat.addLibVulpesRecipe(manager, press, pressedPlate, refinedBlock, false, 0, 0);
                FFDRawOreCompat.addLibVulpesRecipe(manager, lathe, rod, refined, false, 300, 20);
            }
            FFDRawOreCompat.registerAdvancedRocketryArcFurnace(manager);
        }
        catch (Throwable ignored) {
            LOGGER.debug("Advanced Rocketry raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void addLibVulpesRecipe(Object manager, Class<?> machine, ItemStack output, ItemStack input, boolean water, int time, int power) {
        Object[] objectArray;
        if (manager == null || output.func_190926_b() || input.func_190926_b()) {
            return;
        }
        if (water) {
            Object[] objectArray2 = new Object[2];
            objectArray2[0] = input;
            objectArray = objectArray2;
            objectArray2[1] = new FluidStack(FluidRegistry.WATER, 100);
        } else {
            Object[] objectArray3 = new Object[1];
            objectArray = objectArray3;
            objectArray3[0] = input;
        }
        Object[] inputs = objectArray;
        FFDRawOreCompat.invoke(manager, "addRecipe", machine, output, time, power, inputs);
    }

    private static void registerAdvancedRocketryArcFurnace(Object manager) throws Exception {
        Class<?> arcFurnace = Class.forName("zmaster587.advancedRocketry.tile.multiblock.machine.TileElectricArcFurnace");
        ItemStack titanium = FFDRawOreCompat.refinedStack("titanium");
        ItemStack iridium = FFDRawOreCompat.refinedStack("iridium");
        ItemStack aluminium = FFDRawOreCompat.refinedStack("aluminium");
        ItemStack titaniumIridium = FFDRawOreCompat.oreStack("ingotTitaniumIridium", FFDConfig.arcFurnaceTitaniumIridiumOutputAmount);
        ItemStack titaniumAluminide = FFDRawOreCompat.oreStack("ingotTitaniumAluminide", FFDConfig.arcFurnaceTitaniumAluminideOutputAmount);
        if (FFDItems.isRawOreMaterialEnabled("titanium") && FFDItems.isRawOreMaterialEnabled("iridium") && !titanium.func_190926_b() && !iridium.func_190926_b() && !titaniumIridium.func_190926_b()) {
            FFDRawOreCompat.invoke(manager, "addRecipe", arcFurnace, titaniumIridium, 3000, 20, new Object[]{titanium, iridium});
        }
        if (FFDItems.isRawOreMaterialEnabled("titanium") && FFDItems.isRawOreMaterialEnabled("aluminium") && !titanium.func_190926_b() && !aluminium.func_190926_b() && !titaniumAluminide.func_190926_b()) {
            FFDRawOreCompat.invoke(manager, "addRecipe", arcFurnace, titaniumAluminide, 9000, 20, new Object[]{titanium, aluminium});
        }
    }

    private static void registerTechguns() {
        try {
            Class<?> items = Class.forName("techguns.TGItems");
            Class<?> fluids = Class.forName("techguns.TGFluids");
            Object acid = FFDRawOreCompat.staticField(fluids, "ACID");
            ItemStack rawUranium = FFDRawOreCompat.rawStack("uranium");
            ItemStack yellowcake = FFDRawOreCompat.copyStack(FFDRawOreCompat.staticField(items, "YELLOWCAKE"), FFDConfig.techgunsYellowcakeOutputAmount);
            if (!rawUranium.func_190926_b() && !yellowcake.func_190926_b() && acid instanceof Fluid) {
                Class<?> chemLab = Class.forName("techguns.tileentities.operation.ChemLabRecipes");
                FFDRawOreCompat.invokeStatic(chemLab, "addRecipe", rawUranium, 1, ItemStack.field_190927_a, 0, ItemStack.field_190927_a, 0, new FluidStack((Fluid)acid, FFDConfig.techgunsChemicalLabAcidAmount), null, yellowcake, false, 20);
            }
            FFDRawOreCompat.registerTechgunsReaction(items, acid);
        }
        catch (Throwable ignored) {
            LOGGER.debug("Techguns raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerTechgunsReaction(Class<?> items, Object acid) throws Exception {
        ItemStack rawTitanium = FFDRawOreCompat.rawStack("titanium");
        ItemStack rawIron = FFDRawOreCompat.rawStack("iron");
        ItemStack heatRay = FFDRawOreCompat.copyStack(FFDRawOreCompat.staticField(items, "RC_HEAT_RAY"), 1);
        ItemStack titaniumOre = FFDRawOreCompat.copyStack(FFDRawOreCompat.staticField(items, "ORE_TITANIUM"), FFDConfig.techgunsTitaniumOreOutputAmount);
        if (rawTitanium.func_190926_b() || rawIron.func_190926_b() || heatRay.func_190926_b() || titaniumOre.func_190926_b() || !(acid instanceof Fluid)) {
            return;
        }
        rawIron.func_190920_e(FFDConfig.techgunsRawIronOutputAmount);
        Class<?> inputClass = Class.forName("techguns.util.ItemStackOreDict");
        Object input = FFDRawOreCompat.newInstance(inputClass, rawTitanium);
        Class<?> reaction = Class.forName("techguns.tileentities.operation.ReactionChamberRecipe");
        Class<?> riskClass = Class.forName("techguns.tileentities.operation.ReactionChamberRecipe$RiskType");
        Object risk = FFDRawOreCompat.enumValue(riskClass, "BREAK_ITEM");
        if (input != null && risk != null && FFDRawOreCompat.invokeStatic(reaction, "getByKey", "FFD_TITANIUM_RAW") == null) {
            FFDRawOreCompat.invokeStatic(reaction, "addRecipe", "FFD_TITANIUM_RAW", input, heatRay, acid, new ItemStack[]{titaniumOre, rawIron}, 2, 1, 5, 0, 3, FFDConfig.techgunsReactionChamberAcidAmount, Float.valueOf(0.0f), risk, 25000);
        }
    }

    private static void registerThaumcraft() {
        try {
            Class<?> api = Class.forName("thaumcraft.api.ThaumcraftApi");
            Class<?> aspectHelper = Class.forName("thaumcraft.api.aspects.AspectHelper");
            Class<?> aspectList = Class.forName("thaumcraft.api.aspects.AspectList");
            Class<?> aspect = Class.forName("thaumcraft.api.aspects.Aspect");
            Class<?> crucible = Class.forName("thaumcraft.api.crafting.CrucibleRecipe");
            Object metal = FFDRawOreCompat.staticField(aspect, "METAL");
            Object order = FFDRawOreCompat.staticField(aspect, "ORDER");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) continue;
                String name = FFDRawOres.NAMES[i];
                FFDRawOreCompat.registerThaumcraftAspect(api, aspectHelper, FFDRawOres.rawOreName(name), FFDRawOreCompat.refinedStack(name));
                FFDRawOreCompat.registerThaumcraftAspect(api, aspectHelper, FFDRawOres.rawBlockOreName(name), FFDRawOreCompat.refinedBlockStack(name));
                ItemStack cluster = FFDRawOreCompat.oreStack("cluster" + FFDRawOres.capitalize(name), 1);
                if (cluster.func_190926_b()) continue;
                Object aspects = FFDRawOreCompat.newInstance(aspectList, new Object[0]);
                FFDRawOreCompat.invoke(aspects, "merge", metal, 5);
                FFDRawOreCompat.invoke(aspects, "merge", order, 5);
                Object recipe = FFDRawOreCompat.newInstance(crucible, "METALPURIFICATION", cluster, FFDRawOres.rawOreName(name), aspects);
                if (recipe == null) continue;
                FFDRawOreCompat.invokeStatic(api, "addCrucibleRecipe", new ResourceLocation("farmers_future_delight", "raw_" + name + "_cluster"), recipe);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Thaumcraft raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerThaumcraftAspect(Class<?> api, Class<?> aspectHelper, String oreName, ItemStack source) {
        if (source.func_190926_b()) {
            return;
        }
        Object aspects = FFDRawOreCompat.invokeStatic(aspectHelper, "getObjectAspects", source);
        Object copy = FFDRawOreCompat.invoke(aspects, "copy", new Object[0]);
        if (copy != null) {
            FFDRawOreCompat.invokeStatic(api, "registerObjectTag", oreName, copy);
        }
    }

    private static void registerMetallurgy() {
        try {
            Class<?> recipes = Class.forName("it.hurts.metallurgy_reforged.recipe.CrusherRecipes");
            Object manager = FFDRawOreCompat.invokeStatic(recipes, "getInstance", new Object[0]);
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                ItemStack output;
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i]) || (output = FFDRawOreCompat.oreStack("dust" + FFDRawOres.capitalize(FFDRawOres.NAMES[i]), FFDConfig.metallurgyCrusherOutputAmount)).func_190926_b()) continue;
                FFDRawOreCompat.invoke(manager, "addCrushingRecipe", new ItemStack(FFDItems.RAW_ORE_ITEMS[i]), output, Float.valueOf(1.0f));
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Metallurgy raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerSakura() {
        try {
            Item tatara = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("sakura", "tatara"));
            Item bambooCharcoal = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("sakura", "bamboo_charcoal_block"));
            ItemStack rawIron = FFDRawOreCompat.rawStack("iron");
            if (tatara == null || rawIron.func_190926_b() || OreDictionary.getOres((String)"toolForginghammer").isEmpty()) {
                return;
            }
            if (bambooCharcoal != null) {
                GameRegistry.addShapelessRecipe((ResourceLocation)new ResourceLocation("farmers_future_delight", "sakura_tatara_bamboo_charcoal"), (ResourceLocation)new ResourceLocation("farmers_future_delight"), (ItemStack)new ItemStack(tatara), (Ingredient[])new Ingredient[]{Ingredient.func_193369_a((ItemStack[])new ItemStack[]{rawIron}), Ingredient.func_193367_a((Item)bambooCharcoal), new OreIngredient("toolForginghammer")});
            }
            GameRegistry.addShapelessRecipe((ResourceLocation)new ResourceLocation("farmers_future_delight", "sakura_tatara_charcoal"), (ResourceLocation)new ResourceLocation("farmers_future_delight"), (ItemStack)new ItemStack(tatara), (Ingredient[])new Ingredient[]{Ingredient.func_193369_a((ItemStack[])new ItemStack[]{rawIron}), Ingredient.func_193369_a((ItemStack[])new ItemStack[]{new ItemStack(Blocks.field_150402_ci)}), new OreIngredient("toolForginghammer")});
        }
        catch (Throwable ignored) {
            LOGGER.debug("Sakura raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerGregTech() {
        try {
            Class<?> maps = Class.forName("gregtech.api.recipes.RecipeMaps");
            Object hammer = FFDRawOreCompat.staticField(maps, "FORGE_HAMMER_RECIPES");
            Object macerator = FFDRawOreCompat.staticField(maps, "MACERATOR_RECIPES");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) continue;
                String[] products = FFDRawOres.productOreNames(i);
                float[] chances = FFDRawOres.productChances(i);
                ItemStack primary = FFDRawOreCompat.oreStack("crushed" + FFDRawOres.capitalize(FFDRawOres.NAMES[i]), Math.max(1, (int)chances[0]));
                if (primary.func_190926_b()) continue;
                ItemStack input = new ItemStack(FFDItems.RAW_ORE_ITEMS[i]);
                FFDRawOreCompat.registerGregTechRecipe(hammer, input, primary, products, chances, false);
                FFDRawOreCompat.registerGregTechRecipe(macerator, input, primary, products, chances, true);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("GregTech raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerGregTechRecipe(Object map, ItemStack input, ItemStack output, String[] products, float[] chances, boolean byproducts) {
        Object builder = FFDRawOreCompat.invoke(map, "recipeBuilder", new Object[0]);
        if (builder == null) {
            return;
        }
        FFDRawOreCompat.invoke(builder, "inputs", new Object[]{new ItemStack[]{input}});
        FFDRawOreCompat.invoke(builder, "outputs", new Object[]{new ItemStack[]{output}});
        FFDRawOreCompat.invoke(builder, "duration", 400);
        if (FFDRawOreCompat.invoke(builder, "EUt", 2) == null) {
            FFDRawOreCompat.invoke(builder, "EUt", 2L);
        }
        if (byproducts) {
            Object maxOutputsValue = FFDRawOreCompat.invoke(map, "getMaxOutputs", new Object[0]);
            int remainingOutputs = maxOutputsValue instanceof Number ? Math.max(0, ((Number)maxOutputsValue).intValue() - 1) : 2;
            for (int i = 1; i < products.length && remainingOutputs > 0; ++i) {
                ItemStack secondary;
                if (!products[i].startsWith("dust") || (secondary = FFDRawOreCompat.oreStack(products[i], 1)).func_190926_b()) continue;
                float boost = chances[i] < 0.1f ? 0.015f : 0.085f;
                FFDRawOreCompat.invoke(builder, "chancedOutput", secondary, (int)(chances[i] * 10000.0f), (int)(boost * 10000.0f));
                --remainingOutputs;
            }
        }
        FFDRawOreCompat.invoke(builder, "buildAndRegister", new Object[0]);
    }

    private static void registerCroparia() {
        for (String name : FFDRawOres.NAMES) {
            if (!FFDItems.isRawOreMaterialEnabled(name)) continue;
            ItemStack fruit = FFDRawOreCompat.registryStack("croparia", "fruit_" + name);
            if (fruit.func_190926_b()) {
                fruit = FFDRawOreCompat.registryStack("croparia", "fruit_" + name.replace("inium", "inum"));
            }
            if (fruit.func_190926_b()) {
                fruit = FFDRawOreCompat.registryStack("croparia", "fruit_" + name.replace("ium", "e"));
            }
            if (fruit.func_190926_b()) {
                fruit = FFDRawOreCompat.oreStack("fruit" + FFDRawOres.capitalize(name), 1);
            }
            ItemStack output = FFDRawOreCompat.refinedStack(name);
            if (fruit.func_190926_b() || output.func_190926_b()) continue;
            output.func_190920_e(FFDConfig.cropariaRefinedOutputAmount);
            GameRegistry.addShapelessRecipe((ResourceLocation)new ResourceLocation("farmers_future_delight", "croparia_" + name + "_refining"), (ResourceLocation)new ResourceLocation("farmers_future_delight"), (ItemStack)output, (Ingredient[])new Ingredient[]{Ingredient.func_193369_a((ItemStack[])new ItemStack[]{fruit})});
        }
    }

    private static void registerMysticalAgriculture() {
        for (String name : FFDRawOres.NAMES) {
            if (!FFDItems.isRawOreMaterialEnabled(name)) continue;
            ItemStack essence = FFDRawOreCompat.registryStack("mysticalagriculture", name + "_essence");
            if (essence.func_190926_b()) {
                essence = FFDRawOreCompat.registryStack("mysticalagriculture", name.replace("inium", "inum") + "_essence");
            }
            if (essence.func_190926_b()) {
                essence = FFDRawOreCompat.registryStack("mysticalagradditions", name + "_essence");
            }
            if (essence.func_190926_b()) {
                essence = FFDRawOreCompat.registryStack("mysticalagradditions", name.replace("inium", "inum") + "_essence");
            }
            if (essence.func_190926_b()) {
                essence = FFDRawOreCompat.oreStack("essence" + FFDRawOres.capitalize(name), 1);
            }
            ItemStack output = FFDRawOreCompat.refinedStack(name);
            if (essence.func_190926_b() || output.func_190926_b()) continue;
            output.func_190920_e(FFDConfig.mysticalAgricultureRefinedOutputAmount);
            GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation("farmers_future_delight", "mystical_agriculture_" + name + "_refining"), (ResourceLocation)new ResourceLocation("farmers_future_delight"), (ItemStack)output, (Object[])new Object[]{"AAA", "A A", "AAA", Character.valueOf('A'), essence});
        }
    }

    private static void registerJer() {
        if (!FFDConfig.oresDropRawMaterials) {
            return;
        }
        try {
            Class<?> apiClass = Class.forName("jeresources.compatibility.JERAPI");
            Object api = FFDRawOreCompat.invokeStatic(apiClass, "getInstance", new Object[0]);
            Object registry = FFDRawOreCompat.invoke(api, "getWorldGenRegistry", new Object[0]);
            Class<?> lootDropClass = Class.forName("jeresources.api.drop.LootDrop");
            Class<?> conditionalClass = Class.forName("jeresources.api.conditionals.Conditional");
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                ItemStack raw;
                if ((!FFDRawOres.isCopper(FFDRawOres.NAMES[i]) ? !FFDItems.isRawOreEnabled() : !FFDItems.isCopperEnabled()) || (raw = FFDRawOreCompat.rawStack(FFDRawOres.NAMES[i])).func_190926_b()) continue;
                int baseMin = FFDRawOres.isCopper(FFDRawOres.NAMES[i]) ? 2 : FFDConfig.rawOreDropAmount;
                int baseMax = FFDRawOres.isCopper(FFDRawOres.NAMES[i]) ? 5 : FFDConfig.rawOreDropAmount;
                for (ItemStack ore : FFDRawOreCompat.matchingOres(FFDRawOres.NAMES[i])) {
                    int multiplier = FFDConfig.denseRawOreDrop && FFDRawOreCompat.isDenseOre(ore) ? FFDRawOreDropHooks.denseOreMultiplier(ore) : 1;
                    Object conditionals = Array.newInstance(conditionalClass, 0);
                    Object drop = FFDRawOreCompat.newInstance(lootDropClass, raw, baseMin * multiplier, baseMax * multiplier, conditionals);
                    if (drop == null) continue;
                    Object drops = Array.newInstance(lootDropClass, 1);
                    Array.set(drops, 0, drop);
                    FFDRawOreCompat.invoke(registry, "registerDrops", ore, drops);
                }
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Just Enough Resources raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomRawOreCompatibility() {
        if (FFDCustomRawOres.entries().isEmpty()) {
            return;
        }
        if (Loader.isModLoaded((String)"ic2")) {
            FFDRawOreCompat.registerCustomIc2();
        }
        if (Loader.isModLoaded((String)"mekanism")) {
            FFDRawOreCompat.registerCustomMekanism();
        }
        if (Loader.isModLoaded((String)"thermalexpansion")) {
            FFDRawOreCompat.registerCustomThermalExpansion();
        }
        if (Loader.isModLoaded((String)"tconstruct")) {
            FFDRawOreCompat.registerCustomTConstruct();
        }
        if (Loader.isModLoaded((String)"enderio")) {
            FFDRawOreCompat.registerCustomEnderIo();
        }
        if (Loader.isModLoaded((String)"thaumcraft")) {
            FFDRawOreCompat.registerCustomThaumcraft();
        }
        if (Loader.isModLoaded((String)"metallurgy")) {
            FFDRawOreCompat.registerCustomMetallurgy();
        }
        if (Loader.isModLoaded((String)"gregtech")) {
            FFDRawOreCompat.registerCustomGregTech();
        }
        if (Loader.isModLoaded((String)"galacticraftcore") || Loader.isModLoaded((String)"galacticraftplanets")) {
            FFDRawOreCompat.registerCustomGalacticraft();
        }
        if (Loader.isModLoaded((String)"advancedrocketry")) {
            FFDRawOreCompat.registerCustomAdvancedRocketry();
        }
        if (Loader.isModLoaded((String)"jer") || Loader.isModLoaded((String)"jeresources")) {
            FFDRawOreCompat.registerCustomJer();
        }
    }

    private static void registerCustomIc2() {
        try {
            Class<?> recipesClass = Class.forName("ic2.api.recipe.Recipes");
            Object macerator = FFDRawOreCompat.staticField(recipesClass, "macerator");
            Object inputFactory = FFDRawOreCompat.staticField(recipesClass, "inputFactory");
            if (macerator == null || inputFactory == null) {
                return;
            }
            String prefix = Loader.isModLoaded((String)"ic2-classic-spmod") && !Loader.isModLoaded((String)"ic2c_extras") ? "dust" : "crushed";
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack raw = entry.rawStack();
                ItemStack output = FFDRawOreCompat.oreStack(prefix + entry.refinedSuffix(), FFDConfig.maceratorRawOutputAmount);
                if (raw.func_190926_b() || output.func_190926_b()) continue;
                FFDRawOreCompat.addIc2Recipe(macerator, FFDRawOreCompat.invoke(inputFactory, "forStack", raw), output);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("IC2 custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomMekanism() {
        try {
            Class<?> handler = Class.forName("mekanism.common.recipe.RecipeHandler");
            Object hydrogenChloride = null;
            try {
                hydrogenChloride = FFDRawOreCompat.invokeStatic(Class.forName("mekanism.api.gas.GasRegistry"), "getGas", "hydrogenchloride");
            }
            catch (Throwable ignored) {
                hydrogenChloride = null;
            }
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack raw = entry.rawStack();
                if (raw.func_190926_b()) continue;
                String suffix = entry.refinedSuffix();
                ItemStack dust = FFDRawOreCompat.oreStack("dust" + suffix, FFDConfig.enrichmentOutputAmount);
                ItemStack clump = FFDRawOreCompat.oreStack("clump" + suffix, FFDConfig.purificationOutputAmount);
                ItemStack shard = FFDRawOreCompat.oreStack("shard" + suffix, FFDConfig.chemicalInjectionChamberOutputAmount);
                if (!dust.func_190926_b()) {
                    FFDRawOreCompat.invokeStatic(handler, "addEnrichmentChamberRecipe", raw, dust);
                }
                if (!clump.func_190926_b()) {
                    FFDRawOreCompat.invokeStatic(handler, "addPurificationChamberRecipe", raw, clump);
                }
                if (shard.func_190926_b() || hydrogenChloride == null) continue;
                FFDRawOreCompat.invokeStatic(handler, "addChemicalInjectionChamberRecipe", raw, hydrogenChloride, shard);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Mekanism custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomThermalExpansion() {
        try {
            Class<?> pulverizer = Class.forName("cofh.thermalexpansion.util.managers.machine.PulverizerManager");
            Class<?> crucible = Class.forName("cofh.thermalexpansion.util.managers.machine.CrucibleManager");
            Class<?> smelter = Class.forName("cofh.thermalexpansion.util.managers.machine.SmelterManager");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack block;
                Fluid fluid;
                ItemStack refined;
                ItemStack raw = entry.rawStack();
                if (raw.func_190926_b()) continue;
                ItemStack dust = FFDRawOreCompat.oreStack("dust" + entry.refinedSuffix(), FFDConfig.pulverizerOutputAmount);
                if (!dust.func_190926_b() && !FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(pulverizer, "recipeExists", raw))) {
                    FFDRawOreCompat.invokeStatic(pulverizer, "addRecipe", 4000, raw, dust, ItemStack.field_190927_a, 0);
                }
                if (!(refined = entry.resolveSmeltResult()).func_190926_b()) {
                    for (ItemStack sand : OreDictionary.getOres((String)"sand")) {
                        ItemStack output = refined.func_77946_l();
                        output.func_190920_e(FFDConfig.inductionSmelterSandOutputAmount);
                        if (FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(smelter, "recipeExists", raw, sand))) continue;
                        FFDRawOreCompat.invokeStatic(smelter, "addRecipe", 4000, raw, sand, output, FFDRawOreCompat.oreStack("itemSlagRich", 1), 20);
                    }
                }
                if ((fluid = FFDRawOreCompat.customFluidFor(entry)) == null) continue;
                if (!FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(crucible, "recipeExists", raw))) {
                    FFDRawOreCompat.invokeStatic(crucible, "addRecipe", 16000, raw, new FluidStack(fluid, (int)(FFDConfig.magmaCrucibleOutputMultiple * 288.0f)));
                }
                if ((block = entry.blockStack()).func_190926_b() || FFDRawOreCompat.isTrue(FFDRawOreCompat.invokeStatic(crucible, "recipeExists", block))) continue;
                FFDRawOreCompat.invokeStatic(crucible, "addRecipe", 16000, block, new FluidStack(fluid, (int)(FFDConfig.magmaCrucibleOutputMultiple * 2592.0f)));
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Thermal Expansion custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomTConstruct() {
        try {
            Class<?> registry = Class.forName("slimeknights.tconstruct.library.TinkerRegistry");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                Fluid fluid = FFDRawOreCompat.tconstructFluidFor(registry, entry);
                if (fluid == null) continue;
                FFDRawOreCompat.registerTinkerMelting(registry, entry.rawStack(), fluid, (int)(FFDConfig.fluidMultiple * 288.0f));
                FFDRawOreCompat.registerTinkerMelting(registry, entry.blockStack(), fluid, (int)(FFDConfig.fluidMultiple * 2592.0f));
                FFDRawOreCompat.registerTinkerMelting(registry, entry.resolveSmeltResult(), fluid, 144);
                FFDRawOreCompat.registerTinkerMelting(registry, entry.resolveRefinedBlock(), fluid, 1296);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Tinkers' Construct custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static Fluid tconstructFluidFor(Class<?> registry, FFDCustomRawOres.Entry entry) {
        Fluid sourceFluid = null;
        boolean found = false;
        for (ItemStack source : entry.sourceStacks()) {
            Fluid candidate = FFDRawOreCompat.tconstructMeltingFluid(registry, source);
            if (candidate == null) {
                sourceFluid = null;
                found = false;
                break;
            }
            if (sourceFluid != null && sourceFluid != candidate) {
                return null;
            }
            sourceFluid = candidate;
            found = true;
        }
        if (found) {
            return sourceFluid;
        }
        Fluid fluid = FFDRawOreCompat.tconstructMeltingFluid(registry, entry.resolveSmeltResult());
        if (fluid != null) {
            return fluid;
        }
        return FFDRawOreCompat.customFluidFor(entry);
    }

    private static Fluid tconstructMeltingFluid(Class<?> registry, ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return null;
        }
        try {
            Object recipe = FFDRawOreCompat.invokeStatic(registry, "getMelting", stack);
            Object result = FFDRawOreCompat.invoke(recipe, "getResult", new Object[0]);
            return result instanceof FluidStack ? ((FluidStack)result).getFluid() : null;
        }
        catch (Throwable ignored) {
            return null;
        }
    }

    private static void registerCustomEnderIo() {
        try {
            Class<?> managerClass = Class.forName("crazypants.enderio.base.recipe.sagmill.SagMillRecipeManager");
            Class<?> inputClass = Class.forName("crazypants.enderio.base.recipe.RecipeInput");
            Class<?> outputClass = Class.forName("crazypants.enderio.base.recipe.RecipeOutput");
            Class<?> recipeClass = Class.forName("crazypants.enderio.base.recipe.Recipe");
            Class<?> bonusClass = Class.forName("crazypants.enderio.base.recipe.RecipeBonusType");
            Object bonus = FFDRawOreCompat.enumValue(bonusClass, "MULTIPLY_OUTPUT");
            Object level = null;
            Class<?> levelClass = null;
            try {
                levelClass = Class.forName("crazypants.enderio.base.recipe.RecipeLevel");
                level = FFDRawOreCompat.enumValue(levelClass, "IGNORE");
            }
            catch (Throwable ignored) {
                levelClass = null;
            }
            Object manager = FFDRawOreCompat.invokeStatic(managerClass, "getInstance", new Object[0]);
            if (manager == null || bonus == null) {
                return;
            }
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                Object output;
                ItemStack raw = entry.rawStack();
                ItemStack dust = FFDRawOreCompat.oreStack("dust" + entry.refinedSuffix(), FFDConfig.pulverizerOutputAmount);
                Object input = raw.func_190926_b() ? null : FFDRawOreCompat.newInstance(inputClass, raw);
                Object object = output = dust.func_190926_b() ? null : FFDRawOreCompat.newInstance(outputClass, dust, Float.valueOf(1.0f));
                if (input == null || output == null) continue;
                Object outputs = Array.newInstance(outputClass, 1);
                Array.set(outputs, 0, output);
                Object recipe = levelClass == null ? FFDRawOreCompat.newInstance(recipeClass, input, 2000, bonus, outputs) : FFDRawOreCompat.newInstance(recipeClass, input, 2000, bonus, level, outputs);
                if (recipe == null) continue;
                FFDRawOreCompat.invoke(manager, "addRecipe", recipe);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Ender IO custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomThaumcraft() {
        try {
            Class<?> api = Class.forName("thaumcraft.api.ThaumcraftApi");
            Class<?> aspectHelper = Class.forName("thaumcraft.api.aspects.AspectHelper");
            Class<?> aspectList = Class.forName("thaumcraft.api.aspects.AspectList");
            Class<?> aspect = Class.forName("thaumcraft.api.aspects.Aspect");
            Class<?> crucible = Class.forName("thaumcraft.api.crafting.CrucibleRecipe");
            Object metal = FFDRawOreCompat.staticField(aspect, "METAL");
            Object order = FFDRawOreCompat.staticField(aspect, "ORDER");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                FFDRawOreCompat.registerThaumcraftAspect(api, aspectHelper, entry.rawOreName(), entry.resolveSmeltResult());
                FFDRawOreCompat.registerThaumcraftAspect(api, aspectHelper, entry.rawBlockOreName(), entry.resolveRefinedBlock());
                ItemStack cluster = FFDRawOreCompat.oreStack("cluster" + entry.refinedSuffix(), 1);
                if (cluster.func_190926_b()) continue;
                Object aspects = FFDRawOreCompat.newInstance(aspectList, new Object[0]);
                FFDRawOreCompat.invoke(aspects, "merge", metal, 5);
                FFDRawOreCompat.invoke(aspects, "merge", order, 5);
                Object recipe = FFDRawOreCompat.newInstance(crucible, "METALPURIFICATION", cluster, entry.rawOreName(), aspects);
                if (recipe == null) continue;
                FFDRawOreCompat.invokeStatic(api, "addCrucibleRecipe", new ResourceLocation("farmers_future_delight", "custom_raw_" + entry.material() + "_cluster"), recipe);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Thaumcraft custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomMetallurgy() {
        try {
            Class<?> recipes = Class.forName("it.hurts.metallurgy_reforged.recipe.CrusherRecipes");
            Object manager = FFDRawOreCompat.invokeStatic(recipes, "getInstance", new Object[0]);
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack raw = entry.rawStack();
                ItemStack dust = FFDRawOreCompat.oreStack("dust" + entry.refinedSuffix(), FFDConfig.metallurgyCrusherOutputAmount);
                if (raw.func_190926_b() || dust.func_190926_b()) continue;
                FFDRawOreCompat.invoke(manager, "addCrushingRecipe", raw, dust, Float.valueOf(1.0f));
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Metallurgy custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomGregTech() {
        try {
            Class<?> maps = Class.forName("gregtech.api.recipes.RecipeMaps");
            Object hammer = FFDRawOreCompat.staticField(maps, "FORGE_HAMMER_RECIPES");
            Object macerator = FFDRawOreCompat.staticField(maps, "MACERATOR_RECIPES");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack raw = entry.rawStack();
                ItemStack crushed = FFDRawOreCompat.oreStack("crushed" + entry.refinedSuffix(), 2);
                if (raw.func_190926_b() || crushed.func_190926_b()) continue;
                String[] products = new String[]{"dust" + entry.refinedSuffix()};
                float[] chances = new float[]{2.0f};
                FFDRawOreCompat.registerGregTechRecipe(hammer, raw, crushed, products, chances, false);
                FFDRawOreCompat.registerGregTechRecipe(macerator, raw, crushed, products, chances, true);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("GregTech custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomGalacticraft() {
        try {
            Class<?> compressor = Class.forName("micdoodle8.mods.galacticraft.api.recipe.CompressorRecipes");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack refined = entry.resolveSmeltResult();
                ItemStack compressed = FFDRawOreCompat.oreStack("compressed" + entry.refinedSuffix(), FFDConfig.galacticraftCompressedOutputAmount);
                if (refined.func_190926_b() || compressed.func_190926_b()) continue;
                FFDRawOreCompat.invokeStatic(compressor, "addRecipe", compressed, new Object[]{"XX", Character.valueOf('X'), refined});
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Galacticraft custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomAdvancedRocketry() {
        try {
            Class<?> recipes = Class.forName("zmaster587.libVulpes.recipe.RecipesMachine");
            Object manager = FFDRawOreCompat.invokeStatic(recipes, "getInstance", new Object[0]);
            Class<?> rolling = Class.forName("zmaster587.advancedRocketry.tile.multiblock.machine.TileRollingMachine");
            Class<?> press = Class.forName("zmaster587.advancedRocketry.block.BlockSmallPlatePress");
            Class<?> lathe = Class.forName("zmaster587.advancedRocketry.tile.multiblock.machine.TileLathe");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack refined = entry.resolveSmeltResult();
                ItemStack refinedBlock = entry.resolveRefinedBlock();
                ItemStack plate = FFDRawOreCompat.oreStack("plate" + entry.refinedSuffix(), FFDConfig.rollingMachinePlateOutputAmount);
                ItemStack pressedPlate = plate.func_77946_l();
                if (!pressedPlate.func_190926_b()) {
                    pressedPlate.func_190920_e(FFDConfig.smallPlatePressOutputAmount);
                }
                ItemStack rod = FFDRawOreCompat.oreStack("stick" + entry.refinedSuffix(), FFDConfig.latheRodOutputAmount);
                FFDRawOreCompat.addLibVulpesRecipe(manager, rolling, plate, refined, true, 300, 20);
                FFDRawOreCompat.addLibVulpesRecipe(manager, press, pressedPlate, refinedBlock, false, 0, 0);
                FFDRawOreCompat.addLibVulpesRecipe(manager, lathe, rod, refined, false, 300, 20);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Advanced Rocketry custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static void registerCustomJer() {
        if (!FFDConfig.oresDropRawMaterials) {
            return;
        }
        try {
            Class<?> apiClass = Class.forName("jeresources.compatibility.JERAPI");
            Object api = FFDRawOreCompat.invokeStatic(apiClass, "getInstance", new Object[0]);
            Object registry = FFDRawOreCompat.invoke(api, "getWorldGenRegistry", new Object[0]);
            Class<?> lootDropClass = Class.forName("jeresources.api.drop.LootDrop");
            Class<?> conditionalClass = Class.forName("jeresources.api.conditionals.Conditional");
            for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
                ItemStack raw = entry.rawStack();
                if (raw.func_190926_b()) continue;
                for (ItemStack ore : entry.sourceStacks()) {
                    int multiplier = FFDConfig.denseRawOreDrop && FFDRawOreCompat.isDenseOre(ore) ? FFDRawOreDropHooks.denseOreMultiplier(ore) : 1;
                    Object conditionals = Array.newInstance(conditionalClass, 0);
                    Object drop = FFDRawOreCompat.newInstance(lootDropClass, raw, FFDConfig.rawOreDropAmount * multiplier, FFDConfig.rawOreDropAmount * multiplier, conditionals);
                    if (drop == null) continue;
                    Object drops = Array.newInstance(lootDropClass, 1);
                    Array.set(drops, 0, drop);
                    FFDRawOreCompat.invoke(registry, "registerDrops", ore, drops);
                }
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Just Enough Resources custom raw-ore compatibility was unavailable", ignored);
        }
    }

    private static Fluid customFluidFor(FFDCustomRawOres.Entry entry) {
        String[] names;
        String material = entry.material();
        String suffix = entry.refinedSuffix().toLowerCase(Locale.ROOT);
        for (String name : names = new String[]{material, suffix, "molten_" + material, "molten_" + suffix, "molten" + material, "molten" + suffix}) {
            Fluid fluid = FluidRegistry.getFluid((String)name);
            if (fluid == null) continue;
            return fluid;
        }
        return null;
    }

    private static ItemStack oreStack(String name, int amount) {
        ItemStack stack = FFDCompat.firstOreDictionaryStack(name);
        if (!stack.func_190926_b()) {
            stack.func_190920_e(amount);
        }
        return stack;
    }

    private static ItemStack rawStack(String name) {
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            if (!name.equals(FFDRawOres.NAMES[i])) continue;
            return FFDItems.effectiveStack(FFDItems.RAW_ORE_ITEMS[i]);
        }
        return ItemStack.field_190927_a;
    }

    private static ItemStack registryStack(String namespace, String path) {
        return FFDRawOreCompat.registryStack(namespace, path, 1, 0);
    }

    private static ItemStack registryStack(String namespace, String path, int amount, int metadata) {
        Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(namespace, path));
        return item == null ? ItemStack.field_190927_a : new ItemStack(item, amount, metadata);
    }

    private static ItemStack copyStack(Object value, int amount) {
        if (!(value instanceof ItemStack) || ((ItemStack)value).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = ((ItemStack)value).func_77946_l();
        stack.func_190920_e(amount);
        return stack;
    }

    private static List<ItemStack> matchingOres(String name) {
        ArrayList<ItemStack> ores = new ArrayList<ItemStack>();
        for (String refined : FFDRawOres.refinedOreNames(name)) {
            String suffix = refined.startsWith("ingot") ? refined.substring("ingot".length()) : FFDRawOres.capitalize(name);
            ores.addAll((Collection<ItemStack>)OreDictionary.getOres((String)("ore" + suffix)));
            ores.addAll((Collection<ItemStack>)OreDictionary.getOres((String)("ore" + suffix + "Dense")));
        }
        return ores;
    }

    private static boolean isDenseOre(ItemStack stack) {
        for (int oreId : OreDictionary.getOreIDs((ItemStack)stack)) {
            if (!OreDictionary.getOreName((int)oreId).endsWith("Dense")) continue;
            return true;
        }
        return false;
    }

    private static ItemStack refinedStack(String name) {
        if ("iron".equals(name)) {
            return new ItemStack(Items.field_151042_j);
        }
        if ("gold".equals(name)) {
            return new ItemStack(Items.field_151043_k);
        }
        if ("copper".equals(name)) {
            return FFDItems.effectiveStack(FFDItems.COPPER_INGOT);
        }
        for (String oreName : FFDRawOres.refinedOreNames(name)) {
            ItemStack stack = FFDCompat.firstOreDictionaryStack(oreName);
            if (stack.func_190926_b()) continue;
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    private static ItemStack refinedBlockStack(String name) {
        if ("iron".equals(name)) {
            return new ItemStack(Blocks.field_150339_S);
        }
        if ("gold".equals(name)) {
            return new ItemStack(Blocks.field_150340_R);
        }
        if ("copper".equals(name)) {
            return FFDItems.effectiveStack(FFDItems.COPPER_BLOCK);
        }
        for (String refined : FFDRawOres.refinedOreNames(name)) {
            String suffix = refined.startsWith("ingot") ? refined.substring("ingot".length()) : FFDRawOres.capitalize(name);
            ItemStack stack = FFDCompat.firstOreDictionaryStack("block" + suffix);
            if (stack.func_190926_b()) continue;
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    private static Fluid fluidFor(String name) {
        for (String candidate : FFDRawOres.fluidNames(name)) {
            Fluid fluid = FluidRegistry.getFluid((String)candidate);
            if (fluid == null) continue;
            return fluid;
        }
        return null;
    }

    private static Object staticField(Class<?> type, String name) throws ReflectiveOperationException {
        Field field = type.getField(name);
        return field.get(null);
    }

    private static Object newInstance(Class<?> type, Object ... args) {
        for (Constructor<?> constructor : type.getConstructors()) {
            if (constructor.getParameterTypes().length != args.length || !FFDRawOreCompat.matches(constructor.getParameterTypes(), args)) continue;
            try {
                return constructor.newInstance(args);
            }
            catch (ReflectiveOperationException ignored) {
                return null;
            }
        }
        return null;
    }

    private static Object enumValue(Class<?> type, String name) {
        if (!type.isEnum()) {
            return null;
        }
        for (Object value : type.getEnumConstants()) {
            if (!name.equals(String.valueOf(value))) continue;
            return value;
        }
        return null;
    }

    private static boolean isTrue(Object value) {
        return Boolean.TRUE.equals(value);
    }

    private static Object invokeStatic(Class<?> type, String name, Object ... args) {
        for (Method method : type.getMethods()) {
            if (!Modifier.isStatic(method.getModifiers()) || !method.getName().equals(name) || method.getParameterTypes().length != args.length || !FFDRawOreCompat.matches(method.getParameterTypes(), args)) continue;
            try {
                return method.invoke(null, args);
            }
            catch (ReflectiveOperationException ignored) {
                return null;
            }
        }
        return null;
    }

    private static Object invoke(Object target, String name, Object ... args) {
        if (target == null) {
            return null;
        }
        for (Method method : target.getClass().getMethods()) {
            if (!method.getName().equals(name) || method.getParameterTypes().length != args.length || !FFDRawOreCompat.matches(method.getParameterTypes(), args)) continue;
            try {
                return method.invoke(target, args);
            }
            catch (ReflectiveOperationException ignored) {
                return null;
            }
        }
        return null;
    }

    private static boolean matches(Class<?>[] parameterTypes, Object[] args) {
        for (int i = 0; i < parameterTypes.length; ++i) {
            if (args[i] == null || !(parameterTypes[i].isPrimitive() ? !FFDRawOreCompat.primitiveWrapper(parameterTypes[i]).isInstance(args[i]) : !parameterTypes[i].isInstance(args[i]))) continue;
            return false;
        }
        return true;
    }

    private static Class<?> primitiveWrapper(Class<?> primitive) {
        if (primitive == Integer.TYPE) {
            return Integer.class;
        }
        if (primitive == Boolean.TYPE) {
            return Boolean.class;
        }
        if (primitive == Float.TYPE) {
            return Float.class;
        }
        if (primitive == Double.TYPE) {
            return Double.class;
        }
        if (primitive == Long.TYPE) {
            return Long.class;
        }
        if (primitive == Short.TYPE) {
            return Short.class;
        }
        if (primitive == Byte.TYPE) {
            return Byte.class;
        }
        if (primitive == Character.TYPE) {
            return Character.class;
        }
        return primitive;
    }
}

