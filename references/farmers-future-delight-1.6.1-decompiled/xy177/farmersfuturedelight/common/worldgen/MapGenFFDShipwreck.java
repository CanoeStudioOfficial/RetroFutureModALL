/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityChest
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.MapGenStructureData
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureComponentTemplate
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.TemplateManager
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenStructureData;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureComponentTemplate;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructures;

public final class MapGenFFDShipwreck
extends MapGenStructure {
    private static final int SPACING = 24;
    private static final int SEPARATION = 4;
    private static final int SALT = 165745295;
    private static final String[] BEACHED = new String[]{"with_mast", "sideways_full", "sideways_fronthalf", "sideways_backhalf", "rightsideup_full", "rightsideup_fronthalf", "rightsideup_backhalf", "with_mast_degraded", "rightsideup_full_degraded", "rightsideup_fronthalf_degraded", "rightsideup_backhalf_degraded"};
    private static final String[] OCEAN = new String[]{"with_mast", "upsidedown_full", "upsidedown_fronthalf", "upsidedown_backhalf", "sideways_full", "sideways_fronthalf", "sideways_backhalf", "rightsideup_full", "rightsideup_fronthalf", "rightsideup_backhalf", "with_mast_degraded", "upsidedown_full_degraded", "upsidedown_fronthalf_degraded", "upsidedown_backhalf_degraded", "sideways_full_degraded", "sideways_fronthalf_degraded", "sideways_backhalf_degraded", "rightsideup_full_degraded", "rightsideup_fronthalf_degraded", "rightsideup_backhalf_degraded"};

    public MapGenFFDShipwreck() {
        this.field_75040_a = 2;
    }

    public String func_143025_a() {
        return "FFDShipwreck";
    }

    public synchronized boolean func_175794_a(World world, Random random, ChunkPos chunk) {
        boolean generated = super.func_175794_a(world, random, chunk);
        return this.resumePending(world) || generated;
    }

    synchronized boolean resumePending(World world) {
        this.func_143027_a(world);
        boolean changed = false;
        for (StructureStart start : this.field_75053_d.values()) {
            boolean updated = false;
            for (StructureComponent component : start.func_186161_c()) {
                if (!(component instanceof Piece)) continue;
                updated |= ((Piece)component).placePending(world);
            }
            if (!updated) continue;
            ((Start)start).func_75072_c();
            MapGenStructureData data = (MapGenStructureData)world.getPerWorldStorage().func_75742_a(MapGenStructureData.class, this.func_143025_a());
            data.func_143043_a(start.func_143021_a(start.func_143019_e(), start.func_143018_f()), start.func_143019_e(), start.func_143018_f());
            data.func_76185_a();
            changed = true;
        }
        return changed;
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        if (!this.isCandidate(chunkX, chunkZ)) {
            return false;
        }
        Biome biome = this.field_75039_c.func_180494_b(new BlockPos((chunkX << 4) + 9, 0, (chunkZ << 4) + 9));
        return FFDOceanStructures.isOcean(biome) || FFDOceanStructures.isBeach(biome);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        Biome biome = this.field_75039_c.func_180494_b(new BlockPos((chunkX << 4) + 9, 0, (chunkZ << 4) + 9));
        return new Start(this.field_75039_c, this.field_75038_b, chunkX, chunkZ, FFDOceanStructures.isBeach(biome) && !FFDOceanStructures.isOcean(biome));
    }

    @Nullable
    public BlockPos func_180706_b(World worldIn, BlockPos pos, boolean findUnexplored) {
        return this.findNearest(worldIn, pos, findUnexplored, 100);
    }

    @Nullable
    BlockPos findNearest(World worldIn, BlockPos pos, boolean findUnexplored, int radius) {
        this.field_75039_c = worldIn;
        return MapGenFFDShipwreck.func_191069_a((World)worldIn, (MapGenStructure)this, (BlockPos)pos, (int)24, (int)4, (int)165745295, (boolean)false, (int)radius, (boolean)findUnexplored);
    }

    private boolean isCandidate(int chunkX, int chunkZ) {
        int sourceX = chunkX < 0 ? chunkX - 24 + 1 : chunkX;
        int sourceZ = chunkZ < 0 ? chunkZ - 24 + 1 : chunkZ;
        int regionX = sourceX / 24;
        int regionZ = sourceZ / 24;
        Random random = this.field_75039_c.func_72843_D(regionX, regionZ, 165745295);
        int candidateX = regionX * 24 + random.nextInt(20);
        int candidateZ = regionZ * 24 + random.nextInt(20);
        return chunkX == candidateX && chunkZ == candidateZ;
    }

    public static final class Piece
    extends StructureComponentTemplate {
        private String templateName;
        private int palette;
        private Rotation rotation;
        private boolean beached;
        private int verticalOffset;
        private boolean heightResolved;
        private final List<PendingPlacement> pending = new ArrayList<PendingPlacement>();

        public Piece() {
        }

        Piece(TemplateManager manager, String templateName, int palette, BlockPos position, Rotation rotation, boolean beached, int verticalOffset) {
            super(0);
            this.templateName = templateName;
            this.palette = palette;
            this.rotation = rotation;
            this.beached = beached;
            this.verticalOffset = verticalOffset;
            this.field_186178_c = position;
            this.loadTemplate(manager);
        }

        private void loadTemplate(TemplateManager manager) {
            ResourceLocation id = new ResourceLocation("farmers_future_delight", "shipwreck/" + this.templateName + "_p" + this.palette);
            Template template = FFDJigsawPlacement.readTemplate(manager, id);
            PlacementSettings settings = new PlacementSettings().func_186222_a(true).func_186220_a(this.rotation).func_186214_a(Mirror.NONE).func_186225_a(Blocks.field_150350_a);
            this.func_186173_a(template, this.field_186178_c, settings);
        }

        protected void func_143012_a(NBTTagCompound tag) {
            super.func_143012_a(tag);
            tag.func_74778_a("Template", this.templateName);
            tag.func_74768_a("Palette", this.palette);
            tag.func_74778_a("Rot", this.rotation.name());
            tag.func_74757_a("Beached", this.beached);
            tag.func_74768_a("YOffset", this.verticalOffset);
            tag.func_74757_a("HeightResolved", this.heightResolved);
            NBTTagList placements = new NBTTagList();
            for (PendingPlacement placement : this.pending) {
                NBTTagCompound entry = new NBTTagCompound();
                entry.func_74782_a("Bounds", (NBTBase)placement.bounds.func_151535_h());
                entry.func_74772_a("Seed", placement.seed);
                placements.func_74742_a((NBTBase)entry);
            }
            tag.func_74782_a("PendingPlacements", (NBTBase)placements);
        }

        protected void func_143011_b(NBTTagCompound tag, TemplateManager manager) {
            super.func_143011_b(tag, manager);
            this.templateName = tag.func_74779_i("Template");
            this.palette = tag.func_74762_e("Palette");
            this.rotation = Rotation.valueOf((String)tag.func_74779_i("Rot"));
            this.beached = tag.func_74767_n("Beached");
            this.verticalOffset = tag.func_74762_e("YOffset");
            this.heightResolved = tag.func_74767_n("HeightResolved");
            this.pending.clear();
            NBTTagList placements = tag.func_150295_c("PendingPlacements", 10);
            for (int i = 0; i < placements.func_74745_c(); ++i) {
                NBTTagCompound entry = placements.func_150305_b(i);
                this.pending.add(new PendingPlacement(new StructureBoundingBox(entry.func_74759_k("Bounds")), entry.func_74763_f("Seed")));
            }
            this.loadTemplate(manager);
        }

        public boolean func_74875_a(World world, Random random, StructureBoundingBox bounds) {
            if (!this.heightResolved) {
                this.resolveHeight(world);
            }
            for (PendingPlacement placement : this.pending) {
                if (((PendingPlacement)placement).bounds.field_78897_a != bounds.field_78897_a || ((PendingPlacement)placement).bounds.field_78896_c != bounds.field_78896_c || ((PendingPlacement)placement).bounds.field_78893_d != bounds.field_78893_d || ((PendingPlacement)placement).bounds.field_78892_f != bounds.field_78892_f) continue;
                this.placePending(world);
                return true;
            }
            if (!this.heightResolved || !this.canPlace(world, bounds)) {
                this.pending.add(new PendingPlacement(new StructureBoundingBox(bounds), random.nextLong()));
                return true;
            }
            this.placePending(world);
            return this.place(world, random, bounds);
        }

        private boolean canPlace(World world, StructureBoundingBox bounds) {
            return world.func_175706_a(new BlockPos(Math.max(bounds.field_78897_a, this.field_74887_e.field_78897_a) - 1, 0, Math.max(bounds.field_78896_c, this.field_74887_e.field_78896_c) - 1), new BlockPos(Math.min(bounds.field_78893_d, this.field_74887_e.field_78893_d) + 1, 0, Math.min(bounds.field_78892_f, this.field_74887_e.field_78892_f) + 1), false);
        }

        private boolean placePending(World world) {
            if (this.pending.isEmpty()) {
                return false;
            }
            boolean resolvedBefore = this.heightResolved;
            if (!this.heightResolved) {
                this.resolveHeight(world);
            }
            if (!this.heightResolved) {
                return false;
            }
            boolean changed = !resolvedBefore;
            Iterator<PendingPlacement> iterator = this.pending.iterator();
            while (iterator.hasNext()) {
                PendingPlacement placement = iterator.next();
                if (!this.canPlace(world, placement.bounds)) continue;
                this.place(world, new Random(placement.seed), placement.bounds);
                iterator.remove();
                changed = true;
            }
            return changed;
        }

        private boolean place(World world, Random random, StructureBoundingBox bounds) {
            ArrayList<BlockPos> replacedWater = new ArrayList<BlockPos>();
            if (this.beached && this.field_74887_e.func_78884_a(bounds)) {
                for (BlockPos pos : BlockPos.func_177980_a((BlockPos)new BlockPos(Math.max(bounds.field_78897_a, this.field_74887_e.field_78897_a), Math.max(bounds.field_78895_b, this.field_74887_e.field_78895_b), Math.max(bounds.field_78896_c, this.field_74887_e.field_78896_c)), (BlockPos)new BlockPos(Math.min(bounds.field_78893_d, this.field_74887_e.field_78893_d), Math.min(bounds.field_78894_e, this.field_74887_e.field_78894_e), Math.min(bounds.field_78892_f, this.field_74887_e.field_78892_f)))) {
                    if (!WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)) continue;
                    replacedWater.add(pos);
                }
            }
            boolean placed = super.func_74875_a(world, random, bounds);
            FFDOceanStructures.waterlogStructureBlocks(world, this.field_74887_e, bounds, !this.beached);
            for (BlockPos pos : replacedWater) {
                IBlockState wet = WaterloggedBlockApi.withWaterlogged(world.func_180495_p(pos), true);
                if (wet == null) continue;
                world.func_180501_a(pos, wet, 2);
            }
            return placed;
        }

        protected void func_186175_a(String function, BlockPos pos, World world, Random random, StructureBoundingBox bounds) {
            TileEntity tile;
            IBlockState current;
            IBlockState waterlogged;
            BlockPos chestPos = pos.func_177977_b();
            if (!bounds.func_175898_b((Vec3i)chestPos)) {
                return;
            }
            if (!this.beached && chestPos.func_177956_o() <= world.func_181545_F() && (waterlogged = WaterloggedBlockApi.withWaterlogged(current = world.func_180495_p(chestPos), true)) != null && waterlogged != current) {
                world.func_180501_a(chestPos, waterlogged, 2);
            }
            if (!((tile = world.func_175625_s(chestPos)) instanceof TileEntityChest)) {
                return;
            }
            if ("map_chest".equals(function)) {
                FFDOceanStructures.fillTreasureMapLoot((TileEntityChest)tile, FFDOceanStructures.SHIPWRECK_MAP_LOOT, chestPos, random.nextLong());
            } else if ("treasure_chest".equals(function)) {
                ((TileEntityChest)tile).func_189404_a(FFDOceanStructures.SHIPWRECK_TREASURE_LOOT, random.nextLong());
            } else if ("supply_chest".equals(function)) {
                ((TileEntityChest)tile).func_189404_a(FFDOceanStructures.SHIPWRECK_SUPPLY_LOOT, random.nextLong());
            }
        }

        private void resolveHeight(World world) {
            BlockPos origin = this.field_186178_c.func_177973_b((Vec3i)FFDOceanStructures.pivotOffset(this.rotation));
            int sizeX = this.field_186176_a.func_186259_a().func_177958_n();
            int sizeZ = this.field_186176_a.func_186259_a().func_177952_p();
            if (sizeX == 0 || sizeZ == 0 || !world.func_175706_a(new BlockPos(origin.func_177958_n(), 0, origin.func_177952_p()), new BlockPos(origin.func_177958_n() + sizeX - 1, 0, origin.func_177952_p() + sizeZ - 1), false)) {
                return;
            }
            long sum = 0L;
            int minimum = Integer.MAX_VALUE;
            for (int x = origin.func_177958_n(); x < origin.func_177958_n() + sizeX; ++x) {
                for (int z = origin.func_177952_p(); z < origin.func_177952_p() + sizeZ; ++z) {
                    int height = this.columnHeight(world, x, z);
                    sum += (long)height;
                    minimum = Math.min(minimum, height);
                }
            }
            int targetY = this.beached ? minimum - this.field_186176_a.func_186259_a().func_177956_o() / 2 - this.verticalOffset : (int)(sum / (long)(sizeX * sizeZ));
            targetY = Math.max(FFDOceanStructures.minY(world) + 1, Math.min(targetY, FFDOceanStructures.maxY(world) - this.field_186176_a.func_186259_a().func_177956_o()));
            this.func_181138_a(0, targetY - this.field_186178_c.func_177956_o(), 0);
            this.heightResolved = true;
        }

        private int columnHeight(World world, int x, int z) {
            for (int y = FFDOceanStructures.maxY(world); y >= FFDOceanStructures.minY(world); --y) {
                IBlockState dry;
                BlockPos pos = new BlockPos(x, y, z);
                IBlockState state = world.func_180495_p(pos);
                if (!(this.beached ? !state.func_177230_c().isAir(state, (IBlockAccess)world, pos) : ((dry = WaterloggedBlockApi.withWaterlogged(state, false)) == null ? state : dry).func_185904_a().func_76230_c())) continue;
                return y + 1;
            }
            return FFDOceanStructures.minY(world);
        }

        private static final class PendingPlacement {
            private final StructureBoundingBox bounds;
            private final long seed;

            private PendingPlacement(StructureBoundingBox bounds, long seed) {
                this.bounds = bounds;
                this.seed = seed;
            }
        }
    }

    public static final class Start
    extends StructureStart {
        public Start() {
        }

        Start(World world, Random random, int chunkX, int chunkZ, boolean beached) {
            super(chunkX, chunkZ);
            String[] choices = beached ? BEACHED : OCEAN;
            String template = choices[random.nextInt(choices.length)];
            int palette = random.nextInt(8);
            Rotation rotation = Rotation.values()[random.nextInt(Rotation.values().length)];
            BlockPos origin = new BlockPos(chunkX << 4, 90, chunkZ << 4).func_177971_a((Vec3i)FFDOceanStructures.pivotOffset(rotation));
            this.field_75075_a.add(new Piece(world.func_72860_G().func_186340_h(), template, palette, origin, rotation, beached, random.nextInt(3)));
            this.func_75072_c();
        }

        public void func_75068_a(World world, Random random, StructureBoundingBox bounds) {
            super.func_75068_a(world, random, new StructureBoundingBox(bounds.field_78897_a, FFDOceanStructures.minY(world), bounds.field_78896_c, bounds.field_78893_d, FFDOceanStructures.maxY(world), bounds.field_78892_f));
            this.func_75072_c();
        }

        protected void func_75072_c() {
            super.func_75072_c();
        }
    }
}

