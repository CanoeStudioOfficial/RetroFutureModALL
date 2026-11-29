/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.monster.EntityEvoker
 *  net.minecraft.entity.monster.EntityIllusionIllager
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityVindicator
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.EntityTravelToDimensionEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWanderingTraderEvents {
    private FFDWanderingTraderEvents() {
    }

    @SubscribeEvent
    public static void onTraderTravel(EntityTravelToDimensionEvent event) {
        if (!event.getEntity().field_70170_p.field_72995_K && event.getEntity() instanceof EntityWanderingTrader) {
            ((EntityWanderingTrader)event.getEntity()).func_70932_a_(null);
        }
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinWorldEvent event) {
        boolean zombie;
        if (event.getWorld().field_72995_K || !FFDEntities.isLocalWanderingTraderEnabled() || !(event.getEntity() instanceof EntityLiving)) {
            return;
        }
        EntityLiving mob = (EntityLiving)event.getEntity();
        boolean bl = zombie = mob instanceof EntityZombie && !(mob instanceof EntityPigZombie);
        if (!(zombie || mob instanceof EntityEvoker || mob instanceof EntityVindicator || mob instanceof EntityIllusionIllager || mob instanceof EntityPillager || mob instanceof EntityRavager)) {
            return;
        }
        for (EntityAITasks.EntityAITaskEntry entry : mob.field_70715_bh.field_75782_a) {
            if (!(entry.field_75733_a instanceof TraderTargetGoal)) continue;
            return;
        }
        mob.field_70715_bh.func_75776_a(mob instanceof EntityRavager ? 4 : 3, (EntityAIBase)new TraderTargetGoal(mob));
    }

    private static final class TraderTargetGoal
    extends EntityAINearestAttackableTarget<EntityWanderingTrader> {
        private TraderTargetGoal(EntityLiving mob) {
            super((EntityCreature)mob, EntityWanderingTrader.class, mob instanceof EntityVindicator || mob instanceof EntityRavager);
        }
    }
}

