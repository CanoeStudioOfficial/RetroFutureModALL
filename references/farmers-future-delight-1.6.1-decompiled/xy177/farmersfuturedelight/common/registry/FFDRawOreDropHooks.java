/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.oredict.OreDictionary
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.oredict.OreDictionary;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class FFDRawOreDropHooks {
    private static final Random RANDOM = new Random();

    private FFDRawOreDropHooks() {
    }

    public static NonNullList<ItemStack> convertMachineDrops(NonNullList<ItemStack> drops, int fortune) {
        if (!FFDConfig.oresDropRawMaterials) {
            return drops;
        }
        NonNullList converted = NonNullList.func_191196_a();
        for (ItemStack drop : drops) {
            int amount;
            ItemStack raw;
            FFDCustomRawOres.Entry custom = FFDCustomRawOres.findSource(drop);
            if (custom != null && !(raw = custom.rawStack()).func_190926_b()) {
                int amount2 = FFDConfig.rawOreDropAmount;
                if (FFDConfig.denseRawOreDrop && FFDRawOreDropHooks.isDenseOre(drop)) {
                    amount2 *= FFDRawOreDropHooks.denseOreMultiplier(drop);
                }
                if (fortune > 0) {
                    int multiplier = RANDOM.nextInt(fortune + 2) - 1;
                    amount2 *= Math.max(0, multiplier) + 1;
                }
                raw.func_190920_e(amount2);
                converted.add((Object)raw);
                continue;
            }
            int index = FFDRawOreDropHooks.rawOreIndex(drop);
            if (index < 0) {
                converted.add((Object)drop);
                continue;
            }
            if (!FFDItems.isRawOreMaterialEnabled(FFDRawOres.NAMES[index])) {
                converted.add((Object)drop);
                continue;
            }
            ItemStack raw2 = FFDItems.effectiveStack(FFDItems.RAW_ORE_ITEMS[index]);
            if (raw2.func_190926_b()) {
                converted.add((Object)drop);
                continue;
            }
            int n = amount = FFDRawOres.isCopper(FFDRawOres.NAMES[index]) ? 2 + RANDOM.nextInt(4) : FFDConfig.rawOreDropAmount;
            if (FFDConfig.denseRawOreDrop && FFDRawOreDropHooks.isDenseOre(drop)) {
                amount *= FFDRawOreDropHooks.denseOreMultiplier(drop);
            }
            if (fortune > 0) {
                int multiplier = RANDOM.nextInt(fortune + 2) - 1;
                amount *= Math.max(0, multiplier) + 1;
            }
            raw2.func_190920_e(amount);
            converted.add((Object)raw2);
        }
        return converted;
    }

    private static int rawOreIndex(ItemStack stack) {
        if (stack.func_190926_b()) {
            return -1;
        }
        for (int oreId : OreDictionary.getOreIDs((ItemStack)stack)) {
            String oreName = OreDictionary.getOreName((int)oreId);
            String normalized = oreName.endsWith("Dense") ? oreName.substring(0, oreName.length() - "Dense".length()) : oreName;
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                for (String refined : FFDRawOres.refinedOreNames(FFDRawOres.NAMES[i])) {
                    String suffix;
                    String string = suffix = refined.startsWith("ingot") ? refined.substring("ingot".length()) : FFDRawOres.capitalize(FFDRawOres.NAMES[i]);
                    if (!("ore" + suffix).equals(normalized)) continue;
                    return i;
                }
            }
        }
        return -1;
    }

    private static boolean isDenseOre(ItemStack stack) {
        for (int oreId : OreDictionary.getOreIDs((ItemStack)stack)) {
            if (!OreDictionary.getOreName((int)oreId).endsWith("Dense")) continue;
            return true;
        }
        return false;
    }

    public static int denseOreMultiplier(ItemStack stack) {
        if (FFDRawOreDropHooks.isOsvDenseOre(stack)) {
            return Math.max(1, FFDConfig.osvDenseRawOreMultiplier);
        }
        return FFDRawOreDropHooks.denseOreMultiplier();
    }

    private static int denseOreMultiplier() {
        if (!Loader.isModLoaded((String)"densemetals")) {
            return 2;
        }
        try {
            Class<?> config = Class.forName("com.mcmoddev.densemetals.DenseMetalsConfig");
            return Math.max(1, config.getField("denseOreValue").getInt(null));
        }
        catch (Throwable ignored) {
            return 2;
        }
    }

    private static boolean isOsvDenseOre(ItemStack stack) {
        if (stack == null || stack.func_190926_b() || !FFDRawOreDropHooks.isDenseOre(stack)) {
            return false;
        }
        ResourceLocation registryName = stack.func_77973_b().getRegistryName();
        return registryName != null && "osv".equals(registryName.func_110624_b());
    }
}

