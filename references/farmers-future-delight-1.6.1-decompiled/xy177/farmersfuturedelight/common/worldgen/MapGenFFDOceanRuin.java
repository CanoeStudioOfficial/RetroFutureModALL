/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockSand
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityChest
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureComponentTemplate
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.gen.structure.template.BlockRotationProcessor
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.Template$BlockInfo
 *  net.minecraft.world.gen.structure.template.TemplateManager
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.BlockSand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureComponentTemplate;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.template.BlockRotationProcessor;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.worldgen.FFDArchaeology;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructures;

public final class MapGenFFDOceanRuin
extends MapGenStructure {
    private static final int SPACING = 20;
    private static final int SEPARATION = 8;
    private static final int SALT = 14357621;
    private static final String[] WARM = MapGenFFDOceanRuin.names("warm_", 1, 8);
    private static final String[] BIG_WARM = MapGenFFDOceanRuin.names("big_warm_", 4, 7);
    private static final String[] BRICK = MapGenFFDOceanRuin.names("brick_", 1, 8);
    private static final String[] CRACKED = MapGenFFDOceanRuin.names("cracked_", 1, 8);
    private static final String[] MOSSY = MapGenFFDOceanRuin.names("mossy_", 1, 8);
    private static final String[] BIG_BRICK = new String[]{"big_brick_1", "big_brick_2", "big_brick_3", "big_brick_8"};
    private static final String[] BIG_CRACKED = new String[]{"big_cracked_1", "big_cracked_2", "big_cracked_3", "big_cracked_8"};
    private static final String[] BIG_MOSSY = new String[]{"big_mossy_1", "big_mossy_2", "big_mossy_3", "big_mossy_8"};

    public MapGenFFDOceanRuin() {
        this.field_75040_a = 3;
    }

    public String func_143025_a() {
        return "FFDOceanRuin";
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        if (!this.isCandidate(chunkX, chunkZ)) {
            return false;
        }
        Biome biome = this.field_75039_c.func_180494_b(new BlockPos((chunkX << 4) + 9, 0, (chunkZ << 4) + 9));
        return FFDOceanStructures.isOcean(biome);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        Biome biome = this.field_75039_c.func_180494_b(new BlockPos((chunkX << 4) + 9, 0, (chunkZ << 4) + 9));
        return new Start(this.field_75039_c, this.field_75038_b, chunkX, chunkZ, FFDOceanStructures.isWarmOcean(biome));
    }

    @Nullable
    public BlockPos func_180706_b(World worldIn, BlockPos pos, boolean findUnexplored) {
        return this.findNearest(worldIn, pos, findUnexplored, 100);
    }

    @Nullable
    BlockPos findNearest(World worldIn, BlockPos pos, boolean findUnexplored, int radius) {
        this.field_75039_c = worldIn;
        return MapGenFFDOceanRuin.func_191069_a((World)worldIn, (MapGenStructure)this, (BlockPos)pos, (int)20, (int)8, (int)14357621, (boolean)false, (int)radius, (boolean)findUnexplored);
    }

    private boolean isCandidate(int chunkX, int chunkZ) {
        int sourceX = chunkX < 0 ? chunkX - 20 + 1 : chunkX;
        int sourceZ = chunkZ < 0 ? chunkZ - 20 + 1 : chunkZ;
        int regionX = sourceX / 20;
        int regionZ = sourceZ / 20;
        Random random = this.field_75039_c.func_72843_D(regionX, regionZ, 14357621);
        int candidateX = regionX * 20 + random.nextInt(12);
        int candidateZ = regionZ * 20 + random.nextInt(12);
        return chunkX == candidateX && chunkZ == candidateZ;
    }

    private static String[] names(String prefix, int first, int last) {
        String[] result = new String[last - first + 1];
        for (int value = first; value <= last; ++value) {
            result[value - first] = prefix + value;
        }
        return result;
    }

    public static final class Piece
    extends StructureComponentTemplate {
        private String templateName;
        private Rotation rotation;
        private float integrity;
        private boolean warm;
        private boolean large;
        private boolean primary;
        private boolean heightResolved;
        private boolean archaeology;
        private List<BlockPos> buriedFinds;
        private int variantIndex = -1;

        public Piece() {
        }

        Piece(TemplateManager manager, String templateName, BlockPos position, Rotation rotation, float integrity, boolean warm, boolean large, boolean primary) {
            this(manager, templateName, position, rotation, integrity, warm, large, primary, -1);
        }

        Piece(TemplateManager manager, String templateName, BlockPos position, Rotation rotation, float integrity, boolean warm, boolean large, boolean primary, int variantIndex) {
            super(0);
            this.templateName = templateName;
            this.rotation = rotation;
            this.integrity = integrity;
            this.warm = warm;
            this.archaeology = true;
            this.large = large;
            this.primary = primary;
            this.variantIndex = variantIndex;
            this.field_186178_c = position;
            this.loadTemplate(manager);
        }

        private void loadTemplate(TemplateManager manager) {
            Template template = FFDJigsawPlacement.readTemplate(manager, new ResourceLocation("farmers_future_delight", "underwater_ruin/" + this.templateName));
            PlacementSettings settings = new PlacementSettings().func_186222_a(true).func_186220_a(this.rotation).func_186214_a(Mirror.NONE).func_186225_a(Blocks.field_150350_a).func_189946_a(this.integrity);
            this.func_186173_a(template, this.field_186178_c, settings);
        }

        protected void func_143012_a(NBTTagCompound tag) {
            super.func_143012_a(tag);
            tag.func_74778_a("Template", this.templateName);
            tag.func_74778_a("Rot", this.rotation.name());
            tag.func_74776_a("Integrity", this.integrity);
            tag.func_74757_a("Warm", this.warm);
            tag.func_74757_a("Large", this.large);
            tag.func_74757_a("Primary", this.primary);
            tag.func_74757_a("HeightResolved", this.heightResolved);
            tag.func_74757_a(this.warm ? "WarmArchaeology" : "ColdArchaeology", this.archaeology);
            tag.func_74768_a("Variant", this.variantIndex);
        }

        protected void func_143011_b(NBTTagCompound tag, TemplateManager manager) {
            super.func_143011_b(tag, manager);
            this.templateName = tag.func_74779_i("Template");
            this.rotation = Rotation.valueOf((String)tag.func_74779_i("Rot"));
            this.integrity = tag.func_74760_g("Integrity");
            this.warm = tag.func_74767_n("Warm");
            this.large = tag.func_74767_n("Large");
            this.primary = tag.func_74767_n("Primary");
            this.heightResolved = tag.func_74767_n("HeightResolved");
            this.archaeology = tag.func_74767_n(this.warm ? "WarmArchaeology" : "ColdArchaeology");
            this.variantIndex = tag.func_74762_e("Variant");
            this.loadTemplate(manager);
        }

        public boolean func_74875_a(World world, Random random, StructureBoundingBox bounds) {
            boolean placed;
            if (!this.heightResolved) {
                this.resolveHeight(world);
            }
            if ((placed = super.func_74875_a(world, random, bounds)) && this.archaeology) {
                this.placeArchaeology(world, bounds);
            }
            FFDOceanStructures.waterlogStructureBlocks(world, this.field_74887_e, bounds, true);
            return placed;
        }

        private void placeArchaeology(World world, StructureBoundingBox bounds) {
            BlockSand sediment = this.warm ? Blocks.field_150354_m : Blocks.field_150351_n;
            long seed = world.func_72905_C() ^ this.field_186178_c.func_177986_g() ^ (long)this.templateName.hashCode();
            if (this.buriedFinds == null) {
                HashMap<Long, BlockRotationProcessor> decayByPopulationArea = new HashMap<Long, BlockRotationProcessor>();
                ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
                for (Template.BlockInfo block : FFDJigsawPlacement.blocks(this.field_186176_a)) {
                    BlockPos target = this.field_186178_c.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)this.field_186177_b, (BlockPos)block.field_186242_a));
                    long area = ChunkPos.func_77272_a((int)(target.func_177958_n() - 8 >> 4), (int)(target.func_177952_p() - 8 >> 4));
                    BlockRotationProcessor decay = decayByPopulationArea.computeIfAbsent(area, ignored -> new BlockRotationProcessor(this.field_186178_c, this.field_186177_b));
                    if (decay.func_189943_a(world, target, block) == null || block.field_186243_b.func_177230_c() != sediment) continue;
                    candidates.add(target);
                }
                Collections.shuffle(candidates, new Random(seed));
                this.buriedFinds = new ArrayList<BlockPos>(candidates.subList(0, Math.min(5, candidates.size())));
            }
            IBlockState suspicious = (this.warm ? FFDBlocks.SUSPICIOUS_SAND : FFDBlocks.SUSPICIOUS_GRAVEL).func_176223_P();
            ResourceLocation table = this.warm ? FFDArchaeology.WARM_OCEAN_RUIN_LOOT : FFDArchaeology.COLD_OCEAN_RUIN_LOOT;
            for (BlockPos pos : this.buriedFinds) {
                if (!bounds.func_175898_b((Vec3i)pos) || world.func_180495_p(pos).func_177230_c() != sediment) continue;
                FFDArchaeology.setBuriedLoot(world, pos, suspicious, table, new Random(seed ^ pos.func_177986_g()).nextLong());
            }
        }

        protected void func_186175_a(String function, BlockPos pos, World world, Random random, StructureBoundingBox bounds) {
            if (!this.primary || !bounds.func_175898_b((Vec3i)pos)) {
                return;
            }
            if ("chest".equals(function)) {
                IBlockState waterlogged;
                IBlockState chestState = Blocks.field_150486_ae.func_176223_P();
                if (pos.func_177956_o() <= world.func_181545_F() && (waterlogged = WaterloggedBlockApi.withWaterlogged(chestState, true)) != null) {
                    chestState = waterlogged;
                }
                world.func_180501_a(pos, chestState, 2);
                TileEntity tile = world.func_175625_s(pos);
                if (tile instanceof TileEntityChest) {
                    FFDOceanStructures.fillTreasureMapLoot((TileEntityChest)tile, this.large ? FFDOceanStructures.OCEAN_RUIN_BIG_LOOT : FFDOceanStructures.OCEAN_RUIN_SMALL_LOOT, pos, random.nextLong());
                }
            } else if ("drowned".equals(function)) {
                EntityLiving drowned = FFDOceanStructures.createDrowned(world);
                if (drowned != null) {
                    drowned.func_110163_bv();
                    drowned.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, 0.0f, 0.0f);
                    drowned.func_180482_a(world.func_175649_E(pos), (IEntityLivingData)null);
                    world.func_72838_d((Entity)drowned);
                }
                world.func_180501_a(pos, pos.func_177956_o() <= world.func_181545_F() ? Blocks.field_150355_j.func_176223_P() : Blocks.field_150350_a.func_176223_P(), 2);
            }
        }

        private void resolveHeight(World world) {
            int initial = FFDOceanStructures.oceanFloorY(world, this.field_186178_c.func_177958_n(), this.field_186178_c.func_177952_p());
            int minimum = Integer.MAX_VALUE;
            int lowerColumns = 0;
            for (int x = this.field_74887_e.field_78897_a; x <= this.field_74887_e.field_78893_d; ++x) {
                for (int z = this.field_74887_e.field_78896_c; z <= this.field_74887_e.field_78892_f; ++z) {
                    int height = FFDOceanStructures.oceanFloorY(world, x, z);
                    minimum = Math.min(minimum, height);
                    if (height >= initial - 2) continue;
                    ++lowerColumns;
                }
            }
            int width = Math.max(this.field_74887_e.func_78883_b(), this.field_74887_e.func_78880_d());
            int targetY = initial - minimum > 2 && lowerColumns > width - 2 ? minimum + 1 : initial;
            targetY = Math.max(FFDOceanStructures.minY(world) + 1, Math.min(targetY, FFDOceanStructures.maxY(world) - this.field_186176_a.func_186259_a().func_177956_o()));
            this.func_181138_a(0, targetY - this.field_186178_c.func_177956_o(), 0);
            this.heightResolved = true;
        }
    }

    public static final class Start
    extends StructureStart {
        public Start() {
        }

        Start(World world, Random random, int chunkX, int chunkZ, boolean warm) {
            super(chunkX, chunkZ);
            TemplateManager manager = world.func_72860_G().func_186340_h();
            BlockPos origin = new BlockPos(chunkX << 4, 90, chunkZ << 4);
            Rotation rotation = Rotation.values()[random.nextInt(Rotation.values().length)];
            boolean large = random.nextFloat() <= 0.3f;
            float integrity = large ? 0.9f : 0.8f;
            Piece main = Start.addRuin(manager, this.field_75075_a, random, origin, rotation, warm, large, integrity, true);
            if (large && random.nextFloat() <= 0.9f) {
                Start.addCluster(manager, this.field_75075_a, random, origin, rotation, warm, main.func_74874_b());
            }
            this.func_75072_c();
        }

        private static Piece addRuin(TemplateManager manager, List<StructureComponent> components, Random random, BlockPos position, Rotation rotation, boolean warm, boolean large, float integrity, boolean primary) {
            if (warm) {
                String[] choices = large ? BIG_WARM : WARM;
                Piece piece = new Piece(manager, choices[random.nextInt(choices.length)], position, rotation, integrity, true, large, primary);
                components.add((StructureComponent)piece);
                return piece;
            }
            String[] brick = large ? BIG_BRICK : BRICK;
            String[] cracked = large ? BIG_CRACKED : CRACKED;
            String[] mossy = large ? BIG_MOSSY : MOSSY;
            int index = random.nextInt(brick.length);
            Piece base = new Piece(manager, brick[index], position, rotation, integrity, false, large, primary);
            components.add((StructureComponent)base);
            components.add((StructureComponent)new Piece(manager, cracked[index], position, rotation, 0.7f, false, large, false));
            components.add((StructureComponent)new Piece(manager, mossy[index], position, rotation, 0.5f, false, large, false));
            return base;
        }

        private static void addCluster(TemplateManager manager, List<StructureComponent> components, Random random, BlockPos origin, Rotation mainRotation, boolean warm, StructureBoundingBox mainBounds) {
            int minX = mainBounds.field_78897_a;
            int minZ = mainBounds.field_78896_c;
            ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
            candidates.add(new BlockPos(minX - 16 + Start.between(random, 1, 8), 90, minZ + 16 + Start.between(random, 1, 7)));
            candidates.add(new BlockPos(minX - 16 + Start.between(random, 1, 8), 90, minZ + Start.between(random, 1, 7)));
            candidates.add(new BlockPos(minX - 16 + Start.between(random, 1, 8), 90, minZ - 16 + Start.between(random, 4, 8)));
            candidates.add(new BlockPos(minX + Start.between(random, 1, 7), 90, minZ + 16 + Start.between(random, 1, 7)));
            candidates.add(new BlockPos(minX + Start.between(random, 1, 7), 90, minZ - 16 + Start.between(random, 4, 6)));
            candidates.add(new BlockPos(minX + 16 + Start.between(random, 1, 7), 90, minZ + 16 + Start.between(random, 3, 8)));
            candidates.add(new BlockPos(minX + 16 + Start.between(random, 1, 7), 90, minZ + Start.between(random, 1, 7)));
            candidates.add(new BlockPos(minX + 16 + Start.between(random, 1, 7), 90, minZ - 16 + Start.between(random, 4, 8)));
            int count = Start.between(random, 4, 8);
            for (int i = 0; i < count && !candidates.isEmpty(); ++i) {
                Rotation rotation;
                BlockPos position = (BlockPos)candidates.remove(random.nextInt(candidates.size()));
                Piece piece = Start.preview(manager, random, position, rotation = Rotation.values()[random.nextInt(Rotation.values().length)], warm);
                if (piece.func_74874_b().func_78884_a(mainBounds)) continue;
                components.add((StructureComponent)piece);
                if (warm) continue;
                Start.addColdOverlays(manager, components, piece, position, rotation);
            }
        }

        private static Piece preview(TemplateManager manager, Random random, BlockPos position, Rotation rotation, boolean warm) {
            if (warm) {
                return new Piece(manager, WARM[random.nextInt(WARM.length)], position, rotation, 0.8f, true, false, true);
            }
            int index = random.nextInt(BRICK.length);
            return new Piece(manager, BRICK[index], position, rotation, 0.8f, false, false, true, index);
        }

        private static void addColdOverlays(TemplateManager manager, List<StructureComponent> components, Piece base, BlockPos position, Rotation rotation) {
            int index = base.variantIndex;
            components.add((StructureComponent)new Piece(manager, CRACKED[index], position, rotation, 0.7f, false, false, false));
            components.add((StructureComponent)new Piece(manager, MOSSY[index], position, rotation, 0.5f, false, false, false));
        }

        private static int between(Random random, int min, int max) {
            return min + random.nextInt(max - min + 1);
        }
    }
}

