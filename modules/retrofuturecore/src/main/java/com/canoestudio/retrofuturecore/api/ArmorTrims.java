package com.canoestudio.retrofuturecore.api;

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
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

public final class ArmorTrims {
    private static final String TAG = "Trim";
    private static final Map<Item, Armor> ARMOR = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Material> MATERIALS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, String> PATTERNS = new LinkedHashMap<>();
    private static final Map<Item, Template> TEMPLATES = new LinkedHashMap<>();

    private ArmorTrims() {
    }

    public static void registerArmor(Item item, EntityEquipmentSlot slot,
                                     @Nullable ResourceLocation material) {
        Objects.requireNonNull(item, "item");
        if (slot.getSlotType() != EntityEquipmentSlot.Type.ARMOR) {
            throw new IllegalArgumentException("Trim requires an armor slot");
        }
        ARMOR.put(item, new Armor(slot, material));
    }

    public static void registerPattern(ResourceLocation pattern) {
        registerPattern(pattern, null);
    }

    public static void registerPattern(ResourceLocation pattern,
                                       @Nullable String translationKey) {
        PATTERNS.put(Objects.requireNonNull(pattern, "pattern"), translationKey);
    }

    public static boolean hasPattern(ResourceLocation pattern) {
        return PATTERNS.containsKey(pattern);
    }

    public static void registerTemplate(Item item, ResourceLocation pattern,
                                        String sourceTranslationKey) {
        Objects.requireNonNull(item, "item");
        Objects.requireNonNull(pattern, "pattern");
        Objects.requireNonNull(sourceTranslationKey, "sourceTranslationKey");
        if (!PATTERNS.containsKey(pattern)) {
            throw new IllegalArgumentException("Unknown trim pattern " + pattern);
        }
        TEMPLATES.put(item, new Template(item, pattern, sourceTranslationKey));
    }

    @Nullable
    public static Template findTemplate(@Nullable ItemStack stack) {
        return stack == null || stack.isEmpty() ? null
                : TEMPLATES.get(stack.getItem());
    }

    public static List<Template> getTemplates() {
        return Collections.unmodifiableList(new ArrayList<>(TEMPLATES.values()));
    }

    @Nullable
    public static String getPatternTranslationKey(ResourceLocation pattern) {
        return PATTERNS.get(pattern);
    }

    public static void registerMaterial(ResourceLocation id, Ingredient input,
                                        String translationKey, int color,
                                        ResourceLocation palette,
                                        @Nullable ResourceLocation matchingArmorPalette) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(translationKey, "translationKey");
        Objects.requireNonNull(palette, "palette");
        if (input == Ingredient.EMPTY || color < 0 || color > 0xFFFFFF) {
            throw new IllegalArgumentException("Invalid trim material " + id);
        }
        if (MATERIALS.putIfAbsent(id, new Material(id, input, translationKey,
                color, palette, matchingArmorPalette)) != null) {
            throw new IllegalArgumentException("Duplicate trim material " + id);
        }
    }

    @Nullable
    public static Armor getArmor(@Nullable ItemStack stack) {
        return stack == null || stack.isEmpty() ? null : ARMOR.get(stack.getItem());
    }

    @Nullable
    public static Material getMaterial(ResourceLocation id) {
        return MATERIALS.get(id);
    }

    @Nullable
    public static Material findMaterial(@Nullable ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            for (Material material : MATERIALS.values()) {
                if (material.input.apply(stack)) {
                    return material;
                }
            }
        }
        return null;
    }

    public static List<Material> getMaterials() {
        return Collections.unmodifiableList(new ArrayList<>(MATERIALS.values()));
    }

    public static List<Item> getArmorItems() {
        return Collections.unmodifiableList(new ArrayList<>(ARMOR.keySet()));
    }

    @Nullable
    public static Trim getTrim(ItemStack stack) {
        NBTTagCompound tag = stack.getSubCompound(TAG);
        if (tag == null || !tag.hasKey("pattern", 8)
                || !tag.hasKey("material", 8)) {
            return null;
        }
        String pattern = tag.getString("pattern");
        String material = tag.getString("material");
        return pattern.isEmpty() || material.isEmpty()
                ? null : new Trim(new ResourceLocation(pattern),
                new ResourceLocation(material));
    }

    public static ItemStack apply(ItemStack stack, ResourceLocation pattern,
                                  ResourceLocation material) {
        if (getArmor(stack) == null || getMaterial(material) == null) {
            return ItemStack.EMPTY;
        }
        Trim previous = getTrim(stack);
        if (previous != null && previous.pattern.equals(pattern)
                && previous.material.equals(material)) {
            return ItemStack.EMPTY;
        }
        ItemStack result = stack.copy();
        result.setCount(1);
        NBTTagCompound trim = new NBTTagCompound();
        trim.setString("pattern", pattern.toString());
        trim.setString("material", material.toString());
        result.setTagInfo(TAG, trim);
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

    public static final class Template {
        public final Item item;
        public final ResourceLocation pattern;
        public final String sourceTranslationKey;

        private Template(Item item, ResourceLocation pattern,
                         String sourceTranslationKey) {
            this.item = item;
            this.pattern = pattern;
            this.sourceTranslationKey = sourceTranslationKey;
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

        private Material(ResourceLocation id, Ingredient input,
                         String translationKey, int color,
                         ResourceLocation palette,
                         @Nullable ResourceLocation matchingArmorPalette) {
            this.id = id;
            this.input = input;
            this.translationKey = translationKey;
            this.color = color;
            this.palette = palette;
            this.matchingArmorPalette = matchingArmorPalette;
        }

        public ResourceLocation paletteFor(Armor armor) {
            return matchingArmorPalette != null && id.equals(armor.material)
                    ? matchingArmorPalette : palette;
        }
    }

    public static final class Armor {
        public final EntityEquipmentSlot slot;
        @Nullable
        public final ResourceLocation material;

        private Armor(EntityEquipmentSlot slot,
                      @Nullable ResourceLocation material) {
            this.slot = slot;
            this.material = material;
        }
    }
}
