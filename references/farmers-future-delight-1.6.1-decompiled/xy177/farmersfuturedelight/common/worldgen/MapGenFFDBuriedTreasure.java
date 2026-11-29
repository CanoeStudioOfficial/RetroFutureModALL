/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.gen.structure.template.TemplateManager
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.template.TemplateManager;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructures;

public final class MapGenFFDBuriedTreasure
extends MapGenStructure {
    private static final int SALT = 10387320;
    private static final float CHANCE = 0.01f;

    public MapGenFFDBuriedTreasure() {
        this.field_75040_a = 0;
    }

    public String func_143025_a() {
        return "FFDBuriedTreasure";
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        return MapGenFFDBuriedTreasure.canSpawnAt(this.field_75039_c, chunkX, chunkZ);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        return new Start(chunkX, chunkZ);
    }

    @Nullable
    public BlockPos func_180706_b(World worldIn, BlockPos pos, boolean findUnexplored) {
        return this.findNearest(worldIn, pos, findUnexplored, 100);
    }

    @Nullable
    BlockPos findNearest(World worldIn, BlockPos pos, boolean findUnexplored, int radius) {
        this.field_75039_c = worldIn;
        int originX = pos.func_177958_n() >> 4;
        int originZ = pos.func_177952_p() >> 4;
        for (int ring = 0; ring <= radius; ++ring) {
            for (int offsetX = -ring; offsetX <= ring; ++offsetX) {
                boolean edgeX = offsetX == -ring || offsetX == ring;
                for (int offsetZ = -ring; offsetZ <= ring; ++offsetZ) {
                    int chunkZ;
                    int chunkX;
                    if (!edgeX && offsetZ != -ring && offsetZ != ring || !MapGenFFDBuriedTreasure.canSpawnAt(worldIn, chunkX = originX + offsetX, chunkZ = originZ + offsetZ) || findUnexplored && worldIn.func_190526_b(chunkX, chunkZ)) continue;
                    return new BlockPos((chunkX << 4) + 9, 0, (chunkZ << 4) + 9);
                }
            }
        }
        return null;
    }

    private static boolean canSpawnAt(World world, int chunkX, int chunkZ) {
        Random random = new Random((long)chunkX * 341873128712L + (long)chunkZ * 132897987541L + world.func_72905_C() + 10387320L);
        if (random.nextFloat() >= 0.01f) {
            return false;
        }
        Biome biome = world.func_180494_b(new BlockPos((chunkX << 4) + 9, 0, (chunkZ << 4) + 9));
        return FFDOceanStructures.isBeach(biome);
    }

    public static final class Piece
    extends StructureComponent {
        public Piece() {
        }

        Piece(BlockPos pos) {
            super(0);
            this.field_74887_e = new StructureBoundingBox(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }

        protected void func_143012_a(NBTTagCompound tag) {
        }

        protected void func_143011_b(NBTTagCompound tag, TemplateManager manager) {
        }

        public boolean func_74875_a(World world, Random random, StructureBoundingBox bounds) {
            int x = this.field_74887_e.field_78897_a;
            int z = this.field_74887_e.field_78896_c;
            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(x, FFDOceanStructures.oceanFloorY(world, x, z), z);
            while (cursor.func_177956_o() > FFDOceanStructures.minY(world)) {
                IBlockState current = world.func_180495_p((BlockPos)cursor);
                IBlockState below = world.func_180495_p(cursor.func_177977_b());
                if (Piece.isFoundation(below)) {
                    IBlockState filler = Piece.isAirOrWater(current) ? Blocks.field_150354_m.func_176223_P() : current;
                    for (EnumFacing facing : EnumFacing.values()) {
                        BlockPos neighbor = cursor.func_177972_a(facing);
                        IBlockState neighborState = world.func_180495_p(neighbor);
                        if (!Piece.isAirOrWater(neighborState)) continue;
                        IBlockState belowNeighbor = world.func_180495_p(neighbor.func_177977_b());
                        world.func_180501_a(neighbor, facing != EnumFacing.UP && Piece.isAirOrWater(belowNeighbor) ? below : filler, 3);
                    }
                    BlockPos chestPos = cursor.func_185334_h();
                    this.field_74887_e = new StructureBoundingBox(chestPos.func_177958_n(), chestPos.func_177956_o(), chestPos.func_177952_p(), chestPos.func_177958_n(), chestPos.func_177956_o(), chestPos.func_177952_p());
                    return this.func_191080_a(world, bounds, random, chestPos, FFDOceanStructures.BURIED_TREASURE_LOOT, null);
                }
                cursor.func_189536_c(EnumFacing.DOWN);
            }
            return false;
        }

        private static boolean isFoundation(IBlockState state) {
            return state.func_177230_c() == Blocks.field_150322_A || state.func_177230_c() == Blocks.field_150348_b;
        }

        private static boolean isAirOrWater(IBlockState state) {
            return state.func_177230_c() == Blocks.field_150350_a || state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i;
        }
    }

    public static final class Start
    extends StructureStart {
        public Start() {
        }

        Start(int chunkX, int chunkZ) {
            super(chunkX, chunkZ);
            this.field_75075_a.add(new Piece(new BlockPos((chunkX << 4) + 9, 90, (chunkZ << 4) + 9)));
            this.func_75072_c();
        }
    }
}

