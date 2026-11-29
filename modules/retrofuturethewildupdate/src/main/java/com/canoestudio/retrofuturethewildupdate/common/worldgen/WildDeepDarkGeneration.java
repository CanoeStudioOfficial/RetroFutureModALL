package com.canoestudio.retrofuturethewildupdate.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.api.biome.VerticalBiomeGenerationContext;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkVeinBlock;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildSculkSpread;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public final class WildDeepDarkGeneration {
    private static final EnumFacing[] DIRECTIONS = EnumFacing.values();
    private static final BlockPos[] MOVEMENT_OFFSETS =
            movementOffsets();

    private WildDeepDarkGeneration() {
    }

    public static void generate(VerticalBiomeGenerationContext context) {
        int sourceRadius = 2;
        Long2ObjectOpenHashMap<IBlockState> placements =
                new Long2ObjectOpenHashMap<>();
        for (int sourceX = context.getChunkX() - sourceRadius;
             sourceX <= context.getChunkX() + sourceRadius; sourceX++) {
            for (int sourceZ = context.getChunkZ() - sourceRadius;
                 sourceZ <= context.getChunkZ() + sourceRadius; sourceZ++) {
                if (!containsDeepDark(context, sourceX, sourceZ)) {
                    continue;
                }
                Planning planning = new Planning(context);
                Random random = sourceRandom(context.getWorldSeed(),
                        sourceX, sourceZ);
                planFeatures(planning, sourceX, sourceZ, random);
                mergePlacements(context, planning.changes, placements);
                planning.changes.clear();
                planning.base.clear();
            }
        }
        apply(context, placements);
    }

    private static boolean containsDeepDark(
            VerticalBiomeGenerationContext context, int chunkX,
            int chunkZ) {
        int centerX = (chunkX << 4) + 8;
        int centerZ = (chunkZ << 4) + 8;
        for (int y = context.getMinY(); y < context.getMaxYExclusive();
             y += 16) {
            if (isDeepDark(context, centerX, y, centerZ)) {
                return true;
            }
        }
        return false;
    }

    private static void planFeatures(Planning access, int chunkX,
                                     int chunkZ, Random random) {
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        Random veinRandom = new Random(random.nextLong());
        Random patchRandom = new Random(random.nextLong());
        int veinAttempts = 204 + veinRandom.nextInt(46);
        for (int attempt = 0; attempt < veinAttempts; attempt++) {
            int x = startX + veinRandom.nextInt(16);
            int y = sampleFeatureY(veinRandom, access);
            int z = startZ + veinRandom.nextInt(16);
            if (isDeepDark(access, x, y, z)
                    && isPlantSpace(access.getState(x, y, z))) {
                placeVeinFeature(access, x, y, z, veinRandom);
            }
        }
        for (int attempt = 0; attempt < 256; attempt++) {
            int x = startX + patchRandom.nextInt(16);
            int y = sampleFeatureY(patchRandom, access);
            int z = startZ + patchRandom.nextInt(16);
            seedPatch(access, x, y, z, patchRandom);
        }
    }

    private static void mergePlacements(
            VerticalBiomeGenerationContext context,
            Long2ObjectOpenHashMap<IBlockState> changes,
            Long2ObjectOpenHashMap<IBlockState> placements) {
        int minX = (context.getChunkX() << 4) - 1;
        int minZ = (context.getChunkZ() << 4) - 1;
        for (Long2ObjectMap.Entry<IBlockState> change
                : changes.long2ObjectEntrySet()) {
            IBlockState state = change.getValue();
            if (isPlantSpace(state)) {
                continue;
            }
            BlockPos pos = BlockPos.fromLong(change.getLongKey());
            if (pos.getX() < minX || pos.getX() > minX + 17
                    || pos.getZ() < minZ || pos.getZ() > minZ + 17) {
                continue;
            }
            IBlockState previous = placements.get(change.getLongKey());
            if (previous == null) {
                placements.put(change.getLongKey(), state);
            } else if (previous.getBlock()
                    instanceof WildSculkVeinBlock
                    && state.getBlock() instanceof WildSculkVeinBlock) {
                placements.put(change.getLongKey(),
                        WildSculkVeinBlock.stateFor(
                                WildSculkVeinBlock.mask(previous)
                                        | WildSculkVeinBlock.mask(state),
                                WaterloggedBlockApi.isWaterlogged(previous)
                                        || WaterloggedBlockApi
                                        .isWaterlogged(state)));
            } else if (state.getBlock()
                    instanceof WildSculkVeinBlock) {
                placements.put(change.getLongKey(), state);
            }
        }
    }

    private static void apply(VerticalBiomeGenerationContext context,
                              Long2ObjectOpenHashMap<IBlockState> placements) {
        for (Long2ObjectMap.Entry<IBlockState> entry
                : placements.long2ObjectEntrySet()) {
            IBlockState state = entry.getValue();
            if (state.getBlock() != WildBlocks.SCULK) {
                continue;
            }
            BlockPos pos = BlockPos.fromLong(entry.getLongKey());
            if (context.isTargetChunk(pos.getX(), pos.getZ())
                    && isSculkSubstrate(
                            context.getBlockState(pos.getX(), pos.getY(),
                                    pos.getZ()))) {
                context.setBlockState(pos.getX(), pos.getY(), pos.getZ(),
                        state);
            }
        }
        for (Long2ObjectMap.Entry<IBlockState> entry
                : placements.long2ObjectEntrySet()) {
            IBlockState state = entry.getValue();
            Block block = state.getBlock();
            if (block == WildBlocks.SCULK) {
                continue;
            }
            BlockPos pos = BlockPos.fromLong(entry.getLongKey());
            int x = pos.getX();
            int y = pos.getY();
            int z = pos.getZ();
            if (!context.isTargetChunk(x, z)) {
                continue;
            }
            IBlockState existing = context.getBlockState(x, y, z);
            boolean sourceWater = isSourceWater(existing);
            boolean wet = sourceWater
                    || WaterloggedBlockApi.isWaterlogged(existing);
            if (block instanceof WildSculkVeinBlock) {
                if (!canSpreadSculkVeinInto(existing)) {
                    continue;
                }
                int faces = WildSculkVeinBlock.mask(existing);
                int planned = WildSculkVeinBlock.mask(state);
                for (EnumFacing face : DIRECTIONS) {
                    if ((planned & WildSculkVeinBlock.bit(face)) == 0) {
                        continue;
                    }
                    BlockPos support = pos.offset(face);
                    IBlockState neighbor = placements.get(
                            support.toLong());
                    if (neighbor == null) {
                        neighbor = context.getBlockState(
                                support.getX(), support.getY(),
                                support.getZ());
                    }
                    if (isSculkVeinSupport(neighbor)) {
                        faces |= WildSculkVeinBlock.bit(face);
                    }
                }
                if (faces == WildSculkVeinBlock.mask(existing)) {
                    continue;
                }
                state = WildSculkVeinBlock.stateFor(faces, wet);
            } else {
                if (!canSculkVeinOccupy(existing)) {
                    continue;
                }
                if (block == WildBlocks.SCULK_CATALYST) {
                    if (!isSolid(context.getBlockState(x, y - 1, z))) {
                        continue;
                    }
                } else {
                    if (context.getBlockState(x, y - 1, z).getBlock()
                            != WildBlocks.SCULK) {
                        continue;
                    }
                    IBlockState waterlogged =
                            WaterloggedBlockApi.withWaterlogged(
                                    state, wet);
                    if (waterlogged != null) {
                        state = waterlogged;
                    }
                }
            }
            context.setBlockState(x, y, z, state);
            if (sourceWater && block != WildBlocks.SCULK_CATALYST) {
                context.markFluidUpdate(x, y, z);
            }
        }
    }

    private static void placeVeinFeature(Planning access, int x, int y,
                                         int z, Random random) {
        EnumFacing[] directions = DIRECTIONS.clone();
        shuffle(directions, random);
        if (attachVein(access, x, y, z, directions, random)) {
            return;
        }
        for (EnumFacing search : directions) {
            EnumFacing[] placement = without(search.getOpposite());
            shuffle(placement, random);
            if (attachVein(access, x + search.getXOffset(),
                    y + search.getYOffset(),
                    z + search.getZOffset(), placement, random)) {
                return;
            }
        }
    }

    private static boolean attachVein(Planning access, int x, int y,
                                      int z, EnumFacing[] directions,
                                      Random random) {
        if (!validY(access, y)) {
            return false;
        }
        IBlockState existing = access.getState(x, y, z);
        if (!canSculkVeinOccupy(existing)) {
            return false;
        }
        for (EnumFacing face : directions) {
            if (!isSculkVeinSupport(access.getState(
                    x + face.getXOffset(), y + face.getYOffset(),
                    z + face.getZOffset()))) {
                continue;
            }
            if (!addVeinFace(access, x, y, z, face, existing)) {
                return false;
            }
            int faces = WildSculkVeinBlock.mask(
                    access.getState(x, y, z));
            EnumFacing[] spread = DIRECTIONS.clone();
            shuffle(spread, random);
            for (EnumFacing direction : spread) {
                if (spreadVein(access, x, y, z, face, direction, faces)) {
                    break;
                }
            }
            return true;
        }
        return false;
    }

    private static void spreadVeins(Planning access, int x, int y, int z,
                                    int sourceFaces) {
        for (EnumFacing start : DIRECTIONS) {
            if (sourceFaces >= 0
                    && (sourceFaces & WildSculkVeinBlock.bit(start)) == 0) {
                continue;
            }
            for (EnumFacing direction : DIRECTIONS) {
                spreadVein(access, x, y, z, start, direction, sourceFaces);
            }
        }
    }

    private static boolean spreadVein(Planning access, int x, int y, int z,
                                      EnumFacing start, EnumFacing direction,
                                      int sourceFaces) {
        if (direction.getAxis() == start.getAxis()
                || sourceFaces >= 0
                && (sourceFaces & WildSculkVeinBlock.bit(direction)) != 0) {
            return false;
        }
        if (spreadVeinFace(access, x, y, z, direction, x, y, z)) {
            return true;
        }
        int neighborX = x + direction.getXOffset();
        int neighborY = y + direction.getYOffset();
        int neighborZ = z + direction.getZOffset();
        return spreadVeinFace(access, x, y, z, start, neighborX,
                neighborY, neighborZ)
                || spreadVeinFace(access, x, y, z,
                direction.getOpposite(),
                neighborX + start.getXOffset(),
                neighborY + start.getYOffset(),
                neighborZ + start.getZOffset());
    }

    private static boolean spreadVeinFace(Planning access,
                                          int sourceX, int sourceY,
                                          int sourceZ, EnumFacing face,
                                          int x, int y, int z) {
        if (!validY(access, y)
                || !canSpreadSculkVeinInto(access.getState(x, y, z))) {
            return false;
        }
        Block support = access.getState(x + face.getXOffset(),
                y + face.getYOffset(),
                z + face.getZOffset()).getBlock();
        if (support == WildBlocks.SCULK
                || support == WildBlocks.SCULK_CATALYST
                || support == Blocks.BEDROCK) {
            return false;
        }
        if (Math.abs(sourceX - x) + Math.abs(sourceY - y)
                + Math.abs(sourceZ - z) == 2
                && isSolid(access.getState(
                sourceX - face.getXOffset(),
                sourceY - face.getYOffset(),
                sourceZ - face.getZOffset()))) {
            return false;
        }
        return addVeinFace(access, x, y, z, face,
                access.getState(x, y, z));
    }

    private static boolean addVeinFace(Planning access, int x, int y, int z,
                                       EnumFacing face,
                                       IBlockState existing) {
        int faces = WildSculkVeinBlock.mask(existing);
        int next = WildSculkVeinBlock.bit(face);
        if ((faces & next) != 0 || !isSolid(access.getState(
                x + face.getXOffset(), y + face.getYOffset(),
                z + face.getZOffset()))) {
            return false;
        }
        access.setState(x, y, z, WildSculkVeinBlock.stateFor(
                faces | next, isSourceWater(existing)
                        || WaterloggedBlockApi.isWaterlogged(existing)));
        return true;
    }

    private static void seedPatch(Planning access, int originX,
                                  int originY, int originZ, Random random) {
        if (!isDeepDark(access, originX, originY, originZ)
                || !canSpreadFrom(access, originX, originY, originZ)) {
            return;
        }
        List<Cursor> cursors = new ArrayList<>(10);
        for (int index = 0; index < 10; index++) {
            cursors.add(new Cursor(originX, originY, originZ, 32));
        }
        for (int attempt = 0; attempt < 64 && !cursors.isEmpty();
             attempt++) {
            for (java.util.Iterator<Cursor> iterator =
                 cursors.iterator(); iterator.hasNext(); ) {
                Cursor cursor = iterator.next();
                cursor.update(access, originX, originY, originZ, random);
                if (cursor.charge <= 0) {
                    iterator.remove();
                }
            }
        }
        if (random.nextFloat() < 0.5F && validY(access, originY)
                && validY(access, originY - 1)
                && isSolid(access.getState(originX, originY - 1,
                originZ))) {
            access.setState(originX, originY, originZ,
                    WildBlocks.SCULK_CATALYST.getDefaultState());
        }
    }

    private static boolean canSpreadFrom(Planning access, int x, int y,
                                         int z) {
        IBlockState state = access.getState(x, y, z);
        if (isSculkBehavior(state)) {
            return true;
        }
        if (!isPlantSpace(state)) {
            return false;
        }
        for (EnumFacing face : DIRECTIONS) {
            if (isSolid(access.getState(x + face.getXOffset(),
                    y + face.getYOffset(),
                    z + face.getZOffset()))) {
                return true;
            }
        }
        return false;
    }

    private static void discharge(Planning access, int x, int y, int z) {
        if (!validY(access, y)) {
            return;
        }
        IBlockState state = access.getState(x, y, z);
        int remaining = WildSculkVeinBlock.mask(state);
        int original = remaining;
        for (EnumFacing face : DIRECTIONS) {
            if ((remaining & WildSculkVeinBlock.bit(face)) != 0
                    && access.getState(x + face.getXOffset(),
                    y + face.getYOffset(),
                    z + face.getZOffset()).getBlock()
                    == WildBlocks.SCULK) {
                remaining &= ~WildSculkVeinBlock.bit(face);
            }
        }
        if (remaining == original) {
            return;
        }
        if (remaining == 0) {
            access.setState(x, y, z,
                    WaterloggedBlockApi.isWaterlogged(state)
                            ? Blocks.WATER.getDefaultState()
                            : Blocks.AIR.getDefaultState());
        } else {
            access.setState(x, y, z, WildSculkVeinBlock.stateFor(
                    remaining, WaterloggedBlockApi.isWaterlogged(state)));
        }
    }

    private static boolean replaceSubstrate(Planning access, int veinX,
                                            int veinY, int veinZ, int faces,
                                            Random random) {
        EnumFacing[] supportFaces = DIRECTIONS.clone();
        shuffle(supportFaces, random);
        for (EnumFacing face : supportFaces) {
            if ((faces & WildSculkVeinBlock.bit(face)) == 0) {
                continue;
            }
            int x = veinX + face.getXOffset();
            int y = veinY + face.getYOffset();
            int z = veinZ + face.getZOffset();
            if (!validY(access, y)
                    || !isSculkSubstrate(access.getState(x, y, z))) {
                continue;
            }
            access.setState(x, y, z,
                    WildBlocks.SCULK.getDefaultState());
            spreadVeins(access, x, y, z, -1);
            for (EnumFacing adjacent : DIRECTIONS) {
                if (adjacent != face.getOpposite()) {
                    discharge(access,
                            x + adjacent.getXOffset(),
                            y + adjacent.getYOffset(),
                            z + adjacent.getZOffset());
                }
            }
            return true;
        }
        return false;
    }

    private static boolean hasSculkSubstrate(Planning access,
                                             BlockPos pos) {
        int faces = WildSculkVeinBlock.mask(access.getState(
                pos.getX(), pos.getY(), pos.getZ()));
        for (EnumFacing face : DIRECTIONS) {
            if ((faces & WildSculkVeinBlock.bit(face)) != 0
                    && isSculkSubstrate(access.getState(
                    pos.getX() + face.getXOffset(),
                    pos.getY() + face.getYOffset(),
                    pos.getZ() + face.getZOffset()))) {
                return true;
            }
        }
        return false;
    }

    private static BlockPos movementTarget(Planning access, int x, int y,
                                           int z, int originX, int originZ,
                                           Random random) {
        List<BlockPos> offsets = new ArrayList<>(
                java.util.Arrays.asList(MOVEMENT_OFFSETS));
        Collections.shuffle(offsets, random);
        for (BlockPos offset : offsets) {
            int targetX = x + offset.getX();
            int targetY = y + offset.getY();
            int targetZ = z + offset.getZ();
            int dx = targetX - originX;
            int dz = targetZ - originZ;
            BlockPos result = new BlockPos(targetX, targetY, targetZ);
            if (validY(access, targetY) && dx * dx + dz * dz <= 144
                    && isSculkBehavior(access.getState(
                    targetX, targetY, targetZ))
                    && movementUnobstructed(access, x, y, z, offset)
                    && hasSculkSubstrate(access, result)) {
                return result;
            }
        }
        return null;
    }

    private static boolean movementUnobstructed(Planning access, int x,
                                                int y, int z,
                                                BlockPos offset) {
        if (offset.getX() == 0 && offset.getY() == 0
                || offset.getX() == 0 && offset.getZ() == 0
                || offset.getY() == 0 && offset.getZ() == 0) {
            return true;
        }
        EnumFacing first = offset.getX() == 0 ? null
                : offset.getX() > 0 ? EnumFacing.EAST : EnumFacing.WEST;
        EnumFacing second = offset.getY() == 0 ? null
                : offset.getY() > 0 ? EnumFacing.UP : EnumFacing.DOWN;
        EnumFacing third = offset.getZ() == 0 ? null
                : offset.getZ() > 0 ? EnumFacing.SOUTH : EnumFacing.NORTH;
        return openFace(access, x, y, z, first)
                || openFace(access, x, y, z, second)
                || openFace(access, x, y, z, third);
    }

    private static boolean openFace(Planning access, int x, int y, int z,
                                    EnumFacing face) {
        return face != null && !isSolid(access.getState(
                x + face.getXOffset(), y + face.getYOffset(),
                z + face.getZOffset()));
    }

    private static boolean canPlaceGrowth(Planning access, int x, int y,
                                          int z) {
        if (!isPlantSpace(access.getState(x, y + 1, z))) {
            return false;
        }
        int inhibitors = 0;
        for (int dx = -4; dx <= 4; dx++) {
            for (int dy = 0; dy <= 2; dy++) {
                for (int dz = -4; dz <= 4; dz++) {
                    Block block = access.getState(x + dx, y + dy,
                            z + dz).getBlock();
                    if ((block == WildBlocks.SCULK_SENSOR
                            || block == WildBlocks.SCULK_SHRIEKER)
                            && ++inhibitors > 2) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private static boolean isDeepDark(Planning access, int x, int y,
                                      int z) {
        return access.getBiome(x, y, z)
                == RFCVerticalBiome.DEEP_DARK.definition();
    }

    private static boolean isDeepDark(
            VerticalBiomeGenerationContext context, int x, int y, int z) {
        return context.getBiome(x, y, z)
                == RFCVerticalBiome.DEEP_DARK.definition();
    }

    private static boolean validY(Planning access, int y) {
        return y >= access.context.getMinY()
                && y < access.context.getMaxYExclusive();
    }

    private static int sampleFeatureY(Random random, Planning access) {
        int min = Math.max(access.context.getMinY(), 0);
        int max = Math.min(access.context.getMaxYExclusive(), 256);
        return min + random.nextInt(Math.max(1, max - min));
    }

    private static int sampleFeatureY(Random random,
                                      VerticalBiomeGenerationContext context) {
        int min = Math.max(context.getMinY(), 0);
        int max = Math.min(context.getMaxYExclusive(), 256);
        return min + random.nextInt(Math.max(1, max - min));
    }

    private static boolean isPlantSpace(IBlockState state) {
        return state.getMaterial() == Material.AIR
                || isSourceWater(state);
    }

    private static boolean isSourceWater(IBlockState state) {
        return state.getBlock() == Blocks.WATER
                && state.getValue(BlockLiquid.LEVEL) == 0;
    }

    private static boolean isSolid(IBlockState state) {
        return state.getMaterial().blocksMovement()
                && !state.getMaterial().isLiquid();
    }

    private static boolean canSculkVeinOccupy(IBlockState state) {
        return isPlantSpace(state)
                || state.getBlock() instanceof WildSculkVeinBlock;
    }

    private static boolean canSpreadSculkVeinInto(IBlockState state) {
        Material material = state.getMaterial();
        return canSculkVeinOccupy(state)
                || material.isReplaceable() && !material.isLiquid()
                && !WaterloggedBlockApi.isWaterlogged(state);
    }

    private static boolean isSculkBehavior(IBlockState state) {
        return state.getBlock() == WildBlocks.SCULK
                || state.getBlock() instanceof WildSculkVeinBlock;
    }

    private static boolean isSculkSubstrate(IBlockState state) {
        return isSculkVeinSupport(state)
                || state.getBlock() == Blocks.DIRT
                || state.getBlock() == Blocks.GRAVEL;
    }

    private static boolean isSculkVeinSupport(IBlockState state) {
        Block block = state.getBlock();
        return block == WildBlocks.SCULK
                || block == WildBlocks.SCULK_CATALYST
                || block == Blocks.BEDROCK
                || isSolid(state)
                && state.isFullCube()
                && block != Blocks.LEAVES;
    }

    private static BlockPos[] movementOffsets() {
        List<BlockPos> offsets = new ArrayList<>(18);
        for (int z = -1; z <= 1; z++) {
            for (int y = -1; y <= 1; y++) {
                for (int x = -1; x <= 1; x++) {
                    int distance = Math.abs(x) + Math.abs(y)
                            + Math.abs(z);
                    if (distance == 1 || distance == 2) {
                        offsets.add(new BlockPos(x, y, z));
                    }
                }
            }
        }
        return offsets.toArray(new BlockPos[0]);
    }

    private static EnumFacing[] without(EnumFacing excluded) {
        EnumFacing[] result = new EnumFacing[DIRECTIONS.length - 1];
        int index = 0;
        for (EnumFacing face : DIRECTIONS) {
            if (face != excluded) {
                result[index++] = face;
            }
        }
        return result;
    }

    private static void shuffle(EnumFacing[] values, Random random) {
        for (int index = values.length - 1; index > 0; index--) {
            int selected = random.nextInt(index + 1);
            EnumFacing temporary = values[index];
            values[index] = values[selected];
            values[selected] = temporary;
        }
    }

    private static Random sourceRandom(long seed, int chunkX, int chunkZ) {
        return new Random(seed ^ (long) chunkX * 341873128712L
                ^ (long) chunkZ * 132897987541L
                ^ 0x3C6EF372FE94F82BL);
    }

    private static final class Cursor {
        private int x;
        private int y;
        private int z;
        private int charge;
        private int delay;
        private int previousFaces = -1;

        private Cursor(int x, int y, int z, int charge) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.charge = charge;
        }

        private void update(Planning access, int originX, int originY,
                            int originZ, Random random) {
            if (charge <= 0) {
                return;
            }
            if (delay > 0) {
                delay--;
                return;
            }
            IBlockState state = access.getState(x, y, z);
            if (state.getBlock() instanceof WildSculkVeinBlock) {
                spreadVeins(access, x, y, z,
                        WildSculkVeinBlock.mask(state));
            } else if (state.getBlock() == WildBlocks.SCULK
                    || previousFaces == 0) {
                spreadVeins(access, x, y, z, -1);
            } else if (isPlantSpace(state)) {
                for (EnumFacing face : DIRECTIONS) {
                    if (previousFaces < 0) {
                        spreadVeinFace(access, x, y, z, face,
                                x, y, z);
                    } else if ((previousFaces
                            & WildSculkVeinBlock.bit(face)) != 0) {
                        addVeinFace(access, x, y, z, face,
                                access.getState(x, y, z));
                    }
                }
            }
            state = access.getState(x, y, z);
            if (state.getBlock() instanceof WildSculkVeinBlock) {
                if (replaceSubstrate(access, x, y, z,
                        WildSculkVeinBlock.mask(state), random)) {
                    charge--;
                } else if (random.nextInt(5) == 0) {
                    charge /= 2;
                }
            } else if (state.getBlock() == WildBlocks.SCULK) {
                useCharge(access, originX, originY, originZ, random);
            }
            if (charge <= 0) {
                discharge(access, x, y, z);
                return;
            }
            BlockPos target = movementTarget(access, x, y, z, originX,
                    originZ, random);
            discharge(access, x, y, z);
            if (target == null) {
                charge = 0;
                return;
            }
            x = target.getX();
            y = target.getY();
            z = target.getZ();
            previousFaces = WildSculkVeinBlock.mask(
                    access.getState(x, y, z));
            delay = 1;
        }

        private void useCharge(Planning access, int originX, int originY,
                               int originZ, Random random) {
            if (random.nextInt(5) != 0) {
                return;
            }
            int dx = x - originX;
            int dy = y - originY;
            int dz = z - originZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance < 1.0D || !canPlaceGrowth(access, x, y, z)) {
                if (random.nextInt(10) != 0) {
                    return;
                }
                if (distance < 1.0D) {
                    charge--;
                } else {
                    double falloff = (distance - 1.0D) / 23.0D;
                    double factor = Math.min(1.0D, falloff * falloff);
                    charge -= Math.max(1,
                            (int) (charge * factor * 0.5D));
                }
                return;
            }
            if (random.nextInt(50) < charge && validY(access, y + 1)) {
                access.setState(x, y + 1, z, WildSculkSpread.growth(
                        random, true,
                        isSourceWater(access.getState(x, y + 1, z))));
            }
            charge = Math.max(0, charge - 50);
        }
    }

    private static final class Planning {
        private final VerticalBiomeGenerationContext context;
        private final Long2ObjectOpenHashMap<IBlockState> changes =
                new Long2ObjectOpenHashMap<>();
        private final Long2ObjectOpenHashMap<IBlockState> base =
                new Long2ObjectOpenHashMap<>();

        private Planning(VerticalBiomeGenerationContext context) {
            this.context = context;
        }

        private IBlockState getState(int x, int y, int z) {
            if (y < context.getMinY()
                    || y >= context.getMaxYExclusive()) {
                return Blocks.AIR.getDefaultState();
            }
            long key = new BlockPos(x, y, z).toLong();
            IBlockState state = changes.get(key);
            if (state == null) {
                state = base.get(key);
                if (state == null) {
                    state = context.getBlockState(x, y, z);
                    base.put(key, state);
                }
            }
            return state;
        }

        private void setState(int x, int y, int z, IBlockState state) {
            changes.put(new BlockPos(x, y, z).toLong(), state);
        }

        private Object getBiome(int x, int y, int z) {
            return context.getBiome(x, y, z);
        }
    }
}
