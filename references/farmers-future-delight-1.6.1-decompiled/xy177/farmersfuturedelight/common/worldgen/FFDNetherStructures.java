/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenNetherBridge
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenNetherBridge;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawStructureStart;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDNetherStructures {
    public static final String BASTION_NAME = "FFDBastionRemnant";
    private static final int SPACING = 27;
    private static final int SEPARATION = 4;
    private static final int SALT = 30084232;
    private static final Map<World, Bastion> BASTIONS = new WeakHashMap<World, Bastion>();
    private static final Set<ResourceLocation> LOOT_TABLES = new HashSet<ResourceLocation>();

    private FFDNetherStructures() {
    }

    public static void init() {
        for (String name : new String[]{"bastion_bridge", "bastion_hoglin_stable", "bastion_other", "bastion_treasure", "ruined_portal"}) {
            LOOT_TABLES.add(LootTableList.func_186375_a((ResourceLocation)new ResourceLocation("farmers_future_delight", "chests/" + name)));
        }
    }

    public static boolean isLootTable(ResourceLocation id) {
        return LOOT_TABLES.contains(id);
    }

    public static boolean bastionsEnabled() {
        return FFDConfig.bastionRemnantMode != FFDConfig.FeatureMode.DISABLED && FFDItems.effectiveBlockState(FFDBlocks.BLACKSTONE) != null && FFDItems.effectiveBlockState((Block)FFDBlocks.BASALT) != null;
    }

    public static boolean generatesBastions(World world) {
        return world instanceof WorldServer && (NetherGeneration.isModern(world) || NetherApiCompat.isWorld(world)) && FFDNetherStructures.bastionsEnabled() && world.func_72912_H().func_76089_r();
    }

    private static boolean candidate(World world, int chunkX, int chunkZ) {
        int regionZ;
        Random random;
        int regionX = Math.floorDiv(chunkX, 27);
        return regionX * 27 + (random = new Random((long)regionX * 341873128712L + (long)(regionZ = Math.floorDiv(chunkZ, 27)) * 132897987541L + world.func_72905_C() + 30084232L)).nextInt(23) == chunkX && regionZ * 27 + random.nextInt(23) == chunkZ;
    }

    private static int firstChoice(World world, int chunkX, int chunkZ) {
        Random random = new Random(world.func_72905_C());
        long first = random.nextLong();
        long second = random.nextLong();
        random.setSeed((long)chunkX * first ^ (long)chunkZ * second ^ world.func_72905_C());
        return random.nextInt(5);
    }

    private static boolean bastionBiome(World world, int chunkX, int chunkZ) {
        if (NetherGeneration.isModern(world)) {
            return NetherGeneration.source(world).get(chunkX * 16 + 8, 33, chunkZ * 16 + 8) != FFDVerticalBiome.BASALT_DELTAS;
        }
        Biome biome = world.func_72959_q().func_180631_a(new BlockPos(chunkX * 16 + 8, 33, chunkZ * 16 + 8));
        return NetherApiCompat.verticalBiome(biome) != FFDVerticalBiome.BASALT_DELTAS;
    }

    public static MapGenNetherBridge fortress() {
        return new Fortress();
    }

    public static MapGenStructure bastion() {
        return new Bastion();
    }

    public static void prepare(World world, int chunkX, int chunkZ) {
        if (FFDNetherStructures.bastionsEnabled()) {
            BASTIONS.computeIfAbsent(world, ignored -> new Bastion()).func_186125_a(world, chunkX, chunkZ, null);
        }
    }

    public static void populate(World world, int chunkX, int chunkZ, Random random) {
        if (FFDNetherStructures.bastionsEnabled()) {
            BASTIONS.computeIfAbsent(world, ignored -> new Bastion()).func_175794_a(world, random, new ChunkPos(chunkX, chunkZ));
        }
    }

    public static boolean isBastion(String name) {
        return "Bastion_Remnant".equals(name) || BASTION_NAME.equals(name) || "bastion_remnant".equals(name) || "farmers_future_delight:bastion_remnant".equals(name);
    }

    @Nullable
    public static BlockPos locate(World world, BlockPos pos, boolean unexplored) {
        if (!FFDNetherStructures.generatesBastions(world)) {
            return null;
        }
        if (NetherApiCompat.isWorld(world)) {
            return ((WorldServer)world).func_72863_F().field_186029_c.func_180513_a(world, BASTION_NAME, pos, unexplored);
        }
        return BASTIONS.computeIfAbsent(world, ignored -> new Bastion()).func_180706_b(world, pos, unexplored);
    }

    public static boolean inside(World world, BlockPos pos) {
        if (!FFDNetherStructures.generatesBastions(world)) {
            return false;
        }
        if (NetherApiCompat.isWorld(world)) {
            return ((WorldServer)world).func_72863_F().field_186029_c.func_193414_a(world, BASTION_NAME, pos);
        }
        Bastion bastion = BASTIONS.computeIfAbsent(world, ignored -> new Bastion());
        bastion.func_186125_a(world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4, null);
        return bastion.func_175795_b(pos);
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        BASTIONS.remove(event.getWorld());
    }

    private static final class Bastion
    extends MapGenStructure {
        private Bastion() {
        }

        public String func_143025_a() {
            return FFDNetherStructures.BASTION_NAME;
        }

        protected boolean func_75047_a(int chunkX, int chunkZ) {
            return FFDNetherStructures.candidate(this.field_75039_c, chunkX, chunkZ) && FFDNetherStructures.firstChoice(this.field_75039_c, chunkX, chunkZ) >= 2 && FFDNetherStructures.bastionBiome(this.field_75039_c, chunkX, chunkZ);
        }

        protected StructureStart func_75049_b(int chunkX, int chunkZ) {
            return new FFDJigsawStructureStart((WorldServer)this.field_75039_c, this.field_75038_b, chunkX, chunkZ, new ResourceLocation("farmers_future_delight", "bastion/starts"), 6, this.func_143025_a(), 33, 80);
        }

        public BlockPos func_180706_b(World level, BlockPos pos, boolean unexplored) {
            this.field_75039_c = level;
            return Bastion.func_191069_a((World)level, (MapGenStructure)this, (BlockPos)pos, (int)27, (int)4, (int)30084232, (boolean)false, (int)100, (boolean)unexplored);
        }
    }

    private static final class Fortress
    extends MapGenNetherBridge {
        private Fortress() {
        }

        protected boolean func_75047_a(int chunkX, int chunkZ) {
            return FFDNetherStructures.candidate(this.field_75039_c, chunkX, chunkZ) && (!FFDNetherStructures.bastionsEnabled() || FFDNetherStructures.firstChoice(this.field_75039_c, chunkX, chunkZ) < 2 || !FFDNetherStructures.bastionBiome(this.field_75039_c, chunkX, chunkZ));
        }

        public BlockPos func_180706_b(World level, BlockPos pos, boolean unexplored) {
            this.field_75039_c = level;
            return Fortress.func_191069_a((World)level, (MapGenStructure)this, (BlockPos)pos, (int)27, (int)4, (int)30084232, (boolean)false, (int)100, (boolean)unexplored);
        }
    }
}

