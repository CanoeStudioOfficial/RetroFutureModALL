/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.GameRules$ValueType
 *  net.minecraftforge.event.world.WorldEvent$Load
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.raid;

import net.minecraft.world.GameRules;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class RaidGameRules {
    public static final String RAIDS = "minecraft:raids";
    public static final String PATROLS = "minecraft:spawn_patrols";
    public static final String TRADERS = "minecraft:spawn_wandering_traders";

    private RaidGameRules() {
    }

    public static void ensure(GameRules rules) {
        if (!rules.func_82765_e(RAIDS)) {
            rules.func_180262_a(RAIDS, Boolean.toString(!rules.func_82765_e("disableRaids") || !rules.func_82766_b("disableRaids")), GameRules.ValueType.BOOLEAN_VALUE);
        }
        if (!rules.func_82765_e(PATROLS)) {
            rules.func_180262_a(PATROLS, Boolean.toString(!rules.func_82765_e("doPatrolSpawning") || rules.func_82766_b("doPatrolSpawning")), GameRules.ValueType.BOOLEAN_VALUE);
        }
        if (!rules.func_82765_e(TRADERS)) {
            rules.func_180262_a(TRADERS, Boolean.toString(!rules.func_82765_e("doTraderSpawning") || rules.func_82766_b("doTraderSpawning")), GameRules.ValueType.BOOLEAN_VALUE);
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        if (!event.getWorld().field_72995_K) {
            RaidGameRules.ensure(event.getWorld().func_82736_K());
        }
    }
}

