/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.IProjectile
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityMinecart
 *  net.minecraft.entity.projectile.EntityFireball
 *  net.minecraft.entity.projectile.EntityFishHook
 *  net.minecraft.entity.projectile.EntityShulkerBullet
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumRarity
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.border.WorldBorder
 *  net.minecraftforge.common.IRarity
 */
package xy177.farmersfuturedelight.common;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityShulkerBullet;
import net.minecraft.init.Items;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.border.WorldBorder;
import net.minecraftforge.common.IRarity;

public final class FFDBraveryRules {
    private static final ThreadLocal<Map<Entity, BorderContact>> BORDER_CONTACTS = ThreadLocal.withInitial(IdentityHashMap::new);

    private FFDBraveryRules() {
    }

    public static boolean wolfFood(ItemFood food) {
        return food.func_77845_h() || food == Items.field_151115_aP || food == Items.field_179566_aV || food == Items.field_179560_bq;
    }

    public static int portalCooldown(int original, Entity entity) {
        if (entity instanceof EntityBoat || entity instanceof EntityMinecart) {
            return 10;
        }
        return FFDBraveryRules.hasProjectilePortalTiming(entity) ? 2 : original;
    }

    public static int portalEntryDelay(int original, Entity entity) {
        return FFDBraveryRules.hasProjectilePortalTiming(entity) ? 0 : original;
    }

    private static boolean hasProjectilePortalTiming(Entity entity) {
        return entity instanceof IProjectile || entity instanceof EntityFishHook || entity instanceof EntityFireball || entity instanceof EntityShulkerBullet;
    }

    public static void beforeProjectileTick(Entity projectile) {
        double stepZ;
        WorldBorder border = projectile.field_70170_p.func_175723_af();
        double x = projectile.field_70165_t;
        double z = projectile.field_70161_v;
        double dx = projectile.field_70159_w;
        double dz = projectile.field_70179_y;
        if (x < border.func_177726_b() || x >= border.func_177728_d() || z < border.func_177736_c() || z >= border.func_177733_e()) {
            return;
        }
        double edgeX = dx > 0.0 ? border.func_177728_d() - x : x - border.func_177726_b();
        double edgeZ = dz > 0.0 ? border.func_177733_e() - z : z - border.func_177736_c();
        double stepX = dx == 0.0 ? Double.POSITIVE_INFINITY : edgeX / Math.abs(dx);
        double step = Math.min(stepX, stepZ = dz == 0.0 ? Double.POSITIVE_INFINITY : edgeZ / Math.abs(dz));
        if (step > 1.0) {
            return;
        }
        double fraction = Math.max(0.0, step - 1.0E-5 / Math.max(Math.abs(dx), Math.abs(dz)));
        Vec3d clipped = new Vec3d(x + dx * fraction, projectile.field_70163_u + projectile.field_70181_x * fraction, z + dz * fraction);
        BORDER_CONTACTS.get().put(projectile, new BorderContact(clipped, dx, projectile.field_70181_x, dz, stepX <= stepZ, stepZ <= stepX));
        projectile.field_70159_w *= fraction;
        projectile.field_70181_x *= fraction;
        projectile.field_70179_y *= fraction;
    }

    public static void afterProjectileTick(Entity projectile) {
        BorderContact contact = BORDER_CONTACTS.get().remove(projectile);
        if (contact == null || projectile.field_70128_L || projectile.func_174791_d().func_72436_e(contact.clipped) > 1.0E-5) {
            return;
        }
        projectile.field_70159_w = contact.reflectX ? -contact.dx * 0.2 : contact.dx * 0.8;
        projectile.field_70181_x = contact.dy * 0.8;
        projectile.field_70179_y = contact.reflectZ ? -contact.dz * 0.2 : contact.dz * 0.8;
    }

    public static EnumRarity rarity(EnumRarity original, ItemStack stack) {
        ResourceLocation name;
        Item item = stack.func_77973_b();
        if (item == Items.field_151153_ao) {
            return stack.func_77960_j() == 1 ? EnumRarity.RARE : EnumRarity.COMMON;
        }
        if (item == Items.field_151144_bL) {
            if (stack.func_77960_j() == 1) {
                return EnumRarity.RARE;
            }
            if (stack.func_77960_j() == 5) {
                return EnumRarity.EPIC;
            }
        }
        if ((name = item.getRegistryName()) == null) {
            return original;
        }
        String path = name.func_110623_a();
        if ("minecraft".equals(name.func_110624_b())) {
            switch (path) {
                case "end_crystal": {
                    return EnumRarity.COMMON;
                }
                case "nether_star": {
                    return EnumRarity.RARE;
                }
                case "elytra": {
                    return EnumRarity.EPIC;
                }
                case "nautilus_shell": {
                    return EnumRarity.UNCOMMON;
                }
            }
            return path.startsWith("chainmail_") || path.startsWith("record_") ? EnumRarity.UNCOMMON : original;
        }
        if (!"farmers_future_delight".equals(name.func_110624_b())) {
            return original;
        }
        switch (path) {
            case "trident": 
            case "music_disc_otherside": 
            case "music_disc_pigstep": 
            case "skull_banner_pattern": 
            case "mojang_banner_pattern": 
            case "ward_armor_trim_smithing_template": 
            case "eye_armor_trim_smithing_template": 
            case "vex_armor_trim_smithing_template": 
            case "spire_armor_trim_smithing_template": {
                return EnumRarity.RARE;
            }
            case "silence_armor_trim_smithing_template": {
                return EnumRarity.EPIC;
            }
            case "sniffer_egg": 
            case "recovery_compass": 
            case "disc_fragment_5": 
            case "nautilus_shell": 
            case "echo_shard": 
            case "goat_horn": 
            case "ominous_bottle": 
            case "music_disc_relic": 
            case "music_disc_5": 
            case "netherite_upgrade_smithing_template": {
                return EnumRarity.UNCOMMON;
            }
        }
        return path.endsWith("_pottery_sherd") || path.endsWith("_armor_trim_smithing_template") ? EnumRarity.UNCOMMON : original;
    }

    public static IRarity forgeRarity(IRarity original, ItemStack stack) {
        return original instanceof EnumRarity ? FFDBraveryRules.rarity((EnumRarity)original, stack) : original;
    }

    private static final class BorderContact {
        final Vec3d clipped;
        final double dx;
        final double dy;
        final double dz;
        final boolean reflectX;
        final boolean reflectZ;

        BorderContact(Vec3d clipped, double dx, double dy, double dz, boolean reflectX, boolean reflectZ) {
            this.clipped = clipped;
            this.dx = dx;
            this.dy = dy;
            this.dz = dz;
            this.reflectX = reflectX;
            this.reflectZ = reflectZ;
        }
    }
}

