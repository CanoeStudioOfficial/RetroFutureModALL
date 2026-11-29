/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockStone
 *  net.minecraft.block.BlockStone$EnumType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.vibration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStone;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSculkShrieker;
import xy177.farmersfuturedelight.common.block.BlockSculkVein;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class SculkSpread {
    public static final int MAX_CHARGE = 1000;
    private static final int MAX_DISTANCE = 1024;
    private static final int PATCH_RADIUS = 12;
    private static final List<BlockPos> NEIGHBORS = SculkSpread.movementOffsets();

    private SculkSpread() {
    }

    private static List<BlockPos> movementOffsets() {
        ArrayList<BlockPos> offsets = new ArrayList<BlockPos>(18);
        for (BlockPos offset : BlockPos.func_177980_a((BlockPos)new BlockPos(-1, -1, -1), (BlockPos)new BlockPos(1, 1, 1))) {
            int distance = Math.abs(offset.func_177958_n()) + Math.abs(offset.func_177956_o()) + Math.abs(offset.func_177952_p());
            if (distance != 1 && distance != 2) continue;
            offsets.add(offset);
        }
        return offsets;
    }

    public static boolean isNaturalStone(IBlockState state) {
        if (state.func_177230_c() != Blocks.field_150348_b) {
            return false;
        }
        BlockStone.EnumType variant = (BlockStone.EnumType)state.func_177229_b((IProperty)BlockStone.field_176247_a);
        return variant == BlockStone.EnumType.STONE || variant == BlockStone.EnumType.GRANITE || variant == BlockStone.EnumType.DIORITE || variant == BlockStone.EnumType.ANDESITE;
    }

    public static boolean isReplaceableSubstrate(IBlockState state) {
        Block block = state.func_177230_c();
        if (block == Blocks.field_150348_b) {
            return SculkSpread.isNaturalStone(state);
        }
        if (block == Blocks.field_150322_A || block == Blocks.field_180395_cM) {
            return true;
        }
        return Substrates.BLOCKS.contains(block);
    }

    private static boolean ordinarySculk(IBlockState state) {
        return state.func_177230_c() == FFDBlocks.SCULK;
    }

    private static boolean canSpreadFace(World world, BlockPos start, BlockPos target, EnumFacing face, boolean replacePlants) {
        if (!world.func_175668_a(target, false) || !world.func_175668_a(target.func_177972_a(face), false)) {
            return false;
        }
        Block support = world.func_180495_p(target.func_177972_a(face)).func_177230_c();
        if (support == FFDBlocks.SCULK || support == FFDBlocks.SCULK_CATALYST || support == Blocks.field_180384_M) {
            return false;
        }
        if (start.func_177951_i((Vec3i)target) == 2.0 && !SculkSpread.openSide(world, start, face.func_176734_d())) {
            return false;
        }
        return BlockSculkVein.growFace(world, target, face, replacePlants);
    }

    private static boolean growVeins(World world, BlockPos pos, int faces, int previousFaces, boolean nonVein, boolean sameOnly) {
        boolean changed = false;
        if (nonVein && previousFaces > 0 && sameOnly) {
            IBlockState state = world.func_180495_p(pos);
            if (state.func_185904_a() != Material.field_151579_a && !BlockSculkVein.isSourceWater(state)) {
                return false;
            }
            for (EnumFacing face : EnumFacing.field_82609_l) {
                if ((previousFaces & BlockSculkVein.bit(face)) == 0) continue;
                changed |= BlockSculkVein.growFace(world, pos, face, false);
            }
            return changed;
        }
        for (EnumFacing sourceFace : EnumFacing.field_82609_l) {
            if (!nonVein && (faces & BlockSculkVein.bit(sourceFace)) == 0) continue;
            for (EnumFacing toward : EnumFacing.field_82609_l) {
                if (toward.func_176740_k() == sourceFace.func_176740_k() || !nonVein && (faces & BlockSculkVein.bit(toward)) != 0) continue;
                if (SculkSpread.canSpreadFace(world, pos, pos, toward, true)) {
                    changed = true;
                    continue;
                }
                if (sameOnly) continue;
                BlockPos adjacent = pos.func_177972_a(toward);
                if (SculkSpread.canSpreadFace(world, pos, adjacent, sourceFace, true)) {
                    changed = true;
                    continue;
                }
                if (!SculkSpread.canSpreadFace(world, pos, adjacent.func_177972_a(sourceFace), toward.func_176734_d(), true)) continue;
                changed = true;
            }
        }
        return changed;
    }

    public static boolean generatePatch(World world, BlockPos origin, Random random) {
        IBlockState start = world.func_180495_p(origin);
        if (!SculkSpread.ordinarySculk(start) && BlockSculkVein.mask(start) == 0) {
            if (start.func_185904_a() != Material.field_151579_a && !BlockSculkVein.isSourceWater(start)) {
                return false;
            }
            boolean surface = false;
            for (EnumFacing direction : EnumFacing.field_82609_l) {
                BlockPos neighbor = origin.func_177972_a(direction);
                if (!Block.field_185505_j.equals((Object)world.func_180495_p(neighbor).func_185890_d((IBlockAccess)world, neighbor))) continue;
                surface = true;
                break;
            }
            if (!surface) {
                return false;
            }
        }
        ArrayList<Cursor> cursors = new ArrayList<Cursor>(10);
        for (int index = 0; index < 10; ++index) {
            cursors.add(new Cursor(origin, 32));
        }
        for (int attempt = 0; attempt < 64 && !cursors.isEmpty(); ++attempt) {
            Iterator iterator = cursors.iterator();
            while (iterator.hasNext()) {
                Cursor cursor = (Cursor)iterator.next();
                cursor.update(world, origin, random, true);
                if (cursor.charge > 0) continue;
                iterator.remove();
            }
        }
        return true;
    }

    public static boolean isWorldgenSubstrate(IBlockState state) {
        Block block = state.func_177230_c();
        return SculkSpread.isReplaceableSubstrate(state) || block == FFDBlocks.COBBLED_DEEPSLATE || block == FFDBlocks.POLISHED_DEEPSLATE || block == FFDBlocks.DEEPSLATE_BRICKS || block == FFDBlocks.CRACKED_DEEPSLATE_BRICKS || block == FFDBlocks.DEEPSLATE_TILES || block == FFDBlocks.CRACKED_DEEPSLATE_TILES;
    }

    private static boolean replaceSubstrate(World world, BlockPos pos, int faces, Random random, boolean worldgen) {
        ArrayList<EnumFacing> order = new ArrayList<EnumFacing>(Arrays.asList(EnumFacing.field_82609_l));
        Collections.shuffle(order, random);
        for (EnumFacing face : order) {
            BlockPos supportPos;
            if ((faces & BlockSculkVein.bit(face)) == 0 || !world.func_175668_a(supportPos = pos.func_177972_a(face), false)) continue;
            IBlockState substrate = world.func_180495_p(supportPos);
            if (!(worldgen ? SculkSpread.isWorldgenSubstrate(substrate) : SculkSpread.isReplaceableSubstrate(substrate)) || !world.func_180501_a(supportPos, FFDBlocks.SCULK.func_176223_P(), 3)) continue;
            if (!worldgen) {
                SculkSpread.playSpread(world, supportPos);
            }
            SculkSpread.growVeins(world, supportPos, 0, 0, true, false);
            for (EnumFacing adjacent : EnumFacing.field_82609_l) {
                if (adjacent == face.func_176734_d()) continue;
                SculkSpread.discharge(world, supportPos.func_177972_a(adjacent));
            }
            return true;
        }
        return false;
    }

    private static void discharge(World world, BlockPos pos) {
        int mask;
        if (!world.func_175668_a(pos, false)) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        int remaining = mask = BlockSculkVein.mask(state);
        for (EnumFacing face : EnumFacing.field_82609_l) {
            BlockPos support = pos.func_177972_a(face);
            if ((remaining & BlockSculkVein.bit(face)) == 0 || !world.func_175668_a(support, false) || !SculkSpread.ordinarySculk(world.func_180495_p(support))) continue;
            remaining &= ~BlockSculkVein.bit(face);
        }
        if (remaining == mask) {
            return;
        }
        if (remaining == 0) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        } else {
            world.func_180501_a(pos, BlockSculkVein.stateFor(remaining, WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)), 3);
        }
    }

    private static boolean substrateAccess(World world, BlockPos pos, int mask) {
        for (EnumFacing face : EnumFacing.field_82609_l) {
            BlockPos support = pos.func_177972_a(face);
            if ((mask & BlockSculkVein.bit(face)) == 0 || !world.func_175668_a(support, false) || !SculkSpread.isReplaceableSubstrate(world.func_180495_p(support))) continue;
            return true;
        }
        return false;
    }

    private static boolean openSide(World world, BlockPos pos, EnumFacing face) {
        return world.func_175668_a(pos.func_177972_a(face), false) && !BlockSculkVein.hasSupport((IBlockAccess)world, pos, face);
    }

    private static boolean openPath(World world, BlockPos from, BlockPos offset) {
        if (offset.func_177951_i((Vec3i)BlockPos.field_177992_a) == 1.0) {
            return true;
        }
        return offset.func_177958_n() != 0 && SculkSpread.openSide(world, from, offset.func_177958_n() > 0 ? EnumFacing.EAST : EnumFacing.WEST) || offset.func_177956_o() != 0 && SculkSpread.openSide(world, from, offset.func_177956_o() > 0 ? EnumFacing.UP : EnumFacing.DOWN) || offset.func_177952_p() != 0 && SculkSpread.openSide(world, from, offset.func_177952_p() > 0 ? EnumFacing.SOUTH : EnumFacing.NORTH);
    }

    private static BlockPos movement(World world, BlockPos pos, BlockPos origin, Random random, boolean worldgen) {
        ArrayList<BlockPos> offsets = new ArrayList<BlockPos>(NEIGHBORS);
        Collections.shuffle(offsets, random);
        BlockPos result = pos;
        for (BlockPos offset : offsets) {
            IBlockState state;
            int mask;
            int deltaZ;
            int deltaX;
            BlockPos target = pos.func_177971_a((Vec3i)offset);
            if (worldgen && (deltaX = target.func_177958_n() - origin.func_177958_n()) * deltaX + (deltaZ = target.func_177952_p() - origin.func_177952_p()) * deltaZ > 144 || !world.func_175668_a(target, false) || (mask = BlockSculkVein.mask(state = world.func_180495_p(target))) == 0 && !SculkSpread.ordinarySculk(state) || !SculkSpread.openPath(world, pos, offset)) continue;
            result = target;
            if (!SculkSpread.substrateAccess(world, target, mask)) continue;
            break;
        }
        return result;
    }

    private static boolean canPlaceGrowth(World world, BlockPos pos) {
        IBlockState above = world.func_180495_p(pos.func_177984_a());
        if (above.func_185904_a() != Material.field_151579_a && !BlockSculkVein.isSourceWater(above)) {
            return false;
        }
        int count = 0;
        for (BlockPos nearby : BlockPos.func_177975_b((BlockPos)pos.func_177982_a(-4, 0, -4), (BlockPos)pos.func_177982_a(4, 2, 4))) {
            Block growth;
            if (!world.func_175668_a(nearby, false) || (growth = world.func_180495_p(nearby).func_177230_c()) != FFDBlocks.SCULK_SENSOR && growth != FFDBlocks.SCULK_SHRIEKER || ++count <= 2) continue;
            return false;
        }
        return true;
    }

    private static int chargeOnSculk(World world, BlockPos pos, BlockPos origin, int charge, Random random, boolean worldgen) {
        boolean waterlogged;
        IBlockState state;
        BlockPos growth;
        if (random.nextInt(worldgen ? 5 : 10) != 0) {
            return charge;
        }
        int radius = worldgen ? 1 : 4;
        int cost = worldgen ? 50 : 10;
        double distance = Math.sqrt(pos.func_177951_i((Vec3i)origin));
        if (distance < (double)radius || !SculkSpread.canPlaceGrowth(world, pos)) {
            if (random.nextInt(worldgen ? 10 : 5) != 0) {
                return charge;
            }
            double falloff = (distance - (double)radius) / (double)(24 - radius);
            double factor = Math.min(1.0, falloff * falloff);
            return charge - (distance < (double)radius ? 1 : Math.max(1, (int)((double)charge * factor * 0.5)));
        }
        if (random.nextInt(cost) < charge && world.func_180501_a(growth = pos.func_177984_a(), state = SculkSpread.growth(random, worldgen, waterlogged = BlockSculkVein.isSourceWater(world.func_180495_p(growth))), 3) && !worldgen) {
            world.func_184133_a(null, pos, state.func_177230_c().getSoundType(state, world, growth, null).func_185841_e(), SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        return Math.max(0, charge - cost);
    }

    public static IBlockState growth(Random random, boolean natural, boolean waterlogged) {
        IBlockState growth = random.nextInt(11) == 0 ? FFDBlocks.SCULK_SHRIEKER.func_176223_P().func_177226_a((IProperty)BlockSculkShrieker.CAN_SUMMON, (Comparable)Boolean.valueOf(natural)) : FFDBlocks.SCULK_SENSOR.func_176223_P();
        return growth.func_177226_a((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    private static void playSpread(World world, BlockPos pos) {
        world.func_184133_a(null, pos, FFDSounds.SCULK_SPREAD, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    private static final class Substrates {
        private static final Set<Block> BLOCKS = new HashSet<Block>(Arrays.asList(new Block[]{Blocks.field_150346_d, Blocks.field_150349_c, Blocks.field_150391_bh, Blocks.field_150405_ch, Blocks.field_150406_ce, Blocks.field_150424_aL, Blocks.field_150354_m, Blocks.field_150351_n, Blocks.field_150425_aM, Blocks.field_150435_aG, Blocks.field_150377_bs, FFDBlocks.ROOTED_DIRT, FFDBlocks.DEEPSLATE, FFDBlocks.TUFF, FFDBlocks.CALCITE, FFDBlocks.SMOOTH_BASALT, FFDBlocks.BASALT, FFDBlocks.SOUL_SOIL, FFDBlocks.DRIPSTONE_BLOCK, FFDBlocks.CRIMSON_NYLIUM, FFDBlocks.WARPED_NYLIUM, FFDBlocks.MUD, FFDBlocks.MUDDY_MANGROVE_ROOTS, FFDBlocks.MOSS_BLOCK, FFDBlocks.BLACKSTONE}));

        private Substrates() {
        }
    }

    public static final class Cursor {
        public BlockPos pos;
        public int charge;
        public int faces = -1;
        private int delay;
        private int life = 1;

        public Cursor(BlockPos pos, int charge) {
            this.pos = pos.func_185334_h();
            this.charge = charge;
        }

        public boolean update(World world, BlockPos origin) {
            return this.update(world, origin, world.field_73012_v, false);
        }

        private boolean update(World world, BlockPos origin, Random random, boolean worldgen) {
            int veins;
            if (Math.abs(this.pos.func_177958_n() - origin.func_177958_n()) > 1024 || Math.abs(this.pos.func_177956_o() - origin.func_177956_o()) > 1024 || Math.abs(this.pos.func_177952_p() - origin.func_177952_p()) > 1024) {
                this.charge = 0;
                return false;
            }
            if (!world.func_175668_a(this.pos, false)) {
                return false;
            }
            if (this.delay > 0) {
                --this.delay;
                return false;
            }
            IBlockState state = world.func_180495_p(this.pos);
            boolean sculk = SculkSpread.ordinarySculk(state);
            if (SculkSpread.growVeins(world, this.pos, veins, this.faces, (veins = BlockSculkVein.mask(state)) == 0, !sculk && veins == 0 && this.faces != 0)) {
                if (!worldgen) {
                    SculkSpread.playSpread(world, this.pos);
                }
                if (!sculk) {
                    veins = BlockSculkVein.mask(world.func_180495_p(this.pos));
                }
            }
            if (veins != 0) {
                if (SculkSpread.replaceSubstrate(world, this.pos, veins, random, worldgen)) {
                    --this.charge;
                } else if (random.nextInt(worldgen ? 5 : 10) == 0) {
                    this.charge /= 2;
                }
            } else if (sculk) {
                this.charge = SculkSpread.chargeOnSculk(world, this.pos, origin, this.charge, random, worldgen);
            } else if (this.life == 0) {
                this.charge = 0;
            }
            if (this.charge == 0) {
                if (veins != 0) {
                    SculkSpread.discharge(world, this.pos);
                }
                return true;
            }
            BlockPos target = SculkSpread.movement(world, this.pos, origin, random, worldgen);
            if (!target.equals((Object)this.pos)) {
                if (veins != 0) {
                    SculkSpread.discharge(world, this.pos);
                }
                this.pos = target;
            } else if (worldgen) {
                if (veins != 0) {
                    SculkSpread.discharge(world, this.pos);
                }
                this.charge = 0;
                return true;
            }
            IBlockState arrival = world.func_180495_p(this.pos);
            if (arrival.func_177230_c() instanceof BlockSculkVein || SculkSpread.ordinarySculk(arrival)) {
                this.faces = BlockSculkVein.mask(arrival);
            }
            this.life = veins != 0 || sculk ? 1 : 0;
            this.delay = 1;
            return true;
        }

        public void absorb(Cursor other) {
            this.charge += other.charge;
            this.delay = Math.min(this.delay, other.delay);
        }

        public NBTTagCompound write() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("Pos", this.pos.func_177986_g());
            tag.func_74768_a("Charge", this.charge);
            tag.func_74768_a("Faces", this.faces);
            tag.func_74768_a("Delay", this.delay);
            tag.func_74768_a("Life", this.life);
            return tag;
        }

        @Nullable
        public static Cursor read(NBTTagCompound tag) {
            int charge = tag.func_74762_e("Charge");
            if (charge < 1 || charge > 1000) {
                return null;
            }
            Cursor cursor = new Cursor(BlockPos.func_177969_a((long)tag.func_74763_f("Pos")), charge);
            cursor.faces = Math.max(-1, Math.min(63, tag.func_74762_e("Faces")));
            cursor.delay = Math.max(0, Math.min(1, tag.func_74762_e("Delay")));
            cursor.life = Math.max(0, Math.min(1, tag.func_74762_e("Life")));
            return cursor;
        }
    }
}

