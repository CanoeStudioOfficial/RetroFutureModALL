/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.passive.EntitySkeletonHorse
 *  net.minecraft.entity.passive.EntityZombieHorse
 *  net.minecraft.entity.passive.HorseArmorType
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.util.SoundEvent
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDHorseSounds {
    private FFDHorseSounds() {
    }

    public static boolean skipSpawnAmbientAnimation(AbstractHorse horse) {
        Class<?> clippedType = horse.getClass();
        return horse.field_70173_aa == 0 && (clippedType == EntityHorse.class || clippedType == EntitySkeletonHorse.class || clippedType == EntityZombieHorse.class);
    }

    public static void armorChanged(EntityHorse horse, HorseArmorType previous) {
        if (horse.getClass() == EntityHorse.class && !horse.field_70170_p.field_72995_K && horse.field_70173_aa > 20 && previous != HorseArmorType.NONE && horse.func_184783_dl() == HorseArmorType.NONE) {
            horse.func_184185_a(FFDSounds.HORSE_ARMOR_UNEQUIP, 1.0f, 1.0f);
        }
    }

    public static SoundEvent angry(SoundEvent sound, AbstractHorse horse) {
        if (horse.getClass() == EntityHorse.class && horse.func_70631_g_()) {
            return FFDSounds.BABY_HORSE_ANGRY;
        }
        return horse.getClass() == EntityZombieHorse.class ? FFDSounds.ZOMBIE_HORSE_ANGRY : sound;
    }

    public static boolean useSwimSound(boolean inWater, Entity entity, Block support) {
        if (!inWater || !entity.field_70122_E || entity.getClass() != EntitySkeletonHorse.class) {
            return inWater;
        }
        return support.func_176223_P().func_185904_a().func_76224_d();
    }

    public static float volume(float volume, SoundEvent sound, AbstractHorse horse) {
        if (sound == SoundEvents.field_187549_bG && horse.getClass() == EntitySkeletonHorse.class && horse.func_70090_H()) {
            return horse.field_70122_E ? 0.3f : Math.min(0.1f, volume * 25.0f);
        }
        return volume;
    }

    public static SoundEvent adapt(SoundEvent sound, AbstractHorse horse) {
        boolean baby;
        Class<?> type = horse.getClass();
        if (type != EntityHorse.class && type != EntitySkeletonHorse.class && type != EntityZombieHorse.class) {
            return sound;
        }
        boolean bl = baby = type == EntityHorse.class && horse.func_70631_g_();
        if (type == EntitySkeletonHorse.class && horse.func_70090_H() && sound == SoundEvents.field_187720_cs) {
            return FFDSounds.SKELETON_HORSE_JUMP_WATER;
        }
        if (sound == SoundEvents.field_187702_cm) {
            return FFDSounds.HORSE_ARMOR;
        }
        if (sound == SoundEvents.field_187726_cu) {
            return FFDSounds.HORSE_SADDLE;
        }
        if (sound == SoundEvents.field_187711_cp) {
            if (baby) {
                return FFDSounds.BABY_HORSE_EAT;
            }
            return type == EntityZombieHorse.class ? FFDSounds.ZOMBIE_HORSE_EAT : FFDSounds.HORSE_EAT;
        }
        if (sound == SoundEvents.field_187696_ck) {
            if (baby) {
                return FFDSounds.BABY_HORSE_AMBIENT;
            }
            if (type == EntitySkeletonHorse.class) {
                return FFDSounds.SKELETON_HORSE_AMBIENT;
            }
            if (type == EntityZombieHorse.class) {
                return FFDSounds.ZOMBIE_HORSE_AMBIENT;
            }
            return FFDSounds.HORSE_AMBIENT;
        }
        if (sound == SoundEvents.field_187858_fe) {
            if (horse.func_70055_a(Material.field_151586_h)) {
                return FFDSounds.SKELETON_HORSE_AMBIENT_WATER;
            }
            return FFDSounds.SKELETON_HORSE_AMBIENT;
        }
        if (sound == SoundEvents.field_187931_he) {
            return FFDSounds.ZOMBIE_HORSE_AMBIENT;
        }
        if (sound == SoundEvents.field_187699_cl) {
            if (baby) {
                return FFDSounds.BABY_HORSE_ANGRY;
            }
            if (type == EntityZombieHorse.class) {
                return FFDSounds.ZOMBIE_HORSE_ANGRY;
            }
            return FFDSounds.HORSE_ANGRY;
        }
        if (sound == SoundEvents.field_187705_cn) {
            return baby ? FFDSounds.BABY_HORSE_BREATHE : FFDSounds.HORSE_BREATHE;
        }
        if (sound == SoundEvents.field_187708_co || sound == SoundEvents.field_187860_ff || sound == SoundEvents.field_187932_hf) {
            if (baby) {
                return FFDSounds.BABY_HORSE_DEATH;
            }
            if (type == EntitySkeletonHorse.class) {
                return FFDSounds.SKELETON_HORSE_DEATH;
            }
            if (type == EntityZombieHorse.class) {
                return FFDSounds.ZOMBIE_HORSE_DEATH;
            }
            return FFDSounds.HORSE_DEATH;
        }
        if (sound == SoundEvents.field_187717_cr || sound == SoundEvents.field_187862_fg || sound == SoundEvents.field_187933_hg) {
            if (baby) {
                return FFDSounds.BABY_HORSE_HURT;
            }
            if (type == EntitySkeletonHorse.class) {
                return FFDSounds.SKELETON_HORSE_HURT;
            }
            if (type == EntityZombieHorse.class) {
                return FFDSounds.ZOMBIE_HORSE_HURT;
            }
            return FFDSounds.HORSE_HURT;
        }
        if (sound == SoundEvents.field_187714_cq) {
            return FFDSounds.HORSE_GALLOP;
        }
        if (sound == SoundEvents.field_187720_cs) {
            return FFDSounds.HORSE_JUMP;
        }
        if (sound == SoundEvents.field_187723_ct) {
            return baby ? FFDSounds.BABY_HORSE_LAND : FFDSounds.HORSE_LAND;
        }
        if (sound == SoundEvents.field_187729_cv) {
            return baby ? FFDSounds.BABY_HORSE_STEP : FFDSounds.HORSE_STEP;
        }
        if (sound == SoundEvents.field_187732_cw) {
            return baby ? FFDSounds.BABY_HORSE_STEP : FFDSounds.HORSE_STEP_WOOD;
        }
        if (type == EntitySkeletonHorse.class) {
            if (!horse.func_70090_H()) {
                return sound;
            }
            if (sound == SoundEvents.field_187549_bG) {
                if (horse.field_70122_E) {
                    if (!horse.func_184207_aI()) {
                        return FFDSounds.SKELETON_HORSE_STEP_WATER;
                    }
                    int count = horse.getEntityData().func_74762_e("FFDWaterGallop") + 1;
                    horse.getEntityData().func_74768_a("FFDWaterGallop", count);
                    if (count <= 5) {
                        return FFDSounds.SKELETON_HORSE_STEP_WATER;
                    }
                    if (count % 3 == 0) {
                        return FFDSounds.SKELETON_HORSE_GALLOP_WATER;
                    }
                }
                return FFDSounds.SKELETON_HORSE_SWIM;
            }
        }
        return sound;
    }
}

