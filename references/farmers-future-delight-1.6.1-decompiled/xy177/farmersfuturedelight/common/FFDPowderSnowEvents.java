/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.ai.attributes.IAttributeInstance
 *  net.minecraft.entity.monster.EntitySkeleton
 *  net.minecraft.entity.monster.EntityStray
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityStray;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockPowderSnow;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDPowderSnowEvents {
    public static final String FROZEN_TICKS_TAG = "farmers_future_delight.frozenTicks";
    private static final String SKELETON_SNOW_TICKS_TAG = "farmers_future_delight.skeletonPowderSnowTicks";
    private static final String SKELETON_CONVERSION_TAG = "farmers_future_delight.strayConversionTicks";
    private static final String TRANSFORMATION_TICKS_TAG = "farmers_future_delight.powderSnowTransformationTicks";
    private static final String TRANSFORMATION_COUNTDOWN_TAG = "farmers_future_delight.powderSnowTransformationCountdown";
    private static final UUID FROST_SLOW_UUID = UUID.fromString("f32d8a13-c64b-49a3-9b66-07fc71f6b96a");
    private static final DamageSource FREEZE = new DamageSource("freeze").func_76348_h();
    private static final int TICKS_TO_FREEZE = 140;
    private static final int STRAY_CONVERSION_TIME = 300;
    private static volatile Map<ResourceLocation, ResourceLocation> TRANSFORMATIONS = Collections.emptyMap();
    private static volatile Set<ResourceLocation> IMMUNITIES = Collections.emptySet();
    private static volatile Map<ResourceLocation, Float> ADDITIONAL_DAMAGE = Collections.emptyMap();
    private static volatile Set<ResourceLocation> WALKABLE_BOOTS = Collections.emptySet();
    private static volatile Set<ResourceLocation> WALKABLE_MOBS = Collections.emptySet();
    private static volatile Set<ResourceLocation> FREEZING_ARMOR = Collections.emptySet();

    private FFDPowderSnowEvents() {
    }

    public static void reloadConfig() {
        ResourceLocation id;
        HashMap<ResourceLocation, ResourceLocation> transformations = new HashMap<ResourceLocation, ResourceLocation>();
        if (FFDConfig.powderSnowMobTransformations != null) {
            for (String entry : FFDConfig.powderSnowMobTransformations) {
                String[] parts;
                String[] stringArray = parts = entry == null ? new String[]{} : entry.split(";", -1);
                if (parts.length < 2) continue;
                ResourceLocation source = FFDPowderSnowEvents.parseId(parts[0]);
                ResourceLocation target = FFDPowderSnowEvents.parseId(parts[1]);
                if (source == null || target == null || source.equals((Object)target)) continue;
                transformations.put(source, target);
            }
        }
        HashSet<ResourceLocation> immunities = new HashSet<ResourceLocation>();
        if (FFDConfig.powderSnowMobImmunities != null) {
            for (String entry : FFDConfig.powderSnowMobImmunities) {
                ResourceLocation id2 = FFDPowderSnowEvents.parseId(entry);
                if (id2 == null) continue;
                immunities.add(id2);
            }
        }
        HashMap<ResourceLocation, Float> additionalDamage = new HashMap<ResourceLocation, Float>();
        if (FFDConfig.powderSnowAdditionalDamage != null) {
            for (String entry : FFDConfig.powderSnowAdditionalDamage) {
                String[] parts;
                String[] stringArray = parts = entry == null ? new String[]{} : entry.split(";", -1);
                if (parts.length == 0 || (id = FFDPowderSnowEvents.parseId(parts[0])) == null) continue;
                float damage = 5.0f;
                if (parts.length > 1) {
                    try {
                        damage = Float.parseFloat(parts[1].trim());
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
                if (!(damage > 0.0f)) continue;
                additionalDamage.put(id, Float.valueOf(damage));
            }
        }
        HashSet<ResourceLocation> walkableBoots = new HashSet<ResourceLocation>();
        if (FFDConfig.powderSnowWalkableBoots != null) {
            for (String entry : FFDConfig.powderSnowWalkableBoots) {
                id = FFDPowderSnowEvents.parseId(entry);
                if (id == null) continue;
                walkableBoots.add(id);
            }
        }
        HashSet<ResourceLocation> walkableMobs = new HashSet<ResourceLocation>();
        if (FFDConfig.powderSnowWalkableMobs != null) {
            for (String entry : FFDConfig.powderSnowWalkableMobs) {
                ResourceLocation id3 = FFDPowderSnowEvents.parseId(entry);
                if (id3 == null) continue;
                walkableMobs.add(id3);
            }
        }
        HashSet<ResourceLocation> freezingArmor = new HashSet<ResourceLocation>();
        if (FFDConfig.powderSnowFreezingArmor != null) {
            for (String entry : FFDConfig.powderSnowFreezingArmor) {
                ResourceLocation id4 = FFDPowderSnowEvents.parseId(entry);
                if (id4 == null) continue;
                freezingArmor.add(id4);
            }
        }
        TRANSFORMATIONS = Collections.unmodifiableMap(transformations);
        IMMUNITIES = Collections.unmodifiableSet(immunities);
        ADDITIONAL_DAMAGE = Collections.unmodifiableMap(additionalDamage);
        WALKABLE_BOOTS = Collections.unmodifiableSet(walkableBoots);
        WALKABLE_MOBS = Collections.unmodifiableSet(walkableMobs);
        FREEZING_ARMOR = Collections.unmodifiableSet(freezingArmor);
    }

    private static ResourceLocation parseId(String value) {
        if (value == null) {
            return null;
        }
        String id = value.trim();
        if (id.isEmpty()) {
            return null;
        }
        if (id.indexOf(58) < 0) {
            id = "minecraft:" + id;
        }
        try {
            return new ResourceLocation(id);
        }
        catch (IllegalArgumentException ignored) {
            return null;
        }
    }

    public static boolean isWalkableBoots(ItemStack stack) {
        if (stack == null || stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return false;
        }
        return WALKABLE_BOOTS.contains(stack.func_77973_b().getRegistryName());
    }

    public static boolean isWalkableMob(Entity entity) {
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        return id != null && WALKABLE_MOBS.contains(id);
    }

    @SubscribeEvent
    public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        if (!FFDItems.isPowderSnowEnabled()) {
            return;
        }
        EntityLivingBase entity = event.getEntityLiving();
        BlockPos powderSnowPos = FFDPowderSnowEvents.findPowderSnow(entity);
        boolean inside = powderSnowPos != null;
        BlockPos entityPos = new BlockPos((Entity)entity);
        if (entity.field_70170_p.func_180495_p(entityPos).func_177230_c() == FFDBlocks.POWDER_SNOW && entity.field_70170_p.field_72995_K && (entity.field_70169_q != entity.field_70165_t || entity.field_70166_s != entity.field_70161_v) && entity.field_70170_p.field_73012_v.nextBoolean()) {
            entity.field_70170_p.func_175688_a(EnumParticleTypes.SNOW_SHOVEL, entity.field_70165_t, (double)entityPos.func_177956_o() + 1.0, entity.field_70161_v, (double)((entity.field_70170_p.field_73012_v.nextFloat() * 2.0f - 1.0f) / 12.0f), 0.05, (double)((entity.field_70170_p.field_73012_v.nextFloat() * 2.0f - 1.0f) / 12.0f), new int[0]);
        }
        NBTTagCompound data = entity.getEntityData();
        int frozenTicks = data.func_74762_e(FROZEN_TICKS_TAG);
        frozenTicks = inside && FFDPowderSnowEvents.canFreeze(entity) ? Math.min(140, frozenTicks + 1) : Math.max(0, frozenTicks - 2);
        data.func_74768_a(FROZEN_TICKS_TAG, frozenTicks);
        if (!entity.field_70170_p.field_72995_K) {
            if (inside && entity.func_70027_ad()) {
                if (entity instanceof EntityPlayer || entity.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                    BlockPowderSnow.destroyPowderSnow(entity.field_70170_p, powderSnowPos);
                }
                entity.func_70066_B();
            }
            FFDPowderSnowEvents.updateFrostSlowdown(entity, frozenTicks);
            if (frozenTicks >= 140 && entity.field_70173_aa % 40 == 0) {
                ResourceLocation entityId = EntityList.func_191301_a((Entity)entity);
                float damage = entityId != null && ADDITIONAL_DAMAGE.containsKey(entityId) ? ADDITIONAL_DAMAGE.get(entityId).floatValue() : 1.0f;
                FFDPowderSnowEvents.applyFreezeDamage(entity, damage);
            }
            FFDPowderSnowEvents.updateTransformation(entity, inside);
        }
    }

    public static float getFrozenPercent(EntityLivingBase entity) {
        return MathHelper.func_76131_a((float)((float)entity.getEntityData().func_74762_e(FROZEN_TICKS_TAG) / 140.0f), (float)0.0f, (float)1.0f);
    }

    public static boolean isInsidePowderSnow(EntityLivingBase entity) {
        return FFDPowderSnowEvents.findPowderSnow(entity) != null;
    }

    private static void applyFreezeDamage(EntityLivingBase entity, float damage) {
        boolean damaged;
        if (!(entity instanceof EntityPlayer) || entity.func_174814_R()) {
            entity.func_70097_a(FREEZE, damage);
            return;
        }
        entity.func_174810_b(true);
        try {
            damaged = entity.func_70097_a(FREEZE, damage);
        }
        finally {
            entity.func_174810_b(false);
        }
        if (damaged) {
            entity.field_70170_p.func_184148_a(null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, FFDSounds.PLAYER_HURT_FREEZE, SoundCategory.PLAYERS, 1.0f, (entity.func_70681_au().nextFloat() - entity.func_70681_au().nextFloat()) * 0.2f + 1.0f);
        }
    }

    @Nullable
    private static BlockPos findPowderSnow(EntityLivingBase entity) {
        AxisAlignedBB box = entity.func_174813_aQ();
        int minX = MathHelper.func_76128_c((double)(box.field_72340_a + 1.0E-4));
        int maxX = MathHelper.func_76128_c((double)(box.field_72336_d - 1.0E-4));
        int minY = MathHelper.func_76128_c((double)(box.field_72338_b + 1.0E-4));
        int maxY = MathHelper.func_76128_c((double)(box.field_72337_e - 1.0E-4));
        int minZ = MathHelper.func_76128_c((double)(box.field_72339_c + 1.0E-4));
        int maxZ = MathHelper.func_76128_c((double)(box.field_72334_f - 1.0E-4));
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int x = minX; x <= maxX; ++x) {
            for (int y = minY; y <= maxY; ++y) {
                for (int z = minZ; z <= maxZ; ++z) {
                    cursor.func_181079_c(x, y, z);
                    if (entity.field_70170_p.func_180495_p((BlockPos)cursor).func_177230_c() != FFDBlocks.POWDER_SNOW) continue;
                    return new BlockPos(x, y, z);
                }
            }
        }
        return null;
    }

    private static boolean canFreeze(EntityLivingBase entity) {
        if (entity instanceof EntityPlayer && ((EntityPlayer)entity).func_175149_v()) {
            return false;
        }
        ResourceLocation entityId = EntityList.func_191301_a((Entity)entity);
        if (entityId != null && IMMUNITIES.contains(entityId)) {
            return false;
        }
        for (EntityEquipmentSlot slot : new EntityEquipmentSlot[]{EntityEquipmentSlot.FEET, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.HEAD}) {
            ItemStack armor = entity.func_184582_a(slot);
            if (armor.func_77973_b() != Items.field_151021_T && armor.func_77973_b() != Items.field_151026_S && armor.func_77973_b() != Items.field_151027_R && armor.func_77973_b() != Items.field_151024_Q && (armor.func_77973_b().getRegistryName() == null || !FREEZING_ARMOR.contains(armor.func_77973_b().getRegistryName()))) continue;
            return false;
        }
        return true;
    }

    private static void updateFrostSlowdown(EntityLivingBase entity, int frozenTicks) {
        IAttributeInstance speed = entity.func_110148_a(SharedMonsterAttributes.field_111263_d);
        if (speed == null) {
            return;
        }
        AttributeModifier old = speed.func_111127_a(FROST_SLOW_UUID);
        if (old != null) {
            speed.func_111124_b(old);
        }
        if (frozenTicks > 0) {
            double amount = -0.05 * Math.min(1.0, (double)frozenTicks / 140.0);
            speed.func_111121_a(new AttributeModifier(FROST_SLOW_UUID, "Powder snow frost slowdown", amount, 0).func_111168_a(false));
        }
    }

    private static void updateTransformation(EntityLivingBase entity, boolean inside) {
        int conversion;
        ResourceLocation sourceId = EntityList.func_191301_a((Entity)entity);
        ResourceLocation targetId = sourceId == null ? null : TRANSFORMATIONS.get(sourceId);
        String ticksTag = entity instanceof EntitySkeleton ? SKELETON_SNOW_TICKS_TAG : TRANSFORMATION_TICKS_TAG;
        String countdownTag = entity instanceof EntitySkeleton ? SKELETON_CONVERSION_TAG : TRANSFORMATION_COUNTDOWN_TAG;
        NBTTagCompound data = entity.getEntityData();
        if (targetId == null || !FFDPowderSnowEvents.canFreeze(entity)) {
            data.func_74768_a(ticksTag, -1);
            data.func_74768_a(countdownTag, -1);
            return;
        }
        int n = conversion = data.func_74764_b(countdownTag) ? data.func_74762_e(countdownTag) : -1;
        if (!inside) {
            data.func_74768_a(ticksTag, -1);
            data.func_74768_a(countdownTag, -1);
            return;
        }
        if (conversion >= 0) {
            data.func_74768_a(countdownTag, --conversion);
            if (conversion < 0) {
                FFDPowderSnowEvents.convertEntity(entity, targetId);
            }
            return;
        }
        int snowTicks = data.func_74762_e(ticksTag) + 1;
        data.func_74768_a(ticksTag, snowTicks);
        if (snowTicks >= 140) {
            data.func_74768_a(countdownTag, 300);
        }
    }

    private static void convertEntity(EntityLivingBase entity, ResourceLocation targetId) {
        if (entity instanceof EntitySkeleton && "minecraft:stray".equals(targetId.toString())) {
            FFDPowderSnowEvents.convertToStray((EntitySkeleton)entity);
            return;
        }
        NBTTagCompound entityData = entity.func_189511_e(new NBTTagCompound());
        entityData.func_74778_a("id", targetId.toString());
        Entity converted = EntityList.func_75615_a((NBTTagCompound)entityData, (World)entity.field_70170_p);
        if (!(converted instanceof EntityLivingBase)) {
            return;
        }
        converted.func_82149_j((Entity)entity);
        converted.field_70159_w = entity.field_70159_w;
        converted.field_70181_x = entity.field_70181_x;
        converted.field_70179_y = entity.field_70179_y;
        if (entity.field_70170_p.func_72838_d(converted)) {
            entity.func_70106_y();
        }
    }

    private static void convertToStray(EntitySkeleton skeleton) {
        World world = skeleton.field_70170_p;
        EntityStray stray = new EntityStray(world);
        stray.func_82149_j((Entity)skeleton);
        stray.func_70606_j(Math.min(skeleton.func_110143_aJ(), stray.func_110138_aP()));
        stray.func_94061_f(skeleton.func_175446_cd());
        stray.func_98053_h(skeleton.func_98052_bS());
        if (skeleton.func_145818_k_()) {
            stray.func_96094_a(skeleton.func_95999_t());
            stray.func_174805_g(skeleton.func_174833_aM());
        }
        if (skeleton.func_104002_bU()) {
            stray.func_110163_bv();
        }
        for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            stray.func_184201_a(slot, skeleton.func_184582_a(slot).func_77946_l());
        }
        for (PotionEffect effect : skeleton.func_70651_bq()) {
            stray.func_70690_d(new PotionEffect(effect));
        }
        skeleton.func_70106_y();
        world.func_72838_d((Entity)stray);
        world.func_184133_a(null, new BlockPos((Entity)stray), FFDSounds.SKELETON_CONVERTED_TO_STRAY, SoundCategory.HOSTILE, 2.0f, 1.0f);
    }
}

