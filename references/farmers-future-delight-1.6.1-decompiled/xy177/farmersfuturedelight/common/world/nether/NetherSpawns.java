/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.entity.monster.EntityEnderman
 *  net.minecraft.entity.monster.EntityGhast
 *  net.minecraft.entity.monster.EntityMagmaCube
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntitySkeleton
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraftforge.common.util.EnumHelper
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingSpawnEvent$CheckSpawn
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.world.nether;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.entity.EntityStrider;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.world.nether.NetherMaterialNoise;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class NetherSpawns {
    private static final Map<FFDVerticalBiome, Table> TABLES = new HashMap<FFDVerticalBiome, Table>();
    private static final FFDVerticalBiome[] BIOMES = new FFDVerticalBiome[]{FFDVerticalBiome.NETHER_WASTES, FFDVerticalBiome.SOUL_SAND_VALLEY, FFDVerticalBiome.CRIMSON_FOREST, FFDVerticalBiome.WARPED_FOREST, FFDVerticalBiome.BASALT_DELTAS};
    private static final Map<World, Potential> POTENTIALS = new WeakHashMap<World, Potential>();
    private static final Set<Class<?>> REPLACED = new HashSet();
    private static EntityLiving.SpawnPlacementType lavaPlacement;

    private NetherSpawns() {
    }

    public static EntityLiving.SpawnPlacementType lavaPlacement() {
        if (lavaPlacement == null) {
            lavaPlacement = EnumHelper.addSpawnPlacementType((String)"FFD_IN_LAVA", (world, pos) -> world.func_180495_p(pos).func_185904_a() == Material.field_151587_i);
        }
        return lavaPlacement;
    }

    public static List<Biome.SpawnListEntry> get(FFDVerticalBiome biome, EnumCreatureType type) {
        return NetherSpawns.withModernSpawns(biome, type, NetherBiomeSource.legacy(biome).func_76747_a(type));
    }

    static List<Biome.SpawnListEntry> withModernSpawns(FFDVerticalBiome biome, EnumCreatureType type, List<Biome.SpawnListEntry> original) {
        Table table = NetherSpawns.table(biome);
        if (table == null) {
            return new ArrayList<Biome.SpawnListEntry>(original);
        }
        ArrayList<Biome.SpawnListEntry> result = new ArrayList<Biome.SpawnListEntry>();
        List<Biome.SpawnListEntry> modern = table.spawns.get(type);
        if (modern != null) {
            result.addAll(modern);
        }
        for (Biome.SpawnListEntry entry : original) {
            if (REPLACED.contains(entry.field_76300_b)) continue;
            result.add(entry);
        }
        return result;
    }

    private static Table table(FFDVerticalBiome biome) {
        if (TABLES.isEmpty()) {
            for (FFDVerticalBiome entry : BIOMES) {
                TABLES.put(entry, NetherSpawns.load(entry));
            }
        }
        return TABLES.get(biome);
    }

    private static Table load(FFDVerticalBiome biome) {
        Table result = new Table();
        JsonObject definition = NetherMaterialNoise.resource("biome/" + biome.registryPath()).getAsJsonObject("attributes").getAsJsonObject("minecraft:gameplay/natural_mob_spawns").getAsJsonObject("argument");
        for (Map.Entry category : definition.getAsJsonObject("spawns_by_category").entrySet()) {
            EnumCreatureType type = EnumCreatureType.valueOf((String)((String)category.getKey()).toUpperCase(Locale.ROOT));
            ArrayList<Biome.SpawnListEntry> entries = new ArrayList<Biome.SpawnListEntry>();
            for (JsonElement element : ((JsonElement)category.getValue()).getAsJsonArray()) {
                JsonObject entry = element.getAsJsonObject();
                Class<? extends EntityLiving> entity = NetherSpawns.entity(entry.get("type").getAsString());
                if (entity == null) continue;
                JsonElement count = entry.get("count");
                int minimum = count.isJsonPrimitive() ? count.getAsInt() : count.getAsJsonObject().get("min_inclusive").getAsInt();
                int maximum = count.isJsonPrimitive() ? minimum : count.getAsJsonObject().get("max_inclusive").getAsInt();
                entries.add(new Biome.SpawnListEntry(entity, entry.get("weight").getAsInt(), minimum, maximum));
                REPLACED.add(entity);
            }
            result.spawns.put(type, entries);
        }
        if (definition.has("spawn_costs")) {
            for (Map.Entry entry : definition.getAsJsonObject("spawn_costs").entrySet()) {
                Class<? extends EntityLiving> entity = NetherSpawns.entity((String)entry.getKey());
                JsonObject cost = ((JsonElement)entry.getValue()).getAsJsonObject();
                if (entity == null) continue;
                result.costs.put(entity, new Cost(cost.get("charge").getAsDouble(), cost.get("energy_budget").getAsDouble()));
            }
        }
        return result;
    }

    private static Class<? extends EntityLiving> entity(String name) {
        EntityEntry entry;
        String path = new ResourceLocation(name).func_110623_a();
        if ("zombified_piglin".equals(path)) {
            return EntityPigZombie.class;
        }
        if ("piglin".equals(path)) {
            if (FFDEntities.isLocalPiglinEnabled()) {
                return EntityPiglin.class;
            }
            entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.PIGLIN, path);
        } else if ("hoglin".equals(path)) {
            if (FFDEntities.isLocalHoglinEnabled()) {
                return EntityHoglin.class;
            }
            entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.HOGLIN, path);
        } else if ("strider".equals(path)) {
            if (FFDEntities.isLocalStriderEnabled()) {
                return EntityStrider.class;
            }
            entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.STRIDER, path);
        } else {
            entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(new ResourceLocation(name));
        }
        return entry != null && EntityLiving.class.isAssignableFrom(entry.getEntityClass()) ? entry.getEntityClass().asSubclass(EntityLiving.class) : null;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onNaturalSpawn(LivingSpawnEvent.CheckSpawn event) {
        World world = event.getWorld();
        if (world.field_72995_K || world.field_73011_w.getDimension() != -1 || event.isSpawner() || event.getResult() == Event.Result.DENY || FFDRaidCaptains.isEventSpawn(event.getEntityLiving()) || !NetherGeneration.isModern(world) && !NetherApiCompat.isWorld(world)) {
            return;
        }
        BlockPos pos = new BlockPos((double)event.getX(), (double)event.getY(), (double)event.getZ());
        Cost cost = NetherSpawns.cost(world, event.getEntityLiving().getClass(), pos);
        if (cost == null) {
            return;
        }
        Potential potential = POTENTIALS.get(world);
        if (potential == null || potential.tick != world.func_82737_E()) {
            potential = new Potential(world.func_82737_E());
            for (Entity entity : world.field_72996_f) {
                potential.add(world, entity);
            }
            POTENTIALS.put(world, potential);
        }
        double energy = 0.0;
        for (Point point : potential.points) {
            double distance = point.pos.func_177951_i((Vec3i)pos);
            if (distance == 0.0) {
                event.setResult(Event.Result.DENY);
                return;
            }
            energy += point.charge / Math.sqrt(distance);
        }
        if (energy * cost.charge > cost.budget) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K || event.getWorld().field_73011_w.getDimension() != -1 || !NetherGeneration.isModern(event.getWorld()) && !NetherApiCompat.isWorld(event.getWorld())) {
            return;
        }
        Potential potential = POTENTIALS.get(event.getWorld());
        if (potential != null && potential.tick == event.getWorld().func_82737_E()) {
            potential.add(event.getWorld(), event.getEntity());
        }
    }

    private static Cost cost(World world, Class<?> type, BlockPos pos) {
        FFDVerticalBiome biome = NetherGeneration.isModern(world) ? NetherGeneration.source(world).get(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p()) : NetherApiCompat.ownedBiome(world.func_180494_b(pos));
        if (biome == FFDVerticalBiome.NONE) {
            return null;
        }
        Table table = NetherSpawns.table(biome);
        return table == null ? null : table.costs.get(type);
    }

    static {
        Collections.addAll(REPLACED, EntityGhast.class, EntityPigZombie.class, EntityMagmaCube.class, EntityEnderman.class, EntitySkeleton.class, EntityPiglin.class, EntityHoglin.class, EntityStrider.class);
    }

    private static final class Table {
        final Map<EnumCreatureType, List<Biome.SpawnListEntry>> spawns = new EnumMap<EnumCreatureType, List<Biome.SpawnListEntry>>(EnumCreatureType.class);
        final Map<Class<?>, Cost> costs = new HashMap();

        private Table() {
        }
    }

    private static final class Cost {
        final double charge;
        final double budget;

        Cost(double charge, double budget) {
            this.charge = charge;
            this.budget = budget;
        }
    }

    private static final class Point {
        final BlockPos pos;
        final double charge;

        Point(BlockPos pos, double charge) {
            this.pos = pos;
            this.charge = charge;
        }
    }

    private static final class Potential {
        final long tick;
        final List<Point> points = new ArrayList<Point>();

        Potential(long tick) {
            this.tick = tick;
        }

        void add(World world, Entity entity) {
            if (!(entity instanceof EntityLiving) || ((EntityLiving)entity).func_104002_bU()) {
                return;
            }
            BlockPos pos = entity.func_180425_c();
            Cost cost = NetherSpawns.cost(world, entity.getClass(), pos);
            if (cost != null && cost.charge != 0.0) {
                this.points.add(new Point(pos, cost.charge));
            }
        }
    }
}

