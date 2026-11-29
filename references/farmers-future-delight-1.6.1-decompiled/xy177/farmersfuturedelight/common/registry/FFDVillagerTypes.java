/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.util.text.event.HoverEvent
 *  net.minecraft.util.text.event.HoverEvent$Action
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$StartTracking
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerCareer
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerShowTrades;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;
import xy177.farmersfuturedelight.common.registry.FFDZombieVillagerState;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDVillagerTypes {
    public static final ResourceLocation MASON = new ResourceLocation("farmers_future_delight", "mason");
    private static final Set<String> TYPES = new HashSet<String>(Arrays.asList("desert", "jungle", "plains", "savanna", "snow", "swamp", "taiga"));
    private static final Map<EntityVillager, NBTTagCompound> LAST_STATE = new WeakHashMap<EntityVillager, NBTTagCompound>();
    public static final String CLIENT_STATE = "farmers_future_delight:villager_client_state";

    private FFDVillagerTypes() {
    }

    @SubscribeEvent
    public static void registerProfessions(RegistryEvent.Register<VillagerRegistry.VillagerProfession> event) {
        VillagerRegistry.VillagerProfession mason = new VillagerRegistry.VillagerProfession(MASON.toString(), "minecraft:textures/entity/villager/smith.png", "minecraft:textures/entity/zombie_villager/zombie_smith.png");
        new VillagerRegistry.VillagerCareer(mason, "mason");
        event.getRegistry().register((IForgeRegistryEntry)mason);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onVillagerJoin(EntityJoinWorldEvent event) {
        if (!event.getWorld().field_72995_K && event.getEntity().getClass() == EntityVillager.class) {
            EntityVillager villager = (EntityVillager)event.getEntity();
            if (!FFDConfig.modernVillagerSystem) {
                FFDProfessionWorkstations.restoreLegacyState(villager);
                FFDWorkstationLifecycle.clearWorkstation(villager);
            }
            FFDVillagerTypes.ensureType(villager);
        } else if (!event.getWorld().field_72995_K && event.getEntity().getClass() == EntityZombieVillager.class) {
            FFDZombieVillagerState.ensureState((EntityZombieVillager)event.getEntity());
        }
    }

    public static boolean isType(String type) {
        return TYPES.contains(type);
    }

    public static String ensureType(EntityVillager villager) {
        NBTTagCompound data = villager.getEntityData();
        String type = data.func_74779_i("farmers_future_delight:villager_variant");
        if (!TYPES.contains(type)) {
            type = FFDVillagerTypes.byBiome(villager.field_70170_p, villager.func_180425_c());
            data.func_74778_a("farmers_future_delight:villager_variant", type);
        }
        return type;
    }

    public static void inheritType(EntityVillager child, EntityVillager first, EntityVillager second) {
        double roll = child.func_70681_au().nextDouble();
        String type = roll < 0.5 ? FFDVillagerTypes.byBiome(first.field_70170_p, first.func_180425_c()) : FFDVillagerTypes.ensureType(roll < 0.75 ? first : second);
        child.getEntityData().func_74778_a("farmers_future_delight:villager_variant", type);
    }

    public static String byBiome(World world, BlockPos position) {
        return FFDVillagerTypes.byBiome(world.func_180494_b(position));
    }

    public static String byBiome(Biome biome) {
        if (biome == FFDBiomes.GROVE || biome == FFDBiomes.SNOWY_SLOPES || biome == FFDBiomes.JAGGED_PEAKS || biome == FFDBiomes.FROZEN_PEAKS || biome == FFDBiomes.FROZEN_OCEAN || biome == FFDBiomes.DEEP_FROZEN_OCEAN) {
            return "snow";
        }
        ResourceLocation id = biome.getRegistryName();
        if (id == null) {
            return "plains";
        }
        String name = id.func_110623_a();
        if ("farmers_future_delight".equals(id.func_110624_b()) && "bamboo_jungle".equals(name)) {
            return "jungle";
        }
        if (!"minecraft".equals(id.func_110624_b())) {
            return "plains";
        }
        switch (name) {
            case "desert": 
            case "desert_hills": 
            case "mutated_desert": 
            case "mesa": 
            case "mesa_rock": 
            case "mesa_clear_rock": 
            case "mutated_mesa": 
            case "mutated_mesa_rock": 
            case "mutated_mesa_clear_rock": {
                return "desert";
            }
            case "jungle": 
            case "jungle_hills": 
            case "jungle_edge": 
            case "mutated_jungle": 
            case "mutated_jungle_edge": {
                return "jungle";
            }
            case "savanna": 
            case "savanna_rock": 
            case "mutated_savanna": 
            case "mutated_savanna_rock": {
                return "savanna";
            }
            case "frozen_ocean": 
            case "frozen_river": 
            case "ice_flats": 
            case "ice_mountains": 
            case "mutated_ice_flats": 
            case "cold_beach": 
            case "taiga_cold": 
            case "taiga_cold_hills": 
            case "mutated_taiga_cold": {
                return "snow";
            }
            case "swampland": 
            case "mutated_swampland": {
                return "swamp";
            }
            case "taiga": 
            case "taiga_hills": 
            case "mutated_taiga": 
            case "redwood_taiga": 
            case "redwood_taiga_hills": 
            case "mutated_redwood_taiga": 
            case "mutated_redwood_taiga_hills": 
            case "extreme_hills": 
            case "extreme_hills_with_trees": 
            case "smaller_extreme_hills": 
            case "mutated_extreme_hills": 
            case "mutated_extreme_hills_with_trees": {
                return "taiga";
            }
        }
        return "plains";
    }

    @SubscribeEvent
    public static void onTracking(PlayerEvent.StartTracking event) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        if (event.getTarget().getClass() == EntityVillager.class && event.getEntityPlayer() instanceof EntityPlayerMP) {
            FFDNetwork.sendVillagerState((EntityPlayerMP)event.getEntityPlayer(), (EntityVillager)event.getTarget());
        } else if (event.getTarget().getClass() == EntityZombieVillager.class && event.getEntityPlayer() instanceof EntityPlayerMP) {
            FFDNetwork.sendVillagerState((EntityPlayerMP)event.getEntityPlayer(), (EntityZombieVillager)event.getTarget());
        }
    }

    public static void sync(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound current = FFDVillagerTypes.clientState(villager);
        if (current.equals((Object)LAST_STATE.get(villager))) {
            return;
        }
        LAST_STATE.put(villager, current);
        FFDNetwork.sendVillagerState(villager);
    }

    public static void refuseTrade(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.field_70170_p.field_72995_K) {
            return;
        }
        villager.getEntityData().func_74772_a("farmers_future_delight:unhappy_until", villager.field_70170_p.func_82737_E() + 40L);
        villager.func_184185_a(SoundEvents.field_187913_gm, 1.0f, (villager.func_70631_g_() ? 1.5f : 1.0f) + (villager.func_70681_au().nextFloat() - villager.func_70681_au().nextFloat()) * 0.2f);
        FFDVillagerTypes.sync(villager);
    }

    public static NBTTagCompound clientState(EntityVillager villager) {
        NBTTagCompound state = new NBTTagCompound();
        state.func_74778_a("type", FFDVillagerTypes.ensureType(villager));
        String profession = FFDProfessionWorkstations.isProfessionUnassigned(villager) ? "none" : ("minecraft:nitwit".equals(String.valueOf(villager.getProfessionForge().getRegistryName())) ? "nitwit" : (FFDModernVillagerTrades.canManage(villager) ? FFDModernVillagerTrades.getModernProfession(villager) : null));
        state.func_74757_a("modern", profession != null);
        state.func_74778_a("profession", profession == null ? "none" : profession);
        state.func_74768_a("level", FFDVillagerRestocking.getLevel(villager));
        state.func_74757_a("unassigned", FFDProfessionWorkstations.isProfessionUnassigned(villager));
        state.func_74778_a("profession_name", FFDVillagerTypes.professionNameKey(villager));
        state.func_74778_a("forge_profession", String.valueOf(villager.getProfessionForge().getRegistryName()));
        state.func_74768_a("career", ((Integer)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_175563_bv")).intValue());
        state.func_74768_a("career_level", ((Integer)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_175562_bw")).intValue());
        state.func_74757_a("sleeping", FFDVillagerHomes.isSleeping(villager));
        ItemStack display = EntityAIVillagerShowTrades.getDisplayedItem(villager);
        if (!display.func_190926_b()) {
            state.func_74782_a("trade_display", (NBTBase)display.func_77955_b(new NBTTagCompound()));
        }
        state.func_74772_a("unhappy_until", villager.getEntityData().func_74763_f("farmers_future_delight:unhappy_until"));
        BlockPos home = FFDVillagerHomes.getHome(villager);
        if (home != null) {
            state.func_74772_a("home", home.func_177986_g());
        }
        return state;
    }

    public static String professionNameKey(EntityVillager villager) {
        if (villager.field_70170_p.field_72995_K) {
            String key = villager.getEntityData().func_74775_l(CLIENT_STATE).func_74779_i("profession_name");
            return key.isEmpty() ? "entity.Villager.name" : key;
        }
        if (FFDProfessionWorkstations.isProfessionUnassigned(villager)) {
            return "ffd.villager.unemployed";
        }
        String career = FFDProfessionWorkstations.getCareerName(villager);
        return career == null ? "entity.Villager.name" : "entity.Villager." + career;
    }

    public static ITextComponent displayName(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || villager.getClass() != EntityVillager.class || villager.func_145818_k_()) {
            return null;
        }
        TextComponentTranslation result = new TextComponentTranslation(FFDVillagerTypes.professionNameKey(villager), new Object[0]);
        NBTTagCompound hover = new NBTTagCompound();
        hover.func_74778_a("id", villager.func_189512_bd());
        hover.func_74778_a("name", villager.func_70005_c_());
        ResourceLocation entityType = EntityList.func_191301_a((Entity)villager);
        if (entityType != null) {
            hover.func_74778_a("type", entityType.toString());
        }
        result.func_150256_b().func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_ENTITY, (ITextComponent)new TextComponentString(hover.toString())));
        result.func_150256_b().func_179989_a(villager.func_189512_bd());
        if (villager.func_96124_cp() != null) {
            result.func_150256_b().func_150238_a(villager.func_96124_cp().func_178775_l());
        }
        return result;
    }

    public static float eyeHeight(float original, EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && FFDVillagerHomes.isSleeping(villager) ? 0.2f : original;
    }

    public static void receiveClientState(EntityVillager villager, NBTTagCompound state) {
        if (!FFDConfig.modernVillagerSystem) {
            villager.getEntityData().func_82580_o(CLIENT_STATE);
            return;
        }
        VillagerRegistry.VillagerProfession profession = (VillagerRegistry.VillagerProfession)ForgeRegistries.VILLAGER_PROFESSIONS.getValue(new ResourceLocation(state.func_74779_i("forge_profession")));
        if (profession != null && profession != villager.getProfessionForge()) {
            villager.setProfession(profession);
        }
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)state.func_74762_e("career"), (String)"field_175563_bv");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)state.func_74762_e("career_level"), (String)"field_175562_bw");
        villager.getEntityData().func_74757_a("farmers_future_delight:workstation_unassigned", state.func_74767_n("unassigned"));
        villager.getEntityData().func_74782_a(CLIENT_STATE, (NBTBase)state.func_74737_b());
        villager.getEntityData().func_74772_a("farmers_future_delight:unhappy_until", state.func_74763_f("unhappy_until"));
        villager.getEntityData().func_74757_a("farmers_future_delight:sleeping", state.func_74767_n("sleeping"));
        if (state.func_150297_b("home", 99)) {
            NBTTagCompound home = new NBTTagCompound();
            home.func_74768_a("dimension", villager.field_71093_bK);
            home.func_74772_a("position", state.func_74763_f("home"));
            villager.getEntityData().func_74782_a("farmers_future_delight:home", (NBTBase)home);
        } else {
            villager.getEntityData().func_82580_o("farmers_future_delight:home");
        }
        FFDVillagerHomes.clientPose(villager);
    }
}

