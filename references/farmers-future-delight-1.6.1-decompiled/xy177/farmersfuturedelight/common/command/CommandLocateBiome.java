/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeProvider
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.AnvilChunkLoader
 *  net.minecraft.world.gen.ChunkProviderServer
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.command;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class CommandLocateBiome
extends CommandBase {
    private static final int MAX_RADIUS = 6400;
    private static final int HORIZONTAL_STEP = 32;
    private static final int VERTICAL_STEP = 16;

    public String func_71517_b() {
        return "locatebiome";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.locatebiome.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        Biome surfaceTarget;
        if (args.length != 1) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        String requested = CommandLocateBiome.normalize(args[0]);
        FFDVerticalBiome verticalTarget = CommandLocateBiome.verticalTarget(requested);
        Biome biome2 = surfaceTarget = verticalTarget == null ? (Biome)ForgeRegistries.BIOMES.getValue(new ResourceLocation(requested)) : null;
        if (verticalTarget == null && surfaceTarget == null) {
            throw new CommandException("commands.farmers_future_delight.locatebiome.invalid", new Object[]{requested});
        }
        World world = sender.func_130014_f_();
        boolean netherTarget = verticalTarget != null && verticalTarget.definition().getCategory() == VerticalBiomeDefinition.Category.NETHER;
        boolean apiNether = NetherApiCompat.isWorld(world);
        if (netherTarget && !apiNether && !NetherGeneration.isModern(world)) {
            throw new CommandException("commands.farmers_future_delight.locatebiome.nether_only", new Object[]{requested});
        }
        if (!(verticalTarget == null || netherTarget || FFDHeightHooks.isExtended(world) || DeepCaves.isDeepCaves(world))) {
            throw new CommandException("commands.farmers_future_delight.locatebiome.extended_only", new Object[]{requested});
        }
        BlockPos origin = sender.func_180425_c();
        BlockPos found = verticalTarget == null ? CommandLocateBiome.findSurfaceBiome(world, origin, biome -> biome == surfaceTarget, apiNether) : (apiNether && netherTarget ? CommandLocateBiome.findSurfaceBiome(world, origin, biome -> NetherApiCompat.verticalBiome(biome) == verticalTarget, true) : CommandLocateBiome.findVerticalBiome(world, origin, verticalTarget));
        if (found == null) {
            throw new CommandException("commands.farmers_future_delight.locatebiome.not_found", new Object[]{requested, 6400});
        }
        int distance = (int)Math.round(Math.sqrt(origin.func_177951_i((Vec3i)found)));
        CommandLocateBiome.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.locatebiome.success", (Object[])new Object[]{requested, found.func_177958_n(), found.func_177956_o(), found.func_177952_p(), distance});
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length != 1) {
            return Collections.emptyList();
        }
        ArrayList<String> ids = new ArrayList<String>();
        for (Biome biome : ForgeRegistries.BIOMES.getValuesCollection()) {
            if (biome.getRegistryName() == null) continue;
            ids.add(biome.getRegistryName().toString());
        }
        for (FFDVerticalBiome biome : FFDVerticalBiome.values()) {
            if (biome == FFDVerticalBiome.NONE || !biome.isCave() && biome.definition().getSelectionRule() == null || ids.contains(biome.registryName().toString())) continue;
            ids.add(biome.registryName().toString());
        }
        if (FFDVerticalBiome.byRegistryName(new ResourceLocation("farmers_future_delight:deep_dark")) != FFDVerticalBiome.NONE) {
            ids.add("minecraft:deep_dark");
        }
        Collections.sort(ids);
        return CommandLocateBiome.func_175762_a((String[])args, ids);
    }

    @Nullable
    private static BlockPos findSurfaceBiome(World world, BlockPos origin, Predicate<Biome> target, boolean apiNether) {
        int netherY = apiNether ? Math.max(0, Math.min(origin.func_177956_o(), world.field_73011_w.getActualHeight() - 1)) : 0;
        int originX = Math.floorDiv(origin.func_177958_n(), 32) * 32;
        int originZ = Math.floorDiv(origin.func_177952_p(), 32) * 32;
        int rings = 200;
        for (int ring = 0; ring <= rings; ++ring) {
            BlockPos best = null;
            double bestDistance = Double.MAX_VALUE;
            for (int dz = -ring; dz <= ring; ++dz) {
                for (int dx = -ring; dx <= ring; ++dx) {
                    int y;
                    BlockPos candidate;
                    double distance;
                    int z;
                    int x;
                    if (ring != 0 && Math.max(Math.abs(dx), Math.abs(dz)) != ring || !CommandLocateBiome.matchesSurfaceBiome(world, new BlockPos(x = originX + dx * 32, 0, z = originZ + dz * 32), target, apiNether) || !((distance = origin.func_177951_i((Vec3i)(candidate = new BlockPos(x, y = apiNether ? netherY : CommandLocateBiome.surfaceY(world, x, z), z)))) < bestDistance)) continue;
                    bestDistance = distance;
                    best = candidate;
                }
            }
            if (best == null) continue;
            return best;
        }
        return null;
    }

    private static boolean matchesSurfaceBiome(World world, BlockPos pos, Predicate<Biome> target, boolean apiNether) {
        int z;
        BiomeProvider biomes = world.func_72959_q();
        if (!(world instanceof WorldServer)) {
            return target.test(biomes.func_180631_a(pos));
        }
        ChunkProviderServer chunks = ((WorldServer)world).func_72863_F();
        int x = pos.func_177958_n() >> 4;
        Chunk loaded = (Chunk)chunks.field_73244_f.get(ChunkPos.func_77272_a((int)x, (int)(z = pos.func_177952_p() >> 4)));
        if (loaded != null) {
            return target.test(loaded.func_177411_a(pos, biomes));
        }
        if (!apiNether && !target.test(biomes.func_180631_a(pos))) {
            return false;
        }
        if (!(chunks.field_73247_e instanceof AnvilChunkLoader) || !chunks.func_191062_e(x, z)) {
            return apiNether ? target.test(biomes.func_180631_a(pos)) : true;
        }
        try {
            Object[] saved = ((AnvilChunkLoader)chunks.field_73247_e).loadChunk__Async(world, x, z);
            return saved != null && target.test(((Chunk)saved[0]).func_177411_a(pos, biomes));
        }
        catch (IOException exception) {
            LogManager.getLogger((String)"FFD Locate Biome").warn("Cannot read biome of chunk {}, {}", (Object)x, (Object)z, (Object)exception);
            return false;
        }
    }

    @Nullable
    private static BlockPos findVerticalBiome(World world, BlockPos origin, FFDVerticalBiome target) {
        int minimumY = FFDHeightHooks.minY(world);
        int maximumY = DeepCaves.isDeepCaves(world) ? 126 : FFDHeightHooks.maxYExclusive(world);
        int originX = Math.floorDiv(origin.func_177958_n(), 32) * 32;
        int originZ = Math.floorDiv(origin.func_177952_p(), 32) * 32;
        int rings = 200;
        for (int ring = 0; ring <= rings; ++ring) {
            BlockPos best = null;
            double bestDistance = Double.MAX_VALUE;
            for (int dz = -ring; dz <= ring; ++dz) {
                for (int dx = -ring; dx <= ring; ++dx) {
                    if (ring != 0 && Math.max(Math.abs(dx), Math.abs(dz)) != ring) continue;
                    int x = originX + dx * 32;
                    int z = originZ + dz * 32;
                    for (int y = minimumY; y < maximumY; y += 16) {
                        double distance;
                        BlockPos candidate = new BlockPos(x, y, z);
                        if (FFDVerticalBiomeManager.getBiome(world, candidate) != target || !((distance = origin.func_177951_i((Vec3i)candidate)) < bestDistance)) continue;
                        bestDistance = distance;
                        best = candidate;
                    }
                }
            }
            if (best == null) continue;
            return best;
        }
        return null;
    }

    private static int surfaceY(World world, int x, int z) {
        if (world.func_72959_q() instanceof FFDModernBiomeProvider) {
            FFDModernWorldgenData data = ((FFDModernBiomeProvider)world.func_72959_q()).worldgenData();
            int y = data.preliminarySurfaceLevel(x, z);
            return Math.max(FFDHeightHooks.minY(world), Math.min(FFDHeightHooks.maxYExclusive(world) - 1, y));
        }
        return world.func_181545_F();
    }

    @Nullable
    private static FFDVerticalBiome verticalTarget(String id) {
        if ("minecraft:deep_dark".equals(id)) {
            return FFDVerticalBiome.byRegistryName(new ResourceLocation("farmers_future_delight:deep_dark"));
        }
        FFDVerticalBiome biome = FFDVerticalBiome.byRegistryName(new ResourceLocation(id));
        return biome != FFDVerticalBiome.NONE && (biome.isCave() || biome.definition().getSelectionRule() != null) ? biome : null;
    }

    private static String normalize(String id) {
        return id.indexOf(58) < 0 ? "minecraft:" + id : id;
    }
}

