/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.block.BlockStairs
 *  net.minecraft.block.BlockStairs$EnumHalf
 *  net.minecraft.block.BlockStoneBrick
 *  net.minecraft.block.BlockStoneBrick$EnumType
 *  net.minecraft.block.BlockStoneSlab
 *  net.minecraft.block.BlockStoneSlab$EnumType
 *  net.minecraft.block.BlockVine
 *  net.minecraft.block.BlockWall
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.MapGenStructureIO
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.Template$BlockInfo
 *  net.minecraft.world.gen.structure.template.TemplateManager
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.function.BiFunction;
import java.util.function.IntBinaryOperator;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.world.nether.NetherNoise;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class MapGenFFDRuinedPortal
extends MapGenStructure {
    private static final String NAME = "FFDRuinedPortal";
    private static final int SPACING = 40;
    private static final int SEPARATION = 15;
    private static final int SALT = 34222645;
    private static final double[] SPREAD = new double[]{1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 0.9, 0.9, 0.8, 0.7, 0.6, 0.4, 0.2};
    private static final Map<World, MapGenFFDRuinedPortal> GENERATORS = new WeakHashMap<World, MapGenFFDRuinedPortal>();

    private MapGenFFDRuinedPortal() {
        this.field_75040_a = 3;
    }

    static void init() {
        MapGenStructureIO.func_143034_b(Start.class, (String)NAME);
        MapGenStructureIO.func_143031_a(Piece.class, (String)"FFDRuinedPortalPiece");
    }

    private static boolean enabled(World world) {
        return FFDConfig.ruinedPortalMode != FFDConfig.FeatureMode.DISABLED && world instanceof WorldServer && world.func_72912_H().func_76089_r() && (NetherGeneration.isModern(world) || NetherApiCompat.isWorld(world) || FFDModernStructures.supported(world));
    }

    public static boolean matches(String name) {
        return NAME.equals(name) || "Ruined_Portal".equals(name) || "ruined_portal".equals(name) || "minecraft:ruined_portal".equals(name) || "farmers_future_delight:ruined_portal".equals(name);
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!MapGenFFDRuinedPortal.enabled(world)) {
            return;
        }
        MapGenFFDRuinedPortal generator = GENERATORS.computeIfAbsent(world, ignored -> new MapGenFFDRuinedPortal());
        generator.func_186125_a(world, chunkX, chunkZ, null);
        generator.func_175794_a(world, new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ 0x20A3235L), new ChunkPos(chunkX, chunkZ));
    }

    @Nullable
    public static BlockPos locate(World world, BlockPos position, boolean unexplored) {
        if (!MapGenFFDRuinedPortal.enabled(world)) {
            return null;
        }
        return GENERATORS.computeIfAbsent(world, ignored -> new MapGenFFDRuinedPortal()).func_180706_b(world, position, unexplored);
    }

    public static boolean inside(World world, BlockPos position) {
        if (!MapGenFFDRuinedPortal.enabled(world)) {
            return false;
        }
        MapGenFFDRuinedPortal generator = GENERATORS.computeIfAbsent(world, ignored -> new MapGenFFDRuinedPortal());
        generator.func_186125_a(world, position.func_177958_n() >> 4, position.func_177952_p() >> 4, null);
        return generator.func_175795_b(position);
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        GENERATORS.remove(event.getWorld());
    }

    public String func_143025_a() {
        return NAME;
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        int regionX = Math.floorDiv(chunkX, 40);
        int regionZ = Math.floorDiv(chunkZ, 40);
        Random random = new Random(this.field_75039_c.func_72905_C() + (long)regionX * 341873128712L + (long)regionZ * 132897987541L + 34222645L);
        return chunkX == regionX * 40 + random.nextInt(25) && chunkZ == regionZ * 40 + random.nextInt(25);
    }

    public BlockPos func_180706_b(World world, BlockPos position, boolean unexplored) {
        this.field_75039_c = world;
        return MapGenFFDRuinedPortal.func_191069_a((World)world, (MapGenStructure)this, (BlockPos)position, (int)40, (int)15, (int)34222645, (boolean)false, (int)100, (boolean)unexplored);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        return new Start((WorldServer)this.field_75039_c, chunkX, chunkZ);
    }

    private static boolean protectedBlock(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150357_h || state.func_177230_c() == Blocks.field_150474_ac || state.func_177230_c() == Blocks.field_150486_ae || state.func_177230_c() == Blocks.field_150378_br;
    }

    private static IBlockState material(Block block, IBlockState fallback) {
        IBlockState state = FFDItems.effectiveBlockState(block);
        return state == null ? fallback : state;
    }

    private static int inclusive(Random random, int low, int high) {
        return low < high ? low + random.nextInt(high - low + 1) : high;
    }

    private static Template load(TemplateManager manager, String name) {
        return FFDJigsawPlacement.readTemplate(manager, new ResourceLocation("farmers_future_delight", "ruined_portal/" + name));
    }

    private static StructureBoundingBox templateBounds(BlockPos origin, BlockPos size, Rotation rotation, Mirror mirror) {
        PlacementSettings settings = new PlacementSettings().func_186220_a(rotation).func_186214_a(mirror);
        return new StructureBoundingBox((Vec3i)origin, (Vec3i)origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)settings, (BlockPos)size.func_177982_a(-1, -1, -1))));
    }

    private static BlockPos center(StructureBoundingBox box) {
        return new BlockPos(box.field_78897_a + box.func_78883_b() / 2, box.field_78895_b + box.func_78882_c() / 2, box.field_78896_c + box.func_78880_d() / 2);
    }

    public static final class Piece
    extends StructureComponent {
        private Template template;
        private String name;
        private BlockPos origin;
        private Rotation rotation;
        private Mirror mirror;
        private Site site;
        private boolean cold;
        private long seed;
        private StructureBoundingBox frame;

        public Piece() {
        }

        private Piece(Template template, String name, BlockPos origin, Rotation rotation, Mirror mirror, Site site, boolean cold, long seed) {
            super(0);
            this.template = template;
            this.name = name;
            this.origin = origin;
            this.rotation = rotation;
            this.mirror = mirror;
            this.site = site;
            this.cold = cold;
            this.seed = seed;
            this.updateBounds();
        }

        private void updateBounds() {
            this.frame = MapGenFFDRuinedPortal.templateBounds(this.origin, this.template.func_186259_a(), this.rotation, this.mirror);
            BlockPos center = MapGenFFDRuinedPortal.center(this.frame);
            int radius = SPREAD.length;
            this.field_74887_e = new StructureBoundingBox(Math.min(this.frame.field_78897_a - 1, center.func_177958_n() - radius), this.frame.field_78895_b - 12, Math.min(this.frame.field_78896_c - 1, center.func_177952_p() - radius), Math.max(this.frame.field_78893_d + 1, center.func_177958_n() + radius), this.frame.field_78894_e + 1, Math.max(this.frame.field_78892_f + 1, center.func_177952_p() + radius));
        }

        protected void func_143012_a(NBTTagCompound tag) {
            tag.func_74778_a("Template", this.name);
            tag.func_74772_a("Origin", this.origin.func_177986_g());
            tag.func_74778_a("Rotation", this.rotation.name());
            tag.func_74778_a("Mirror", this.mirror.name());
            tag.func_74778_a("Site", this.site.name());
            tag.func_74757_a("Cold", this.cold);
            tag.func_74772_a("Seed", this.seed);
        }

        protected void func_143011_b(NBTTagCompound tag, TemplateManager manager) {
            this.name = tag.func_74779_i("Template");
            this.origin = BlockPos.func_177969_a((long)tag.func_74763_f("Origin"));
            this.rotation = Rotation.valueOf((String)tag.func_74779_i("Rotation"));
            this.mirror = Mirror.valueOf((String)tag.func_74779_i("Mirror"));
            this.site = Site.valueOf(tag.func_74779_i("Site"));
            this.cold = tag.func_74767_n("Cold");
            this.seed = tag.func_74763_f("Seed");
            this.template = MapGenFFDRuinedPortal.load(manager, this.name);
            this.updateBounds();
        }

        public boolean func_74875_a(World world, Random random, StructureBoundingBox bounds) {
            PlacementSettings settings = new PlacementSettings().func_186220_a(this.rotation).func_186214_a(this.mirror).func_186223_a(bounds).func_186222_a(true).func_189949_a(Long.valueOf(this.seed));
            this.template.func_189960_a(world, this.origin, (level, position, block) -> {
                if (!bounds.func_175898_b((Vec3i)position) || MapGenFFDRuinedPortal.protectedBlock(level.func_180495_p(position))) {
                    return null;
                }
                IBlockState state = block.field_186243_b;
                if (state.func_177230_c() == Blocks.field_189881_dj || state.func_177230_c() == Blocks.field_185779_df || state.func_177230_c() == Blocks.field_150350_a && !this.site.airPocket()) {
                    return null;
                }
                Random aging = new Random(this.positionSeed(position));
                if (state.func_185904_a() == Material.field_151587_i && this.site.floor()) {
                    state = Blocks.field_189877_df.func_176223_P();
                } else if (state.func_185904_a() == Material.field_151587_i && this.cold) {
                    state = Blocks.field_150424_aL.func_176223_P();
                } else if (state.func_185904_a() == Material.field_151587_i && this.site != Site.NETHER && aging.nextFloat() < 0.2f) {
                    state = Blocks.field_189877_df.func_176223_P();
                }
                state = this.age(state, aging);
                if (level.func_180495_p(position).func_185904_a() == Material.field_151587_i && !state.func_185917_h()) {
                    state = Blocks.field_150353_l.func_176223_P();
                }
                return new Template.BlockInfo(block.field_186242_a, state, block.field_186244_c == null ? null : block.field_186244_c.func_74737_b());
            }, settings, 2);
            this.spread(world, bounds);
            return true;
        }

        private IBlockState age(IBlockState state, Random random) {
            if (state.func_177230_c() == Blocks.field_150340_R && random.nextFloat() < 0.3f) {
                return Blocks.field_150350_a.func_176223_P();
            }
            if (state.func_177230_c() == Blocks.field_150424_aL && !this.cold && random.nextFloat() < 0.07f) {
                return Blocks.field_189877_df.func_176223_P();
            }
            if (state.func_177230_c() == Blocks.field_150343_Z && random.nextFloat() < 0.15f) {
                return MapGenFFDRuinedPortal.material(FFDBlocks.CRYING_OBSIDIAN, state);
            }
            if ((state.func_177230_c() == Blocks.field_150417_aV && (state.func_177229_b((IProperty)BlockStoneBrick.field_176249_a) == BlockStoneBrick.EnumType.DEFAULT || state.func_177229_b((IProperty)BlockStoneBrick.field_176249_a) == BlockStoneBrick.EnumType.CHISELED) || state.func_177230_c() == Blocks.field_150348_b) && random.nextFloat() < 0.5f) {
                boolean mossy;
                IBlockState normalStair = Piece.randomStair(Blocks.field_150390_bg.func_176223_P(), random);
                IBlockState mossyStair = Piece.randomStair(Piece.decor("mossy_stone_brick_stairs", Blocks.field_150390_bg.func_176223_P()), random);
                boolean bl = mossy = random.nextFloat() < this.site.moss();
                state = random.nextBoolean() ? (mossy ? mossyStair : normalStair) : Blocks.field_150417_aV.func_176223_P().func_177226_a((IProperty)BlockStoneBrick.field_176249_a, (Comparable)(mossy ? BlockStoneBrick.EnumType.MOSSY : BlockStoneBrick.EnumType.CRACKED));
            } else if (state.func_177230_c() instanceof BlockStairs && random.nextFloat() < 0.5f) {
                state = random.nextFloat() < this.site.moss() ? (random.nextBoolean() ? Piece.copyStair(state, Piece.decor("mossy_stone_brick_stairs", state)) : Piece.decor("mossy_stone_brick_slab", Blocks.field_150333_U.func_176203_a(5))) : (random.nextBoolean() ? Piece.decor("stone_slab", Blocks.field_150333_U.func_176223_P()) : Blocks.field_150333_U.func_176203_a(5));
            } else if (state.func_177230_c() instanceof BlockSlab && random.nextFloat() < this.site.moss()) {
                IBlockState mossy = Piece.decor(((BlockSlab)state.func_177230_c()).func_176552_j() ? "mossy_stone_brick_double_slab" : "mossy_stone_brick_slab", state);
                state = mossy.func_177227_a().contains(BlockSlab.field_176554_a) ? mossy.func_177226_a((IProperty)BlockSlab.field_176554_a, state.func_177229_b((IProperty)BlockSlab.field_176554_a)) : mossy;
            } else if (state.func_177230_c() instanceof BlockWall && random.nextFloat() < this.site.moss()) {
                state = Piece.decor("mossy_stone_brick_wall", state);
            }
            if (this.site != Site.NETHER) {
                return state;
            }
            if (state.func_177230_c() == Blocks.field_150348_b) {
                return MapGenFFDRuinedPortal.material(FFDBlocks.POLISHED_BLACKSTONE, state);
            }
            if (state.func_177230_c() == Blocks.field_150417_aV) {
                BlockStoneBrick.EnumType variant = (BlockStoneBrick.EnumType)state.func_177229_b((IProperty)BlockStoneBrick.field_176249_a);
                return MapGenFFDRuinedPortal.material(variant == BlockStoneBrick.EnumType.CRACKED ? FFDBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS : (variant == BlockStoneBrick.EnumType.CHISELED ? FFDBlocks.CHISELED_POLISHED_BLACKSTONE : FFDBlocks.POLISHED_BLACKSTONE_BRICKS), state);
            }
            String path = state.func_177230_c().getRegistryName().func_110623_a();
            if (state.func_177230_c() == Blocks.field_150390_bg || "mossy_stone_brick_stairs".equals(path)) {
                return Piece.copyStair(state, MapGenFFDRuinedPortal.material((Block)FFDBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS, state));
            }
            if (state.func_177230_c() instanceof BlockSlab) {
                boolean brick = "mossy_stone_brick_slab".equals(path) || "mossy_stone_brick_double_slab".equals(path) || (state.func_177230_c() == Blocks.field_150333_U || state.func_177230_c() == Blocks.field_150334_T) && ((BlockStoneSlab.EnumType)state.func_177229_b((IProperty)BlockStoneSlab.field_176556_M)).func_176624_a() == 5;
                boolean doubled = ((BlockSlab)state.func_177230_c()).func_176552_j();
                IBlockState replacement = MapGenFFDRuinedPortal.material((Block)(brick ? (doubled ? FFDBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB : FFDBlocks.POLISHED_BLACKSTONE_BRICK_SLAB) : (doubled ? FFDBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB : FFDBlocks.POLISHED_BLACKSTONE_SLAB)), state);
                return !doubled && replacement.func_177227_a().contains(BlockSlab.field_176554_a) ? replacement.func_177226_a((IProperty)BlockSlab.field_176554_a, state.func_177229_b((IProperty)BlockSlab.field_176554_a)) : replacement;
            }
            if ("stone_brick_wall".equals(path) || "mossy_stone_brick_wall".equals(path)) {
                return MapGenFFDRuinedPortal.material(FFDBlocks.POLISHED_BLACKSTONE_BRICK_WALL, state);
            }
            if (state.func_177230_c() == Blocks.field_150411_aY) {
                return MapGenFFDRuinedPortal.material(FFDBlocks.IRON_CHAIN, state);
            }
            return state;
        }

        private static IBlockState decor(String name, IBlockState fallback) {
            try {
                return FFDJigsawPlacement.parseFinalState("farmers_future_delight:" + name);
            }
            catch (IllegalArgumentException exception) {
                return fallback;
            }
        }

        private static IBlockState randomStair(IBlockState state, Random random) {
            return state.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.field_176754_o[random.nextInt(4)]).func_177226_a((IProperty)BlockStairs.field_176308_b, (Comparable)(random.nextBoolean() ? BlockStairs.EnumHalf.TOP : BlockStairs.EnumHalf.BOTTOM));
        }

        private static IBlockState copyStair(IBlockState original, IBlockState replacement) {
            return replacement.func_177226_a((IProperty)BlockStairs.field_176309_a, original.func_177229_b((IProperty)BlockStairs.field_176309_a)).func_177226_a((IProperty)BlockStairs.field_176308_b, original.func_177229_b((IProperty)BlockStairs.field_176308_b));
        }

        private void spread(World world, StructureBoundingBox bounds) {
            BlockPos center = MapGenFFDRuinedPortal.center(this.frame);
            int offset = new Random(this.seed).nextInt(Math.max(1, 8 - (this.frame.func_78883_b() + this.frame.func_78880_d()) / 4));
            for (int blockX = Math.max(bounds.field_78897_a, this.field_74887_e.field_78897_a); blockX <= Math.min(bounds.field_78893_d, this.field_74887_e.field_78893_d); ++blockX) {
                for (int blockZ = Math.max(bounds.field_78896_c, this.field_74887_e.field_78896_c); blockZ <= Math.min(bounds.field_78892_f, this.field_74887_e.field_78892_f); ++blockZ) {
                    int distance = Math.abs(blockX - center.func_177958_n()) + Math.abs(blockZ - center.func_177952_p()) + offset;
                    BlockPos floor = new BlockPos(blockX, this.frame.field_78895_b, blockZ);
                    Random random = new Random(this.positionSeed(floor));
                    if (distance < SPREAD.length && random.nextDouble() < SPREAD[distance]) {
                        BlockPos surface;
                        BlockPos blockPos = surface = this.site == Site.NETHER ? floor : this.findSurface(world, floor);
                        if (!this.site.followSurface() && surface.func_177956_o() > floor.func_177956_o()) {
                            surface = floor;
                        }
                        if (Math.abs(surface.func_177956_o() - floor.func_177956_o()) <= 3 && this.replaceable(world.func_180495_p(surface))) {
                            this.placeGround(world, random, surface);
                            this.drip(world, random, surface.func_177977_b());
                            if (this.site == Site.JUNGLE && random.nextBoolean()) {
                                this.leaves(world, surface.func_177984_a());
                            }
                        }
                    }
                    if (blockX > this.frame.field_78897_a && blockX < this.frame.field_78893_d && blockZ > this.frame.field_78896_c && blockZ < this.frame.field_78892_f && world.func_180495_p(floor).func_177230_c() == Blocks.field_150424_aL) {
                        this.drip(world, random, floor.func_177977_b());
                    }
                    if (!this.site.vines() || blockX < this.frame.field_78897_a || blockX > this.frame.field_78893_d || blockZ < this.frame.field_78896_c || blockZ > this.frame.field_78892_f) continue;
                    for (int height = this.frame.field_78895_b; height <= this.frame.field_78894_e; ++height) {
                        BlockPos support = new BlockPos(blockX, height, blockZ);
                        EnumFacing side = EnumFacing.field_176754_o[random.nextInt(4)];
                        BlockPos adjacent = support.func_177972_a(side);
                        if (bounds.func_175898_b((Vec3i)adjacent) && world.func_175623_d(adjacent) && world.func_180495_p(support).isSideSolid((IBlockAccess)world, support, side)) {
                            world.func_180501_a(adjacent, Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.func_176267_a((EnumFacing)side.func_176734_d()), (Comparable)Boolean.valueOf(true)), 2);
                        }
                        if (this.site != Site.JUNGLE || !random.nextBoolean() || world.func_180495_p(support).func_177230_c() != Blocks.field_150424_aL) continue;
                        this.leaves(world, support.func_177984_a());
                    }
                }
            }
        }

        private BlockPos findSurface(World world, BlockPos base) {
            int height = this.site.floor() ? world.func_175672_r(base).func_177956_o() : world.func_175645_m(base).func_177956_o();
            return new BlockPos(base.func_177958_n(), height - 1, base.func_177952_p());
        }

        private void drip(World world, Random random, BlockPos start) {
            this.placeGround(world, random, start);
            for (int depth = 1; depth <= 8 && random.nextFloat() < 0.5f; ++depth) {
                this.placeGround(world, random, start.func_177979_c(depth));
            }
        }

        private void placeGround(World world, Random random, BlockPos position) {
            if (position.func_177956_o() >= FFDHeightHooks.minY(world) && this.replaceable(world.func_180495_p(position))) {
                world.func_180501_a(position, (!this.cold && random.nextFloat() < 0.07f ? Blocks.field_189877_df : Blocks.field_150424_aL).func_176223_P(), 2);
            }
        }

        private boolean replaceable(IBlockState state) {
            return state.func_177230_c() != Blocks.field_150350_a && state.func_177230_c() != Blocks.field_150343_Z && state.func_177230_c() != FFDBlocks.CRYING_OBSIDIAN && !MapGenFFDRuinedPortal.protectedBlock(state) && (this.site == Site.NETHER || state.func_185904_a() != Material.field_151587_i);
        }

        private void leaves(World world, BlockPos position) {
            if (world.func_175623_d(position)) {
                world.func_180501_a(position, Blocks.field_150362_t.func_176203_a(7).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)Boolean.valueOf(false)), 2);
            }
        }

        private long positionSeed(BlockPos position) {
            long mixed = (long)(position.func_177958_n() * 3129871) ^ (long)position.func_177952_p() * 116129781L ^ (long)position.func_177956_o();
            return this.seed ^ mixed * mixed * 42317861L + mixed * 11L;
        }
    }

    public static final class Start
    extends StructureStart {
        public Start() {
        }

        /*
         * Unable to fully structure code
         */
        private Start(WorldServer world, int chunkX, int chunkZ) {
            super(chunkX, chunkZ);
            random = new Random(world.func_72905_C());
            random.setSeed((long)chunkX * random.nextLong() ^ (long)chunkZ * random.nextLong() ^ world.func_72905_C());
            base = new BlockPos(chunkX * 16, 0, chunkZ * 16);
            biome = world.func_72959_q().func_180631_a(base.func_177982_a(8, 0, 8));
            site = Start.selectSite((World)world, biome, random);
            name = random.nextFloat() < 0.05f ? "giant_portal_" + (1 + random.nextInt(3)) : "portal_" + (1 + random.nextInt(10));
            manager = world.func_72860_G().func_186340_h();
            template = MapGenFFDRuinedPortal.access$100(manager, name);
            rotation = Rotation.values()[random.nextInt(4)];
            mirror = random.nextFloat() < 0.5f ? Mirror.NONE : Mirror.FRONT_BACK;
            size = template.func_186259_a();
            pivot = new BlockPos(size.func_177958_n() / 2, 0, size.func_177952_p() / 2);
            origin = base.func_177971_a((Vec3i)pivot.func_177973_b((Vec3i)Template.func_186266_a((PlacementSettings)new PlacementSettings().func_186220_a(rotation), (BlockPos)pivot)));
            box = MapGenFFDRuinedPortal.access$200(origin, size, rotation, mirror);
            height = Start.height(world, random, site, box);
            middle = MapGenFFDRuinedPortal.access$300(box);
            if (site == Site.NETHER || site == Site.JUNGLE || site == Site.DESERT || site == Site.SWAMP) ** GOTO lbl-1000
            v0 = new BlockPos(middle.func_177958_n(), height, middle.func_177952_p());
            if (biome.func_180626_a(v0) < 0.15f) {
                v1 = true;
            } else lbl-1000:
            // 2 sources

            {
                v1 = false;
            }
            cold = v1;
            this.field_75075_a.add(new Piece(template, name, origin.func_177981_b(height), rotation, mirror, site, cold, random.nextLong()));
            this.func_75072_c();
        }

        public void func_75068_a(World world, Random random, StructureBoundingBox bounds) {
            super.func_75068_a(world, random, new StructureBoundingBox(bounds.field_78897_a, FFDHeightHooks.minY(world), bounds.field_78896_c, bounds.field_78893_d, FFDHeightHooks.maxYExclusive(world) - 1, bounds.field_78892_f));
        }

        private static Site selectSite(World world, Biome biome, Random random) {
            boolean mountain;
            if (world.field_73011_w.getDimension() == -1) {
                return Site.NETHER;
            }
            if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN)) {
                return Site.OCEAN;
            }
            if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SWAMP)) {
                return Site.SWAMP;
            }
            if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.JUNGLE)) {
                return Site.JUNGLE;
            }
            if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SANDY) && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.DRY) && !BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MESA)) {
                return Site.DESERT;
            }
            boolean bl = mountain = BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MOUNTAIN) || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.HILLS) || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MESA);
            return random.nextFloat() >= 0.5f ? Site.LAND : (mountain ? Site.MOUNTAIN : Site.UNDERGROUND);
        }

        private static int existingNetherHeight(WorldServer world, Random random, StructureBoundingBox box, int minimum) {
            int height;
            int n = height = random.nextFloat() < 0.5f ? MapGenFFDRuinedPortal.inclusive(random, 27, 29) : MapGenFFDRuinedPortal.inclusive(random, 29, 100);
            while (height > minimum) {
                int supported = 0;
                for (int blockX : new int[]{box.field_78897_a, box.field_78893_d}) {
                    for (int blockZ : new int[]{box.field_78896_c, box.field_78892_f}) {
                        IBlockState state = world.func_180495_p(new BlockPos(blockX, height, blockZ));
                        if (state.func_185904_a() == Material.field_151579_a) continue;
                        ++supported;
                    }
                }
                if (supported >= 3) break;
                --height;
            }
            return height;
        }

        private static int height(WorldServer world, Random random, Site site, StructureBoundingBox box) {
            int height;
            int minimum = FFDHeightHooks.minY((World)world) + 15;
            BlockPos center = MapGenFFDRuinedPortal.center(box);
            if (site == Site.NETHER) {
                int height2;
                if (!NetherGeneration.isModern((World)world)) {
                    return Start.existingNetherHeight(world, random, box, minimum);
                }
                NetherNoise noise = NetherGeneration.source((World)world).noise();
                HashMap<Long, float[]> lattices = new HashMap<Long, float[]>();
                int n = height2 = random.nextFloat() < 0.5f ? MapGenFFDRuinedPortal.inclusive(random, 27, 29) : MapGenFFDRuinedPortal.inclusive(random, 29, 100);
                while (height2 > minimum) {
                    int supported = 0;
                    for (int blockX : new int[]{box.field_78897_a, box.field_78893_d}) {
                        for (int blockZ : new int[]{box.field_78896_c, box.field_78892_f}) {
                            float[] lattice = lattices.computeIfAbsent(ChunkPos.func_77272_a((int)(blockX >> 4), (int)(blockZ >> 4)), ignored -> noise.lattice(blockX >> 4, blockZ >> 4));
                            if (height2 >= 32 && !(NetherNoise.density(lattice, blockX & 0xF, height2, blockZ & 0xF) > 0.0f)) continue;
                            ++supported;
                        }
                    }
                    if (supported >= 3) break;
                    --height2;
                }
                return height2;
            }
            IntBinaryOperator heights = site.floor() ? FFDStructureTerrain.floorHeights(world) : FFDStructureTerrain.heights(world);
            int surface = heights.applyAsInt(center.func_177958_n(), center.func_177952_p()) - 1;
            int maximum = surface - box.func_78882_c();
            BiFunction<Integer, Integer, IBlockState[]> sampler = FFDStructureTerrain.columns(world);
            IBlockState[][] columns = new IBlockState[][]{sampler.apply(box.field_78897_a, box.field_78896_c), sampler.apply(box.field_78897_a, box.field_78892_f), sampler.apply(box.field_78893_d, box.field_78896_c), sampler.apply(box.field_78893_d, box.field_78892_f)};
            int bottom = FFDHeightHooks.minY((World)world);
            for (height = site == Site.DESERT ? maximum + MapGenFFDRuinedPortal.inclusive(random, 2, 8) : (site.airPocket() ? MapGenFFDRuinedPortal.inclusive(random, site == Site.MOUNTAIN ? 70 : minimum, maximum) : surface); height > minimum; --height) {
                int supported = 0;
                for (IBlockState[] column : columns) {
                    int offset = height - bottom;
                    if (column == null || offset < 0 || offset >= column.length) continue;
                    Material material = column[offset].func_185904_a();
                    if (!(site.floor() ? material.func_76230_c() : material != Material.field_151579_a)) continue;
                    ++supported;
                }
                if (supported >= 3) break;
            }
            return height;
        }
    }

    private static enum Site {
        LAND,
        UNDERGROUND,
        MOUNTAIN,
        DESERT,
        JUNGLE,
        OCEAN,
        SWAMP,
        NETHER;


        boolean floor() {
            return this == OCEAN || this == SWAMP;
        }

        boolean airPocket() {
            return this == UNDERGROUND || this == MOUNTAIN;
        }

        boolean followSurface() {
            return this == LAND || this == JUNGLE || this.floor();
        }

        boolean vines() {
            return this == JUNGLE || this == SWAMP;
        }

        float moss() {
            return this == JUNGLE || this == OCEAN ? 0.8f : (this == SWAMP ? 0.5f : (this == DESERT || this == NETHER ? 0.0f : 0.2f));
        }
    }
}

