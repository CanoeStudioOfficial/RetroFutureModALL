/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.api;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

public final class ArmorTrims {
    private static final String TAG = "Trim";
    private static final Map<Item, Armor> ARMOR = new LinkedHashMap<Item, Armor>();
    private static final Map<ResourceLocation, Material> MATERIALS = new LinkedHashMap<ResourceLocation, Material>();

    private ArmorTrims() {
    }

    public static void registerArmor(Item item, EntityEquipmentSlot slot, @Nullable ResourceLocation material) {
        Objects.requireNonNull(item, "item");
        if (slot.func_188453_a() != EntityEquipmentSlot.Type.ARMOR) {
            throw new IllegalArgumentException("Trim requires an armor slot");
        }
        ARMOR.put(item, new Armor(slot, material));
    }

    public static void registerMaterial(ResourceLocation id, Ingredient input, String translationKey, int color, ResourceLocation palette, @Nullable ResourceLocation matchingArmorPalette) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(translationKey, "translationKey");
        Objects.requireNonNull(palette, "palette");
        if (input == Ingredient.field_193370_a || color < 0 || color > 0xFFFFFF) {
            throw new IllegalArgumentException("Invalid trim material " + id);
        }
        if (MATERIALS.putIfAbsent(id, new Material(id, input, translationKey, color, palette, matchingArmorPalette)) != null) {
            throw new IllegalArgumentException("Duplicate trim material " + id);
        }
    }

    @Nullable
    public static Armor getArmor(@Nullable ItemStack stack) {
        return stack == null || stack.func_190926_b() ? null : ARMOR.get(stack.func_77973_b());
    }

    @Nullable
    public static Material getMaterial(ResourceLocation id) {
        return MATERIALS.get(id);
    }

    @Nullable
    public static Material findMaterial(@Nullable ItemStack stack) {
        if (stack != null && !stack.func_190926_b()) {
            for (Material material : MATERIALS.values()) {
                if (!material.input.apply(stack)) continue;
                return material;
            }
        }
        return null;
    }

    public static List<Material> getMaterials() {
        return Collections.unmodifiableList(new ArrayList<Material>(MATERIALS.values()));
    }

    public static List<Item> getArmorItems() {
        return Collections.unmodifiableList(new ArrayList<Item>(ARMOR.keySet()));
    }

    @Nullable
    public static Trim getTrim(ItemStack stack) {
        NBTTagCompound tag = stack.func_179543_a(TAG);
        if (tag == null || !tag.func_150297_b("pattern", 8) || !tag.func_150297_b("material", 8)) {
            return null;
        }
        String pattern = tag.func_74779_i("pattern");
        String material = tag.func_74779_i("material");
        if (pattern.isEmpty() || material.isEmpty()) {
            return null;
        }
        return new Trim(new ResourceLocation(pattern), new ResourceLocation(material));
    }

    public static ItemStack apply(ItemStack stack, ResourceLocation pattern, ResourceLocation material) {
        if (ArmorTrims.getArmor(stack) == null || ArmorTrims.getMaterial(material) == null) {
            return ItemStack.field_190927_a;
        }
        Objects.requireNonNull(pattern, "pattern");
        Trim previous = ArmorTrims.getTrim(stack);
        if (previous != null && previous.pattern.equals((Object)pattern) && previous.material.equals((Object)material)) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = stack.func_77946_l();
        result.func_190920_e(1);
        NBTTagCompound trim = new NBTTagCompound();
        trim.func_74778_a("pattern", pattern.toString());
        trim.func_74778_a("material", material.toString());
        result.func_77983_a(TAG, (NBTBase)trim);
        return result;
    }

    public static final class Trim {
        public final ResourceLocation pattern;
        public final ResourceLocation material;

        private Trim(ResourceLocation pattern, ResourceLocation material) {
            this.pattern = pattern;
            this.material = material;
        }
    }

    public static final class Material {
        public final ResourceLocation id;
        public final Ingredient input;
        public final String translationKey;
        public final int color;
        public final ResourceLocation palette;
        @Nullable
        public final ResourceLocation matchingArmorPalette;

        private Material(ResourceLocation id, Ingredient input, String translationKey, int color, ResourceLocation palette, @Nullable ResourceLocation matchingArmorPalette) {
            this.id = id;
            this.input = input;
            this.translationKey = translationKey;
            this.color = color;
            this.palette = palette;
            this.matchingArmorPalette = matchingArmorPalette;
        }

        public ResourceLocation paletteFor(Armor armor) {
            return this.matchingArmorPalette != null && this.id.equals((Object)armor.material) ? this.matchingArmorPalette : this.palette;
        }
    }

    public static final class Armor {
        public final EntityEquipmentSlot slot;
        @Nullable
        public final ResourceLocation material;

        private Armor(EntityEquipmentSlot slot, @Nullable ResourceLocation material) {
            this.slot = slot;
            this.material = material;
        }
    }
}

