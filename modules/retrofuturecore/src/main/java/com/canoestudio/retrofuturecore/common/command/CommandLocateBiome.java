package com.canoestudio.retrofuturecore.common.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.annotation.Nullable;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturecore.api.biome.VerticalBiomeDefinition;
import com.canoestudio.retrofuturecore.common.world.biome.RFCModernBiomeProvider;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeManager;
import com.canoestudio.retrofuturecore.common.world.nether.NetherGeneration;
import com.canoestudio.retrofuturecore.common.world.terrain.RFCModernWorldgenData;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public final class CommandLocateBiome extends CommandBase {
    private static final int MAX_RADIUS = 6400;
    private static final int HORIZONTAL_STEP = 32;
    private static final int VERTICAL_STEP = 16;
    @Override
    public String getName() {
        return "locatebiome";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "commands.retrofuturecore.locatebiome.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args)
            throws CommandException {
        if (args.length != 1) {
            throw new WrongUsageException(getUsage(sender));
        }

        String requested = normalize(args[0]);
        RFCVerticalBiome verticalTarget = verticalTarget(requested);
        Biome surfaceTarget = verticalTarget == null
                ? ForgeRegistries.BIOMES.getValue(new ResourceLocation(requested)) : null;
        if (verticalTarget == null && surfaceTarget == null) {
            throw new CommandException(
                    "commands.retrofuturecore.locatebiome.invalid", requested);
        }

        World world = sender.getEntityWorld();
        boolean netherTarget = verticalTarget != null
                && verticalTarget.definition().getCategory() == VerticalBiomeDefinition.Category.NETHER;
        if (netherTarget && !NetherGeneration.isModern(world)) {
            throw new CommandException(
                    "commands.retrofuturecore.locatebiome.nether_only", requested);
        }
        if (verticalTarget != null && !netherTarget && !RFCHeightHooks.isExtended(world)) {
            throw new CommandException(
                    "commands.retrofuturecore.locatebiome.extended_only", requested);
        }

        BlockPos origin = sender.getPosition();
        BlockPos found = verticalTarget == null
                ? findSurfaceBiome(world, origin, surfaceTarget)
                : findVerticalBiome(world, origin, verticalTarget);
        if (found == null) {
            throw new CommandException(
                    "commands.retrofuturecore.locatebiome.not_found", requested,
                    MAX_RADIUS);
        }

        int distance = (int) Math.round(Math.sqrt(origin.distanceSq(found)));
        notifyCommandListener(sender, this,
                "commands.retrofuturecore.locatebiome.success",
                requested, found.getX(), found.getY(), found.getZ(), distance);
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender,
                                           String[] args, @Nullable BlockPos targetPos) {
        if (args.length != 1) {
            return Collections.emptyList();
        }
        List<String> ids = new ArrayList<>();
        for (Biome biome : ForgeRegistries.BIOMES.getValuesCollection()) {
            if (biome.getRegistryName() != null) {
                ids.add(biome.getRegistryName().toString());
            }
        }
        for (RFCVerticalBiome biome : RFCVerticalBiome.values()) {
            if (biome != RFCVerticalBiome.NONE
                    && (biome.isCave() || biome.definition().getSelectionRule() != null)
                    && !ids.contains(biome.registryName().toString())) {
                ids.add(biome.registryName().toString());
            }
        }
        if (!ids.contains("minecraft:deep_dark")) {
            ids.add("minecraft:deep_dark");
        }
        Collections.sort(ids);
        return getListOfStringsMatchingLastWord(args, ids);
    }

    @Nullable
    private static BlockPos findSurfaceBiome(World world, BlockPos origin, Biome target) {
        int originX = Math.floorDiv(origin.getX(), HORIZONTAL_STEP) * HORIZONTAL_STEP;
        int originZ = Math.floorDiv(origin.getZ(), HORIZONTAL_STEP) * HORIZONTAL_STEP;
        int rings = MAX_RADIUS / HORIZONTAL_STEP;
        for (int ring = 0; ring <= rings; ring++) {
            BlockPos best = null;
            double bestDistance = Double.MAX_VALUE;
            for (int dz = -ring; dz <= ring; dz++) {
                for (int dx = -ring; dx <= ring; dx++) {
                    if (ring != 0 && Math.max(Math.abs(dx), Math.abs(dz)) != ring) {
                        continue;
                    }
                    int x = originX + dx * HORIZONTAL_STEP;
                    int z = originZ + dz * HORIZONTAL_STEP;
                    if (world.getBiomeProvider().getBiome(new BlockPos(x, 0, z)) != target) {
                        continue;
                    }
                    int y = surfaceY(world, x, z);
                    BlockPos candidate = new BlockPos(x, y, z);
                    double distance = origin.distanceSq(candidate);
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        best = candidate;
                    }
                }
            }
            if (best != null) {
                return best;
            }
        }
        return null;
    }

    @Nullable
    private static BlockPos findVerticalBiome(World world, BlockPos origin,
                                              RFCVerticalBiome target) {
        int minimumY = RFCHeightHooks.minY(world);
        int maximumY = RFCHeightHooks.maxYExclusive(world);
        int originX = Math.floorDiv(origin.getX(), HORIZONTAL_STEP) * HORIZONTAL_STEP;
        int originZ = Math.floorDiv(origin.getZ(), HORIZONTAL_STEP) * HORIZONTAL_STEP;
        int rings = MAX_RADIUS / HORIZONTAL_STEP;
        for (int ring = 0; ring <= rings; ring++) {
            BlockPos best = null;
            double bestDistance = Double.MAX_VALUE;
            for (int dz = -ring; dz <= ring; dz++) {
                for (int dx = -ring; dx <= ring; dx++) {
                    if (ring != 0 && Math.max(Math.abs(dx), Math.abs(dz)) != ring) {
                        continue;
                    }
                    int x = originX + dx * HORIZONTAL_STEP;
                    int z = originZ + dz * HORIZONTAL_STEP;
                    for (int y = minimumY; y < maximumY; y += VERTICAL_STEP) {
                        BlockPos candidate = new BlockPos(x, y, z);
                        if (RFCVerticalBiomeManager.getBiome(world, candidate) != target) {
                            continue;
                        }
                        double distance = origin.distanceSq(candidate);
                        if (distance < bestDistance) {
                            bestDistance = distance;
                            best = candidate;
                        }
                    }
                }
            }
            if (best != null) {
                return best;
            }
        }
        return null;
    }

    private static int surfaceY(World world, int x, int z) {
        if (world.getBiomeProvider() instanceof RFCModernBiomeProvider) {
            RFCModernWorldgenData data =
                    ((RFCModernBiomeProvider) world.getBiomeProvider()).worldgenData();
            int y = data.preliminarySurfaceLevel(x, z);
            return Math.max(RFCHeightHooks.minY(world),
                    Math.min(RFCHeightHooks.maxYExclusive(world) - 1, y));
        }
        return world.getSeaLevel();
    }

    @Nullable
    private static RFCVerticalBiome verticalTarget(String id) {
        if ("minecraft:deep_dark".equals(id)) {
            return RFCVerticalBiome.DEEP_DARK;
        }
        RFCVerticalBiome biome = RFCVerticalBiome.byRegistryName(new ResourceLocation(id));
        return biome != RFCVerticalBiome.NONE
                && (biome.isCave() || biome.definition().getSelectionRule() != null)
                ? biome : null;
    }

    private static String normalize(String id) {
        return id.indexOf(':') < 0 ? "minecraft:" + id : id;
    }
}
