/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.core;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.FFDAgeLock;

public final class FFDSquidAgeHooks {
    private static final DataParameter<Boolean> CHILD = EntityDataManager.func_187226_a(EntitySquid.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final String AGE = "ffdSquidAge";

    private FFDSquidAgeHooks() {
    }

    public static void initialize() {
    }

    public static void register(EntitySquid squid) {
        squid.func_184212_Q().func_187214_a(CHILD, (Object)false);
    }

    public static boolean isChild(EntitySquid squid) {
        return squid.getClass() == EntitySquid.class && (Boolean)squid.func_184212_Q().func_187225_a(CHILD) != false;
    }

    public static boolean ageChanged(EntitySquid squid, DataParameter<?> key) {
        return squid.getClass() == EntitySquid.class && CHILD.equals(key);
    }

    public static float size(EntitySquid squid) {
        return FFDSquidAgeHooks.isChild(squid) ? 0.5f : 0.8f;
    }

    public static float eyeHeight(float original, EntitySquid squid) {
        return (squid.getClass() == EntitySquid.class || squid.getClass() == EntityGlowSquid.class) && squid.func_70631_g_() ? 0.37f : original;
    }

    public static int getAge(EntitySquid squid) {
        return squid.field_70170_p.field_72995_K ? (FFDSquidAgeHooks.isChild(squid) ? -1 : 0) : squid.getEntityData().func_74762_e(AGE);
    }

    public static void setAge(EntitySquid squid, int age) {
        squid.getEntityData().func_74768_a(AGE, age);
        squid.func_184212_Q().func_187227_b(CHILD, (Object)(age < 0 ? 1 : 0));
    }

    public static void tick(EntitySquid squid) {
        if (squid.getClass() != EntitySquid.class || squid.field_70170_p.field_72995_K || !squid.func_70089_S()) {
            return;
        }
        int age = FFDSquidAgeHooks.getAge(squid);
        if (!(age == 0 || age < 0 && FFDAgeLock.isLocked((EntityLivingBase)squid))) {
            FFDSquidAgeHooks.setAge(squid, age + (age < 0 ? 1 : -1));
        }
    }

    public static void write(EntitySquid squid, NBTTagCompound tag) {
        if (squid.getClass() == EntitySquid.class) {
            tag.func_74768_a("Age", FFDSquidAgeHooks.getAge(squid));
        }
    }

    public static void read(EntitySquid squid, NBTTagCompound tag) {
        if (squid.getClass() == EntitySquid.class) {
            FFDSquidAgeHooks.setAge(squid, tag.func_150297_b("Age", 99) ? tag.func_74762_e("Age") : (tag.func_74767_n("IsBaby") ? -24000 : 0));
        }
    }

    public static IEntityLivingData spawn(IEntityLivingData data, EntitySquid squid) {
        GroupData group;
        if (squid.getClass() != EntitySquid.class) {
            return data;
        }
        GroupData groupData = group = data instanceof GroupData ? (GroupData)data : new GroupData();
        if (group.count > 0 && squid.func_70681_au().nextFloat() <= 0.05f) {
            FFDSquidAgeHooks.setAge(squid, -24000);
        }
        group.count++;
        return group;
    }

    public static boolean interact(EntitySquid parent, EntityPlayer player, EnumHand hand) {
        if (parent.getClass() != EntitySquid.class && parent.getClass() != EntityGlowSquid.class) {
            return false;
        }
        ItemStack egg = player.func_184586_b(hand);
        ResourceLocation type = EntityList.func_191301_a((Entity)parent);
        if (egg.func_77973_b() != Items.field_151063_bx || type == null || !type.equals((Object)ItemMonsterPlacer.func_190908_h((ItemStack)egg))) {
            return false;
        }
        if (!parent.field_70170_p.field_72995_K) {
            Entity child = EntityList.func_188429_b((ResourceLocation)type, (World)parent.field_70170_p);
            if (child instanceof EntityGlowSquid) {
                ((EntityGlowSquid)child).setGrowingAge(-24000);
            } else if (child != null && child.getClass() == EntitySquid.class) {
                FFDSquidAgeHooks.setAge((EntitySquid)child, -24000);
            } else {
                return false;
            }
            child.func_70012_b(parent.field_70165_t, parent.field_70163_u, parent.field_70161_v, 0.0f, 0.0f);
            if (egg.func_82837_s()) {
                child.func_96094_a(egg.func_82833_r());
            }
            ItemMonsterPlacer.func_185079_a((World)parent.field_70170_p, (EntityPlayer)player, (ItemStack)egg, (Entity)child);
            if (parent.field_70170_p.func_72838_d(child) && !player.field_71075_bZ.field_75098_d) {
                egg.func_190918_g(1);
            }
        }
        return true;
    }

    private static final class GroupData
    implements IEntityLivingData {
        private int count;

        private GroupData() {
        }
    }
}

