/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.CompressedStreamTools
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTUtil
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.ChunkPrimer
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;
import xy177.farmersfuturedelight.common.world.nether.NetherNoise;

final class NetherFossils {
    private static final List<List<Bone>> TEMPLATES = NetherFossils.templates();
    private final long seed;
    private final NetherBiomeSource biomes;
    private final Map<Long, Fossil> fossils = new LinkedHashMap<Long, Fossil>(256, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Fossil> eldest) {
            return this.size() > 256;
        }
    };

    NetherFossils(long seed, NetherBiomeSource biomes) {
        this.seed = seed;
        this.biomes = biomes;
    }

    void populate(World world, int chunkX, int chunkZ) {
        if ((chunkX & 1) != 0 || (chunkZ & 1) != 0) {
            return;
        }
        Random random = this.random(chunkX, chunkZ);
        int x = chunkX * 16 + 8 + random.nextInt(16);
        int z = chunkZ * 16 + 8 + random.nextInt(16);
        int height = world.field_73011_w.getActualHeight();
        int y = 32 + random.nextInt(height - 34);
        if (this.biomes.get(x, y, z) != FFDVerticalBiome.SOUL_SAND_VALLEY) {
            return;
        }
        IBlockState soulSoil = FFDItems.effectiveBlockState(FFDBlocks.SOUL_SOIL);
        BlockPos floor = new BlockPos(x, y, z);
        while (!(floor.func_177956_o() <= 32 || NetherFossils.isValleyTerrain(world.func_180495_p(floor).func_177230_c(), soulSoil) && world.func_175623_d(floor.func_177984_a()))) {
            floor = floor.func_177977_b();
        }
        if (floor.func_177956_o() <= 32) {
            return;
        }
        Fossil fossil = NetherFossils.fossil(random, x, floor.func_177956_o() + 1, z);
        BlockPos origin = floor.func_177984_a();
        for (Bone bone : fossil.bones) {
            BlockPos pos = origin.func_177982_a(bone.x, bone.y, bone.z);
            if (pos.func_177956_o() < height && world.func_175668_a(pos, false) && this.biomes.get(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p()) == FFDVerticalBiome.SOUL_SAND_VALLEY && (world.func_175623_d(pos) || NetherFossils.isValleyTerrain(world.func_180495_p(pos).func_177230_c(), soulSoil))) continue;
            return;
        }
        for (Bone bone : fossil.bones) {
            world.func_180501_a(origin.func_177982_a(bone.x, bone.y, bone.z), bone.state, 18);
        }
    }

    private static boolean isValleyTerrain(Block block, IBlockState soulSoil) {
        return block == Blocks.field_150424_aL || block == Blocks.field_150425_aM || soulSoil != null && block == soulSoil.func_177230_c();
    }

    void apply(ChunkPrimer primer, int chunkX, int chunkZ) {
        for (int sourceX = chunkX - 2; sourceX <= chunkX + 2; ++sourceX) {
            if ((sourceX & 1) != 0) continue;
            for (int sourceZ = chunkZ - 2; sourceZ <= chunkZ + 2; ++sourceZ) {
                if ((sourceZ & 1) != 0) continue;
                long key = (long)sourceX & 0xFFFFFFFFL | (long)sourceZ << 32;
                Fossil fossil = this.fossils.get(key);
                if (fossil == null) {
                    fossil = this.create(sourceX, sourceZ);
                    this.fossils.put(key, fossil);
                }
                if (fossil.bones == null) continue;
                for (Bone bone : fossil.bones) {
                    int x = fossil.x + bone.x;
                    int y = fossil.y + bone.y;
                    int z = fossil.z + bone.z;
                    if (x >> 4 != chunkX || z >> 4 != chunkZ || y < 0 || y >= 128) continue;
                    primer.func_177855_a(x & 0xF, y, z & 0xF, bone.state);
                }
            }
        }
    }

    private Random random(int chunkX, int chunkZ) {
        Random random = new Random(this.seed);
        long first = random.nextLong();
        long second = random.nextLong();
        random.setSeed((long)chunkX * first ^ (long)chunkZ * second ^ this.seed);
        return random;
    }

    private Fossil create(int chunkX, int chunkZ) {
        boolean air;
        Random random = this.random(chunkX, chunkZ);
        int x = chunkX * 16 + random.nextInt(16);
        int z = chunkZ * 16 + random.nextInt(16);
        int y = 32 + random.nextInt(94);
        float[] column = new float[128];
        NetherNoise.column(this.biomes.noise().lattice(chunkX, chunkZ), x & 0xF, z & 0xF, column);
        while (!(y <= 32 || (air = column[y--] <= 0.0f) && column[y] > 0.0f)) {
        }
        if (y <= 32 || this.biomes.sample(x >> 2, y >> 2, z >> 2) != FFDVerticalBiome.SOUL_SAND_VALLEY) {
            return new Fossil(0, 0, 0, null);
        }
        return NetherFossils.fossil(random, x, y, z);
    }

    private static Fossil fossil(Random random, int x, int y, int z) {
        Rotation rotation = Rotation.values()[random.nextInt(4)];
        List<Bone> template = TEMPLATES.get(random.nextInt(TEMPLATES.size()));
        ArrayList<Bone> bones = new ArrayList<Bone>(template.size());
        for (Bone bone : template) {
            int rotatedX;
            int n = rotation == Rotation.CLOCKWISE_90 ? -bone.z : (rotation == Rotation.COUNTERCLOCKWISE_90 ? bone.z : (rotatedX = rotation == Rotation.CLOCKWISE_180 ? -bone.x : bone.x));
            int rotatedZ = rotation == Rotation.CLOCKWISE_90 ? bone.x : (rotation == Rotation.COUNTERCLOCKWISE_90 ? -bone.x : (rotation == Rotation.CLOCKWISE_180 ? -bone.z : bone.z));
            bones.add(new Bone(rotatedX, bone.y, rotatedZ, bone.state.func_185907_a(rotation)));
        }
        return new Fossil(x, y, z, bones);
    }

    private static List<List<Bone>> templates() {
        ArrayList<List<Bone>> result = new ArrayList<List<Bone>>();
        for (int index = 1; index <= 14; ++index) {
            String path = "/assets/farmers_future_delight/worldgen/26_3/nether/structure/fossil_" + index + ".nbt";
            try (InputStream stream = NetherFossils.class.getResourceAsStream(path);){
                if (stream == null) {
                    throw new IllegalStateException("Missing Nether fossil: " + path);
                }
                NBTTagCompound template = CompressedStreamTools.func_74796_a((InputStream)stream);
                NBTTagList palette = template.func_150295_c("palette", 10);
                ArrayList<IBlockState> states = new ArrayList<IBlockState>();
                for (int state = 0; state < palette.func_74745_c(); ++state) {
                    NBTTagCompound entry = palette.func_150305_b(state);
                    if (entry.func_150297_b("id", 8)) {
                        entry.func_74778_a("Name", entry.func_74779_i("id"));
                    }
                    if (entry.func_150297_b("properties", 10)) {
                        entry.func_74782_a("Properties", (NBTBase)entry.func_74775_l("properties"));
                    }
                    states.add(NBTUtil.func_190008_d((NBTTagCompound)entry));
                }
                NBTTagList blocks = template.func_150295_c("blocks", 10);
                ArrayList<Bone> bones = new ArrayList<Bone>();
                for (int block = 0; block < blocks.func_74745_c(); ++block) {
                    NBTTagCompound entry = blocks.func_150305_b(block);
                    IBlockState state = (IBlockState)states.get(entry.func_74762_e("state"));
                    if (state.func_177230_c() != Blocks.field_189880_di) continue;
                    NBTTagList pos = entry.func_150295_c("pos", 3);
                    bones.add(new Bone(pos.func_186858_c(0), pos.func_186858_c(1), pos.func_186858_c(2), state));
                }
                result.add(bones);
                continue;
            }
            catch (IOException exception) {
                throw new IllegalStateException("Cannot read Nether fossil: " + path, exception);
            }
        }
        return result;
    }

    private static final class Bone {
        final int x;
        final int y;
        final int z;
        final IBlockState state;

        Bone(int x, int y, int z, IBlockState state) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.state = state;
        }
    }

    private static final class Fossil {
        final int x;
        final int y;
        final int z;
        final List<Bone> bones;

        Fossil(int x, int y, int z, List<Bone> bones) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.bones = bones;
        }
    }
}

