/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityFireworkRocket
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityArrow$PickupStatus
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemArrow
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.util.text.translation.I18n
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.core.FFDCrossbowArrowHooks;
import xy177.farmersfuturedelight.core.FFDFireworkHooks;

public class ItemCrossbow
extends Item {
    private static final String CHARGED_PROJECTILES = "ChargedProjectiles";
    private static final String INTANGIBLE_PROJECTILE = "IntangibleProjectile";

    public ItemCrossbow() {
        this.func_77625_d(1);
        this.func_77656_e(465);
        this.func_185043_a(new ResourceLocation("charged"), (stack, world, entity) -> ItemCrossbow.isCharged(stack) ? 1.0f : 0.0f);
        this.func_185043_a(new ResourceLocation("firework"), (stack, world, entity) -> ItemCrossbow.hasChargedFirework(stack) ? 1.0f : 0.0f);
        this.func_185043_a(new ResourceLocation("pulling"), (stack, world, entity) -> entity != null && entity.func_184587_cr() && entity.func_184607_cu() == stack && !ItemCrossbow.isCharged(stack) ? 1.0f : 0.0f);
        this.func_185043_a(new ResourceLocation("pull"), (stack, world, entity) -> {
            if (entity == null || !entity.func_184587_cr() || entity.func_184607_cu() != stack || ItemCrossbow.isCharged(stack)) {
                return 0.0f;
            }
            int elapsed = this.func_77626_a(stack) - entity.func_184605_cv();
            return Math.min(1.0f, (float)elapsed / (float)ItemCrossbow.getChargeDuration(stack));
        });
    }

    public int func_77619_b() {
        return 1;
    }

    public void func_77624_a(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        NBTTagList projectiles = ItemCrossbow.getChargedProjectiles(stack);
        if (projectiles.func_74745_c() == 0) {
            return;
        }
        ItemStack previous = null;
        int count = 0;
        for (int index = 0; index < projectiles.func_74745_c(); ++index) {
            ItemStack projectile = new ItemStack(projectiles.func_150305_b(index));
            if (projectile.func_190926_b()) continue;
            if (previous != null && ItemStack.func_77989_b(previous, (ItemStack)projectile)) {
                ++count;
                continue;
            }
            if (previous != null) {
                ItemCrossbow.addProjectileTooltip(tooltip, previous, count);
            }
            previous = projectile;
            count = 1;
        }
        if (previous != null) {
            ItemCrossbow.addProjectileTooltip(tooltip, previous, count);
        }
    }

    private static void addProjectileTooltip(List<String> tooltip, ItemStack projectile, int count) {
        if (count == 1) {
            tooltip.add(TextFormatting.GRAY + I18n.func_74837_a((String)"item.farmers_future_delight.crossbow.projectile.single", (Object[])new Object[]{"[" + projectile.func_82833_r() + "]"}));
        } else {
            tooltip.add(TextFormatting.GRAY + I18n.func_74837_a((String)"item.farmers_future_delight.crossbow.projectile.multiple", (Object[])new Object[]{count, projectile.func_82833_r()}));
        }
        if (ItemCrossbow.isIntangibleProjectile(projectile)) {
            tooltip.add(TextFormatting.GRAY + I18n.func_74838_a((String)"item.farmers_future_delight.crossbow.projectile.intangible"));
        }
    }

    public boolean func_82789_a(ItemStack toRepair, ItemStack repair) {
        return repair.func_77973_b() == Items.field_151042_j || super.func_82789_a(toRepair, repair);
    }

    public int func_77626_a(ItemStack stack) {
        return 72000;
    }

    public EnumAction func_77661_b(ItemStack stack) {
        return EnumAction.BOW;
    }

    public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack) {
        return oldStack.func_77973_b() == newStack.func_77973_b() && oldStack.func_77960_j() == newStack.func_77960_j();
    }

    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.func_77973_b() != newStack.func_77973_b();
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (ItemCrossbow.isCharged(stack)) {
            if (!world.field_72995_K) {
                this.shoot(world, (EntityLivingBase)player, stack);
            } else if (stack.func_77942_o()) {
                stack.func_77978_p().func_82580_o(CHARGED_PROJECTILES);
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        if (this.findAmmo((EntityLivingBase)player).func_190926_b()) {
            return new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        player.func_184598_c(hand);
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public void onUsingTick(ItemStack stack, EntityLivingBase user, int count) {
        if (user.field_70170_p.field_72995_K || ItemCrossbow.isCharged(stack)) {
            return;
        }
        int elapsed = this.func_77626_a(stack) - count;
        int duration = ItemCrossbow.getChargeDuration(stack);
        int quickCharge = FFDEnchantments.getQuickCharge(stack);
        if (elapsed == (int)Math.ceil((double)duration * 0.2)) {
            SoundEvent sound = quickCharge == 1 ? FFDSounds.CROSSBOW_QUICK_CHARGE_1 : (quickCharge == 2 ? FFDSounds.CROSSBOW_QUICK_CHARGE_2 : (quickCharge >= 3 ? FFDSounds.CROSSBOW_QUICK_CHARGE_3 : FFDSounds.CROSSBOW_LOADING_START));
            user.field_70170_p.func_184148_a(null, user.field_70165_t, user.field_70163_u, user.field_70161_v, sound, SoundCategory.PLAYERS, 0.5f, 1.0f);
        }
        if (elapsed == (int)Math.ceil((double)duration * 0.5) && quickCharge == 0) {
            user.field_70170_p.func_184148_a(null, user.field_70165_t, user.field_70163_u, user.field_70161_v, FFDSounds.CROSSBOW_LOADING_MIDDLE, SoundCategory.PLAYERS, 0.5f, 1.0f);
        }
        if (!FFDConfig.crossbowLoadOnRelease && elapsed >= duration) {
            this.completeLoading(stack, user);
        }
    }

    public void func_77615_a(ItemStack stack, World world, EntityLivingBase user, int timeLeft) {
        int elapsed = this.func_77626_a(stack) - timeLeft;
        if (FFDConfig.crossbowLoadOnRelease && !world.field_72995_K && !ItemCrossbow.isCharged(stack) && elapsed >= ItemCrossbow.getChargeDuration(stack)) {
            this.completeLoading(stack, user);
        }
    }

    private void completeLoading(ItemStack stack, EntityLivingBase user) {
        if (this.loadProjectiles(stack, user)) {
            ItemCrossbow.playSound(user, FFDSounds.CROSSBOW_LOADING_END, 1.0f, 1.0f / (user.field_70170_p.field_73012_v.nextFloat() * 0.5f + 1.0f) + 0.2f);
        }
    }

    private boolean loadProjectiles(ItemStack crossbow, EntityLivingBase user) {
        ItemStack ammo = this.findAmmo(user);
        if (ammo.func_190926_b()) {
            return false;
        }
        ItemStack projectile = ammo.func_77946_l();
        projectile.func_190920_e(1);
        if (user instanceof EntityPlayer && ((EntityPlayer)user).field_71075_bZ.field_75098_d) {
            ItemCrossbow.getOrCreateTag(projectile).func_74757_a(INTANGIBLE_PROJECTILE, true);
        }
        NBTTagList charged = new NBTTagList();
        charged.func_74742_a((NBTBase)projectile.func_77955_b(new NBTTagCompound()));
        if (FFDEnchantments.getMultishot(crossbow) > 0) {
            charged.func_74742_a((NBTBase)projectile.func_77955_b(new NBTTagCompound()));
            charged.func_74742_a((NBTBase)projectile.func_77955_b(new NBTTagCompound()));
        }
        ItemCrossbow.getOrCreateTag(crossbow).func_74782_a(CHARGED_PROJECTILES, (NBTBase)charged);
        if (!(user instanceof EntityPlayer) || !((EntityPlayer)user).field_71075_bZ.field_75098_d) {
            ammo.func_190918_g(1);
            if (ammo.func_190926_b() && user instanceof EntityPlayer) {
                ((EntityPlayer)user).field_71071_by.func_184437_d(ammo);
            }
        }
        return true;
    }

    public static void loadProjectileForMob(ItemStack crossbow, ItemStack projectile) {
        if (crossbow.func_190926_b() || projectile.func_190926_b()) {
            return;
        }
        ItemStack loaded = projectile.func_77946_l();
        loaded.func_190920_e(1);
        NBTTagList charged = new NBTTagList();
        charged.func_74742_a((NBTBase)loaded.func_77955_b(new NBTTagCompound()));
        if (FFDEnchantments.getMultishot(crossbow) > 0) {
            charged.func_74742_a((NBTBase)loaded.func_77955_b(new NBTTagCompound()));
            charged.func_74742_a((NBTBase)loaded.func_77955_b(new NBTTagCompound()));
        }
        ItemCrossbow.getOrCreateTag(crossbow).func_74782_a(CHARGED_PROJECTILES, (NBTBase)charged);
    }

    public void fireLoadedProjectiles(World world, EntityLivingBase shooter, ItemStack crossbow) {
        this.shoot(world, shooter, crossbow, 3.15f);
    }

    public void fireLoadedProjectiles(World world, EntityLivingBase shooter, ItemStack crossbow, float arrowPower) {
        this.shoot(world, shooter, crossbow, arrowPower);
    }

    private void shoot(World world, EntityLivingBase shooter, ItemStack crossbow) {
        this.shoot(world, shooter, crossbow, 3.15f);
    }

    private void shoot(World world, EntityLivingBase shooter, ItemStack crossbow, float arrowPower) {
        NBTTagList charged = ItemCrossbow.getChargedProjectiles(crossbow);
        if (charged.func_74745_c() == 0) {
            return;
        }
        NBTTagList projectiles = new NBTTagList();
        for (int index = 0; index < charged.func_74745_c(); ++index) {
            projectiles.func_74742_a((NBTBase)charged.func_150305_b(index).func_74737_b());
        }
        ItemCrossbow.getOrCreateTag(crossbow).func_82580_o(CHARGED_PROJECTILES);
        float power = ItemCrossbow.hasFirework(projectiles) ? 1.6f : arrowPower;
        for (int index = 0; index < projectiles.func_74745_c(); ++index) {
            Vec3d direction;
            float spread;
            ItemStack projectile = new ItemStack(projectiles.func_150305_b(index));
            boolean intangible = ItemCrossbow.isIntangibleProjectile(projectile);
            if (intangible) {
                projectile = projectile.func_77946_l();
                NBTTagCompound projectileTag = projectile.func_77978_p();
                projectileTag.func_82580_o(INTANGIBLE_PROJECTILE);
                if (projectileTag.func_82582_d()) {
                    projectile.func_77982_d(null);
                }
            }
            float f = projectiles.func_74745_c() == 3 ? (index == 0 ? 0.0f : (index == 1 ? -10.0f : 10.0f)) : (spread = 0.0f);
            Vec3d vec3d = shooter instanceof EntityPillager || shooter instanceof EntityPiglin ? ItemCrossbow.getPillagerShotDirection((EntityLiving)shooter, spread, projectile.func_77973_b() == Items.field_151152_bP) : (direction = ItemCrossbow.getShotDirection(shooter, spread));
            if (projectile.func_77973_b() == Items.field_151152_bP) {
                this.shootFirework(world, shooter, projectile, power, direction);
            } else {
                this.shootArrow(world, shooter, projectile, crossbow, power, direction, projectiles.func_74745_c() == 3 && index != 0, intangible);
            }
            crossbow.func_77972_a(projectile.func_77973_b() == Items.field_151152_bP ? 3 : 1, shooter);
            ItemCrossbow.playSound(shooter, FFDSounds.CROSSBOW_SHOOT, 1.0f, ItemCrossbow.getShotPitch(world, index));
            if (crossbow.func_190926_b()) break;
        }
        if (shooter instanceof EntityPlayer) {
            ((EntityPlayer)shooter).func_71029_a(StatList.func_188057_b((Item)this));
        }
        if (shooter instanceof EntityPlayerMP) {
            FFDAdvancements.SHOT_CROSSBOW.trigger((EntityPlayerMP)shooter);
        }
    }

    private void shootArrow(World world, EntityLivingBase shooter, ItemStack projectile, ItemStack crossbow, float power, Vec3d direction, boolean multishotSideArrow, boolean intangible) {
        EntityArrow arrow = ((ItemArrow)projectile.func_77973_b()).func_185052_a(world, projectile, shooter);
        if (arrow == null) {
            return;
        }
        FFDCrossbowArrowHooks.configure(arrow, FFDEnchantments.getPiercing(crossbow));
        arrow.func_70239_b(2.0);
        arrow.func_70243_d(shooter instanceof EntityPlayer);
        float uncertainty = shooter instanceof EntityPillager ? (float)(14 - world.func_175659_aa().func_151525_a() * 4) : 1.0f;
        arrow.func_70186_c(direction.field_72450_a, direction.field_72448_b, direction.field_72449_c, power, uncertainty);
        arrow.field_70251_a = !(shooter instanceof EntityPlayer) ? EntityArrow.PickupStatus.DISALLOWED : (multishotSideArrow || intangible ? EntityArrow.PickupStatus.CREATIVE_ONLY : (!((EntityPlayer)shooter).field_71075_bZ.field_75098_d ? EntityArrow.PickupStatus.ALLOWED : EntityArrow.PickupStatus.CREATIVE_ONLY));
        world.func_72838_d((Entity)arrow);
    }

    private void shootFirework(World world, EntityLivingBase shooter, ItemStack projectile, float power, Vec3d direction) {
        EntityFireworkRocket rocket = new EntityFireworkRocket(world, shooter.field_70165_t, shooter.field_70163_u + (double)shooter.func_70047_e() - 0.15, shooter.field_70161_v, projectile);
        FFDFireworkHooks.setShooter(rocket, shooter);
        FFDFireworkHooks.setShotAtAngle(rocket, true);
        rocket.field_70159_w = direction.field_72450_a * (double)power;
        rocket.field_70181_x = direction.field_72448_b * (double)power;
        rocket.field_70179_y = direction.field_72449_c * (double)power;
        world.func_72838_d((Entity)rocket);
    }

    private static Vec3d getShotDirection(EntityLivingBase shooter, float angleDegrees) {
        double axisZ;
        double axisY;
        double yaw = Math.toRadians(shooter.field_70177_z);
        double pitch = Math.toRadians(shooter.field_70125_A);
        double cosPitch = Math.cos(pitch);
        double directionX = -Math.sin(yaw) * cosPitch;
        double directionY = -Math.sin(pitch);
        double directionZ = Math.cos(yaw) * cosPitch;
        double rightX = -Math.cos(yaw);
        double rightZ = -Math.sin(yaw);
        double axisX = -rightZ * directionY;
        double axisLength = Math.sqrt(axisX * axisX + (axisY = rightZ * directionX - rightX * directionZ) * axisY + (axisZ = rightX * directionY) * axisZ);
        if (axisLength > 0.0) {
            axisX /= axisLength;
            axisY /= axisLength;
            axisZ /= axisLength;
        }
        double angle = Math.toRadians(angleDegrees);
        double cosAngle = Math.cos(angle);
        double sinAngle = Math.sin(angle);
        double crossX = axisY * directionZ - axisZ * directionY;
        double crossY = axisZ * directionX - axisX * directionZ;
        double crossZ = axisX * directionY - axisY * directionX;
        return new Vec3d(directionX * cosAngle + crossX * sinAngle, directionY * cosAngle + crossY * sinAngle, directionZ * cosAngle + crossZ * sinAngle);
    }

    private static Vec3d getPillagerShotDirection(EntityLiving shooter, float angleDegrees, boolean firework) {
        EntityLivingBase target = shooter.func_70638_az();
        if (target == null) {
            return ItemCrossbow.getShotDirection((EntityLivingBase)shooter, angleDegrees);
        }
        double differenceX = target.field_70165_t - shooter.field_70165_t;
        double differenceZ = target.field_70161_v - shooter.field_70161_v;
        double distance = Math.sqrt(differenceX * differenceX + differenceZ * differenceZ);
        double projectileY = shooter.field_70163_u + (double)shooter.func_70047_e() - (firework ? 0.15 : 0.1);
        Vec3d direction = new Vec3d(differenceX, target.field_70163_u + (double)target.field_70131_O / 3.0 - projectileY + distance * 0.2, differenceZ).func_72432_b();
        Vec3d right = direction.func_72431_c(new Vec3d(0.0, 1.0, 0.0));
        if (right.func_189985_c() <= 1.0E-7) {
            Vec3d view = shooter.func_70040_Z();
            double yaw = Math.toRadians(shooter.field_70177_z);
            Vec3d viewRight = new Vec3d(-Math.cos(yaw), 0.0, -Math.sin(yaw));
            right = direction.func_72431_c(viewRight.func_72431_c(view).func_72432_b());
        }
        Vec3d axis = direction.func_72431_c(right.func_72432_b()).func_72432_b();
        double angle = Math.toRadians(angleDegrees);
        double cosine = Math.cos(angle);
        return direction.func_186678_a(cosine).func_178787_e(axis.func_72431_c(direction).func_186678_a(Math.sin(angle))).func_178787_e(axis.func_186678_a(axis.func_72430_b(direction) * (1.0 - cosine)));
    }

    private static float getShotPitch(World world, int index) {
        if (index == 0) {
            return 1.0f;
        }
        float pitchOffset = (index & 1) == 1 ? 0.63f : 0.43f;
        return 1.0f / (world.field_73012_v.nextFloat() * 0.5f + 1.8f) + pitchOffset;
    }

    private ItemStack findAmmo(EntityLivingBase user) {
        ItemStack offhand = user.func_184586_b(EnumHand.OFF_HAND);
        if (this.isProjectile(offhand)) {
            return offhand;
        }
        ItemStack mainhand = user.func_184586_b(EnumHand.MAIN_HAND);
        if (this.isProjectile(mainhand)) {
            return mainhand;
        }
        if (user instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)user;
            for (int index = 0; index < player.field_71071_by.func_70302_i_(); ++index) {
                ItemStack stack = player.field_71071_by.func_70301_a(index);
                if (!this.isProjectile(stack)) continue;
                return stack;
            }
            if (player.field_71075_bZ.field_75098_d) {
                return new ItemStack(Items.field_151032_g);
            }
        } else if (user instanceof EntityPillager) {
            return new ItemStack(Items.field_151032_g);
        }
        return ItemStack.field_190927_a;
    }

    private boolean isProjectile(ItemStack stack) {
        return !stack.func_190926_b() && (stack.func_77973_b() instanceof ItemArrow || stack.func_77973_b() == Items.field_151152_bP);
    }

    private static NBTTagList getChargedProjectiles(ItemStack stack) {
        NBTTagCompound tag = stack.func_77978_p();
        return tag != null && tag.func_150297_b(CHARGED_PROJECTILES, 9) ? tag.func_150295_c(CHARGED_PROJECTILES, 10) : new NBTTagList();
    }

    private static boolean isIntangibleProjectile(ItemStack stack) {
        NBTTagCompound tag = stack.func_77978_p();
        return tag != null && tag.func_74767_n(INTANGIBLE_PROJECTILE);
    }

    public static boolean isCharged(ItemStack stack) {
        return ItemCrossbow.getChargedProjectiles(stack).func_74745_c() > 0;
    }

    private static boolean hasFirework(NBTTagList projectiles) {
        for (int index = 0; index < projectiles.func_74745_c(); ++index) {
            if (new ItemStack(projectiles.func_150305_b(index)).func_77973_b() != Items.field_151152_bP) continue;
            return true;
        }
        return false;
    }

    private static boolean hasChargedFirework(ItemStack stack) {
        return ItemCrossbow.hasFirework(ItemCrossbow.getChargedProjectiles(stack));
    }

    public static int getChargeDuration(ItemStack stack) {
        return Math.max(1, 25 - 5 * FFDEnchantments.getQuickCharge(stack));
    }

    private static NBTTagCompound getOrCreateTag(ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p();
    }

    private static void playSound(EntityLivingBase entity, SoundEvent sound, float volume, float pitch) {
        entity.field_70170_p.func_184148_a(null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, sound, entity.func_184176_by(), volume, pitch);
    }
}

