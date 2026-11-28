package com.canoestudio.retrofuturecore.common;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.entity.EntityPillager;
import com.canoestudio.retrofuturecore.common.entity.EntityRavager;
import com.canoestudio.retrofuturecore.common.entity.EntityWanderingTrader;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;

@Mod.EventBusSubscriber(modid = com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID)
public final class RFCWanderingTraderEvents {
    private RFCWanderingTraderEvents() {
    }

    @SubscribeEvent
    public static void onTraderTravel(EntityTravelToDimensionEvent event) {
        if (!event.getEntity().world.isRemote && event.getEntity() instanceof EntityWanderingTrader) {
            ((EntityWanderingTrader) event.getEntity()).setCustomer(null);
        }
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote || !RFCEntities.isLocalWanderingTraderEnabled()
                || !(event.getEntity() instanceof EntityLiving)) return;
        EntityLiving mob = (EntityLiving) event.getEntity();
        boolean zombie = mob instanceof EntityZombie && !(mob instanceof EntityPigZombie);
        if (!zombie && !(mob instanceof EntityEvoker) && !(mob instanceof EntityVindicator)
                && !(mob instanceof EntityIllusionIllager) && !(mob instanceof EntityPillager)
                && !(mob instanceof EntityRavager)) return;
        for (net.minecraft.entity.ai.EntityAITasks.EntityAITaskEntry entry : mob.targetTasks.taskEntries) {
            if (entry.action instanceof TraderTargetGoal) return;
        }
        mob.targetTasks.addTask(mob instanceof EntityRavager ? 4 : 3, new TraderTargetGoal(mob));
    }

    private static final class TraderTargetGoal extends EntityAINearestAttackableTarget<EntityWanderingTrader> {
        private TraderTargetGoal(EntityLiving mob) {
            super((net.minecraft.entity.EntityCreature) mob, EntityWanderingTrader.class,
                    mob instanceof EntityVindicator || mob instanceof EntityRavager);
        }
    }
}
