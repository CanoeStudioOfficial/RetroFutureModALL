/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.Enchantment$Rarity
 *  net.minecraft.enchantment.EnchantmentDamage
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.enchantment.EnumEnchantmentType
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.common.util.EnumHelper
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentDamage;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.enchantment.EnchantmentSoulSpeed;
import xy177.farmersfuturedelight.common.enchantment.EnchantmentSwiftSneak;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDEnchantments {
    private static final EnumEnchantmentType TRIDENT_TYPE = EnumHelper.addEnchantmentType((String)"ffd_trident", FFDEnchantments::isTridentItem);
    private static final EnumEnchantmentType CROSSBOW_TYPE = EnumHelper.addEnchantmentType((String)"ffd_crossbow", FFDEnchantments::isCrossbowItem);
    public static final Enchantment LOYALTY = new LoyaltyEnchantment();
    public static final Enchantment SOUL_SPEED = new EnchantmentSoulSpeed();
    public static final Enchantment SWIFT_SNEAK = new EnchantmentSwiftSneak();
    public static final Enchantment IMPALING = new ImpalingEnchantment();
    public static final Enchantment RIPTIDE = new RiptideEnchantment();
    public static final Enchantment CHANNELING = new ChannelingEnchantment();
    public static final Enchantment MULTISHOT = new CrossbowEnchantment(Enchantment.Rarity.RARE, "multishot", 1);
    public static final Enchantment PIERCING = new CrossbowEnchantment(Enchantment.Rarity.UNCOMMON, "piercing", 4);
    public static final Enchantment QUICK_CHARGE = new CrossbowEnchantment(Enchantment.Rarity.UNCOMMON, "quick_charge", 3);

    private FFDEnchantments() {
    }

    public static void register(IForgeRegistry<Enchantment> registry) {
        registry.register((IForgeRegistryEntry)SWIFT_SNEAK);
        if (FFDCompat.isLocalEnchantmentEnabled(FFDConfig.soulSpeedMode, FFDCompat.Feature.SOUL_SPEED, SOUL_SPEED, "soul_speed")) {
            registry.register((IForgeRegistryEntry)SOUL_SPEED);
        }
        if (FFDEnchantments.isLocalEnabled(LOYALTY, new String[0])) {
            registry.register((IForgeRegistryEntry)LOYALTY);
        }
        if (FFDEnchantments.isLocalEnabled(IMPALING, "is_watermob")) {
            registry.register((IForgeRegistryEntry)IMPALING);
        }
        if (FFDEnchantments.isLocalEnabled(RIPTIDE, new String[0])) {
            registry.register((IForgeRegistryEntry)RIPTIDE);
        }
        if (FFDEnchantments.isLocalEnabled(CHANNELING, new String[0])) {
            registry.register((IForgeRegistryEntry)CHANNELING);
        }
        if (FFDEnchantments.isLocalCrossbowEnabled(MULTISHOT)) {
            registry.register((IForgeRegistryEntry)MULTISHOT);
        }
        if (FFDEnchantments.isLocalCrossbowEnabled(PIERCING)) {
            registry.register((IForgeRegistryEntry)PIERCING);
        }
        if (FFDEnchantments.isLocalCrossbowEnabled(QUICK_CHARGE)) {
            registry.register((IForgeRegistryEntry)QUICK_CHARGE);
        }
    }

    private static boolean isLocalEnabled(Enchantment enchantment, String ... aliases) {
        return FFDCompat.isLocalEnchantmentEnabled(FFDConfig.tridentMode, FFDCompat.Feature.TRIDENT, enchantment, aliases);
    }

    private static boolean isLocalCrossbowEnabled(Enchantment enchantment) {
        return FFDCompat.isLocalEnchantmentEnabled(FFDConfig.crossbowMode, FFDCompat.Feature.CROSSBOW, enchantment, enchantment.getRegistryName().func_110623_a());
    }

    public static int getQuickCharge(ItemStack stack) {
        return FFDEnchantments.getCrossbowLevel(stack, QUICK_CHARGE, "quick_charge");
    }

    public static int getMultishot(ItemStack stack) {
        return FFDEnchantments.getCrossbowLevel(stack, MULTISHOT, "multishot");
    }

    public static int getPiercing(ItemStack stack) {
        return FFDEnchantments.getCrossbowLevel(stack, PIERCING, "piercing");
    }

    private static int getCrossbowLevel(ItemStack stack, Enchantment local, String path) {
        if (stack.func_190926_b()) {
            return 0;
        }
        int level = 0;
        for (Map.Entry entry : EnchantmentHelper.func_82781_a((ItemStack)stack).entrySet()) {
            ResourceLocation id;
            Enchantment enchantment = (Enchantment)entry.getKey();
            ResourceLocation resourceLocation = id = enchantment == null ? null : enchantment.getRegistryName();
            if (enchantment != local && (id == null || !path.equals(id.func_110623_a()) || !"farmers_future_delight".equals(id.func_110624_b()) && !"futuremc".equals(id.func_110624_b()))) continue;
            level = Math.max(level, (Integer)entry.getValue());
        }
        return level;
    }

    private static boolean isCrossbowItem(Item item) {
        return FFDItems.isCrossbowItem(item);
    }

    public static int getLoyalty(ItemStack stack) {
        return FFDEnchantments.getLevel(stack, LOYALTY, "loyalty");
    }

    public static int getImpaling(ItemStack stack) {
        return Math.max(FFDEnchantments.getLevel(stack, IMPALING, "impaling"), FFDEnchantments.getLevel(stack, IMPALING, "is_watermob"));
    }

    public static int getRiptide(ItemStack stack) {
        return FFDEnchantments.getLevel(stack, RIPTIDE, "riptide");
    }

    public static boolean hasChanneling(ItemStack stack) {
        return FFDEnchantments.getLevel(stack, CHANNELING, "channeling") > 0;
    }

    public static float getImpalingDamage(ItemStack stack, EntityLivingBase target) {
        return FFDEnchantments.isImpalingDamageTarget(target) ? (float)FFDEnchantments.getImpaling(stack) * 2.5f : 0.0f;
    }

    public static boolean isImpalingDamageTarget(EntityLivingBase entity) {
        return FFDConfig.isConfiguredEntity(FFDConfig.impalingDamageMobs, (Entity)entity);
    }

    public static boolean isAquatic(EntityLivingBase entity) {
        return FFDEnchantments.isImpalingDamageTarget(entity);
    }

    public static boolean isTridentEnchantment(Enchantment enchantment) {
        if (enchantment == null) {
            return false;
        }
        ResourceLocation id = enchantment.getRegistryName();
        if (id == null) {
            return false;
        }
        String path = id.func_110623_a();
        return "loyalty".equals(path) || "impaling".equals(path) || "is_watermob".equals(path) || "riptide".equals(path) || "channeling".equals(path);
    }

    private static int getLevel(ItemStack stack, Enchantment local, String path) {
        if (stack.func_190926_b()) {
            return 0;
        }
        int result = 0;
        for (Map.Entry entry : EnchantmentHelper.func_82781_a((ItemStack)stack).entrySet()) {
            Enchantment enchantment = (Enchantment)entry.getKey();
            if (enchantment == null) continue;
            ResourceLocation id = enchantment.getRegistryName();
            if (enchantment != local && (id == null || !path.equals(id.func_110623_a()) || !FFDEnchantments.isTridentProvider(id.func_110624_b()))) continue;
            result = Math.max(result, (Integer)entry.getValue());
        }
        return result;
    }

    private static boolean isTridentProvider(String namespace) {
        return "farmers_future_delight".equals(namespace) || "futuremc".equals(namespace) || "oe".equals(namespace);
    }

    private static boolean isTridentItem(Item item) {
        return FFDItems.isTridentItem(item);
    }

    private static boolean hasPath(Enchantment enchantment, String ... paths) {
        ResourceLocation id;
        ResourceLocation resourceLocation = id = enchantment == null ? null : enchantment.getRegistryName();
        if (id == null || !FFDEnchantments.isTridentProvider(id.func_110624_b())) {
            return false;
        }
        for (String path : paths) {
            if (!path.equals(id.func_110623_a())) continue;
            return true;
        }
        return false;
    }

    private static boolean isDamageExclusive(Enchantment enchantment) {
        ResourceLocation id;
        if (enchantment instanceof EnchantmentDamage || FFDEnchantments.hasPath(enchantment, "impaling", "is_watermob", "density", "breach")) {
            return true;
        }
        ResourceLocation resourceLocation = id = enchantment == null ? null : enchantment.getRegistryName();
        if (id == null || !"minecraft".equals(id.func_110624_b())) {
            return false;
        }
        String path = id.func_110623_a();
        return "sharpness".equals(path) || "smite".equals(path) || "bane_of_arthropods".equals(path) || "density".equals(path) || "breach".equals(path);
    }

    private static final class CrossbowEnchantment
    extends Enchantment {
        private final int maxLevel;
        private final String path;

        private CrossbowEnchantment(Enchantment.Rarity rarity, String path, int maxLevel) {
            super(rarity, CROSSBOW_TYPE, new EntityEquipmentSlot[]{EntityEquipmentSlot.MAINHAND});
            this.path = path;
            this.maxLevel = maxLevel;
            this.setRegistryName("farmers_future_delight", path);
            this.func_77322_b("farmers_future_delight." + path);
        }

        public int func_77321_a(int level) {
            if ("multishot".equals(this.path)) {
                return 20;
            }
            if ("quick_charge".equals(this.path)) {
                return 12 + (level - 1) * 20;
            }
            return 1 + (level - 1) * 10;
        }

        public int func_77317_b(int level) {
            return this.func_77321_a(level) + ("multishot".equals(this.path) ? 30 : 50);
        }

        public int func_77325_b() {
            return this.maxLevel;
        }

        public boolean func_92089_a(ItemStack stack) {
            return FFDItems.isCrossbowItem(stack.func_77973_b());
        }

        public boolean canApplyAtEnchantingTable(ItemStack stack) {
            return this.func_92089_a(stack);
        }

        protected boolean func_77326_a(Enchantment enchantment) {
            return super.func_77326_a(enchantment) && (!"multishot".equals(this.path) || enchantment != PIERCING && !FFDEnchantments.hasPath(enchantment, new String[]{"piercing"})) && (!"piercing".equals(this.path) || enchantment != MULTISHOT && !FFDEnchantments.hasPath(enchantment, new String[]{"multishot"}));
        }
    }

    private static final class ChannelingEnchantment
    extends TridentEnchantment {
        private ChannelingEnchantment() {
            super(Enchantment.Rarity.VERY_RARE, "channeling");
        }

        public int func_77321_a(int level) {
            return 25;
        }

        public int func_77317_b(int level) {
            return 50;
        }

        protected boolean func_77326_a(Enchantment enchantment) {
            return super.func_77326_a(enchantment) && !FFDEnchantments.hasPath(enchantment, new String[]{"riptide", "channeling"});
        }
    }

    private static final class RiptideEnchantment
    extends TridentEnchantment {
        private RiptideEnchantment() {
            super(Enchantment.Rarity.RARE, "riptide");
        }

        public int func_77321_a(int level) {
            return 10 + level * 7;
        }

        public int func_77317_b(int level) {
            return 50;
        }

        public int func_77325_b() {
            return 3;
        }

        protected boolean func_77326_a(Enchantment enchantment) {
            return super.func_77326_a(enchantment) && !FFDEnchantments.hasPath(enchantment, new String[]{"loyalty", "riptide", "channeling"});
        }
    }

    private static final class ImpalingEnchantment
    extends TridentEnchantment {
        private ImpalingEnchantment() {
            super(Enchantment.Rarity.RARE, "impaling");
        }

        public int func_77321_a(int level) {
            return 1 + (level - 1) * 8;
        }

        public int func_77317_b(int level) {
            return this.func_77321_a(level) + 20;
        }

        public int func_77325_b() {
            return 5;
        }

        protected boolean func_77326_a(Enchantment enchantment) {
            return super.func_77326_a(enchantment) && !FFDEnchantments.isDamageExclusive(enchantment);
        }
    }

    private static final class LoyaltyEnchantment
    extends TridentEnchantment {
        private LoyaltyEnchantment() {
            super(Enchantment.Rarity.UNCOMMON, "loyalty");
        }

        public int func_77321_a(int level) {
            return 5 + level * 7;
        }

        public int func_77317_b(int level) {
            return 50;
        }

        public int func_77325_b() {
            return 3;
        }

        protected boolean func_77326_a(Enchantment enchantment) {
            return super.func_77326_a(enchantment) && !FFDEnchantments.hasPath(enchantment, new String[]{"loyalty", "riptide"});
        }
    }

    private static abstract class TridentEnchantment
    extends Enchantment {
        private TridentEnchantment(Enchantment.Rarity rarity, String name) {
            super(rarity, TRIDENT_TYPE, new EntityEquipmentSlot[]{EntityEquipmentSlot.MAINHAND});
            this.setRegistryName("farmers_future_delight", name);
            this.func_77322_b("farmers_future_delight." + name);
        }

        public boolean func_92089_a(ItemStack stack) {
            return FFDItems.isTridentStack(stack);
        }

        public boolean canApplyAtEnchantingTable(ItemStack stack) {
            return FFDItems.isTridentStack(stack);
        }
    }
}

