/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerCareer
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerConversion;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDZombieVillagerState {
    public static final String STATE_TAG = "farmers_future_delight:zombie_villager";
    public static final String CLIENT_STATE = "farmers_future_delight:zombie_villager_client_state";
    private static final String UNASSIGNED_TAG = "farmers_future_delight:workstation_unassigned";
    private static final Map<EntityZombieVillager, NBTTagCompound> LAST_STATE = new WeakHashMap<EntityZombieVillager, NBTTagCompound>();

    private FFDZombieVillagerState() {
    }

    @SubscribeEvent
    public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().getClass() != EntityZombieVillager.class || event.getEntityLiving().field_70170_p.field_72995_K || !FFDConfig.modernVillagerSystem) {
            return;
        }
        EntityZombieVillager zombie = (EntityZombieVillager)event.getEntityLiving();
        if (Math.floorMod(zombie.field_70173_aa + zombie.func_145782_y(), 20) != 0) {
            return;
        }
        NBTTagCompound current = FFDZombieVillagerState.clientState(zombie);
        if (current.equals((Object)LAST_STATE.get(zombie))) {
            return;
        }
        LAST_STATE.put(zombie, current);
        FFDNetwork.sendVillagerState(zombie);
    }

    public static NBTTagCompound ensureState(EntityZombieVillager zombie) {
        if (!FFDConfig.modernVillagerSystem) {
            zombie.getEntityData().func_82580_o(STATE_TAG);
            return new NBTTagCompound();
        }
        NBTTagCompound state = zombie.getEntityData().func_74775_l(STATE_TAG);
        if (zombie.getClass() != EntityZombieVillager.class || zombie.field_70170_p.field_72995_K) {
            return state;
        }
        VillagerRegistry.VillagerProfession profession = zombie.getForgeProfession();
        String source = FFDZombieVillagerState.professionId(profession);
        NBTTagCompound snapshot = FFDVillagerConversion.getMatchingSnapshot(zombie);
        if (!source.equals(state.func_74779_i("sourceProfession"))) {
            NBTTagCompound previous = state;
            state = new NBTTagCompound();
            if (FFDVillagerTypes.isType(previous.func_74779_i("type"))) {
                state.func_74778_a("type", previous.func_74779_i("type"));
            }
        }
        if (!FFDVillagerTypes.isType(state.func_74779_i("type"))) {
            String type;
            String string = type = snapshot == null ? "" : snapshot.func_74775_l("ForgeData").func_74779_i("farmers_future_delight:villager_variant");
            if (!FFDVillagerTypes.isType(type)) {
                type = zombie.getEntityData().func_74779_i("farmers_future_delight:villager_variant");
            }
            state.func_74778_a("type", FFDVillagerTypes.isType(type) ? type : FFDVillagerTypes.byBiome(zombie.field_70170_p, zombie.func_180425_c()));
        }
        if (!state.func_150297_b("career", 99)) {
            boolean unassigned = (snapshot == null ? zombie.getEntityData() : snapshot.func_74775_l("ForgeData")).func_74767_n(UNASSIGNED_TAG);
            int career = snapshot == null ? 0 : snapshot.func_74762_e("Career");
            career = FFDZombieVillagerState.chooseCareer(profession, career, unassigned, zombie.func_70681_au());
            state.func_74768_a("career", career);
            state.func_74778_a("careerName", FFDZombieVillagerState.careerName(profession, career));
            state.func_74757_a("unassigned", unassigned);
            NBTTagCompound trades = snapshot == null ? new NBTTagCompound() : snapshot.func_74775_l("farmers_future_delight:modern_trades");
            state.func_74768_a("level", Math.max(1, Math.min(5, trades.func_74762_e("level"))));
        }
        state.func_74778_a("sourceProfession", source);
        String modern = FFDZombieVillagerState.modernProfession(profession, state.func_74762_e("career"), state.func_74779_i("careerName"), state.func_74767_n("unassigned"));
        state.func_74757_a("modern", modern != null);
        state.func_74778_a("profession", modern == null ? "none" : modern);
        zombie.getEntityData().func_74782_a(STATE_TAG, (NBTBase)state);
        return state;
    }

    public static void initializeStructure(EntityZombieVillager zombie, NBTTagCompound data) {
        if (!FFDConfig.modernVillagerSystem || zombie.getClass() != EntityZombieVillager.class || zombie.field_70170_p.field_72995_K) {
            return;
        }
        if (!zombie.getEntityData().func_150297_b(STATE_TAG, 10)) {
            VillagerRegistry.VillagerProfession profession = zombie.getForgeProfession();
            NBTTagCompound modern = data.func_74775_l("VillagerData");
            boolean unassigned = zombie.getEntityData().func_74767_n(UNASSIGNED_TAG);
            int career = FFDZombieVillagerState.chooseCareer(profession, data.func_74762_e("Career"), unassigned, zombie.func_70681_au());
            NBTTagCompound state = new NBTTagCompound();
            state.func_74778_a("sourceProfession", FFDZombieVillagerState.professionId(profession));
            state.func_74768_a("career", career);
            state.func_74778_a("careerName", FFDZombieVillagerState.careerName(profession, career));
            state.func_74757_a("unassigned", unassigned);
            state.func_74768_a("level", Math.max(1, Math.min(5, modern.func_74762_e("level"))));
            zombie.getEntityData().func_74782_a(STATE_TAG, (NBTBase)state);
        }
        FFDZombieVillagerState.ensureState(zombie);
    }

    static void capture(EntityVillager villager, EntityZombieVillager zombie) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        boolean unassigned = FFDProfessionWorkstations.isProfessionUnassigned(villager);
        int previous = (Integer)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_175563_bv");
        int career = FFDZombieVillagerState.chooseCareer(profession, previous, unassigned, villager.func_70681_au());
        if (career != previous) {
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)career, (String)"field_175563_bv");
        }
        NBTTagCompound state = new NBTTagCompound();
        state.func_74778_a("type", FFDVillagerTypes.ensureType(villager));
        state.func_74778_a("sourceProfession", FFDZombieVillagerState.professionId(profession));
        state.func_74768_a("career", career);
        state.func_74778_a("careerName", FFDZombieVillagerState.careerName(profession, career));
        state.func_74757_a("unassigned", unassigned);
        state.func_74768_a("level", FFDVillagerRestocking.getLevel(villager));
        zombie.getEntityData().func_74782_a(STATE_TAG, (NBTBase)state);
        FFDZombieVillagerState.ensureState(zombie);
    }

    static void prepareCure(EntityVillager villager, EntityZombieVillager zombie) {
        int career;
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound state = FFDZombieVillagerState.ensureState(zombie);
        villager.getEntityData().func_74778_a("farmers_future_delight:villager_variant", state.func_74779_i("type"));
        NBTTagCompound snapshot = FFDVillagerConversion.getMatchingSnapshot(zombie);
        int n = career = snapshot == null ? state.func_74762_e("career") : snapshot.func_74762_e("Career");
        if (career > 0) {
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)career, (String)"field_175563_bv");
        }
        if (state.func_74767_n("unassigned")) {
            villager.getEntityData().func_74757_a(UNASSIGNED_TAG, true);
        }
    }

    public static NBTTagCompound clientState(EntityZombieVillager zombie) {
        if (!FFDConfig.modernVillagerSystem) {
            return new NBTTagCompound();
        }
        NBTTagCompound saved = FFDZombieVillagerState.ensureState(zombie);
        NBTTagCompound state = new NBTTagCompound();
        state.func_74778_a("type", saved.func_74779_i("type"));
        state.func_74778_a("profession", saved.func_74779_i("profession"));
        state.func_74778_a("sourceProfession", saved.func_74779_i("sourceProfession"));
        state.func_74768_a("level", saved.func_74762_e("level"));
        state.func_74757_a("modern", saved.func_74767_n("modern"));
        return state;
    }

    public static void receiveClientState(EntityZombieVillager zombie, NBTTagCompound state) {
        if (!FFDConfig.modernVillagerSystem) {
            zombie.getEntityData().func_82580_o(CLIENT_STATE);
        } else if (zombie.getClass() == EntityZombieVillager.class) {
            zombie.getEntityData().func_74782_a(CLIENT_STATE, (NBTBase)state.func_74737_b());
        }
    }

    public static boolean canRender(EntityZombieVillager zombie) {
        if (!FFDConfig.modernVillagerSystem) {
            return false;
        }
        NBTTagCompound state = zombie.getEntityData().func_74775_l(CLIENT_STATE);
        return zombie.getClass() == EntityZombieVillager.class && state.func_74767_n("modern") && FFDZombieVillagerState.isSupportedProfession(zombie.getForgeProfession()) && FFDZombieVillagerState.professionId(zombie.getForgeProfession()).equals(state.func_74779_i("sourceProfession")) && FFDVillagerTypes.isType(state.func_74779_i("type")) && FFDZombieVillagerState.isModernProfession(state.func_74779_i("profession"));
    }

    private static boolean isModernProfession(String profession) {
        switch (profession) {
            case "none": 
            case "nitwit": 
            case "farmer": 
            case "fisherman": 
            case "shepherd": 
            case "fletcher": 
            case "librarian": 
            case "cartographer": 
            case "cleric": 
            case "armorer": 
            case "weaponsmith": 
            case "toolsmith": 
            case "butcher": 
            case "leatherworker": 
            case "mason": {
                return true;
            }
        }
        return false;
    }

    private static String professionId(VillagerRegistry.VillagerProfession profession) {
        return profession == null || profession.getRegistryName() == null ? "" : profession.getRegistryName().toString();
    }

    private static boolean isSupportedProfession(VillagerRegistry.VillagerProfession profession) {
        if (profession == null || profession.getClass() != VillagerRegistry.VillagerProfession.class) {
            return false;
        }
        switch (FFDZombieVillagerState.professionId(profession)) {
            case "minecraft:farmer": 
            case "minecraft:librarian": 
            case "minecraft:priest": 
            case "minecraft:smith": 
            case "minecraft:butcher": 
            case "minecraft:nitwit": 
            case "farmers_future_delight:mason": {
                return true;
            }
        }
        return false;
    }

    private static int chooseCareer(VillagerRegistry.VillagerProfession profession, int career, boolean unassigned, Random random) {
        if (career > 0 || unassigned || !FFDZombieVillagerState.isSupportedProfession(profession) || "minecraft:nitwit".equals(FFDZombieVillagerState.professionId(profession)) || FFDZombieVillagerState.careers(profession).isEmpty()) {
            return career;
        }
        return profession.getRandomCareer(random) + 1;
    }

    private static List<VillagerRegistry.VillagerCareer> careers(VillagerRegistry.VillagerProfession profession) {
        if (profession == null) {
            return Collections.emptyList();
        }
        return (List)ObfuscationReflectionHelper.getPrivateValue(VillagerRegistry.VillagerProfession.class, (Object)profession, (String)"careers");
    }

    private static String careerName(VillagerRegistry.VillagerProfession profession, int career) {
        List<VillagerRegistry.VillagerCareer> careers = FFDZombieVillagerState.careers(profession);
        return career <= 0 || career > careers.size() ? "" : careers.get(career - 1).getName();
    }

    private static String modernProfession(VillagerRegistry.VillagerProfession profession, int index, String career, boolean unassigned) {
        String key;
        if (!FFDZombieVillagerState.isSupportedProfession(profession)) {
            return null;
        }
        if (unassigned) {
            return "none";
        }
        if ("minecraft:nitwit".equals(FFDZombieVillagerState.professionId(profession)) && index == 0) {
            return "nitwit";
        }
        List<VillagerRegistry.VillagerCareer> careers = FFDZombieVillagerState.careers(profession);
        if (index <= 0 || index > careers.size() || !career.equals(careers.get(index - 1).getName()) || careers.get(index - 1).getClass() != VillagerRegistry.VillagerCareer.class) {
            return null;
        }
        switch (key = FFDZombieVillagerState.professionId(profession) + "/" + career) {
            case "minecraft:farmer/farmer": {
                return index == 1 ? "farmer" : null;
            }
            case "minecraft:farmer/fisherman": {
                return index == 2 ? "fisherman" : null;
            }
            case "minecraft:farmer/shepherd": {
                return index == 3 ? "shepherd" : null;
            }
            case "minecraft:farmer/fletcher": {
                return index == 4 ? "fletcher" : null;
            }
            case "minecraft:librarian/librarian": {
                return index == 1 ? "librarian" : null;
            }
            case "minecraft:librarian/cartographer": {
                return index == 2 ? "cartographer" : null;
            }
            case "minecraft:priest/cleric": {
                return index == 1 ? "cleric" : null;
            }
            case "minecraft:smith/armor": {
                return index == 1 ? "armorer" : null;
            }
            case "minecraft:smith/weapon": {
                return index == 2 ? "weaponsmith" : null;
            }
            case "minecraft:smith/tool": {
                return index == 3 ? "toolsmith" : null;
            }
            case "minecraft:butcher/butcher": {
                return index == 1 ? "butcher" : null;
            }
            case "minecraft:butcher/leather": {
                return index == 2 ? "leatherworker" : null;
            }
            case "farmers_future_delight:mason/mason": {
                return index == 1 ? "mason" : null;
            }
            case "minecraft:nitwit/nitwit": {
                return index == 1 ? "nitwit" : null;
            }
        }
        return null;
    }
}

