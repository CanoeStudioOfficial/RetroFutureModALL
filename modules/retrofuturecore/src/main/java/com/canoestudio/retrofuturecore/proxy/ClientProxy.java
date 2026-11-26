package com.canoestudio.retrofuturecore.proxy;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.client.particle.ParticleGlowSquid;
import com.canoestudio.retrofuturecore.client.model.CustomRawOreModelLoader;
import com.canoestudio.retrofuturecore.client.model.CustomDeepslateOreModelLoader;
import com.canoestudio.retrofuturecore.client.particle.ParticleDripstone;
import com.canoestudio.retrofuturecore.client.particle.ParticleCryingObsidian;
import com.canoestudio.retrofuturecore.client.particle.ParticleFallingNectar;
import com.canoestudio.retrofuturecore.client.particle.ParticleHoneyDrip;
import com.canoestudio.retrofuturecore.client.particle.ParticleSmallFlame;
import com.canoestudio.retrofuturecore.client.particle.ParticleCampfireSmoke;
import com.canoestudio.retrofuturecore.client.particle.ParticleConduit;
import com.canoestudio.retrofuturecore.client.particle.ParticleBubbleColumnUp;
import com.canoestudio.retrofuturecore.client.particle.ParticleCurrentDown;
import com.canoestudio.retrofuturecore.client.particle.ParticleSporeBlossom;
import com.canoestudio.retrofuturecore.client.model.CustomStrippedWoodModelLoader;
import com.canoestudio.retrofuturecore.client.render.RenderBee;
import com.canoestudio.retrofuturecore.client.render.RenderAxolotl;
import com.canoestudio.retrofuturecore.client.render.RenderGlowSquid;
import com.canoestudio.retrofuturecore.client.render.RenderAgeableSquid;
import com.canoestudio.retrofuturecore.client.render.RenderGlowItemFrame;
import com.canoestudio.retrofuturecore.client.render.RenderGoat;
import com.canoestudio.retrofuturecore.client.render.RenderCat;
import com.canoestudio.retrofuturecore.client.render.RenderFox;
import com.canoestudio.retrofuturecore.client.render.RenderPanda;
import com.canoestudio.retrofuturecore.client.render.RenderPillager;
import com.canoestudio.retrofuturecore.client.render.RenderRavager;
import com.canoestudio.retrofuturecore.client.render.RenderPhantom;
import com.canoestudio.retrofuturecore.client.render.RenderTurtle;
import com.canoestudio.retrofuturecore.client.render.RenderSign;
import com.canoestudio.retrofuturecore.client.render.RenderConduit;
import com.canoestudio.retrofuturecore.client.render.RenderConduitItem;
import com.canoestudio.retrofuturecore.client.render.RenderCod;
import com.canoestudio.retrofuturecore.client.render.RenderSalmon;
import com.canoestudio.retrofuturecore.client.render.RenderPufferfish;
import com.canoestudio.retrofuturecore.client.render.RenderTropicalFish;
import com.canoestudio.retrofuturecore.client.render.RenderDolphin;
import com.canoestudio.retrofuturecore.client.render.RenderDrowned;
import com.canoestudio.retrofuturecore.client.render.RenderTrident;
import com.canoestudio.retrofuturecore.client.render.RenderTridentItem;
import com.canoestudio.retrofuturecore.client.render.LayerRiptide;
import com.canoestudio.retrofuturecore.common.entity.EntityBee;
import com.canoestudio.retrofuturecore.common.entity.EntityAxolotl;
import com.canoestudio.retrofuturecore.common.entity.EntityGlowSquid;
import com.canoestudio.retrofuturecore.common.entity.EntityGlowItemFrame;
import com.canoestudio.retrofuturecore.common.entity.EntityGoat;
import com.canoestudio.retrofuturecore.common.entity.EntityCat;
import com.canoestudio.retrofuturecore.common.entity.EntityFox;
import com.canoestudio.retrofuturecore.common.entity.EntityPanda;
import com.canoestudio.retrofuturecore.common.entity.EntityPillager;
import com.canoestudio.retrofuturecore.common.entity.EntityRavager;
import com.canoestudio.retrofuturecore.common.entity.EntityPhantom;
import com.canoestudio.retrofuturecore.common.entity.EntityTurtle;
import com.canoestudio.retrofuturecore.common.entity.EntityCod;
import com.canoestudio.retrofuturecore.common.entity.EntitySalmon;
import com.canoestudio.retrofuturecore.common.entity.EntityPufferfish;
import com.canoestudio.retrofuturecore.common.entity.EntityTropicalFish;
import com.canoestudio.retrofuturecore.common.entity.EntityDolphin;
import com.canoestudio.retrofuturecore.common.entity.EntityDrowned;
import com.canoestudio.retrofuturecore.common.entity.EntityTrident;
import com.canoestudio.retrofuturecore.common.entity.EntityCrossbowArrow;
import net.minecraft.tileentity.TileEntitySign;
import com.canoestudio.retrofuturecore.common.tile.TileEntityConduit;
import com.canoestudio.retrofuturecore.common.block.BlockKelp;
import com.canoestudio.retrofuturecore.common.block.BlockKelpYoung;
import com.canoestudio.retrofuturecore.common.block.BlockCoralPlant;
import com.canoestudio.retrofuturecore.common.block.BlockCoralWallFan;
import com.canoestudio.retrofuturecore.common.block.BlockBigDripleafStem;
import com.canoestudio.retrofuturecore.common.block.BlockAmethystCluster;
import com.canoestudio.retrofuturecore.common.block.BlockAzaleaLeaves;
import com.canoestudio.retrofuturecore.common.block.BlockSmallDripleaf;
import com.canoestudio.retrofuturecore.common.block.BlockHangingRoots;
import com.canoestudio.retrofuturecore.common.block.BlockFutureStairs;
import com.canoestudio.retrofuturecore.common.block.BlockFutureSlab;
import com.canoestudio.retrofuturecore.common.block.BlockFutureWall;
import com.canoestudio.retrofuturecore.common.block.BlockModernWall;
import com.canoestudio.retrofuturecore.common.block.BlockIronChain;
import com.canoestudio.retrofuturecore.common.block.BlockCandle;
import com.canoestudio.retrofuturecore.common.block.BlockNetherFence;
import com.canoestudio.retrofuturecore.common.block.BlockNetherSlab;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomRawOres;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCDeepslateOreCompat;
import com.canoestudio.retrofuturecore.client.RFCDeepslateOreCompatClient;
import com.canoestudio.retrofuturecore.client.AquaAcrobaticsWaterCompat;
import com.canoestudio.retrofuturecore.client.ModernWaterRendering;
import com.canoestudio.retrofuturecore.common.registry.RFCRawOres;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomStrippedWoods;
import com.canoestudio.retrofuturecore.common.item.ItemGoatHorn;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeManager;
import com.canoestudio.retrofuturecore.common.fluid.RFCFluidloggedData;

@Mod.EventBusSubscriber(modid = RetrofutureCore.MODID, value = Side.CLIENT)
public class ClientProxy extends CommonProxy {
    @Override
    public void handleCookingBook(net.minecraft.nbt.NBTTagCompound data) {
        Minecraft.getMinecraft().addScheduledTask(() ->
                com.canoestudio.retrofuturecore.client.GuiCookingFurnace.receiveBook(data));
    }

    @Override
    public void openJigsaw(com.canoestudio.retrofuturecore.common.tile.TileEntityJigsaw tile) {
        Minecraft.getMinecraft().displayGuiScreen(new com.canoestudio.retrofuturecore.client.GuiJigsawEditor(tile));
    }

    @Override
    public void handleMerchantState(com.canoestudio.retrofuturecore.common.network.PacketMerchantState state) {
        Minecraft.getMinecraft().addScheduledTask(() ->
                com.canoestudio.retrofuturecore.client.GuiModernMerchant.receive(state));
    }

