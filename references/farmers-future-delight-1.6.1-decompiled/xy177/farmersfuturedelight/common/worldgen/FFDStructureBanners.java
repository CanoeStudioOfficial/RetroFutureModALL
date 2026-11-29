/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.EnumRarity
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntityBanner
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 */
package xy177.farmersfuturedelight.common.worldgen;

import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;

public final class FFDStructureBanners {
    private static final String COMPONENTS = "farmers_future_delight:structure_components";
    private static final String NAME = "block.farmers_future_delight.ominous_banner";

    private FFDStructureBanners() {
    }

    private static NBTTagCompound components(ItemStack stack) {
        NBTTagCompound block = stack.func_179543_a("BlockEntityTag");
        return block == null ? new NBTTagCompound() : block.func_74775_l("ForgeData").func_74775_l(COMPONENTS);
    }

    private static boolean ominous(NBTTagCompound components) {
        return "block.minecraft.ominous_banner".equals(components.func_74775_l("minecraft:item_name").func_74779_i("translate"));
    }

    public static boolean isOminous(ItemStack stack) {
        return FFDStructureBanners.ominous(FFDStructureBanners.components(stack));
    }

    public static String itemName(String original, ItemStack stack) {
        return !stack.func_82837_s() && FFDStructureBanners.isOminous(stack) ? new TextComponentTranslation(NAME, new Object[0]).func_150260_c() : original;
    }

    public static EnumRarity rarity(EnumRarity original, ItemStack stack) {
        String rarity = FFDStructureBanners.components(stack).func_74779_i("minecraft:rarity");
        if ("uncommon".equals(rarity)) {
            return EnumRarity.UNCOMMON;
        }
        if ("rare".equals(rarity)) {
            return EnumRarity.RARE;
        }
        if ("epic".equals(rarity)) {
            return EnumRarity.EPIC;
        }
        if ("common".equals(rarity)) {
            return EnumRarity.COMMON;
        }
        return original;
    }

    public static ITextComponent blockName(ITextComponent original, TileEntityBanner banner) {
        return !banner.func_145818_k_() && FFDStructureBanners.ominous(banner.getTileData().func_74775_l(COMPONENTS)) ? new TextComponentTranslation(NAME, new Object[0]) : original;
    }

    public static ItemStack dropped(ItemStack stack, TileEntityBanner banner) {
        NBTTagCompound components = banner.getTileData().func_74775_l(COMPONENTS);
        if (!components.func_82582_d()) {
            NBTTagCompound block = stack.func_190925_c("BlockEntityTag");
            NBTTagCompound custom = block.func_74775_l("ForgeData");
            custom.func_74782_a(COMPONENTS, (NBTBase)components.func_74737_b());
            block.func_74782_a("ForgeData", (NBTBase)custom);
        }
        return stack;
    }

    public static void placed(TileEntityBanner banner, ItemStack stack) {
        NBTTagCompound components = FFDStructureBanners.components(stack);
        if (components.func_82582_d()) {
            banner.getTileData().func_82580_o(COMPONENTS);
        } else {
            banner.getTileData().func_74782_a(COMPONENTS, (NBTBase)components.func_74737_b());
        }
        banner.func_70296_d();
    }
}

