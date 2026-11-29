/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLong
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureStart
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.function.IntBinaryOperator;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDVillageExtensions;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDJigsawStructureStart
extends StructureStart {
    private final Set<Long> processed = new HashSet<Long>();
    private String storage;

    public FFDJigsawStructureStart() {
    }

    FFDJigsawStructureStart(WorldServer world, Random random, int chunkX, int chunkZ, ResourceLocation pool, int depth, String storage, IntBinaryOperator heights, boolean village) {
        this(world, random, chunkX, chunkZ, pool, depth, storage, heights, village, true);
    }

    FFDJigsawStructureStart(WorldServer world, Random random, int chunkX, int chunkZ, ResourceLocation pool, int depth, String storage, IntBinaryOperator heights, boolean village, boolean expandPieces) {
        super(chunkX, chunkZ);
        this.storage = storage;
        BlockPos origin = new BlockPos(chunkX * 16, 0, chunkZ * 16);
        FFDVillageExtensions extensions = village ? new FFDVillageExtensions(world, origin, new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L)) : null;
        FFDJigsawPlacement.Plan plan = FFDJigsawPlacement.plan(world, pool, null, depth, origin, random, heights, true, extensions, 80, expandPieces);
        this.field_75075_a.addAll(plan.components(random));
        this.func_75072_c();
    }

    public boolean func_75069_d() {
        return !this.field_75075_a.isEmpty();
    }

    FFDJigsawStructureStart(WorldServer world, Random random, int chunkX, int chunkZ, ResourceLocation pool, int depth, String storage, int height, int maxDistance) {
        this(world, random, chunkX, chunkZ, pool, null, depth, storage, height, maxDistance);
    }

    FFDJigsawStructureStart(WorldServer world, Random random, int chunkX, int chunkZ, ResourceLocation pool, @Nullable ResourceLocation anchor, int depth, String storage, int height, int maxDistance) {
        super(chunkX, chunkZ);
        this.storage = storage;
        FFDJigsawPlacement.Plan plan = FFDJigsawPlacement.plan(world, pool, anchor, depth, new BlockPos(chunkX * 16, height, chunkZ * 16), random, (blockX, blockZ) -> height, false, null, maxDistance);
        this.field_75075_a.addAll(plan.components(random));
        this.func_75072_c();
    }

    public void func_75068_a(World world, Random random, StructureBoundingBox bounds) {
        try (FFDHeightHooks.WorldgenHeightScope ignored = FFDHeightHooks.enterExtendedWorldgenHeight();){
            super.func_75068_a(world, random, new StructureBoundingBox(bounds.field_78897_a, FFDHeightHooks.minY(world), bounds.field_78896_c, bounds.field_78893_d, FFDHeightHooks.maxYExclusive(world) - 1, bounds.field_78892_f));
        }
        if (this.hasPending()) {
            FFDModernStructures.defer(world, this);
        }
    }

    public boolean func_175788_a(ChunkPos chunk) {
        return !this.processed.contains(ChunkPos.func_77272_a((int)chunk.field_77276_a, (int)chunk.field_77275_b));
    }

    public void func_175787_b(ChunkPos chunk) {
        this.processed.add(ChunkPos.func_77272_a((int)chunk.field_77276_a, (int)chunk.field_77275_b));
    }

    public void func_143022_a(NBTTagCompound tag) {
        tag.func_74778_a("Storage", this.storage);
        NBTTagList chunks = new NBTTagList();
        for (long chunk : this.processed) {
            chunks.func_74742_a((NBTBase)new NBTTagLong(chunk));
        }
        tag.func_74782_a("Processed", (NBTBase)chunks);
    }

    public void func_143017_b(NBTTagCompound tag) {
        this.storage = tag.func_74779_i("Storage");
        this.processed.clear();
        NBTTagList chunks = tag.func_150295_c("Processed", 4);
        for (int index = 0; index < chunks.func_74745_c(); ++index) {
            this.processed.add(((NBTTagLong)chunks.func_179238_g(index)).func_150291_c());
        }
    }

    public void func_143020_a(World world, NBTTagCompound tag) {
        super.func_143020_a(world, tag);
        if (this.hasPending()) {
            FFDModernStructures.defer(world, this);
        }
    }

    boolean hasPending() {
        for (StructureComponent component : this.field_75075_a) {
            if (!(component instanceof FFDJigsawPlacement.SavedPiece) || !((FFDJigsawPlacement.SavedPiece)component).hasPending()) continue;
            return true;
        }
        return false;
    }

    boolean resume(WorldServer world) {
        boolean changed = false;
        for (StructureComponent component : this.field_75075_a) {
            if (!(component instanceof FFDJigsawPlacement.SavedPiece)) continue;
            changed |= ((FFDJigsawPlacement.SavedPiece)component).resume(world);
        }
        return changed;
    }

    String storage() {
        return this.storage;
    }

    void addTerrain(FFDStructureBeard.Builder builder) {
        this.addTerrain(builder, false);
    }

    void addTerrain(FFDStructureBeard.Builder builder, boolean box) {
        this.addTerrain(builder, box ? FFDStructureBeard.Adjustment.BOX : FFDStructureBeard.Adjustment.THIN);
    }

    void addTerrain(FFDStructureBeard.Builder builder, FFDStructureBeard.Adjustment adjustment) {
        for (StructureComponent component : this.field_75075_a) {
            if (component instanceof FFDJigsawPlacement.SavedPiece) {
                ((FFDJigsawPlacement.SavedPiece)component).addTerrain(builder, adjustment);
                continue;
            }
            builder.piece(component.func_74874_b(), 0, adjustment);
        }
    }
}