    @Override
    public Object getWorkstationGui(int id, net.minecraft.entity.player.EntityPlayer player,
                                    net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos) {
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.SMITHING_TABLE) {
            return new com.canoestudio.retrofuturecore.client.GuiSmithingTable(
                    player.inventory, world, pos);
        }
        net.minecraft.tileentity.TileEntity tile = world.getTileEntity(pos);
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.COOKING_FURNACE
                && tile instanceof com.canoestudio.retrofuturecore.common.tile.TileEntityCookingFurnace) {
            return new com.canoestudio.retrofuturecore.client.GuiCookingFurnace(player.inventory,
                    (com.canoestudio.retrofuturecore.common.tile.TileEntityCookingFurnace) tile);
        }
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.STONECUTTER
                && tile instanceof com.canoestudio.retrofuturecore.common.tile.TileEntityStonecutter) {
            return new com.canoestudio.retrofuturecore.client.GuiStonecutter(player.inventory,
                    (com.canoestudio.retrofuturecore.common.tile.TileEntityStonecutter) tile);
        }
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.GRINDSTONE
                && tile instanceof com.canoestudio.retrofuturecore.common.tile.TileEntityGrindstone) {
            return new com.canoestudio.retrofuturecore.client.GuiGrindstone(player.inventory,
                    (com.canoestudio.retrofuturecore.common.tile.TileEntityGrindstone) tile);
        }
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.CARTOGRAPHY_TABLE
                && tile instanceof com.canoestudio.retrofuturecore.common.tile.TileEntityCartographyTable) {
            return new com.canoestudio.retrofuturecore.client.GuiCartographyTable(player.inventory,
                    (com.canoestudio.retrofuturecore.common.tile.TileEntityCartographyTable) tile);
        }
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.LOOM) {
            return new com.canoestudio.retrofuturecore.client.GuiLoom(
                    new com.canoestudio.retrofuturecore.common.inventory.ContainerLoom(
                            player.inventory, world, pos));
        }
        if (id == com.canoestudio.retrofuturecore.common.network.RFCGuiHandler.LECTERN
                && tile instanceof com.canoestudio.retrofuturecore.common.tile.TileEntityLectern) {
            com.canoestudio.retrofuturecore.common.tile.TileEntityLectern lectern =
                    (com.canoestudio.retrofuturecore.common.tile.TileEntityLectern) tile;
            return new com.canoestudio.retrofuturecore.client.GuiLecternBook(player,
                    new com.canoestudio.retrofuturecore.common.inventory.ContainerLectern(lectern));
        }
        return null;
    }

    @Override
    public boolean isHoldingScaffolding() {
        EntityPlayer player = Minecraft.getMinecraft().player;
        return player != null && (player.getHeldItemMainhand().getItem() == RFCItems.SCAFFOLDING
                || player.getHeldItemOffhand().getItem() == RFCItems.SCAFFOLDING);
    }

    @Override
    public AxisAlignedBB getLightSelectionBox(net.minecraft.world.IBlockAccess world, BlockPos pos) {
        Minecraft minecraft = Minecraft.getMinecraft();
        EntityPlayer player = minecraft.player;
        if (player != null && RFCItems.isLightEnabled()
                && (player.getHeldItemMainhand().getItem() == RFCItems.LIGHT
                || player.getHeldItemOffhand().getItem() == RFCItems.LIGHT)) {
            return net.minecraft.block.Block.FULL_BLOCK_AABB;
        }
        return net.minecraft.block.Block.NULL_AABB;
    }

    @SubscribeEvent
    public static void onModelRegistry(ModelRegistryEvent event) {
        for (net.minecraft.block.Block block : net.minecraftforge.fml.common.registry.ForgeRegistries.BLOCKS) {
            if (block instanceof com.canoestudio.retrofuturecore.common.block.BlockWaterloggedStateCarrier) {
                ModelLoader.setCustomStateMapper(block, ignored -> java.util.Collections.emptyMap());
                continue;
            }
            if (WaterloggedBlockApi.hasUniversalWaterloggedProperty(block.getDefaultState())) {
                WaterloggedBlockApi.registerRenderedBlock(block);
                WaterloggedBlockApi.registerWaterColorBlock(block);
            }
        }
        registerModel(RFCItems.SWEET_BERRIES, "sweet_berries");
        registerModel(RFCItems.SUSPICIOUS_STEW, "suspicious_stew");
        registerModel(RFCItems.LEATHER_HORSE_ARMOR, "leather_horse_armor");
        registerModel(RFCItems.WARPED_FUNGUS_ON_A_STICK, "warped_fungus_on_a_stick");
        registerModel(RFCItems.LANTERN, "lantern");
        registerModel(RFCItems.BARREL, "barrel");
        registerModel(RFCItems.CAMPFIRE, "campfire");
        registerModel(RFCItems.SOUL_SOIL, "soul_soil");
        registerModel(RFCItems.SOUL_TORCH, "soul_torch");
        registerModel(RFCItems.SOUL_LANTERN, "soul_lantern");
        registerModel(RFCItems.SOUL_CAMPFIRE, "soul_campfire");
        registerStateMapper(RFCBlocks.SOUL_CAMPFIRE, new StateMap.Builder()
                .ignore(com.canoestudio.retrofuturecore.common.block.BlockCampfire.SIGNAL_FIRE,
                        com.canoestudio.retrofuturecore.common.block.BlockCampfire.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.SOUL_LANTERN, new StateMap.Builder()
                .ignore(com.canoestudio.retrofuturecore.common.block.BlockLantern.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.SOUL_FIRE, new StateMap.Builder()
                .ignore(net.minecraft.block.BlockFire.AGE, net.minecraft.block.BlockFire.NORTH,
                        net.minecraft.block.BlockFire.SOUTH, net.minecraft.block.BlockFire.EAST,
                        net.minecraft.block.BlockFire.WEST, net.minecraft.block.BlockFire.UPPER).build());
        registerStateMapper(RFCBlocks.CAMPFIRE, new StateMap.Builder()
                .ignore(com.canoestudio.retrofuturecore.common.block.BlockCampfire.SIGNAL_FIRE,
                        com.canoestudio.retrofuturecore.common.block.BlockCampfire.WATERLOGGED).build());
        registerModel(RFCItems.SMOKER, "smoker");
        registerModel(RFCItems.BLAST_FURNACE, "blast_furnace");
        registerModel(RFCItems.COMPOSTER, "composter");
        registerModel(RFCItems.STONECUTTER, "stonecutter");
        registerModel(RFCItems.GRINDSTONE, "grindstone");
        registerModel(RFCItems.CARTOGRAPHY_TABLE, "cartography_table");
        registerModel(RFCItems.LOOM, "loom");
        registerModel(RFCItems.LECTERN, "lectern");
        registerStateMapper(RFCBlocks.LECTERN, new StateMap.Builder()
                .ignore(com.canoestudio.retrofuturecore.common.block.BlockLectern.POWERED).build());
        registerModel(RFCItems.FLETCHING_TABLE, "fletching_table");
        registerModel(RFCItems.SMITHING_TABLE, "smithing_table");
        if (RFCItems.isNetheriteEnabled()) {
            registerModels(RFCItems.NETHERITE_ITEMS);
        }
        registerModel(RFCItems.BELL, "bell");
        registerModel(RFCItems.JIGSAW, "jigsaw");
        registerStateMapper(RFCBlocks.BELL, new StateMap.Builder()
                .ignore(com.canoestudio.retrofuturecore.common.block.BlockBell.POWERED).build());
        registerModel(RFCItems.FLOWER_BANNER_PATTERN, "flower_banner_pattern");
        registerModel(RFCItems.CREEPER_BANNER_PATTERN, "creeper_banner_pattern");
        registerModel(RFCItems.SKULL_BANNER_PATTERN, "skull_banner_pattern");
        registerModel(RFCItems.MOJANG_BANNER_PATTERN, "mojang_banner_pattern");
        registerModel(RFCItems.GLOBE_BANNER_PATTERN, "globe_banner_pattern");
        registerModel(RFCItems.PIGLIN_BANNER_PATTERN, "piglin_banner_pattern");
        registerModel(RFCItems.FIELD_MASONED_BANNER_PATTERN, "field_masoned_banner_pattern");
        registerModel(RFCItems.BORDURE_INDENTED_BANNER_PATTERN, "bordure_indented_banner_pattern");
        registerModel(RFCItems.CORNFLOWER, "cornflower");
        registerModel(RFCItems.LILY_OF_THE_VALLEY, "lily_of_the_valley");
        registerModel(RFCItems.WITHER_ROSE, "wither_rose");
        registerModel(RFCItems.GOLDEN_DANDELION, "golden_dandelion");
        registerModel(RFCItems.WHITE_DYE, "white_dye");
        registerModel(RFCItems.BLACK_DYE, "black_dye");
        registerModel(RFCItems.BLUE_DYE, "blue_dye");
        registerModel(RFCItems.BROWN_DYE, "brown_dye");
        registerModel(RFCItems.BAMBOO, "bamboo");
        registerModel(RFCItems.SCAFFOLDING, "scaffolding");
        registerStateMapper(RFCBlocks.SCAFFOLDING, new StateMap.Builder()
                .ignore(com.canoestudio.retrofuturecore.common.block.BlockScaffolding.DISTANCE,
                        com.canoestudio.retrofuturecore.common.block.BlockScaffolding.WATERLOGGED).build());
        registerModel(RFCItems.MOSS_BLOCK, "moss_block");
        registerModel(RFCItems.MOSS_CARPET, "moss_carpet");
        registerModel(RFCItems.GLOW_BERRIES, "glow_berries");
        registerModel(RFCItems.AZALEA, "azalea");
        registerModel(RFCItems.FLOWERING_AZALEA, "flowering_azalea");
        registerModel(RFCItems.AZALEA_LEAVES, "azalea_leaves");
        registerModel(RFCItems.FLOWERING_AZALEA_LEAVES, "flowering_azalea_leaves");
        registerModel(RFCItems.SMALL_DRIPLEAF, "small_dripleaf");
        registerModel(RFCItems.BIG_DRIPLEAF, "big_dripleaf");
        registerStateMapper(RFCBlocks.HANGING_ROOTS,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockHangingRoots.WATERLOGGED).build());
        registerModel(RFCItems.ROOTED_DIRT, "rooted_dirt");
        registerModel(RFCItems.HANGING_ROOTS, "hanging_roots_item");
        registerModel(RFCItems.SPORE_BLOSSOM, "spore_blossom");
        if (RFCItems.isGlowLichenEnabled()) {
            ModelLoader.setCustomModelResourceLocation(RFCItems.GLOW_LICHEN, 0,
                    new ModelResourceLocation(RetrofutureCore.MODID + ":glow_lichen_item", "inventory"));
            for (net.minecraft.block.Block block : RFCBlocks.GLOW_LICHEN_VARIANTS) {
                registerStateMapper(block,
                        new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
            }
        }
        if (RFCEntities.isGlowSquidEnabled()) {
            registerModel(RFCItems.GLOW_INK_SAC, "glow_ink_sac");
        }
        if (RFCItems.isGlowItemFrameEnabled()) {
            registerModel(RFCItems.GLOW_ITEM_FRAME, "glow_item_frame");
        }
        if (RFCItems.isKelpEnabled()) {
            registerModel(RFCItems.KELP, "kelp");
            registerModel(RFCItems.DRIED_KELP, "dried_kelp");
            registerModel(RFCItems.DRIED_KELP_BLOCK, "dried_kelp_block");
        }
        if (RFCItems.isSeagrassEnabled()) {
            registerModel(RFCItems.SEAGRASS, "seagrass");
        }
        if (RFCItems.isSeaPickleEnabled()) {
            registerModel(RFCItems.SEA_PICKLE, "sea_pickle");
        }
        if (RFCItems.isCoralEnabled()) {
            registerModels(RFCItems.CORAL_BLOCK_ITEMS);
            registerModels(RFCItems.DEAD_CORAL_BLOCK_ITEMS);
            registerModels(RFCItems.CORAL_ITEMS);
            registerModels(RFCItems.DEAD_CORAL_ITEMS);
            registerModels(RFCItems.CORAL_FAN_ITEMS);
            registerModels(RFCItems.DEAD_CORAL_FAN_ITEMS);
            for (net.minecraft.block.Block block : RFCBlocks.CORALS) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockLiquid.LEVEL, BlockCoralPlant.WATERLOGGED).build());
            }
            for (net.minecraft.block.Block block : RFCBlocks.DEAD_CORALS) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockLiquid.LEVEL, BlockCoralPlant.WATERLOGGED).build());
            }
            for (net.minecraft.block.Block block : RFCBlocks.CORAL_FANS) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockLiquid.LEVEL, BlockCoralPlant.WATERLOGGED).build());
            }
            for (net.minecraft.block.Block block : RFCBlocks.DEAD_CORAL_FANS) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockLiquid.LEVEL, BlockCoralPlant.WATERLOGGED).build());
            }
            for (net.minecraft.block.Block block : RFCBlocks.CORAL_WALL_FANS) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockLiquid.LEVEL, BlockCoralWallFan.WATERLOGGED).build());
            }
            for (net.minecraft.block.Block block : RFCBlocks.DEAD_CORAL_WALL_FANS) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockLiquid.LEVEL, BlockCoralWallFan.WATERLOGGED).build());
            }
        }
        if (RFCItems.isBlueIceEnabled()) {
            registerModel(RFCItems.BLUE_ICE, "blue_ice");
        }
        if (RFCItems.isStrippedWoodEnabled()) {
            registerModels(RFCItems.WOOD_ITEMS);
            registerModels(RFCItems.STRIPPED_LOG_ITEMS);
            registerModels(RFCItems.STRIPPED_WOOD_ITEMS);
            registerModels(RFCItems.OVERWORLD_TRAPDOOR_ITEMS);
            registerModels(RFCItems.OVERWORLD_BUTTON_ITEMS);
            registerModels(RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS);
            registerMirroredStateMappers(RFCBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED,
                    RFCBlocks.OVERWORLD_TRAPDOORS);
            registerMirroredStateMapper(RFCBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED[0],
                    net.minecraft.init.Blocks.TRAPDOOR);
        }
        if (RFCItems.isPumpkinEnabled()) {
            registerModel(RFCItems.PUMPKIN, "pumpkin");
        }
        if (RFCItems.isPrismarineDecorEnabled()) {
            registerModels(RFCItems.PRISMARINE_STAIR_ITEMS);
            registerModels(RFCItems.PRISMARINE_SLAB_ITEMS);
        }
        if (RFCItems.isConduitEnabled()) {
            registerModel(RFCItems.NAUTILUS_SHELL, "nautilus_shell");
            registerModel(RFCItems.HEART_OF_THE_SEA, "heart_of_the_sea");
            registerModel(RFCItems.CONDUIT, "conduit");
            registerStateMapper(RFCBlocks.CONDUIT,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                            com.canoestudio.retrofuturecore.common.block.BlockConduit.WATERLOGGED).build());
        }
        if (RFCItems.isTridentEnabled()) {
            registerModel(RFCItems.TRIDENT, "trident");
            ModelBakery.registerItemVariants(RFCItems.TRIDENT,
                    new ResourceLocation(RetrofutureCore.MODID, "trident_in_hand"),
                    new ResourceLocation(RetrofutureCore.MODID, "trident_throwing"));
        }
        if (RFCItems.isLocalCrossbowEnabled()) {
            registerModel(RFCItems.CROSSBOW, "crossbow");
            ModelBakery.registerItemVariants(RFCItems.CROSSBOW,
                    new ResourceLocation(RetrofutureCore.MODID, "crossbow_pulling_0"),
                    new ResourceLocation(RetrofutureCore.MODID, "crossbow_pulling_1"),
                    new ResourceLocation(RetrofutureCore.MODID, "crossbow_pulling_2"),
                    new ResourceLocation(RetrofutureCore.MODID, "crossbow_arrow"),
                    new ResourceLocation(RetrofutureCore.MODID, "crossbow_firework"));
        }
        if (RFCItems.isBlockRegistered(RFCBlocks.BUBBLE_COLUMN)) {
            registerStateMapper(RFCBlocks.BUBBLE_COLUMN,
                    new StateMap.Builder().ignore(
                            com.canoestudio.retrofuturecore.common.block.BlockBubbleColumn.DRAG).build());
        }
        if (RFCItems.isFishEnabled()) {
            registerModel(RFCItems.COD_BUCKET, "cod_bucket");
            registerModel(RFCItems.SALMON_BUCKET, "salmon_bucket");
            registerModel(RFCItems.PUFFERFISH_BUCKET, "pufferfish_bucket");
            registerModel(RFCItems.TROPICAL_FISH_BUCKET, "tropical_fish_bucket");
        }
        if (RFCItems.isTurtleEnabled()) {
            registerModel(RFCItems.TURTLE_EGG, "turtle_egg");
            registerModel(RFCItems.TURTLE_SCUTE, "turtle_scute");
            registerModel(RFCItems.TURTLE_HELMET, "turtle_helmet");
        }
        if (RFCItems.isAxolotlEnabled()) {
            registerModel(RFCItems.AXOLOTL_BUCKET, "axolotl_bucket");
        }
        if (RFCItems.isItemRegistered(RFCItems.GOAT_HORN)) {
            for (int instrument = 0; instrument < ItemGoatHorn.INSTRUMENT_COUNT; instrument++) {
                ModelLoader.setCustomModelResourceLocation(RFCItems.GOAT_HORN, instrument,
                        new ModelResourceLocation(RetrofutureCore.MODID + ":goat_horn", "inventory"));
            }
            ModelBakery.registerItemVariants(RFCItems.GOAT_HORN,
                    new ResourceLocation(RetrofutureCore.MODID, "goat_horn"),
                    new ResourceLocation(RetrofutureCore.MODID, "tooting_goat_horn"));
        }
        if (RFCItems.isItemRegistered(RFCItems.PHANTOM_MEMBRANE)) {
            ModelLoader.setCustomModelResourceLocation(RFCItems.PHANTOM_MEMBRANE, 0,
                    new ModelResourceLocation(RetrofutureCore.MODID + ":phantom_membrane", "inventory"));
        }
        if (RFCItems.isOthersideEnabled()) {
            registerModel(RFCItems.MUSIC_DISC_OTHERSIDE, "music_disc_otherside");
        }
        if (RFCItems.isAmethystEnabled()) {
            registerModel(RFCItems.AMETHYST_BLOCK, "amethyst_block");
            registerModel(RFCItems.BUDDING_AMETHYST, "budding_amethyst");
            registerModel(RFCItems.SMALL_AMETHYST_BUD, "small_amethyst_bud");
            registerModel(RFCItems.MEDIUM_AMETHYST_BUD, "medium_amethyst_bud");
            registerModel(RFCItems.LARGE_AMETHYST_BUD, "large_amethyst_bud");
            registerModel(RFCItems.AMETHYST_CLUSTER, "amethyst_cluster");
            registerModel(RFCItems.CALCITE, "calcite");
            registerModel(RFCItems.SMOOTH_BASALT, "smooth_basalt");
            registerModel(RFCItems.TINTED_GLASS, "tinted_glass");
            registerModel(RFCItems.AMETHYST_SHARD, "amethyst_shard");
            registerStateMapper(RFCBlocks.SMALL_AMETHYST_BUD,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                            BlockAmethystCluster.WATERLOGGED).build());
            registerStateMapper(RFCBlocks.MEDIUM_AMETHYST_BUD,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                            BlockAmethystCluster.WATERLOGGED).build());
            registerStateMapper(RFCBlocks.LARGE_AMETHYST_BUD,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                            BlockAmethystCluster.WATERLOGGED).build());
            registerStateMapper(RFCBlocks.AMETHYST_CLUSTER,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                            BlockAmethystCluster.WATERLOGGED).build());
        }
        if (RFCItems.isDripstoneEnabled()) {
            registerModel(RFCItems.DRIPSTONE_BLOCK, "dripstone_block");
            registerModel(RFCItems.POINTED_DRIPSTONE, "pointed_dripstone");
        }
        if (RFCItems.isIronChainEnabled()) {
            registerModel(RFCItems.IRON_CHAIN, "iron_chain");
        }
        if (RFCItems.isLightEnabled()) {
            for (int level = 0; level <= 15; level++) {
                String suffix = level < 10 ? "0" + level : Integer.toString(level);
                ModelLoader.setCustomModelResourceLocation(RFCItems.LIGHT, level,
                        new ModelResourceLocation(RetrofutureCore.MODID + ":light_" + suffix,
                                "inventory"));
            }
        }
        if (RFCItems.isCandleEnabled()) {
            registerModels(RFCItems.CANDLE_ITEMS);
        }
        if (RFCItems.isPowderSnowEnabled()) {
            registerModel(RFCItems.POWDER_SNOW, "powder_snow");
            registerModel(RFCItems.POWDER_SNOW_BUCKET, "powder_snow_bucket");
        }
        if (RFCItems.isBlackstoneEnabled()) {
            registerModel(RFCItems.BLACKSTONE, "blackstone");
            registerModel(RFCItems.POLISHED_BLACKSTONE, "polished_blackstone");
            registerModel(RFCItems.POLISHED_BLACKSTONE_BRICKS, "polished_blackstone_bricks");
            registerModel(RFCItems.CRACKED_POLISHED_BLACKSTONE_BRICKS, "cracked_polished_blackstone_bricks");
            registerModel(RFCItems.CHISELED_POLISHED_BLACKSTONE, "chiseled_polished_blackstone");
            registerModel(RFCItems.GILDED_BLACKSTONE, "gilded_blackstone");
            registerModel(RFCItems.BLACKSTONE_STAIRS, "blackstone_stairs");
            registerModel(RFCItems.POLISHED_BLACKSTONE_STAIRS, "polished_blackstone_stairs");
            registerModel(RFCItems.POLISHED_BLACKSTONE_BRICK_STAIRS, "polished_blackstone_brick_stairs");
            registerModel(RFCItems.BLACKSTONE_WALL, "blackstone_wall");
            registerModel(RFCItems.POLISHED_BLACKSTONE_WALL, "polished_blackstone_wall");
            registerModel(RFCItems.POLISHED_BLACKSTONE_BRICK_WALL, "polished_blackstone_brick_wall");
            registerModel(RFCItems.POLISHED_BLACKSTONE_BUTTON, "polished_blackstone_button");
            registerModel(RFCItems.POLISHED_BLACKSTONE_PRESSURE_PLATE, "polished_blackstone_pressure_plate");
            registerModel(RFCItems.BLACKSTONE_SLAB, "blackstone_slab");
            registerModel(RFCItems.POLISHED_BLACKSTONE_SLAB, "polished_blackstone_slab");
            registerModel(RFCItems.POLISHED_BLACKSTONE_BRICK_SLAB, "polished_blackstone_brick_slab");
        }
        registerModel(RFCItems.BASALT,"basalt");
        registerModel(RFCItems.POLISHED_BASALT,"polished_basalt");
        registerModel(RFCItems.NETHER_GOLD_ORE,"nether_gold_ore");
        if (RFCItems.isQuartzBricksEnabled()) {
            registerModel(RFCItems.QUARTZ_BRICKS, "quartz_bricks");
        }
        if (RFCItems.isCryingObsidianEnabled()) {
            registerModel(RFCItems.CRYING_OBSIDIAN, "crying_obsidian");
        }
        registerWaterloggedShapeMappers(RFCBlocks.BLACKSTONE_STAIRS, RFCBlocks.POLISHED_BLACKSTONE_STAIRS, RFCBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS, RFCBlocks.BLACKSTONE_WALL, RFCBlocks.POLISHED_BLACKSTONE_WALL, RFCBlocks.POLISHED_BLACKSTONE_BRICK_WALL, RFCBlocks.BLACKSTONE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, RFCBlocks.BLACKSTONE_DOUBLE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB);
        if (RFCItems.isDeepslateEnabled()) {
            registerModel(RFCItems.DEEPSLATE, "deepslate");
            registerModel(RFCItems.COBBLED_DEEPSLATE, "cobbled_deepslate");
            registerModel(RFCItems.POLISHED_DEEPSLATE, "polished_deepslate");
            registerModel(RFCItems.DEEPSLATE_BRICKS, "deepslate_bricks");
            registerModel(RFCItems.CRACKED_DEEPSLATE_BRICKS, "cracked_deepslate_bricks");
            registerModel(RFCItems.DEEPSLATE_TILES, "deepslate_tiles");
            registerModel(RFCItems.CRACKED_DEEPSLATE_TILES, "cracked_deepslate_tiles");
            registerModel(RFCItems.CHISELED_DEEPSLATE, "chiseled_deepslate");
            registerModel(RFCItems.TUFF, "tuff");
            registerModel(RFCItems.INFESTED_DEEPSLATE, "infested_deepslate");
            registerModel(RFCItems.COBBLED_DEEPSLATE_STAIRS, "cobbled_deepslate_stairs");
            registerModel(RFCItems.POLISHED_DEEPSLATE_STAIRS, "polished_deepslate_stairs");
            registerModel(RFCItems.DEEPSLATE_BRICK_STAIRS, "deepslate_brick_stairs");
            registerModel(RFCItems.DEEPSLATE_TILE_STAIRS, "deepslate_tile_stairs");
            registerModel(RFCItems.COBBLED_DEEPSLATE_SLAB, "cobbled_deepslate_slab");
            registerModel(RFCItems.POLISHED_DEEPSLATE_SLAB, "polished_deepslate_slab");
            registerModel(RFCItems.DEEPSLATE_BRICK_SLAB, "deepslate_brick_slab");
            registerModel(RFCItems.DEEPSLATE_TILE_SLAB, "deepslate_tile_slab");
            registerModel(RFCItems.COBBLED_DEEPSLATE_WALL, "cobbled_deepslate_wall");
            registerModel(RFCItems.POLISHED_DEEPSLATE_WALL, "polished_deepslate_wall");
            registerModel(RFCItems.DEEPSLATE_BRICK_WALL, "deepslate_brick_wall");
            registerModel(RFCItems.DEEPSLATE_TILE_WALL, "deepslate_tile_wall");
            registerModel(RFCItems.DEEPSLATE_COAL_ORE, "deepslate_coal_ore");
            registerModel(RFCItems.DEEPSLATE_IRON_ORE, "deepslate_iron_ore");
            registerModel(RFCItems.DEEPSLATE_GOLD_ORE, "deepslate_gold_ore");
            registerModel(RFCItems.DEEPSLATE_REDSTONE_ORE, "deepslate_redstone_ore");
            registerModel(RFCItems.DEEPSLATE_LAPIS_ORE, "deepslate_lapis_ore");
            registerModel(RFCItems.DEEPSLATE_DIAMOND_ORE, "deepslate_diamond_ore");
            registerModel(RFCItems.DEEPSLATE_EMERALD_ORE, "deepslate_emerald_ore");
        }
        if (RFCItems.isRawOreEnabled()) {
            registerRawOreModels(false);
        }
        registerModel(RFCItems.COPPER_ORE, "copper_ore");
        if (RFCItems.isCopperEnabled()) {
            registerRawOreModels(true);
            registerModel(RFCItems.COPPER_INGOT, "copper_ingot");
        }
        registerModels(RFCItems.COPPER_BLOCK_ITEMS);
        registerModels(RFCItems.WAXED_COPPER_BLOCK_ITEMS);
        registerModels(RFCItems.CUT_COPPER_ITEMS);
        registerModels(RFCItems.WAXED_CUT_COPPER_ITEMS);
        registerModels(RFCItems.CUT_COPPER_STAIR_ITEMS);
        registerModels(RFCItems.WAXED_CUT_COPPER_STAIR_ITEMS);
        registerModels(RFCItems.CUT_COPPER_SLAB_ITEMS);
        registerModels(RFCItems.WAXED_CUT_COPPER_SLAB_ITEMS);
        registerModels(RFCItems.LIGHTNING_ROD_ITEMS);
        registerModels(RFCItems.WAXED_LIGHTNING_ROD_ITEMS);
        registerMirroredStateMappers(RFCBlocks.LIGHTNING_RODS_WATERLOGGED,
                RFCBlocks.LIGHTNING_RODS);
        registerMirroredStateMappers(RFCBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED,
                RFCBlocks.WAXED_LIGHTNING_RODS);
        registerModel(RFCItems.SPYGLASS, "spyglass");
        if (RFCItems.isItemRegistered(RFCItems.SPYGLASS)) {
            ModelBakery.registerItemVariants(RFCItems.SPYGLASS,
                    new ResourceLocation(RetrofutureCore.MODID, "spyglass_in_hand"));
        }
        if (RFCItems.isDeepslateEnabled()) {
            registerModel(RFCItems.DEEPSLATE_COPPER_ORE, "deepslate_copper_ore");
        }
        if (RFCItems.isHoneyEnabled()) {
            registerModel(RFCItems.HONEY_BOTTLE, "honey_bottle");
            registerModel(RFCItems.HONEYCOMB, "honeycomb");
            registerModel(RFCItems.HONEY_BLOCK, "honey_block");
            registerModel(RFCItems.HONEYCOMB_BLOCK, "honeycomb_block");
            registerModel(RFCItems.BEE_NEST, "bee_nest");
            registerModel(RFCItems.BEEHIVE, "beehive");
        }
        if (RFCItems.isCrimsonEnabled()) {
            registerModel(RFCItems.CRIMSON_NYLIUM, "crimson_nylium");
            registerModel(RFCItems.CRIMSON_FUNGUS, "crimson_fungus");
            registerModel(RFCItems.CRIMSON_ROOTS, "crimson_roots");
            registerModel(RFCItems.WEEPING_VINES, "weeping_vines");
        }
        if (RFCItems.isWarpedEnabled()) {
            registerModel(RFCItems.WARPED_NYLIUM, "warped_nylium");
            registerModel(RFCItems.WARPED_FUNGUS, "warped_fungus");
            registerModel(RFCItems.WARPED_ROOTS, "warped_roots");
            registerModel(RFCItems.NETHER_SPROUTS, "nether_sprouts");
            registerModel(RFCItems.TWISTING_VINES, "twisting_vines");
        }
        if (RFCItems.isCrimsonWoodEnabled()) {
            registerModel(RFCItems.CRIMSON_STEM, "crimson_stem");
            registerModel(RFCItems.STRIPPED_CRIMSON_STEM, "stripped_crimson_stem");
            registerModel(RFCItems.CRIMSON_HYPHAE, "crimson_hyphae");
            registerModel(RFCItems.STRIPPED_CRIMSON_HYPHAE, "stripped_crimson_hyphae");
            registerModel(RFCItems.CRIMSON_PLANKS, "crimson_planks");
            registerModel(RFCItems.CRIMSON_STAIRS, "crimson_stairs");
            registerModel(RFCItems.CRIMSON_SLAB, "crimson_slab");
            registerModel(RFCItems.CRIMSON_FENCE, "crimson_fence");
            registerModel(RFCItems.CRIMSON_FENCE_GATE, "crimson_fence_gate");
            registerModel(RFCItems.CRIMSON_DOOR, "crimson_door");
            registerModel(RFCItems.CRIMSON_TRAPDOOR, "crimson_trapdoor");
            registerMirroredStateMapper(RFCBlocks.CRIMSON_TRAPDOOR_WATERLOGGED,
                    RFCBlocks.CRIMSON_TRAPDOOR);
            registerModel(RFCItems.CRIMSON_BUTTON, "crimson_button");
            registerModel(RFCItems.CRIMSON_PRESSURE_PLATE, "crimson_pressure_plate");
            registerStateMapper(RFCBlocks.CRIMSON_FENCE,
                    new StateMap.Builder().ignore(BlockNetherFence.WATERLOGGED).build());
            registerStateMapper(RFCBlocks.CRIMSON_DOOR,
                    new StateMap.Builder().ignore(BlockDoor.POWERED).build());
            registerStateMapper(RFCBlocks.CRIMSON_FENCE_GATE,
                    new StateMap.Builder().ignore(BlockFenceGate.POWERED).build());
        }
        if (RFCItems.isWarpedWoodEnabled()) {
            registerModel(RFCItems.WARPED_STEM, "warped_stem");
            registerModel(RFCItems.STRIPPED_WARPED_STEM, "stripped_warped_stem");
            registerModel(RFCItems.WARPED_HYPHAE, "warped_hyphae");
            registerModel(RFCItems.STRIPPED_WARPED_HYPHAE, "stripped_warped_hyphae");
            registerModel(RFCItems.WARPED_WART_BLOCK, "warped_wart_block");
            registerModel(RFCItems.WARPED_PLANKS, "warped_planks");
            registerModel(RFCItems.WARPED_STAIRS, "warped_stairs");
            registerModel(RFCItems.WARPED_SLAB, "warped_slab");
            registerModel(RFCItems.WARPED_FENCE, "warped_fence");
            registerModel(RFCItems.WARPED_FENCE_GATE, "warped_fence_gate");
            registerModel(RFCItems.WARPED_DOOR, "warped_door");
            registerModel(RFCItems.WARPED_TRAPDOOR, "warped_trapdoor");
            registerMirroredStateMapper(RFCBlocks.WARPED_TRAPDOOR_WATERLOGGED,
                    RFCBlocks.WARPED_TRAPDOOR);
            registerModel(RFCItems.WARPED_BUTTON, "warped_button");
            registerModel(RFCItems.WARPED_PRESSURE_PLATE, "warped_pressure_plate");
            registerStateMapper(RFCBlocks.WARPED_FENCE,
                    new StateMap.Builder().ignore(BlockNetherFence.WATERLOGGED).build());
            registerStateMapper(RFCBlocks.WARPED_DOOR,
                    new StateMap.Builder().ignore(BlockDoor.POWERED).build());
            registerStateMapper(RFCBlocks.WARPED_FENCE_GATE,
                    new StateMap.Builder().ignore(BlockFenceGate.POWERED).build());
        }
        if (RFCItems.isCrimsonWoodEnabled() || RFCItems.isWarpedWoodEnabled()) {
            registerModel(RFCItems.SHROOMLIGHT, "shroomlight");
        }
        registerStateMapper(RFCBlocks.AZALEA_LEAVES,
                new StateMap.Builder().ignore(BlockLeaves.DECAYABLE, BlockLeaves.CHECK_DECAY,
                        BlockAzaleaLeaves.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.FLOWERING_AZALEA_LEAVES,
                new StateMap.Builder().ignore(BlockLeaves.DECAYABLE, BlockLeaves.CHECK_DECAY,
                        BlockAzaleaLeaves.WATERLOGGED).build());
        if (RFCItems.isKelpEnabled()) {
            registerStateMapper(RFCBlocks.KELP,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockKelp.AGE).build());
            registerStateMapper(RFCBlocks.KELP_YOUNG,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockKelpYoung.AGE).build());
            registerStateMapper(RFCBlocks.KELP_PLANT,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        }
        if (RFCItems.isSeagrassEnabled()) {
            registerStateMapper(RFCBlocks.SEAGRASS,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
            registerStateMapper(RFCBlocks.TALL_SEAGRASS,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        }
        if (RFCItems.isSeaPickleEnabled()) {
            registerStateMapper(RFCBlocks.SEA_PICKLE,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        }
        registerStateMapper(RFCBlocks.SMALL_DRIPLEAF,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockSmallDripleaf.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.BIG_DRIPLEAF_STEM,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockBigDripleafStem.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.BIG_DRIPLEAF,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        registerStateMapper(RFCBlocks.BIG_DRIPLEAF_WATERLOGGED,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        registerStateMapper(RFCBlocks.IRON_CHAIN,
                new StateMap.Builder().ignore(BlockIronChain.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.LANTERN,
                new StateMap.Builder().ignore(
                        com.canoestudio.retrofuturecore.common.block.BlockLantern.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.COBBLED_DEEPSLATE_WALL,
                new StateMap.Builder().ignore(BlockFutureWall.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.POLISHED_DEEPSLATE_WALL,
                new StateMap.Builder().ignore(BlockFutureWall.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.DEEPSLATE_BRICK_WALL,
                new StateMap.Builder().ignore(BlockFutureWall.WATERLOGGED).build());
        registerStateMapper(RFCBlocks.DEEPSLATE_TILE_WALL,
                new StateMap.Builder().ignore(BlockFutureWall.WATERLOGGED).build());
        for (BlockCandle candle : RFCBlocks.CANDLES) {
            registerStateMapper(candle,
                    new StateMap.Builder().ignore(BlockCandle.WATERLOGGED).build());
        }
        registerWaterloggedShapeMappers(RFCBlocks.PRISMARINE_STAIRS);
        registerWaterloggedShapeMappers(RFCBlocks.PRISMARINE_SLABS);
        registerWaterloggedShapeMappers(RFCBlocks.PRISMARINE_DOUBLE_SLABS);
        registerWaterloggedShapeMappers(RFCBlocks.COBBLED_DEEPSLATE_STAIRS,
                RFCBlocks.POLISHED_DEEPSLATE_STAIRS,
                RFCBlocks.DEEPSLATE_BRICK_STAIRS,
                RFCBlocks.DEEPSLATE_TILE_STAIRS);
        registerWaterloggedShapeMappers(RFCBlocks.CRIMSON_STAIRS, RFCBlocks.WARPED_STAIRS);
        registerWaterloggedShapeMappers(RFCBlocks.COBBLED_DEEPSLATE_SLAB,
                RFCBlocks.POLISHED_DEEPSLATE_SLAB,
                RFCBlocks.DEEPSLATE_BRICK_SLAB,
                RFCBlocks.DEEPSLATE_TILE_SLAB,
                RFCBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB,
                RFCBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB,
                RFCBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB,
                RFCBlocks.DEEPSLATE_TILE_DOUBLE_SLAB);
        registerWaterloggedShapeMappersArrays(RFCBlocks.CUT_COPPER_STAIRS,
                RFCBlocks.WAXED_CUT_COPPER_STAIRS);
        registerWaterloggedShapeMappersArrays(RFCBlocks.CUT_COPPER_SLABS,
                RFCBlocks.WAXED_CUT_COPPER_SLABS,
                RFCBlocks.CUT_COPPER_DOUBLE_SLABS,
                RFCBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
        registerWaterloggedShapeMappers(RFCBlocks.CRIMSON_SLAB,
                RFCBlocks.CRIMSON_DOUBLE_SLAB, RFCBlocks.WARPED_SLAB,
                RFCBlocks.WARPED_DOUBLE_SLAB);
        registerCustomRawOreModels();
        registerModels(com.canoestudio.retrofuturecore.common.registry.RFCItems.STONE_DECOR_ITEMS);
        registerModel(RFCItems.CHISELED_NETHER_BRICKS, "chiseled_nether_bricks");
        registerModel(RFCItems.CRACKED_NETHER_BRICKS, "cracked_nether_bricks");
        registerModel(RFCItems.MUSIC_DISC_PIGSTEP, "music_disc_pigstep");
        registerModel(RFCItems.TARGET, "target");
        registerModel(RFCItems.LODESTONE, "lodestone");
        registerModel(RFCItems.RESPAWN_ANCHOR, "respawn_anchor");
        registerModels(RFCItems.WOOD_SIGN_ITEMS);
        registerModel(RFCItems.CRIMSON_SIGN, "crimson_sign");
        registerModel(RFCItems.WARPED_SIGN, "warped_sign");
        registerWaterloggedShapeMappers(com.canoestudio.retrofuturecore.common.registry.RFCStoneDecor
                .blocks().toArray(new net.minecraft.block.Block[0]));
        registerCustomStrippedWoodModels();
        RFCDeepslateOreCompatClient.registerModels();
    }

    private static void registerModel(net.minecraft.item.Item item, String name) {
        if (!RFCItems.isItemRegistered(item)) {
            return;
        }
        ModelLoader.setCustomModelResourceLocation(item, 0,
                new ModelResourceLocation(RetrofutureCore.MODID + ":" + name, "inventory"));
    }

    private static void registerModels(net.minecraft.item.Item[] items) {
        for (net.minecraft.item.Item item : items) {
            registerModel(item, item.getRegistryName().getPath());
        }
    }

    private static void registerRawOreModels(boolean copperOnly) {
        for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
            if (RFCRawOres.isCopper(RFCRawOres.NAMES[i]) != copperOnly) {
                continue;
            }
            if (RFCItems.isItemRegistered(RFCItems.RAW_ORE_ITEMS[i])) {
                registerModel(RFCItems.RAW_ORE_ITEMS[i],
                        RFCItems.RAW_ORE_ITEMS[i].getRegistryName().getPath());
            }
            if (RFCItems.isItemRegistered(RFCItems.RAW_ORE_BLOCK_ITEMS[i])) {
                registerModel(RFCItems.RAW_ORE_BLOCK_ITEMS[i],
                        RFCItems.RAW_ORE_BLOCK_ITEMS[i].getRegistryName().getPath());
            }
        }
    }

    private static void registerCustomRawOreModels() {
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            if (!entry.isRegistered() || !entry.isBlockRegistered()) {
                continue;
            }
            ModelLoader.setCustomModelResourceLocation(entry.item(), 0,
                    new ModelResourceLocation(RetrofutureCore.MODID
                            + ":custom_raw_ore_item/" + entry.material(), "inventory"));
            ModelLoader.setCustomModelResourceLocation(entry.blockItem(), 0,
                    new ModelResourceLocation(RetrofutureCore.MODID
                            + ":custom_raw_ore_block/" + entry.material(), "inventory"));
            ModelLoader.setCustomStateMapper(entry.block(), block -> {
                Map<IBlockState, ModelResourceLocation> models = new HashMap<>();
                ModelResourceLocation location = new ModelResourceLocation(
                        RetrofutureCore.MODID + ":custom_raw_ore_block/"
                                + entry.material(), "normal");
                for (IBlockState state : block.getBlockState().getValidStates()) {
                    models.put(state, location);
                }
                return models;
            });
        }
    }

    private static void registerCustomStrippedWoodModels() {
        if (!RFCItems.isStrippedWoodEnabled()) {
            return;
        }
        for (RFCCustomStrippedWoods.Entry entry : RFCCustomStrippedWoods.entries()) {
            if (!entry.isEnabled()) {
                continue;
            }
            if (entry.logItem() != null && entry.isLogRegistered()) {
                ModelLoader.setCustomModelResourceLocation(entry.logItem(), 0,
                        new ModelResourceLocation(RetrofutureCore.MODID
                                + ":custom_stripped_wood_log/" + entry.material(), "inventory"));
                registerCustomStrippedWoodStateMapper(entry.logBlock(),
                        "custom_stripped_wood_log/" + entry.material());
            }
            if (entry.woodItem() != null && entry.isWoodRegistered()) {
                ModelLoader.setCustomModelResourceLocation(entry.woodItem(), 0,
                        new ModelResourceLocation(RetrofutureCore.MODID
                                + ":custom_stripped_wood_wood/" + entry.material(), "inventory"));
                registerCustomStrippedWoodStateMapper(entry.woodBlock(),
                        "custom_stripped_wood_wood/" + entry.material());
            }
        }
    }

    private static void registerCustomStrippedWoodStateMapper(
            net.minecraft.block.Block block, String modelPath) {
        if (!RFCItems.isBlockRegistered(block)) {
            return;
        }
        ModelLoader.setCustomStateMapper(block, source -> {
            Map<IBlockState, ModelResourceLocation> models = new HashMap<>();
            for (IBlockState state : source.getBlockState().getValidStates()) {
                String variant = "axis=" + state.getValue(
                        net.minecraft.block.BlockRotatedPillar.AXIS).getName();
                models.put(state, new ModelResourceLocation(
                        RetrofutureCore.MODID + ":" + modelPath, variant));
            }
            return models;
        });
    }

    private static void registerStateMapper(net.minecraft.block.Block block,
                                            net.minecraft.client.renderer.block.statemap.IStateMapper mapper) {
        if (RFCItems.isBlockRegistered(block)) {
            ModelLoader.setCustomStateMapper(block, mapper);
        }
    }

    private static void registerMirroredStateMapper(net.minecraft.block.Block source,
                                                    net.minecraft.block.Block target) {
        if (!RFCItems.isBlockRegistered(source) || !RFCItems.isBlockRegistered(target)) {
            return;
        }
        net.minecraft.client.renderer.block.statemap.IStateMapper mapper =
                new StateMap.Builder().build();
        Map<IBlockState, ModelResourceLocation> targetModels =
                mapper.putStateModelLocations(target);
        ModelLoader.setCustomStateMapper(source, block -> {
            Map<IBlockState, ModelResourceLocation> models = new HashMap<>();
            for (IBlockState state : block.getBlockState().getValidStates()) {
                IBlockState targetState = target.getStateFromMeta(block.getMetaFromState(state));
                ModelResourceLocation location = targetModels.get(targetState);
                if (location != null) {
                    models.put(state, location);
                }
            }
            return models;
        });
    }

    private static void registerMirroredStateMappers(net.minecraft.block.Block[] sources,
                                                     net.minecraft.block.Block[] targets) {
        int count = Math.min(sources.length, targets.length);
        for (int index = 0; index < count; index++) {
            registerMirroredStateMapper(sources[index], targets[index]);
        }
    }

    private static void registerWaterloggedShapeMappers(net.minecraft.block.Block... blocks) {
        for (net.minecraft.block.Block block : blocks) {
            if (block instanceof BlockFutureStairs) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockFutureStairs.WATERLOGGED).build());
            } else if (block instanceof BlockFutureSlab) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockFutureSlab.WATERLOGGED).build());
            } else if (block instanceof BlockNetherSlab) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockNetherSlab.WATERLOGGED).build());
            } else if (block instanceof BlockModernWall) {
                registerStateMapper(block, new StateMap.Builder()
                        .ignore(BlockModernWall.WATERLOGGED).build());
            }
        }
    }

    private static void registerWaterloggedShapeMappersArrays(
            net.minecraft.block.Block[]... groups) {
        for (net.minecraft.block.Block[] group : groups) {
            registerWaterloggedShapeMappers(group);
        }
    }

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        ModernWaterRendering.installResourcePack(event.getSourceFile());
        ModelLoaderRegistry.registerLoader(CustomRawOreModelLoader.INSTANCE);
        ModelLoaderRegistry.registerLoader(CustomDeepslateOreModelLoader.INSTANCE);
        ModelLoaderRegistry.registerLoader(CustomStrippedWoodModelLoader.INSTANCE);
        RenderingRegistry.registerEntityRenderingHandler(
                net.minecraft.entity.passive.EntitySquid.class, RenderAgeableSquid::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGlowSquid.class, RenderGlowSquid::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTurtle.class, RenderTurtle::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityAxolotl.class, RenderAxolotl::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGoat.class, RenderGoat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCat.class, RenderCat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFox.class, RenderFox::new);
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityPiglin.class, com.canoestudio.retrofuturecore.client.render.RenderPiglin::new);
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityPiglinBrute.class, com.canoestudio.retrofuturecore.client.render.RenderPiglin::new);
        if (com.canoestudio.retrofuturecore.common.RFCPiglinEvents.modernZombified()) {
            RenderingRegistry.registerEntityRenderingHandler(net.minecraft.entity.monster.EntityPigZombie.class,
                    com.canoestudio.retrofuturecore.client.render.RenderPiglin::new);
        }
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityStrider.class,
                com.canoestudio.retrofuturecore.client.render.RenderStrider::new);
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityHoglin.class,
                manager -> new com.canoestudio.retrofuturecore.client.render.RenderHoglin<>(manager));
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityZoglin.class,
                manager -> new com.canoestudio.retrofuturecore.client.render.RenderHoglin<>(manager));
        RenderingRegistry.registerEntityRenderingHandler(EntityPanda.class, RenderPanda::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPillager.class, RenderPillager::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityRavager.class, RenderRavager::new);
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityWanderingTrader.class,
                com.canoestudio.retrofuturecore.client.render.RenderWanderingTrader::new);
        RenderingRegistry.registerEntityRenderingHandler(
                com.canoestudio.retrofuturecore.common.entity.EntityTraderLlama.class,
                com.canoestudio.retrofuturecore.client.render.RenderTraderLlama::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityBee.class, RenderBee::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPhantom.class, RenderPhantom::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGlowItemFrame.class,
                manager -> new RenderGlowItemFrame(manager));
        RenderingRegistry.registerEntityRenderingHandler(EntityCod.class, RenderCod::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySalmon.class, RenderSalmon::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPufferfish.class,
                RenderPufferfish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTropicalFish.class,
                RenderTropicalFish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDolphin.class,
                RenderDolphin::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDrowned.class,
                RenderDrowned::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTrident.class,
                RenderTrident::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCrossbowArrow.class,
                com.canoestudio.retrofuturecore.client.render.RenderCrossbowArrow::new);
        RFCItems.TRIDENT.setTileEntityItemStackRenderer(new RenderTridentItem());
        if (RFCItems.isSignTextEnabled()) {
            ClientRegistry.bindTileEntitySpecialRenderer(TileEntitySign.class, new RenderSign());
        }
    }

    @Override
    public void init() {
        if (RFCItems.isBlockRegistered(RFCBlocks.LODESTONE)) {
            com.canoestudio.retrofuturecore.client.RFCLodestoneNeedle.install();
        }
        com.canoestudio.retrofuturecore.client.RFCCreativeInventory.refreshTabSnapshot();
        com.canoestudio.retrofuturecore.client.RFCModernMenus.install();
        com.canoestudio.retrofuturecore.client.friends.RFCFriendsMenu.install();
        AquaAcrobaticsWaterCompat.registerBiomeColors();
        if (RFCItems.isItemRegistered(RFCItems.CONDUIT)) {
            ClientRegistry.bindTileEntitySpecialRenderer(TileEntityConduit.class,
                    new RenderConduit());
            RFCItems.CONDUIT.setTileEntityItemStackRenderer(new RenderConduitItem());
        }
        ClientRegistry.bindTileEntitySpecialRenderer(com.canoestudio.retrofuturecore.common.tile.TileEntityCampfire.class,
                new com.canoestudio.retrofuturecore.client.render.RenderCampfireContents());
        ClientRegistry.bindTileEntitySpecialRenderer(
                com.canoestudio.retrofuturecore.common.tile.TileEntityBell.class,
                new com.canoestudio.retrofuturecore.client.render.RenderBell());
        ClientRegistry.bindTileEntitySpecialRenderer(
                com.canoestudio.retrofuturecore.common.tile.TileEntityLectern.class,
                new com.canoestudio.retrofuturecore.client.render.RenderLecternBook());
        if (RFCItems.isItemRegistered(RFCItems.TRIDENT)) {
            for (RenderPlayer renderer : Minecraft.getMinecraft()
                    .getRenderManager().getSkinMap().values()) {
                renderer.addLayer(new LayerRiptide(renderer));
            }
        }
    }

    @Override
    public void handleVillagerState(int dimension, int entityId, net.minecraft.nbt.NBTTagCompound state) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world == null || world.provider.getDimension() != dimension) return;
            net.minecraft.entity.Entity entity = world.getEntityByID(entityId);
            if (entity != null && entity.getClass() == net.minecraft.entity.passive.EntityVillager.class) {
                com.canoestudio.retrofuturecore.common.registry.RFCVillagerTypes.receiveClientState(
                        (net.minecraft.entity.passive.EntityVillager) entity, state);
            } else if (entity != null
                    && entity.getClass() == net.minecraft.entity.monster.EntityZombieVillager.class) {
                com.canoestudio.retrofuturecore.common.registry.RFCZombieVillagerState.receiveClientState(
                        (net.minecraft.entity.monster.EntityZombieVillager) entity, state);
            }
        });
    }

    @Override
    public void handleMapDecorations(String mapName, net.minecraft.nbt.NBTTagCompound decorations) {
        Minecraft.getMinecraft().addScheduledTask(() ->
                com.canoestudio.retrofuturecore.client.RFCMapDecorationRenderer.receive(mapName, decorations));
    }

    @Override
    public void spawnGlowParticle(EntityGlowSquid squid) {
        double x = squid.posX + (squid.getRNG().nextDouble() * 2.0D - 1.0D) * 0.6D * squid.width;
        double y = squid.posY + squid.getRNG().nextDouble() * squid.height;
        double z = squid.posZ + (squid.getRNG().nextDouble() * 2.0D - 1.0D) * 0.6D * squid.width;
        Minecraft.getMinecraft().effectRenderer.addEffect(ParticleGlowSquid.ambient(squid.world, x, y, z));
    }

    @Override public void spawnSoulParticle(net.minecraft.entity.EntityLivingBase entity) {
        Minecraft.getMinecraft().effectRenderer.addEffect(new com.canoestudio.retrofuturecore.client.particle.ParticleSoul(entity));
    }

    @Override
    public void spawnGlowInkParticles(EntityGlowSquid squid) {
        spawnInkParticles(squid, true);
    }

    @Override
    public void spawnSquidInkParticles(net.minecraft.entity.passive.EntitySquid squid) {
        spawnInkParticles(squid, false);
    }

    private void spawnInkParticles(net.minecraft.entity.passive.EntitySquid squid, boolean glow) {
        float pitch = squid.prevSquidPitch * ((float) Math.PI / 180.0F);
        float yaw = -squid.prevRenderYawOffset * ((float) Math.PI / 180.0F);
        Vec3d originOffset = new Vec3d(0.0D, -1.0D, 0.0D).rotatePitch(pitch).rotateYaw(yaw);
        Vec3d origin = originOffset.add(squid.posX, squid.posY + 0.5D, squid.posZ);

        for (int i = 0; i < 30; i++) {
            Vec3d direction = new Vec3d(
                    squid.getRNG().nextFloat() * 0.6F - 0.3F,
                    -1.0D,
                    squid.getRNG().nextFloat() * 0.6F - 0.3F)
                    .rotatePitch(pitch).rotateYaw(yaw);
            double scale = (squid.isChild() ? 0.1D : 0.3D) + squid.getRNG().nextFloat() * 2.0D;
            direction = direction.scale(scale * 0.1D);
            Minecraft.getMinecraft().effectRenderer.addEffect(
                    glow ? ParticleGlowSquid.ink(squid.world, origin.x, origin.y, origin.z,
                            direction.x, direction.y, direction.z)
                            : ParticleGlowSquid.normalInk(squid.world, origin.x, origin.y, origin.z,
                                    direction.x, direction.y, direction.z));
        }
    }

    @Override
    public void spawnSporeBlossomParticle(net.minecraft.world.World world, double x, double y,
                                          double z, boolean ambient) {
        Minecraft minecraft = Minecraft.getMinecraft();
        int particleSetting = minecraft.gameSettings.particleSetting;
        if (particleSetting == 2
                || particleSetting == 1 && world.rand.nextInt(3) == 0) {
            return;
        }
        ParticleSporeBlossom particle = ParticleSporeBlossom.create(world, x, y, z, ambient);
        if (particle != null) {
            minecraft.effectRenderer.addEffect(particle);
        }
    }

    @Override
    public void spawnHoneyDripParticle(net.minecraft.world.World world, double x, double y,
                                       double z) {
        if (!shouldSpawnBeeParticle(world, x, y, z)) {
            return;
        }
        Minecraft.getMinecraft().effectRenderer.addEffect(
                ParticleHoneyDrip.create(world, x, y, z));
    }

    @Override
    public void spawnFallingNectarParticle(net.minecraft.world.World world, double x, double y,
                                           double z) {
        if (!shouldSpawnBeeParticle(world, x, y, z)) {
            return;
        }
        Minecraft.getMinecraft().effectRenderer.addEffect(
                ParticleFallingNectar.create(world, x, y, z));
    }

    public static boolean shouldSpawnBeeParticle(net.minecraft.world.World world, double x, double y,
                                                 double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        int particleSetting = minecraft.gameSettings.particleSetting;
        return particleSetting != 2
                && (particleSetting != 1 || world.rand.nextInt(3) != 0)
                && minecraft.getRenderViewEntity() != null
                && minecraft.getRenderViewEntity().getDistanceSq(x, y, z) <= 1024.0D;
    }

    @Override
    public void spawnDripstoneParticle(net.minecraft.world.World world, double x, double y,
                                       double z, boolean lava) {
        Minecraft.getMinecraft().effectRenderer.addEffect(
                ParticleDripstone.create(world, x, y, z, lava));
    }

    @Override
    public void spawnReversePortalParticle(net.minecraft.world.World world, double x, double y, double z, double speed) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.world == world && minecraft.effectRenderer != null && minecraft.gameSettings.particleSetting < 2) {
            minecraft.effectRenderer.addEffect(new com.canoestudio.retrofuturecore.client.particle.ParticleReversePortal(world, x, y, z, speed));
        }
    }

    @Override
    public void spawnCryingObsidianParticle(net.minecraft.world.World world, double x, double y,
                                            double z) {
        Minecraft.getMinecraft().effectRenderer.addEffect(
                ParticleCryingObsidian.create(world, x, y, z));
    }

    @Override
    public void spawnSmallFlameParticle(net.minecraft.world.World world, double x, double y,
                                        double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        int particleSetting = minecraft.gameSettings.particleSetting;
        if (particleSetting == 2
                || particleSetting == 1 && world.rand.nextInt(3) == 0
                || minecraft.getRenderViewEntity() == null
                || minecraft.getRenderViewEntity().getDistanceSq(x, y, z) > 1024.0D) {
            return;
        }
        minecraft.effectRenderer.addEffect(ParticleSmallFlame.create(world, x, y, z));
    }

    @Override
    public void spawnSoulFlameParticle(net.minecraft.world.World world, double x, double y, double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        int setting = minecraft.gameSettings.particleSetting;
        if (setting == 2 || setting == 1 && world.rand.nextInt(3) == 0
                || minecraft.getRenderViewEntity() == null
                || minecraft.getRenderViewEntity().getDistanceSq(x, y, z) > 1024.0D) return;
        minecraft.effectRenderer.addEffect(
                com.canoestudio.retrofuturecore.client.particle.ParticleSoulFlame.create(world, x, y, z));
    }

    @Override
    public void spawnCampfireSmoke(net.minecraft.world.World world, double x, double y,
                                   double z, boolean signalFire) {
        Minecraft minecraft = Minecraft.getMinecraft();
        int particleSetting = minecraft.gameSettings.particleSetting;
        if (particleSetting == 2
                || particleSetting == 1 && world.rand.nextInt(3) != 0
                || minecraft.getRenderViewEntity() == null
                || minecraft.getRenderViewEntity().getDistanceSq(x, y, z) > 4096.0D) {
            return;
        }
        minecraft.effectRenderer.addEffect(
                ParticleCampfireSmoke.create(world, x, y, z, signalFire));
    }

    @Override
    public void spawnConduitParticle(net.minecraft.world.World world, double x, double y,
                                     double z, double motionX, double motionY, double motionZ) {
        Minecraft.getMinecraft().effectRenderer.addEffect(ParticleConduit.create(
                world, x, y, z, motionX, motionY, motionZ));
    }

    @Override
    public void spawnBubbleColumnParticle(net.minecraft.world.World world, double x, double y,
                                          double z, double motionX, double motionY,
                                          double motionZ, boolean dragDown) {
        Minecraft.getMinecraft().effectRenderer.addEffect(dragDown
                ? ParticleCurrentDown.create(world, x, y, z)
                : ParticleBubbleColumnUp.create(world, x, y, z,
                        motionX, motionY, motionZ));
    }

    @Override
    public void handleDripstoneParticle(double x, double y, double z, boolean lava) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world != null) {
                spawnDripstoneParticle(world, x, y, z, lava);
            }
        });
    }

    @Override
    public void handleVerticalBiomes(int dimension, int chunkX, int chunkZ,
                                    com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeData biomes) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world != null && world.provider.getDimension() == dimension) {
                RFCVerticalBiomeManager.receiveClientData(world, chunkX, chunkZ, biomes);
            }
        });
    }

    @Override
    public void handleRiptideState(int entityId, int ticks) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world == null) {
                return;
            }
            net.minecraft.entity.Entity entity = world.getEntityByID(entityId);
            if (entity instanceof net.minecraft.entity.player.EntityPlayer) {
                com.canoestudio.retrofuturecore.common.RFCRiptide.setClientTicks(
                        (net.minecraft.entity.player.EntityPlayer) entity, ticks);
            }
        });
    }

    @Override
    public void handleImmediateRespawnRule(boolean enabled) {
        Minecraft.getMinecraft().addScheduledTask(
                () -> com.canoestudio.retrofuturecore.client.RFCClientGameRules
                        .setImmediateRespawn(enabled));
    }

    @Override
    public void handleRavagerRoar(EntityRavager ravager) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            Minecraft minecraft = Minecraft.getMinecraft();
            EntityPlayer player = minecraft.player;
            if (player != null && !player.isDead && player.world == ravager.world
                    && ravager.getEntityBoundingBox().grow(4.0D)
                    .intersects(player.getEntityBoundingBox())) {
                ravager.applyClientRoarKnockback(player);
            }
        });
    }

    @Override
    public void handleDrownedConverting(int dimension, int entityId, boolean converting) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world == null || world.provider.getDimension() != dimension) {
                return;
            }
            net.minecraft.entity.Entity entity = world.getEntityByID(entityId);
            if (entity instanceof net.minecraft.entity.EntityLivingBase) {
                entity.getEntityData().setBoolean(
                        com.canoestudio.retrofuturecore.common.RFCGameplayEvents.DROWNED_CONVERTING_TAG,
                        converting);
            }
        });
    }

    @Override
    public void handleMooshroomState(int dimension, int entityId, boolean brown) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world == null || world.provider.getDimension() != dimension) {
                return;
            }
            net.minecraft.entity.Entity entity = world.getEntityByID(entityId);
            if (entity instanceof net.minecraft.entity.passive.EntityMooshroom) {
                com.canoestudio.retrofuturecore.common.entity.RFCMooshroomData.setBrown(
                        (net.minecraft.entity.passive.EntityMooshroom) entity, brown);
            }
        });
    }

    @Override
    public boolean isRedstoneDot(BlockPos pos) {
        net.minecraft.world.World world = Minecraft.getMinecraft().world;
        return world != null && com.canoestudio.retrofuturecore.common.RFCRedstoneWire.isDot(world, pos);
    }

    @Override
    public void handleRedstoneDots(int dimension, int chunkX, int chunkZ, long[] positions) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world != null && world.provider.getDimension() == dimension)
                com.canoestudio.retrofuturecore.common.RFCRedstoneWire.apply(world, chunkX, chunkZ, positions);
        });
    }

    @Override
    public void handleAgeLockState(int dimension, int entityId, boolean locked, int timer) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world == null || world.provider.getDimension() != dimension) return;
            net.minecraft.entity.Entity entity = world.getEntityByID(entityId);
            if (entity instanceof net.minecraft.entity.EntityLivingBase) {
                com.canoestudio.retrofuturecore.common.entity.RFCAgeLock.applyState(
                        (net.minecraft.entity.EntityLivingBase) entity, locked, timer);
            }
        });
    }

    @Override
    public void spawnAgeLockParticle(net.minecraft.entity.EntityLivingBase entity, boolean locked) {
        Minecraft.getMinecraft().effectRenderer.addEffect(
                new com.canoestudio.retrofuturecore.client.particle.ParticleAgeLock(entity, locked));
    }

    @Override
    public void handleFluidloggedChunk(int dimension, int chunkX, int chunkZ,
                                       java.util.Map<Long, String> fluids) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world != null && world.provider.getDimension() == dimension) {
                RFCFluidloggedData.receiveChunk(world, chunkX, chunkZ, fluids);
            }
        });
    }

    @Override
    public void handleFluidloggedUpdate(int dimension, BlockPos pos, String fluidName) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world != null && world.provider.getDimension() == dimension) {
                RFCFluidloggedData.receiveUpdate(world, pos, fluidName);
            }
        });
    }

    @Override
    public net.minecraft.world.World getClientWorld() {
        return Minecraft.getMinecraft().world;
    }

    @Override
    public void handleStoredFluidChunk(int dimension, int x, int z,
                                       net.minecraft.nbt.NBTTagCompound data, boolean replace) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            net.minecraft.world.World world = Minecraft.getMinecraft().world;
            if (world != null && world.provider.getDimension() == dimension)
                com.canoestudio.retrofuturecore.common.fluid.RFCStoredFluidStates.receive(world, x, z, data, replace);
        });
    }

    @Override
    public void handleMigrationPrompt(String token, String host, String fluid, boolean convertible) {
        Minecraft.getMinecraft().addScheduledTask(() -> {
            if (Minecraft.getMinecraft().world != null)
                Minecraft.getMinecraft().displayGuiScreen(
                        new com.canoestudio.retrofuturecore.client.FluidMigrationScreen(
                                token, host, fluid, convertible));
        });
    }

    @Override
    public String getLanguageCode() {
        return Minecraft.getMinecraft().getLanguageManager().getCurrentLanguage()
                .getLanguageCode();
    }
}
