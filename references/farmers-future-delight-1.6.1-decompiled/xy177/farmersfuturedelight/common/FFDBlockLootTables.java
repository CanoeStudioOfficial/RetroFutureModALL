/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSyntaxException
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandReload
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.JsonUtils
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraft.world.storage.loot.LootTable
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.conditions.LootCondition$Serializer
 *  net.minecraft.world.storage.loot.conditions.LootConditionManager
 *  net.minecraftforge.event.CommandEvent
 *  net.minecraftforge.event.world.BlockEvent$HarvestDropsEvent
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandReload;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.world.biome.FFDBiomeCompatibility;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDBlockLootTables {
    private static final ThreadLocal<BlockLootContext> ACTIVE_CONTEXT = new ThreadLocal();
    private static final Set<ResourceLocation> REGISTERED_TABLES = new HashSet<ResourceLocation>();
    private static final Map<ResourceLocation, Boolean> BUILTIN_RESOURCE_CACHE = new HashMap<ResourceLocation, Boolean>();
    private static final Map<String, Boolean> WORLD_RESOURCE_CACHE = new HashMap<String, Boolean>();

    private FFDBlockLootTables() {
    }

    public static void registerConditions() {
        FFDBlockLootTables.registerCondition(new BlockStateProperty.Serializer());
        FFDBlockLootTables.registerCondition(new MatchTool.Serializer());
        FFDBlockLootTables.registerCondition(new LocationCheck.Serializer());
    }

    private static void registerCondition(LootCondition.Serializer<?> serializer) {
        try {
            LootConditionManager.func_186641_a((ResourceLocation)serializer.func_186602_a());
        }
        catch (IllegalArgumentException exception) {
            LootConditionManager.func_186639_a(serializer);
        }
    }

    @SubscribeEvent
    public static void onCommand(CommandEvent event) {
        if (event.getCommand() instanceof CommandReload && event.getParameters().length == 0) {
            WORLD_RESOURCE_CACHE.clear();
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!(event.getWorld() instanceof WorldServer)) {
            return;
        }
        String prefix = ((WorldServer)event.getWorld()).func_72860_G().func_75765_b().getAbsolutePath() + '|';
        WORLD_RESOURCE_CACHE.keySet().removeIf(key -> key.startsWith(prefix));
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onBlockDrops(BlockEvent.HarvestDropsEvent event) {
        if (event.getWorld().field_72995_K || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer)event.getWorld();
        EntityPlayer player = event.getHarvester();
        ItemStack tool = player == null ? ItemStack.field_190927_a : player.func_184614_ca().func_77946_l();
        BlockPos pos = event.getPos();
        List<ItemStack> drops = FFDBlockLootTables.generateLoot(world, event.getState(), tool, player, new Vec3d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p()));
        if (drops == null) {
            return;
        }
        event.getDrops().clear();
        event.getDrops().addAll(drops);
    }

    public static List<ItemStack> generateLoot(WorldServer world, IBlockState state, ItemStack tool, EntityPlayer player) {
        return FFDBlockLootTables.generateLoot(world, state, tool, player, null);
    }

    public static List<ItemStack> generateLoot(WorldServer world, IBlockState state, ItemStack tool, EntityPlayer player, Vec3d origin) {
        ResourceLocation tableId = FFDBlockLootTables.tableId(state.func_177230_c());
        if (tableId == null) {
            return null;
        }
        return FFDBlockLootTables.generateTableLoot(world, tableId, state, tool, player, origin);
    }

    public static List<ItemStack> generateTableLoot(WorldServer world, ResourceLocation tableId, ItemStack tool, EntityPlayer player, Vec3d origin) {
        return FFDBlockLootTables.generateTableLoot(world, tableId, null, tool, player, origin);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static List<ItemStack> generateTableLoot(WorldServer world, ResourceLocation tableId, IBlockState state, ItemStack tool, EntityPlayer player, Vec3d origin) {
        FFDBlockLootTables.registerTable(tableId);
        if (!FFDBlockLootTables.hasResource(world, tableId)) {
            return null;
        }
        LootTable table = world.func_184146_ak().func_186521_a(tableId);
        if (table == LootTable.field_186464_a) {
            return null;
        }
        BlockLootContext previous = ACTIVE_CONTEXT.get();
        ACTIVE_CONTEXT.set(new BlockLootContext(world, state, tool.func_77946_l(), origin));
        try {
            LootContext.Builder builder = new LootContext.Builder(world);
            if (player != null) {
                builder.func_186472_a((Entity)player).func_186470_a(player).func_186469_a(player.func_184817_da());
            }
            List list = table.func_186462_a(world.field_73012_v, builder.func_186471_a());
            return list;
        }
        finally {
            if (previous == null) {
                ACTIVE_CONTEXT.remove();
            } else {
                ACTIVE_CONTEXT.set(previous);
            }
        }
    }

    public static boolean hasLootTable(World world, IBlockState state) {
        if (!(world instanceof WorldServer)) {
            return false;
        }
        WorldServer serverWorld = (WorldServer)world;
        ResourceLocation tableId = FFDBlockLootTables.tableId(state.func_177230_c());
        if (tableId == null) {
            return false;
        }
        FFDBlockLootTables.registerTable(tableId);
        if (!FFDBlockLootTables.hasResource(serverWorld, tableId)) {
            return false;
        }
        return serverWorld.func_184146_ak().func_186521_a(tableId) != LootTable.field_186464_a;
    }

    private static ResourceLocation tableId(Block block) {
        ResourceLocation blockId = block.getRegistryName();
        if (blockId == null || blockId.func_110623_a().contains("..")) {
            return null;
        }
        return new ResourceLocation(blockId.func_110624_b(), "blocks/" + blockId.func_110623_a());
    }

    private static boolean hasResource(WorldServer world, ResourceLocation tableId) {
        String path = tableId.func_110623_a();
        if (path.contains("..") || path.indexOf(46) >= 0) {
            return false;
        }
        String resourcePath = "/assets/" + tableId.func_110624_b() + "/loot_tables/" + path + ".json";
        Boolean builtIn = BUILTIN_RESOURCE_CACHE.get(tableId);
        if (builtIn == null) {
            builtIn = LootTable.class.getResource(resourcePath) != null;
            BUILTIN_RESOURCE_CACHE.put(tableId, builtIn);
        }
        if (builtIn.booleanValue()) {
            return true;
        }
        String worldKey = world.func_72860_G().func_75765_b().getAbsolutePath() + '|' + tableId;
        Boolean worldTable = WORLD_RESOURCE_CACHE.get(worldKey);
        if (worldTable != null) {
            return worldTable;
        }
        File root = new File(new File(world.func_72860_G().func_75765_b(), "data"), "loot_tables");
        worldTable = new File(new File(root, tableId.func_110624_b()), path + ".json").isFile();
        WORLD_RESOURCE_CACHE.put(worldKey, worldTable);
        return worldTable;
    }

    public static synchronized void registerTable(ResourceLocation tableId) {
        if (REGISTERED_TABLES.add(tableId) && !LootTableList.func_186374_a().contains(tableId)) {
            LootTableList.func_186375_a((ResourceLocation)tableId);
        }
    }

    private static BlockLootContext context() {
        return ACTIVE_CONTEXT.get();
    }

    private static final class EnchantmentRequirement {
        private final ResourceLocation id;
        private final int minimum;
        private final int maximum;

        private EnchantmentRequirement(ResourceLocation id, int minimum, int maximum) {
            this.id = id;
            this.minimum = minimum;
            this.maximum = maximum;
        }
    }

    private static final class LocationCheck
    implements LootCondition {
        private final Set<ResourceLocation> biomes;

        private LocationCheck(Set<ResourceLocation> biomes) {
            this.biomes = biomes;
        }

        public boolean func_186618_a(Random random, LootContext lootContext) {
            BlockLootContext context = FFDBlockLootTables.context();
            if (context == null || context.origin == null) {
                return false;
            }
            if (this.biomes.isEmpty()) {
                return true;
            }
            BlockPos position = new BlockPos(context.origin);
            for (ResourceLocation expected : this.biomes) {
                if (!FFDBiomeCompatibility.matches((World)context.world, position, expected)) continue;
                return true;
            }
            return false;
        }

        private static final class Serializer
        extends LootCondition.Serializer<LocationCheck> {
            private Serializer() {
                super(new ResourceLocation("minecraft", "location_check"), LocationCheck.class);
            }

            public void serialize(JsonObject object, LocationCheck condition, JsonSerializationContext context) {
                JsonObject predicate = new JsonObject();
                JsonArray biomes = new JsonArray();
                for (ResourceLocation biome : condition.biomes) {
                    biomes.add(biome.toString());
                }
                predicate.add("biomes", (JsonElement)biomes);
                object.add("predicate", (JsonElement)predicate);
            }

            public LocationCheck deserialize(JsonObject object, JsonDeserializationContext context) {
                JsonObject predicate = object.has("predicate") ? JsonUtils.func_152754_s((JsonObject)object, (String)"predicate") : new JsonObject();
                HashSet<ResourceLocation> biomes = new HashSet<ResourceLocation>();
                if (predicate.has("biome")) {
                    biomes.add(new ResourceLocation(JsonUtils.func_151200_h((JsonObject)predicate, (String)"biome")));
                }
                if (predicate.has("biomes")) {
                    for (JsonElement biome : JsonUtils.func_151214_t((JsonObject)predicate, (String)"biomes")) {
                        biomes.add(new ResourceLocation(biome.getAsString()));
                    }
                }
                for (Map.Entry entry : predicate.entrySet()) {
                    if ("biome".equals(entry.getKey()) || "biomes".equals(entry.getKey())) continue;
                    throw new JsonSyntaxException("Unsupported location_check predicate " + (String)entry.getKey());
                }
                return new LocationCheck(biomes);
            }
        }
    }

    private static final class MatchTool
    implements LootCondition {
        private final List<ResourceLocation> itemIds;
        private final Integer metadata;
        private final List<EnchantmentRequirement> enchantments;

        private MatchTool(List<ResourceLocation> itemIds, Integer metadata, List<EnchantmentRequirement> enchantments) {
            this.itemIds = itemIds;
            this.metadata = metadata;
            this.enchantments = enchantments;
        }

        public boolean func_186618_a(Random random, LootContext lootContext) {
            BlockLootContext context = FFDBlockLootTables.context();
            if (context == null || context.tool.func_190926_b()) {
                return false;
            }
            Item item = context.tool.func_77973_b();
            ResourceLocation itemId = item.getRegistryName();
            if (!(this.itemIds.isEmpty() || itemId != null && this.itemIds.contains(itemId))) {
                return false;
            }
            if (this.metadata != null && context.tool.func_77960_j() != this.metadata.intValue()) {
                return false;
            }
            for (EnchantmentRequirement requirement : this.enchantments) {
                Enchantment enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(requirement.id);
                if (enchantment == null) {
                    return false;
                }
                int level = EnchantmentHelper.func_77506_a((Enchantment)enchantment, (ItemStack)context.tool);
                if (level >= requirement.minimum && level <= requirement.maximum) continue;
                return false;
            }
            return true;
        }

        private static final class Serializer
        extends LootCondition.Serializer<MatchTool> {
            private Serializer() {
                super(new ResourceLocation("minecraft", "match_tool"), MatchTool.class);
            }

            public void serialize(JsonObject object, MatchTool condition, JsonSerializationContext context) {
                JsonObject predicate = new JsonObject();
                JsonArray items = new JsonArray();
                for (ResourceLocation itemId : condition.itemIds) {
                    items.add(itemId.toString());
                }
                if (items.size() > 0) {
                    predicate.add("items", (JsonElement)items);
                }
                if (condition.metadata != null) {
                    predicate.addProperty("data", (Number)condition.metadata);
                }
                if (!condition.enchantments.isEmpty()) {
                    JsonArray enchantments = new JsonArray();
                    for (EnchantmentRequirement requirement : condition.enchantments) {
                        JsonObject entry = new JsonObject();
                        entry.addProperty("enchantment", requirement.id.toString());
                        JsonObject levels = new JsonObject();
                        levels.addProperty("min", (Number)requirement.minimum);
                        levels.addProperty("max", (Number)requirement.maximum);
                        entry.add("levels", (JsonElement)levels);
                        enchantments.add((JsonElement)entry);
                    }
                    predicate.add("enchantments", (JsonElement)enchantments);
                }
                object.add("predicate", (JsonElement)predicate);
            }

            public MatchTool deserialize(JsonObject object, JsonDeserializationContext context) {
                JsonObject predicate = JsonUtils.func_152754_s((JsonObject)object, (String)"predicate");
                for (Object entry : predicate.entrySet()) {
                    if ("item".equals(entry.getKey()) || "items".equals(entry.getKey()) || "data".equals(entry.getKey()) || "enchantments".equals(entry.getKey())) continue;
                    throw new JsonSyntaxException("Unsupported match_tool predicate " + (String)entry.getKey());
                }
                ArrayList<ResourceLocation> itemIds = new ArrayList<ResourceLocation>();
                if (predicate.has("item")) {
                    itemIds.add(new ResourceLocation(JsonUtils.func_151200_h((JsonObject)predicate, (String)"item")));
                }
                if (predicate.has("items")) {
                    for (JsonElement entry : JsonUtils.func_151214_t((JsonObject)predicate, (String)"items")) {
                        itemIds.add(new ResourceLocation(entry.getAsString()));
                    }
                }
                Integer metadata = predicate.has("data") ? Integer.valueOf(JsonUtils.func_151203_m((JsonObject)predicate, (String)"data")) : null;
                ArrayList<EnchantmentRequirement> enchantments = new ArrayList<EnchantmentRequirement>();
                if (predicate.has("enchantments")) {
                    for (JsonElement element : JsonUtils.func_151214_t((JsonObject)predicate, (String)"enchantments")) {
                        JsonObject entry = JsonUtils.func_151210_l((JsonElement)element, (String)"enchantment");
                        ResourceLocation id = new ResourceLocation(JsonUtils.func_151200_h((JsonObject)entry, (String)"enchantment"));
                        int minimum = 1;
                        int maximum = Integer.MAX_VALUE;
                        if (entry.has("levels")) {
                            JsonObject levels = JsonUtils.func_152754_s((JsonObject)entry, (String)"levels");
                            if (levels.has("min")) {
                                minimum = JsonUtils.func_151203_m((JsonObject)levels, (String)"min");
                            }
                            if (levels.has("max")) {
                                maximum = JsonUtils.func_151203_m((JsonObject)levels, (String)"max");
                            }
                        }
                        enchantments.add(new EnchantmentRequirement(id, minimum, maximum));
                    }
                }
                return new MatchTool(itemIds, metadata, enchantments);
            }
        }
    }

    private static final class BlockStateProperty
    implements LootCondition {
        private final ResourceLocation blockId;
        private final Map<String, String> properties;

        private BlockStateProperty(ResourceLocation blockId, Map<String, String> properties) {
            this.blockId = blockId;
            this.properties = properties;
        }

        public boolean func_186618_a(Random random, LootContext lootContext) {
            BlockLootContext context = FFDBlockLootTables.context();
            if (context == null || context.state == null || !this.blockId.equals((Object)context.state.func_177230_c().getRegistryName())) {
                return false;
            }
            for (Map.Entry<String, String> propertyValue : this.properties.entrySet()) {
                IProperty<?> property = BlockStateProperty.findProperty(context.state.func_177230_c(), propertyValue.getKey());
                if (property != null && propertyValue.getValue().equals(BlockStateProperty.propertyName(context.state, property))) continue;
                return false;
            }
            return true;
        }

        private static IProperty<?> findProperty(Block block, String name) {
            for (IProperty property : block.func_176194_O().func_177623_d()) {
                if (!name.equals(property.func_177701_a())) continue;
                return property;
            }
            return null;
        }

        private static <T extends Comparable<T>> String propertyName(IBlockState state, IProperty<T> property) {
            return property.func_177702_a(state.func_177229_b(property));
        }

        private static final class Serializer
        extends LootCondition.Serializer<BlockStateProperty> {
            private Serializer() {
                super(new ResourceLocation("minecraft", "block_state_property"), BlockStateProperty.class);
            }

            public void serialize(JsonObject object, BlockStateProperty condition, JsonSerializationContext context) {
                object.addProperty("block", condition.blockId.toString());
                JsonObject properties = new JsonObject();
                for (Map.Entry entry : condition.properties.entrySet()) {
                    properties.addProperty((String)entry.getKey(), (String)entry.getValue());
                }
                object.add("properties", (JsonElement)properties);
            }

            public BlockStateProperty deserialize(JsonObject object, JsonDeserializationContext context) {
                ResourceLocation blockId = new ResourceLocation(JsonUtils.func_151200_h((JsonObject)object, (String)"block"));
                Block block = (Block)ForgeRegistries.BLOCKS.getValue(blockId);
                if (block == null) {
                    throw new JsonSyntaxException("Unknown block " + blockId);
                }
                HashMap properties = new HashMap();
                if (object.has("properties")) {
                    JsonObject propertyObject = JsonUtils.func_152754_s((JsonObject)object, (String)"properties");
                    for (Map.Entry entry : propertyObject.entrySet()) {
                        IProperty property = BlockStateProperty.findProperty(block, (String)entry.getKey());
                        String value = ((JsonElement)entry.getValue()).getAsString();
                        if (property == null || !Serializer.hasPropertyValue(property, value)) {
                            throw new JsonSyntaxException("Invalid property " + (String)entry.getKey() + "=" + value + " for " + blockId);
                        }
                        properties.put(entry.getKey(), value);
                    }
                }
                return new BlockStateProperty(blockId, properties);
            }

            private static <T extends Comparable<T>> boolean hasPropertyValue(IProperty<T> property, String value) {
                return property.func_185929_b(value).isPresent();
            }
        }
    }

    private static final class BlockLootContext {
        private final WorldServer world;
        private final IBlockState state;
        private final ItemStack tool;
        private final Vec3d origin;

        private BlockLootContext(WorldServer world, IBlockState state, ItemStack tool, Vec3d origin) {
            this.world = world;
            this.state = state;
            this.tool = tool;
            this.origin = origin;
        }
    }
}

