package com.canoestudio.retrofuturethewildupdate.common.vibration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkShriekerBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkVeinBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStone;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class WildSculkSpread {
    public static final int MAX_CHARGE = 1000;
    private static final int MAX_DISTANCE = 1024;
    private static final List<BlockPos> NEIGHBORS = movementOffsets();
    private static final Set<Block> SUBSTRATES =
            new HashSet<>(Arrays.asList(
                    Blocks.DIRT, Blocks.GRASS,
                    Blocks.CLAY, Blocks.SAND, Blocks.GRAVEL,
                    Blocks.SANDSTONE, Blocks.MOSSY_COBBLESTONE,
                    Blocks.STONEBRICK, WildBlocks.MUD,
                    WildBlocks.MUDDY_MANGROVE_ROOTS,
                    RFCBlocks.ROOTED_DIRT, RFCBlocks.DEEPSLATE,
                    RFCBlocks.TUFF, RFCBlocks.CALCITE,
                    RFCBlocks.SMOOTH_BASALT, RFCBlocks.BASALT,
                    RFCBlocks.SOUL_SOIL, RFCBlocks.DRIPSTONE_BLOCK,
                    RFCBlocks.CRIMSON_NYLIUM, RFCBlocks.WARPED_NYLIUM,
                    RFCBlocks.MOSS_BLOCK, RFCBlocks.BLACKSTONE));

    private WildSculkSpread() {
    }

    private static List<BlockPos> movementOffsets() {
        List<BlockPos> offsets = new ArrayList<>(18);
        for (BlockPos offset : BlockPos.getAllInBox(
                new BlockPos(-1, -1, -1), new BlockPos(1, 1, 1))) {
            int distance = Math.abs(offset.getX())
                    + Math.abs(offset.getY()) + Math.abs(offset.getZ());
            if (distance == 1 || distance == 2) {
                offsets.add(offset);
            }
        }
        return offsets;
    }

    public static boolean isNaturalStone(IBlockState state) {
        if (state.getBlock() != Blocks.STONE) {
            return false;
        }
        BlockStone.EnumType variant = state.getValue(BlockStone.VARIANT);
        return variant == BlockStone.EnumType.STONE
                || variant == BlockStone.EnumType.GRANITE
                || variant == BlockStone.EnumType.DIORITE
                || variant == BlockStone.EnumType.ANDESITE;
    }

    public static boolean isReplaceableSubstrate(IBlockState state) {
        Block block = state.getBlock();
        if (block == Blocks.STONE) {
            return isNaturalStone(state);
        }
        return block == Blocks.SANDSTONE || block == Blocks.RED_SANDSTONE
                || SUBSTRATES.contains(block);
    }

    private static boolean isWorldgenSubstrate(IBlockState state) {
        Block block = state.getBlock();
        return isReplaceableSubstrate(state)
                || block == RFCBlocks.COBBLED_DEEPSLATE
                || block == RFCBlocks.POLISHED_DEEPSLATE
                || block == RFCBlocks.DEEPSLATE_BRICKS
                || block == RFCBlocks.CRACKED_DEEPSLATE_BRICKS
                || block == RFCBlocks.DEEPSLATE_TILES
                || block == RFCBlocks.CRACKED_DEEPSLATE_TILES;
    }

    private static boolean ordinarySculk(IBlockState state) {
        return state.getBlock() == WildBlocks.SCULK;
    }

    private static boolean canSpreadFace(World world, BlockPos start,
                                         BlockPos target, EnumFacing face,
                                         boolean replacePlants) {
        if (!world.isBlockLoaded(target)
                || !world.isBlockLoaded(target.offset(face))) {
            return false;
        }
        Block support = world.getBlockState(target.offset(face)).getBlock();
        if (support == WildBlocks.SCULK
                || support == WildBlocks.SCULK_CATALYST
                || support == Blocks.BEDROCK) {
            return false;
        }
        if (start.distanceSq(target) == 2.0D
                && !openSide(world, start, face.getOpposite())) {
            return false;
        }
        return WildSculkVeinBlock.growFace(world, target, face,
                replacePlants);
    }

    private static boolean growVeins(World world, BlockPos pos, int faces,
                                     int previousFaces, boolean nonVein,
                                     boolean sameOnly) {
        boolean changed = false;
        if (nonVein && previousFaces > 0 && sameOnly) {
            IBlockState state = world.getBlockState(pos);
            if (state.getMaterial() != Material.AIR
                    && !WildSculkVeinBlock.isSourceWater(state)) {
                return false;
            }
            for (EnumFacing face : EnumFacing.values()) {
                if ((previousFaces & WildSculkVeinBlock.bit(face)) != 0) {
                    changed |= WildSculkVeinBlock.growFace(world, pos, face,
                            false);
                }
            }
            return changed;
        }
        for (EnumFacing sourceFace : EnumFacing.values()) {
            if (!nonVein
                    && (faces & WildSculkVeinBlock.bit(sourceFace)) == 0) {
                continue;
            }
            for (EnumFacing toward : EnumFacing.values()) {
                if (toward.getAxis() == sourceFace.getAxis()
                        || !nonVein
                        && (faces & WildSculkVeinBlock.bit(toward)) != 0) {
                    continue;
                }
                if (canSpreadFace(world, pos, pos, toward, true)) {
                    changed = true;
                    continue;
                }
                if (sameOnly) {
                    continue;
                }
                BlockPos adjacent = pos.offset(toward);
                if (canSpreadFace(world, pos, adjacent, sourceFace, true)) {
                    changed = true;
                    continue;
                }
                if (canSpreadFace(world, pos,
                        adjacent.offset(sourceFace), toward.getOpposite(),
                        true)) {
                    changed = true;
                }
            }
        }
        return changed;
    }

    public static boolean generatePatch(World world, BlockPos origin,
                                        Random random) {
        IBlockState start = world.getBlockState(origin);
        if (!ordinarySculk(start) && WildSculkVeinBlock.mask(start) == 0) {
            if (start.getMaterial() != Material.AIR
                    && !WildSculkVeinBlock.isSourceWater(start)) {
                return false;
            }
            boolean surface = false;
            for (EnumFacing direction : EnumFacing.values()) {
                BlockPos neighbor = origin.offset(direction);
                if (!world.isBlockLoaded(neighbor)) {
                    continue;
                }
                IBlockState neighborState = world.getBlockState(neighbor);
                if (neighborState != null && Block.FULL_BLOCK_AABB.equals(
                        neighborState.getCollisionBoundingBox(world,
                                neighbor))) {
                    surface = true;
                    break;
                }
            }
            if (!surface) {
                return false;
            }
        }
        List<Cursor> cursors = new ArrayList<>(10);
        for (int index = 0; index < 10; index++) {
            cursors.add(new Cursor(origin, 32));
        }
        for (int attempt = 0; attempt < 64 && !cursors.isEmpty(); attempt++) {
            Iterator<Cursor> iterator = cursors.iterator();
            while (iterator.hasNext()) {
                Cursor cursor = iterator.next();
                cursor.update(world, origin, random, true);
                if (cursor.charge <= 0) {
                    iterator.remove();
                }
            }
        }
        return true;
    }

    private static boolean replaceSubstrate(World world, BlockPos pos,
                                            int faces, Random random,
                                            boolean worldgen) {
        List<EnumFacing> order =
                new ArrayList<>(Arrays.asList(EnumFacing.values()));
        Collections.shuffle(order, random);
        for (EnumFacing face : order) {
            if ((faces & WildSculkVeinBlock.bit(face)) == 0) {
                continue;
            }
            BlockPos supportPos = pos.offset(face);
            if (!world.isBlockLoaded(supportPos)) {
                continue;
            }
            IBlockState substrate = world.getBlockState(supportPos);
            if (!(worldgen ? isWorldgenSubstrate(substrate)
                    : isReplaceableSubstrate(substrate))
                    || !world.setBlockState(supportPos,
                    WildBlocks.SCULK.getDefaultState(), 3)) {
                continue;
            }
            if (!worldgen) {
                playSpread(world, supportPos);
            }
            growVeins(world, supportPos, 0, 0, true, false);
            for (EnumFacing adjacent : EnumFacing.values()) {
                if (adjacent != face.getOpposite()) {
                    discharge(world, supportPos.offset(adjacent));
                }
            }
            return true;
        }
        return false;
    }

    private static void discharge(World world, BlockPos pos) {
        if (!world.isBlockLoaded(pos)) {
            return;
        }
        IBlockState state = world.getBlockState(pos);
        int current = WildSculkVeinBlock.mask(state);
        int remaining = current;
        for (EnumFacing face : EnumFacing.values()) {
            BlockPos support = pos.offset(face);
            if ((remaining & WildSculkVeinBlock.bit(face)) != 0
                    && world.isBlockLoaded(support)
                    && ordinarySculk(world.getBlockState(support))) {
                remaining &= ~WildSculkVeinBlock.bit(face);
            }
        }
        if (remaining == current) {
            return;
        }
        if (remaining == 0) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        } else {
            world.setBlockState(pos, WildSculkVeinBlock.stateFor(remaining,
                    WaterloggedBlockApi.isWaterlogged(world, pos)), 3);
        }
    }

    private static boolean substrateAccess(World world, BlockPos pos,
                                           int mask) {
        for (EnumFacing face : EnumFacing.values()) {
            BlockPos support = pos.offset(face);
            if ((mask & WildSculkVeinBlock.bit(face)) != 0
                    && world.isBlockLoaded(support)
                    && isReplaceableSubstrate(
                            world.getBlockState(support))) {
                return true;
            }
        }
        return false;
    }

    private static boolean openSide(World world, BlockPos pos,
                                    EnumFacing face) {
        return world.isBlockLoaded(pos.offset(face))
                && !WildSculkVeinBlock.hasSupport(world, pos, face);
    }

    private static boolean openPath(World world, BlockPos from,
                                    BlockPos offset) {
        if (offset.distanceSq(Vec3i.NULL_VECTOR) == 1.0D) {
            return true;
        }
        return offset.getX() != 0 && openSide(world, from,
                offset.getX() > 0 ? EnumFacing.EAST : EnumFacing.WEST)
                || offset.getY() != 0 && openSide(world, from,
                offset.getY() > 0 ? EnumFacing.UP : EnumFacing.DOWN)
                || offset.getZ() != 0 && openSide(world, from,
                offset.getZ() > 0 ? EnumFacing.SOUTH : EnumFacing.NORTH);
    }

    private static BlockPos movement(World world, BlockPos pos,
                                     BlockPos origin, Random random,
                                     boolean worldgen) {
        List<BlockPos> offsets = new ArrayList<>(NEIGHBORS);
        Collections.shuffle(offsets, random);
        BlockPos result = pos;
        for (BlockPos offset : offsets) {
            BlockPos target = pos.add(offset);
            if (worldgen) {
                int dx = target.getX() - origin.getX();
                int dz = target.getZ() - origin.getZ();
                if (dx * dx + dz * dz > 144) {
                    continue;
                }
            }
            if (!world.isBlockLoaded(target)) {
                continue;
            }
            IBlockState state = world.getBlockState(target);
            int currentMask = WildSculkVeinBlock.mask(state);
            if ((currentMask == 0 && !ordinarySculk(state))
                    || !openPath(world, pos, offset)) {
                continue;
            }
            result = target;
            if (substrateAccess(world, target, currentMask)) {
                break;
            }
        }
        return result;
    }

    private static boolean canPlaceGrowth(World world, BlockPos pos) {
        IBlockState above = world.getBlockState(pos.up());
        if (above.getMaterial() != Material.AIR
                && !WildSculkVeinBlock.isSourceWater(above)) {
            return false;
        }
        int count = 0;
        for (BlockPos nearby : BlockPos.getAllInBox(
                pos.add(-4, 0, -4), pos.add(4, 2, 4))) {
            if (!world.isBlockLoaded(nearby)) {
                continue;
            }
            Block block = world.getBlockState(nearby).getBlock();
            if ((block == WildBlocks.SCULK_SENSOR
                    || block == WildBlocks.SCULK_SHRIEKER)
                    && ++count > 2) {
                return false;
            }
        }
        return true;
    }

    private static int chargeOnSculk(World world, BlockPos pos,
                                     BlockPos origin, int charge,
                                     Random random, boolean worldgen) {
        if (random.nextInt(worldgen ? 5 : 10) != 0) {
            return charge;
        }
        int radius = worldgen ? 1 : 4;
        int cost = worldgen ? 50 : 10;
        double distance = Math.sqrt(pos.distanceSq(origin));
        if (distance < radius || !canPlaceGrowth(world, pos)) {
            if (random.nextInt(worldgen ? 10 : 5) != 0) {
                return charge;
            }
            double falloff = (distance - radius) / (24.0D - radius);
            double factor = Math.min(1.0D, falloff * falloff);
            return charge - (distance < radius ? 1
                    : Math.max(1, (int) (charge * factor * 0.5D)));
        }
        BlockPos growthPos = pos.up();
        if (random.nextInt(cost) < charge) {
            IBlockState growth = growth(random, worldgen,
                    WildSculkVeinBlock.isSourceWater(
                            world.getBlockState(growthPos)));
            if (world.setBlockState(growthPos, growth, 3) && !worldgen) {
                world.playSound(null, pos, WildSounds.SCULK_SPREAD,
                        SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
        }
        return Math.max(0, charge - cost);
    }

    public static IBlockState growth(Random random, boolean natural,
                                     boolean waterlogged) {
        IBlockState growth = random.nextInt(11) == 0
                ? WildBlocks.SCULK_SHRIEKER.getDefaultState()
                .withProperty(WildSculkShriekerBlock.CAN_SUMMON, natural)
                : WildBlocks.SCULK_SENSOR.getDefaultState();
        IBlockState wet =
                WaterloggedBlockApi.withWaterlogged(growth, waterlogged);
        return wet == null ? growth : wet;
    }

    private static void playSpread(World world, BlockPos pos) {
        world.playSound(null, pos, WildSounds.SCULK_SPREAD,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
    }

    public static final class Cursor {
        public BlockPos pos;
        public int charge;
        public int faces = -1;
        private int delay;
        private int life = 1;

        public Cursor(BlockPos pos, int charge) {
            this.pos = pos.toImmutable();
            this.charge = charge;
        }

        public boolean update(World world, BlockPos origin) {
            return update(world, origin, world.rand, false);
        }

        private boolean update(World world, BlockPos origin, Random random,
                               boolean worldgen) {
            if (Math.abs(pos.getX() - origin.getX()) > MAX_DISTANCE
                    || Math.abs(pos.getY() - origin.getY()) > MAX_DISTANCE
                    || Math.abs(pos.getZ() - origin.getZ()) > MAX_DISTANCE) {
                charge = 0;
                return false;
            }
            if (!world.isBlockLoaded(pos)) {
                return false;
            }
            if (delay > 0) {
                --delay;
                return false;
            }
            IBlockState state = world.getBlockState(pos);
            boolean sculk = ordinarySculk(state);
            int veins = WildSculkVeinBlock.mask(state);
            if (growVeins(world, pos, veins, faces, veins == 0,
                    !sculk && veins == 0 && faces != 0)) {
                if (!worldgen) {
                    playSpread(world, pos);
                }
                if (!sculk) {
                    veins = WildSculkVeinBlock.mask(
                            world.getBlockState(pos));
                }
            }
            if (veins != 0) {
                if (replaceSubstrate(world, pos, veins, random, worldgen)) {
                    --charge;
                } else if (random.nextInt(worldgen ? 5 : 10) == 0) {
                    charge /= 2;
                }
            } else if (sculk) {
                charge = chargeOnSculk(world, pos, origin, charge, random,
                        worldgen);
            } else if (life == 0) {
                charge = 0;
            }
            if (charge == 0) {
                if (veins != 0) {
                    discharge(world, pos);
                }
                return true;
            }
            BlockPos target = movement(world, pos, origin, random, worldgen);
            if (!target.equals(pos)) {
                if (veins != 0) {
                    discharge(world, pos);
                }
                pos = target;
            } else if (worldgen) {
                if (veins != 0) {
                    discharge(world, pos);
                }
                charge = 0;
                return true;
            }
            IBlockState arrival = world.getBlockState(pos);
            if (arrival.getBlock() instanceof WildSculkVeinBlock
                    || ordinarySculk(arrival)) {
                faces = WildSculkVeinBlock.mask(arrival);
            }
            life = veins != 0 || sculk ? 1 : 0;
            delay = 1;
            return true;
        }

        public void absorb(Cursor other) {
            charge += other.charge;
            delay = Math.min(delay, other.delay);
        }

        public NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.setLong("Pos", pos.toLong());
            tag.setInteger("Charge", charge);
            tag.setInteger("Faces", faces);
            tag.setInteger("Delay", delay);
            tag.setInteger("Life", life);
            return tag;
        }

        @Nullable
        public static Cursor read(NBTTagCompound tag) {
            int charge = tag.getInteger("Charge");
            if (charge < 1 || charge > MAX_CHARGE) {
                return null;
            }
            Cursor cursor = new Cursor(BlockPos.fromLong(
                    tag.getLong("Pos")), charge);
            cursor.faces = Math.max(-1, Math.min(63,
                    tag.getInteger("Faces")));
            cursor.delay = Math.max(0, Math.min(1,
                    tag.getInteger("Delay")));
            cursor.life = Math.max(0, Math.min(1,
                    tag.getInteger("Life")));
            return cursor;
        }
    }
}
