/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoor
 *  net.minecraft.block.BlockFenceGate
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockRotatedPillar
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.renderer.block.model.ModelBakery
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.block.statemap.IStateMapper
 *  net.minecraft.client.renderer.block.statemap.StateMap
 *  net.minecraft.client.renderer.block.statemap.StateMap$Builder
 *  net.minecraft.client.renderer.entity.RenderPlayer
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityVex
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityBat
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.client.model.ICustomModelLoader
 *  net.minecraftforge.client.model.ModelLoader
 *  net.minecraftforge.client.model.ModelLoaderRegistry
 *  net.minecraftforge.fml.client.registry.ClientRegistry
 *  net.minecraftforge.fml.client.registry.RenderingRegistry
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.event.FMLPreInitializationEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.proxy;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.client.AquaAcrobaticsWaterCompat;
import xy177.farmersfuturedelight.client.BundleClientEvents;
import xy177.farmersfuturedelight.client.FFDClientGameRules;
import xy177.farmersfuturedelight.client.FFDCreativeInventory;
import xy177.farmersfuturedelight.client.FFDDeepslateOreCompatClient;
import xy177.farmersfuturedelight.client.FFDLodestoneNeedle;
import xy177.farmersfuturedelight.client.FFDMapDecorationRenderer;
import xy177.farmersfuturedelight.client.FFDModernMenus;
import xy177.farmersfuturedelight.client.FluidMigrationScreen;
import xy177.farmersfuturedelight.client.GuiCartographyTable;
import xy177.farmersfuturedelight.client.GuiCookingFurnace;
import xy177.farmersfuturedelight.client.GuiGrindstone;
import xy177.farmersfuturedelight.client.GuiJigsawEditor;
import xy177.farmersfuturedelight.client.GuiLecternBook;
import xy177.farmersfuturedelight.client.GuiLoom;
import xy177.farmersfuturedelight.client.GuiModernMerchant;
import xy177.farmersfuturedelight.client.GuiSmithingTable;
import xy177.farmersfuturedelight.client.GuiStonecutter;
import xy177.farmersfuturedelight.client.ModernWaterRendering;
import xy177.farmersfuturedelight.client.friends.FFDFriendsMenu;
import xy177.farmersfuturedelight.client.model.CustomDeepslateOreModelLoader;
import xy177.farmersfuturedelight.client.model.CustomRawOreModelLoader;
import xy177.farmersfuturedelight.client.model.CustomStrippedWoodModelLoader;
import xy177.farmersfuturedelight.client.particle.ParticleAgeLock;
import xy177.farmersfuturedelight.client.particle.ParticleBubbleColumnUp;
import xy177.farmersfuturedelight.client.particle.ParticleCampfireSmoke;
import xy177.farmersfuturedelight.client.particle.ParticleConduit;
import xy177.farmersfuturedelight.client.particle.ParticleCryingObsidian;
import xy177.farmersfuturedelight.client.particle.ParticleCurrentDown;
import xy177.farmersfuturedelight.client.particle.ParticleDripstone;
import xy177.farmersfuturedelight.client.particle.ParticleFallingNectar;
import xy177.farmersfuturedelight.client.particle.ParticleGlowSquid;
import xy177.farmersfuturedelight.client.particle.ParticleHoneyDrip;
import xy177.farmersfuturedelight.client.particle.ParticleReversePortal;
import xy177.farmersfuturedelight.client.particle.ParticleSculk;
import xy177.farmersfuturedelight.client.particle.ParticleSmallFlame;
import xy177.farmersfuturedelight.client.particle.ParticleSoul;
import xy177.farmersfuturedelight.client.particle.ParticleSoulFlame;
import xy177.farmersfuturedelight.client.particle.ParticleSporeBlossom;
import xy177.farmersfuturedelight.client.particle.ParticleVibration;
import xy177.farmersfuturedelight.client.render.LayerRiptide;
import xy177.farmersfuturedelight.client.render.RenderAgeableSquid;
import xy177.farmersfuturedelight.client.render.RenderAllay;
import xy177.farmersfuturedelight.client.render.RenderAxolotl;
import xy177.farmersfuturedelight.client.render.RenderBee;
import xy177.farmersfuturedelight.client.render.RenderBell;
import xy177.farmersfuturedelight.client.render.RenderBrushableContents;
import xy177.farmersfuturedelight.client.render.RenderCamel;
import xy177.farmersfuturedelight.client.render.RenderCampfireContents;
import xy177.farmersfuturedelight.client.render.RenderCat;
import xy177.farmersfuturedelight.client.render.RenderCaveBat;
import xy177.farmersfuturedelight.client.render.RenderCod;
import xy177.farmersfuturedelight.client.render.RenderConduit;
import xy177.farmersfuturedelight.client.render.RenderConduitItem;
import xy177.farmersfuturedelight.client.render.RenderCrossbowArrow;
import xy177.farmersfuturedelight.client.render.RenderDecoratedPot;
import xy177.farmersfuturedelight.client.render.RenderDolphin;
import xy177.farmersfuturedelight.client.render.RenderDrowned;
import xy177.farmersfuturedelight.client.render.RenderFox;
import xy177.farmersfuturedelight.client.render.RenderFrog;
import xy177.farmersfuturedelight.client.render.RenderFutureBoat;
import xy177.farmersfuturedelight.client.render.RenderGlowItemFrame;
import xy177.farmersfuturedelight.client.render.RenderGlowSquid;
import xy177.farmersfuturedelight.client.render.RenderGoat;
import xy177.farmersfuturedelight.client.render.RenderHoglin;
import xy177.farmersfuturedelight.client.render.RenderLecternBook;
import xy177.farmersfuturedelight.client.render.RenderModernVex;
import xy177.farmersfuturedelight.client.render.RenderPanda;
import xy177.farmersfuturedelight.client.render.RenderPhantom;
import xy177.farmersfuturedelight.client.render.RenderPiglin;
import xy177.farmersfuturedelight.client.render.RenderPiglinHead;
import xy177.farmersfuturedelight.client.render.RenderPillager;
import xy177.farmersfuturedelight.client.render.RenderPufferfish;
import xy177.farmersfuturedelight.client.render.RenderRavager;
import xy177.farmersfuturedelight.client.render.RenderSalmon;
import xy177.farmersfuturedelight.client.render.RenderSign;
import xy177.farmersfuturedelight.client.render.RenderSniffer;
import xy177.farmersfuturedelight.client.render.RenderStrider;
import xy177.farmersfuturedelight.client.render.RenderTadpole;
import xy177.farmersfuturedelight.client.render.RenderTraderLlama;
import xy177.farmersfuturedelight.client.render.RenderTrident;
import xy177.farmersfuturedelight.client.render.RenderTridentItem;
import xy177.farmersfuturedelight.client.render.RenderTropicalFish;
import xy177.farmersfuturedelight.client.render.RenderTurtle;
import xy177.farmersfuturedelight.client.render.RenderWanderingTrader;
import xy177.farmersfuturedelight.client.render.RenderWarden;
import xy177.farmersfuturedelight.common.FFDLastDeathLocation;
import xy177.farmersfuturedelight.common.FFDPiglinEvents;
import xy177.farmersfuturedelight.common.FFDRedstoneWire;
import xy177.farmersfuturedelight.common.FFDRiptide;
import xy177.farmersfuturedelight.common.block.BlockAmethystCluster;
import xy177.farmersfuturedelight.common.block.BlockAzaleaLeaves;
import xy177.farmersfuturedelight.common.block.BlockBell;
import xy177.farmersfuturedelight.common.block.BlockBigDripleafStem;
import xy177.farmersfuturedelight.common.block.BlockBubbleColumn;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.block.BlockCandle;
import xy177.farmersfuturedelight.common.block.BlockCherrySapling;
import xy177.farmersfuturedelight.common.block.BlockConduit;
import xy177.farmersfuturedelight.common.block.BlockCoralPlant;
import xy177.farmersfuturedelight.common.block.BlockCoralWallFan;
import xy177.farmersfuturedelight.common.block.BlockDecoratedPot;
import xy177.farmersfuturedelight.common.block.BlockFutureSlab;
import xy177.farmersfuturedelight.common.block.BlockFutureStairs;
import xy177.farmersfuturedelight.common.block.BlockFutureWall;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.block.BlockHangingRoots;
import xy177.farmersfuturedelight.common.block.BlockIronChain;
import xy177.farmersfuturedelight.common.block.BlockKelp;
import xy177.farmersfuturedelight.common.block.BlockKelpYoung;
import xy177.farmersfuturedelight.common.block.BlockLantern;
import xy177.farmersfuturedelight.common.block.BlockLectern;
import xy177.farmersfuturedelight.common.block.BlockMangrovePropagule;
import xy177.farmersfuturedelight.common.block.BlockMangroveRoots;
import xy177.farmersfuturedelight.common.block.BlockModernWall;
import xy177.farmersfuturedelight.common.block.BlockNetherFence;
import xy177.farmersfuturedelight.common.block.BlockNetherSlab;
import xy177.farmersfuturedelight.common.block.BlockScaffolding;
import xy177.farmersfuturedelight.common.block.BlockSculkSensor;
import xy177.farmersfuturedelight.common.block.BlockSculkShrieker;
import xy177.farmersfuturedelight.common.block.BlockSculkVein;
import xy177.farmersfuturedelight.common.block.BlockSmallDripleaf;
import xy177.farmersfuturedelight.common.block.BlockWaterloggedStateCarrier;
import xy177.farmersfuturedelight.common.entity.EntityAllay;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.entity.EntityCamel;
import xy177.farmersfuturedelight.common.entity.EntityCat;
import xy177.farmersfuturedelight.common.entity.EntityChestBoat;
import xy177.farmersfuturedelight.common.entity.EntityCod;
import xy177.farmersfuturedelight.common.entity.EntityCrossbowArrow;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityFox;
import xy177.farmersfuturedelight.common.entity.EntityFrog;
import xy177.farmersfuturedelight.common.entity.EntityFutureBoat;
import xy177.farmersfuturedelight.common.entity.EntityGlowItemFrame;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.EntityGoat;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;
import xy177.farmersfuturedelight.common.entity.EntityPanda;
import xy177.farmersfuturedelight.common.entity.EntityPhantom;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.entity.EntityPiglinBrute;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.entity.EntityPufferfish;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.entity.EntitySalmon;
import xy177.farmersfuturedelight.common.entity.EntitySniffer;
import xy177.farmersfuturedelight.common.entity.EntityStrider;
import xy177.farmersfuturedelight.common.entity.EntityTadpole;
import xy177.farmersfuturedelight.common.entity.EntityTraderLlama;
import xy177.farmersfuturedelight.common.entity.EntityTrident;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;
import xy177.farmersfuturedelight.common.entity.EntityWarden;
import xy177.farmersfuturedelight.common.entity.EntityZoglin;
import xy177.farmersfuturedelight.common.entity.FFDAgeLock;
import xy177.farmersfuturedelight.common.entity.FFDMooshroomData;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedData;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.inventory.ContainerLectern;
import xy177.farmersfuturedelight.common.inventory.ContainerLoom;
import xy177.farmersfuturedelight.common.network.PacketMerchantState;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;
import xy177.farmersfuturedelight.common.registry.FFDStoneDecor;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDZombieVillagerState;
import xy177.farmersfuturedelight.common.tile.TileEntityBell;
import xy177.farmersfuturedelight.common.tile.TileEntityBrushable;
import xy177.farmersfuturedelight.common.tile.TileEntityCampfire;
import xy177.farmersfuturedelight.common.tile.TileEntityCartographyTable;
import xy177.farmersfuturedelight.common.tile.TileEntityConduit;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;
import xy177.farmersfuturedelight.common.tile.TileEntityDecoratedPot;
import xy177.farmersfuturedelight.common.tile.TileEntityGrindstone;
import xy177.farmersfuturedelight.common.tile.TileEntityHangingSign;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;
import xy177.farmersfuturedelight.common.tile.TileEntityLectern;
import xy177.farmersfuturedelight.common.tile.TileEntityPiglinHead;
import xy177.farmersfuturedelight.common.tile.TileEntityStonecutter;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.proxy.CommonProxy;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public class ClientProxy
extends CommonProxy {
    @Override
    public void handleCookingBook(NBTTagCompound data) {
        Minecraft.func_71410_x().func_152344_a(() -> GuiCookingFurnace.receiveBook(data));
    }

    @Override
    public void openJigsaw(TileEntityJigsaw tile) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiJigsawEditor(tile));
    }

    @Override
    public void handleMerchantState(PacketMerchantState state) {
        Minecraft.func_71410_x().func_152344_a(() -> GuiModernMerchant.receive(state));
    }

    @Override
    public Object getWorkstationGui(int id, EntityPlayer player, World world, BlockPos pos) {
        if (id == 6) {
            return new GuiSmithingTable(player.field_71071_by, world, pos);
        }
        TileEntity tile = world.func_175625_s(pos);
        if (id == 0 && tile instanceof TileEntityCookingFurnace) {
            return new GuiCookingFurnace(player.field_71071_by, (TileEntityCookingFurnace)tile);
        }
        if (id == 1 && tile instanceof TileEntityStonecutter) {
            return new GuiStonecutter(player.field_71071_by, (TileEntityStonecutter)tile);
        }
        if (id == 2 && tile instanceof TileEntityGrindstone) {
            return new GuiGrindstone(player.field_71071_by, (TileEntityGrindstone)tile);
        }
        if (id == 3 && tile instanceof TileEntityCartographyTable) {
            return new GuiCartographyTable(player.field_71071_by, (TileEntityCartographyTable)tile);
        }
        if (id == 4) {
            return new GuiLoom(new ContainerLoom(player.field_71071_by, world, pos));
        }
        if (id == 5 && tile instanceof TileEntityLectern) {
            TileEntityLectern lectern = (TileEntityLectern)tile;
            return new GuiLecternBook(player, new ContainerLectern(lectern));
        }
        return null;
    }

    @Override
    public boolean isHoldingScaffolding() {
        EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        return player != null && (player.func_184614_ca().func_77973_b() == FFDItems.SCAFFOLDING || player.func_184592_cb().func_77973_b() == FFDItems.SCAFFOLDING);
    }

    @Override
    public AxisAlignedBB getLightSelectionBox(IBlockAccess world, BlockPos pos) {
        Minecraft minecraft = Minecraft.func_71410_x();
        EntityPlayerSP player = minecraft.field_71439_g;
        if (player != null && FFDItems.isLightEnabled() && (player.func_184614_ca().func_77973_b() == FFDItems.LIGHT || player.func_184592_cb().func_77973_b() == FFDItems.LIGHT)) {
            return Block.field_185505_j;
        }
        return Block.field_185506_k;
    }

    @SubscribeEvent
    public static void onModelRegistry(ModelRegistryEvent event) {
        int n;
        for (Block block2 : ForgeRegistries.BLOCKS) {
            if (block2 instanceof BlockWaterloggedStateCarrier) {
                ModelLoader.setCustomStateMapper((Block)block2, ignored -> Collections.emptyMap());
                continue;
            }
            if (!WaterloggedBlockApi.hasUniversalWaterloggedProperty(block2.func_176223_P())) continue;
            WaterloggedBlockApi.registerRenderedBlock(block2);
            WaterloggedBlockApi.registerWaterColorBlock(block2);
        }
        ClientProxy.registerModel(FFDItems.SWEET_BERRIES, "sweet_berries");
        ClientProxy.registerModel(FFDItems.SUSPICIOUS_STEW, "suspicious_stew");
        ClientProxy.registerModel(FFDItems.LEATHER_HORSE_ARMOR, "leather_horse_armor");
        ClientProxy.registerModel(FFDItems.WARPED_FUNGUS_ON_A_STICK, "warped_fungus_on_a_stick");
        ClientProxy.registerModel(FFDItems.LANTERN, "lantern");
        ClientProxy.registerModel(FFDItems.BARREL, "barrel");
        ClientProxy.registerModel(FFDItems.CAMPFIRE, "campfire");
        ClientProxy.registerModel(FFDItems.SOUL_SOIL, "soul_soil");
        ClientProxy.registerModel(FFDItems.SOUL_TORCH, "soul_torch");
        ClientProxy.registerModel(FFDItems.SOUL_LANTERN, "soul_lantern");
        ClientProxy.registerModel(FFDItems.SOUL_CAMPFIRE, "soul_campfire");
        ClientProxy.registerStateMapper((Block)FFDBlocks.SOUL_CAMPFIRE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockCampfire.SIGNAL_FIRE, BlockCampfire.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.SOUL_LANTERN, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLantern.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.SOUL_FIRE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFire.field_176543_a, BlockFire.field_176545_N, BlockFire.field_176541_P, BlockFire.field_176546_O, BlockFire.field_176539_Q, BlockFire.field_176542_R}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.CAMPFIRE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockCampfire.SIGNAL_FIRE, BlockCampfire.WATERLOGGED}).func_178441_a());
        ClientProxy.registerModel(FFDItems.SMOKER, "smoker");
        ClientProxy.registerModel(FFDItems.BLAST_FURNACE, "blast_furnace");
        ClientProxy.registerModel(FFDItems.COMPOSTER, "composter");
        ClientProxy.registerModel(FFDItems.STONECUTTER, "stonecutter");
        ClientProxy.registerModel(FFDItems.GRINDSTONE, "grindstone");
        ClientProxy.registerModel(FFDItems.CARTOGRAPHY_TABLE, "cartography_table");
        ClientProxy.registerModel(FFDItems.LOOM, "loom");
        ClientProxy.registerModel(FFDItems.LECTERN, "lectern");
        ClientProxy.registerStateMapper((Block)FFDBlocks.LECTERN, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLectern.POWERED}).func_178441_a());
        ClientProxy.registerModel(FFDItems.FLETCHING_TABLE, "fletching_table");
        ClientProxy.registerModel(FFDItems.SMITHING_TABLE, "smithing_table");
        if (FFDItems.isNetheriteEnabled()) {
            ClientProxy.registerModels(FFDItems.NETHERITE_ITEMS);
        }
        ClientProxy.registerModel(FFDItems.BELL, "bell");
        ClientProxy.registerModel(FFDItems.JIGSAW, "jigsaw");
        ClientProxy.registerStateMapper((Block)FFDBlocks.BELL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockBell.POWERED}).func_178441_a());
        ClientProxy.registerModel(FFDItems.FLOWER_BANNER_PATTERN, "flower_banner_pattern");
        ClientProxy.registerModel(FFDItems.CREEPER_BANNER_PATTERN, "creeper_banner_pattern");
        ClientProxy.registerModel(FFDItems.SKULL_BANNER_PATTERN, "skull_banner_pattern");
        ClientProxy.registerModel(FFDItems.MOJANG_BANNER_PATTERN, "mojang_banner_pattern");
        ClientProxy.registerModel(FFDItems.GLOBE_BANNER_PATTERN, "globe_banner_pattern");
        ClientProxy.registerModel(FFDItems.PIGLIN_BANNER_PATTERN, "piglin_banner_pattern");
        ClientProxy.registerModel(FFDItems.FIELD_MASONED_BANNER_PATTERN, "field_masoned_banner_pattern");
        ClientProxy.registerModel(FFDItems.BORDURE_INDENTED_BANNER_PATTERN, "bordure_indented_banner_pattern");
        ClientProxy.registerModel(FFDItems.CORNFLOWER, "cornflower");
        ClientProxy.registerModel(FFDItems.LILY_OF_THE_VALLEY, "lily_of_the_valley");
        ClientProxy.registerModel(FFDItems.WITHER_ROSE, "wither_rose");
        ClientProxy.registerModel(FFDItems.GOLDEN_DANDELION, "golden_dandelion");
        ClientProxy.registerModel(FFDItems.WHITE_DYE, "white_dye");
        ClientProxy.registerModel(FFDItems.BLACK_DYE, "black_dye");
        ClientProxy.registerModel(FFDItems.BLUE_DYE, "blue_dye");
        ClientProxy.registerModel(FFDItems.BROWN_DYE, "brown_dye");
        ClientProxy.registerModel(FFDItems.BAMBOO, "bamboo");
        ClientProxy.registerModel(FFDItems.SCAFFOLDING, "scaffolding");
        ClientProxy.registerStateMapper((Block)FFDBlocks.SCAFFOLDING, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockScaffolding.DISTANCE, BlockScaffolding.WATERLOGGED}).func_178441_a());
        ClientProxy.registerModel(FFDItems.MOSS_BLOCK, "moss_block");
        ClientProxy.registerModel(FFDItems.MOSS_CARPET, "moss_carpet");
        ClientProxy.registerModel(FFDItems.GLOW_BERRIES, "glow_berries");
        ClientProxy.registerModel(FFDItems.AZALEA, "azalea");
        ClientProxy.registerModel(FFDItems.FLOWERING_AZALEA, "flowering_azalea");
        ClientProxy.registerModel(FFDItems.AZALEA_LEAVES, "azalea_leaves");
        ClientProxy.registerModel(FFDItems.CHERRY_LOG, "cherry_log");
        ClientProxy.registerModel(FFDItems.CHERRY_WOOD, "cherry_wood");
        ClientProxy.registerModel(FFDItems.STRIPPED_CHERRY_LOG, "stripped_cherry_log");
        ClientProxy.registerModel(FFDItems.STRIPPED_CHERRY_WOOD, "stripped_cherry_wood");
        ClientProxy.registerModel(FFDItems.CHERRY_PLANKS, "cherry_planks");
        ClientProxy.registerModels(new Item[]{FFDItems.CHERRY_STAIRS, FFDItems.CHERRY_SLAB, FFDItems.CHERRY_FENCE, FFDItems.CHERRY_FENCE_GATE, FFDItems.CHERRY_DOOR, FFDItems.CHERRY_TRAPDOOR, FFDItems.CHERRY_BUTTON, FFDItems.CHERRY_PRESSURE_PLATE, FFDItems.CHERRY_SIGN});
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.CHERRY_STAIRS, FFDBlocks.CHERRY_SLAB, FFDBlocks.CHERRY_DOUBLE_SLAB});
        ClientProxy.registerMirroredStateMapper((Block)FFDBlocks.CHERRY_TRAPDOOR_WATERLOGGED, (Block)FFDBlocks.CHERRY_TRAPDOOR);
        ClientProxy.registerStateMapper((Block)FFDBlocks.CHERRY_FENCE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockNetherFence.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.CHERRY_DOOR, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockDoor.field_176522_N}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.CHERRY_FENCE_GATE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFenceGate.field_176465_b}).func_178441_a());
        ClientProxy.registerModel(FFDItems.CHERRY_SAPLING, "cherry_sapling");
        ClientProxy.registerModel(FFDItems.CHERRY_LEAVES, "cherry_leaves");
        ClientProxy.registerModel(FFDItems.PINK_PETALS, "pink_petals");
        ClientProxy.registerModels(new Item[]{FFDItems.FROGSPAWN, FFDItems.TADPOLE_BUCKET, FFDItems.OCHRE_FROGLIGHT, FFDItems.VERDANT_FROGLIGHT, FFDItems.PEARLESCENT_FROGLIGHT});
        ClientProxy.registerModels(new Item[]{FFDItems.SCULK, FFDItems.SCULK_SENSOR, FFDItems.CALIBRATED_SCULK_SENSOR, FFDItems.REINFORCED_DEEPSLATE, FFDItems.CHISELED_SOULSHALE, FFDItems.SCULK_CATALYST, FFDItems.SCULK_VEIN, FFDItems.SCULK_SHRIEKER, FFDItems.ECHO_SHARD, FFDItems.DISC_FRAGMENT_5});
        ClientProxy.registerModels(new Item[]{FFDItems.BRUSH, FFDItems.SUSPICIOUS_SAND, FFDItems.SUSPICIOUS_GRAVEL});
        ClientProxy.registerModels(FFDItems.POTTERY_SHERDS);
        ClientProxy.registerModels((Item[])FFDItems.VANILLA_SPAWN_EGGS);
        for (int metadata = 0; metadata <= 16; ++metadata) {
            ModelLoader.setCustomModelResourceLocation((Item)FFDItems.BUNDLE, (int)metadata, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:" + BundleClientEvents.modelName(metadata), "inventory"));
        }
        ClientProxy.registerModels(FFDArmorTrims.items());
        ClientProxy.registerModels(new Item[]{FFDItems.SNIFFER_EGG, FFDItems.TORCHFLOWER, FFDItems.TORCHFLOWER_SEEDS, FFDItems.PITCHER_PLANT, FFDItems.PITCHER_POD, FFDItems.DECORATED_POT});
        ClientProxy.registerStateMapper((Block)FFDBlocks.DECORATED_POT, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockDecoratedPot.FACING, BlockDecoratedPot.CRACKED, BlockDecoratedPot.WATERLOGGED}).func_178441_a());
        ModelLoader.setCustomModelResourceLocation((Item)FFDItems.RECOVERY_COMPASS, (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:recovery_compass", "inventory"));
        ClientProxy.registerSculkSensorModels(FFDBlocks.SCULK_SENSOR, FFDBlocks.CALIBRATED_SCULK_SENSOR);
        ClientProxy.registerStateMapper(FFDBlocks.SCULK_SHRIEKER, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockSculkShrieker.SHRIEKING, WaterloggedBlockApi.UNIVERSAL_WATERLOGGED}).func_178441_a());
        ClientProxy.registerSculkVeinModels();
        ClientProxy.registerStateMapper((Block)FFDBlocks.CHERRY_LEAVES, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLeaves.field_176237_a, BlockLeaves.field_176236_b, BlockAzaleaLeaves.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.CHERRY_SAPLING, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockCherrySapling.READY}).func_178441_a());
        ClientProxy.registerModels(new Item[]{FFDItems.MANGROVE_LOG, FFDItems.MANGROVE_WOOD, FFDItems.STRIPPED_MANGROVE_LOG, FFDItems.STRIPPED_MANGROVE_WOOD, FFDItems.MANGROVE_PLANKS, FFDItems.MANGROVE_STAIRS, FFDItems.MANGROVE_SLAB, FFDItems.MANGROVE_FENCE, FFDItems.MANGROVE_FENCE_GATE, FFDItems.MANGROVE_DOOR, FFDItems.MANGROVE_TRAPDOOR, FFDItems.MANGROVE_BUTTON, FFDItems.MANGROVE_PRESSURE_PLATE, FFDItems.MANGROVE_SIGN, FFDItems.MANGROVE_PROPAGULE, FFDItems.MANGROVE_LEAVES, FFDItems.MANGROVE_ROOTS, FFDItems.MUDDY_MANGROVE_ROOTS});
        ClientProxy.registerModels(new Item[]{FFDItems.MUD, FFDItems.PACKED_MUD, FFDItems.MUD_BRICKS, FFDItems.MUD_BRICK_SLAB, FFDItems.MUD_BRICK_STAIRS, FFDItems.MUD_BRICK_WALL});
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.MANGROVE_STAIRS, FFDBlocks.MANGROVE_SLAB, FFDBlocks.MANGROVE_DOUBLE_SLAB});
        ClientProxy.registerMirroredStateMapper((Block)FFDBlocks.MANGROVE_TRAPDOOR_WATERLOGGED, (Block)FFDBlocks.MANGROVE_TRAPDOOR);
        ClientProxy.registerStateMapper((Block)FFDBlocks.MANGROVE_FENCE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockNetherFence.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.MANGROVE_DOOR, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockDoor.field_176522_N}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.MANGROVE_FENCE_GATE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFenceGate.field_176465_b}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.MANGROVE_LEAVES, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLeaves.field_176237_a, BlockLeaves.field_176236_b, BlockAzaleaLeaves.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.MANGROVE_PROPAGULE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockMangrovePropagule.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.MANGROVE_ROOTS, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockMangroveRoots.WATERLOGGED}).func_178441_a());
        ClientProxy.registerModels(new Item[]{FFDItems.BAMBOO_BLOCK, FFDItems.STRIPPED_BAMBOO_BLOCK, FFDItems.BAMBOO_PLANKS, FFDItems.BAMBOO_MOSAIC, FFDItems.BAMBOO_STAIRS, FFDItems.BAMBOO_MOSAIC_STAIRS, FFDItems.BAMBOO_SLAB, FFDItems.BAMBOO_MOSAIC_SLAB, FFDItems.BAMBOO_FENCE, FFDItems.BAMBOO_FENCE_GATE, FFDItems.BAMBOO_DOOR, FFDItems.BAMBOO_TRAPDOOR, FFDItems.BAMBOO_BUTTON, FFDItems.BAMBOO_PRESSURE_PLATE, FFDItems.BAMBOO_SIGN});
        ClientProxy.registerModels(FFDItems.FUTURE_BOATS);
        ClientProxy.registerModel(FFDItems.CHISELED_BOOKSHELF, "chiseled_bookshelf");
        ClientProxy.registerModel(FFDItems.PIGLIN_HEAD, "piglin_head");
        ClientProxy.registerModels(FFDItems.HANGING_SIGNS);
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.BAMBOO_STAIRS, FFDBlocks.BAMBOO_SLAB, FFDBlocks.BAMBOO_DOUBLE_SLAB});
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.BAMBOO_MOSAIC_STAIRS, FFDBlocks.BAMBOO_MOSAIC_SLAB, FFDBlocks.BAMBOO_MOSAIC_DOUBLE_SLAB});
        ClientProxy.registerMirroredStateMapper((Block)FFDBlocks.BAMBOO_TRAPDOOR_WATERLOGGED, (Block)FFDBlocks.BAMBOO_TRAPDOOR);
        ClientProxy.registerStateMapper((Block)FFDBlocks.BAMBOO_FENCE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockNetherFence.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.BAMBOO_DOOR, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockDoor.field_176522_N}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.BAMBOO_FENCE_GATE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFenceGate.field_176465_b}).func_178441_a());
        ClientProxy.registerModel(FFDItems.FLOWERING_AZALEA_LEAVES, "flowering_azalea_leaves");
        ClientProxy.registerModel(FFDItems.SMALL_DRIPLEAF, "small_dripleaf");
        ClientProxy.registerModel(FFDItems.BIG_DRIPLEAF, "big_dripleaf");
        ClientProxy.registerStateMapper(FFDBlocks.HANGING_ROOTS, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockHangingRoots.WATERLOGGED}).func_178441_a());
        ClientProxy.registerModel(FFDItems.ROOTED_DIRT, "rooted_dirt");
        ClientProxy.registerModel(FFDItems.HANGING_ROOTS, "hanging_roots_item");
        ClientProxy.registerModel(FFDItems.SPORE_BLOSSOM, "spore_blossom");
        if (FFDItems.isGlowLichenEnabled()) {
            ModelLoader.setCustomModelResourceLocation((Item)FFDItems.GLOW_LICHEN, (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:glow_lichen_item", "inventory"));
            BlockGlowLichen[] metadata = FFDBlocks.GLOW_LICHEN_VARIANTS;
            int block2 = metadata.length;
            for (n = 0; n < block2; ++n) {
                BlockGlowLichen blockGlowLichen = metadata[n];
                ClientProxy.registerStateMapper(blockGlowLichen, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
            }
        }
        if (FFDEntities.isGlowSquidEnabled()) {
            ClientProxy.registerModel(FFDItems.GLOW_INK_SAC, "glow_ink_sac");
        }
        if (FFDItems.isGlowItemFrameEnabled()) {
            ClientProxy.registerModel(FFDItems.GLOW_ITEM_FRAME, "glow_item_frame");
        }
        if (FFDItems.isKelpEnabled()) {
            ClientProxy.registerModel(FFDItems.KELP, "kelp");
            ClientProxy.registerModel(FFDItems.DRIED_KELP, "dried_kelp");
            ClientProxy.registerModel(FFDItems.DRIED_KELP_BLOCK, "dried_kelp_block");
        }
        if (FFDItems.isSeagrassEnabled()) {
            ClientProxy.registerModel(FFDItems.SEAGRASS, "seagrass");
        }
        if (FFDItems.isSeaPickleEnabled()) {
            ClientProxy.registerModel(FFDItems.SEA_PICKLE, "sea_pickle");
        }
        if (FFDItems.isCoralEnabled()) {
            ClientProxy.registerModels(FFDItems.CORAL_BLOCK_ITEMS);
            ClientProxy.registerModels(FFDItems.DEAD_CORAL_BLOCK_ITEMS);
            ClientProxy.registerModels(FFDItems.CORAL_ITEMS);
            ClientProxy.registerModels(FFDItems.DEAD_CORAL_ITEMS);
            ClientProxy.registerModels(FFDItems.CORAL_FAN_ITEMS);
            ClientProxy.registerModels(FFDItems.DEAD_CORAL_FAN_ITEMS);
            for (BlockCoralPlant blockCoralPlant : FFDBlocks.CORALS) {
                ClientProxy.registerStateMapper(blockCoralPlant, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockCoralPlant.WATERLOGGED}).func_178441_a());
            }
            for (BlockCoralPlant blockCoralPlant : FFDBlocks.DEAD_CORALS) {
                ClientProxy.registerStateMapper(blockCoralPlant, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockCoralPlant.WATERLOGGED}).func_178441_a());
            }
            for (BlockCoralPlant blockCoralPlant : FFDBlocks.CORAL_FANS) {
                ClientProxy.registerStateMapper(blockCoralPlant, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockCoralPlant.WATERLOGGED}).func_178441_a());
            }
            for (BlockCoralPlant blockCoralPlant : FFDBlocks.DEAD_CORAL_FANS) {
                ClientProxy.registerStateMapper(blockCoralPlant, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockCoralPlant.WATERLOGGED}).func_178441_a());
            }
            for (Block block : FFDBlocks.CORAL_WALL_FANS) {
                ClientProxy.registerStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockCoralWallFan.WATERLOGGED}).func_178441_a());
            }
            Block[] metadata = FFDBlocks.DEAD_CORAL_WALL_FANS;
            int block2 = metadata.length;
            for (n = 0; n < block2; ++n) {
                Block block = metadata[n];
                ClientProxy.registerStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockCoralWallFan.WATERLOGGED}).func_178441_a());
            }
        }
        if (FFDItems.isBlueIceEnabled()) {
            ClientProxy.registerModel(FFDItems.BLUE_ICE, "blue_ice");
        }
        if (FFDItems.isStrippedWoodEnabled()) {
            ClientProxy.registerModels(FFDItems.WOOD_ITEMS);
            ClientProxy.registerModels(FFDItems.STRIPPED_LOG_ITEMS);
            ClientProxy.registerModels(FFDItems.STRIPPED_WOOD_ITEMS);
            ClientProxy.registerModels(FFDItems.OVERWORLD_TRAPDOOR_ITEMS);
            ClientProxy.registerModels(FFDItems.OVERWORLD_BUTTON_ITEMS);
            ClientProxy.registerModels(FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS);
            ClientProxy.registerMirroredStateMappers((Block[])FFDBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED, (Block[])FFDBlocks.OVERWORLD_TRAPDOORS);
            ClientProxy.registerMirroredStateMapper((Block)FFDBlocks.OVERWORLD_TRAPDOORS_WATERLOGGED[0], Blocks.field_150415_aT);
        }
        if (FFDItems.isPumpkinEnabled()) {
            ClientProxy.registerModel(FFDItems.PUMPKIN, "pumpkin");
        }
        if (FFDItems.isPrismarineDecorEnabled()) {
            ClientProxy.registerModels(FFDItems.PRISMARINE_STAIR_ITEMS);
            ClientProxy.registerModels(FFDItems.PRISMARINE_SLAB_ITEMS);
        }
        if (FFDItems.isConduitEnabled()) {
            ClientProxy.registerModel(FFDItems.NAUTILUS_SHELL, "nautilus_shell");
            ClientProxy.registerModel(FFDItems.HEART_OF_THE_SEA, "heart_of_the_sea");
            ClientProxy.registerModel(FFDItems.CONDUIT, "conduit");
            ClientProxy.registerStateMapper((Block)FFDBlocks.CONDUIT, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockConduit.WATERLOGGED}).func_178441_a());
        }
        if (FFDItems.isTridentEnabled()) {
            ClientProxy.registerModel(FFDItems.TRIDENT, "trident");
            ModelBakery.registerItemVariants((Item)FFDItems.TRIDENT, (ResourceLocation[])new ResourceLocation[]{new ResourceLocation("farmers_future_delight", "trident_in_hand"), new ResourceLocation("farmers_future_delight", "trident_throwing")});
        }
        if (FFDItems.isLocalCrossbowEnabled()) {
            ClientProxy.registerModel(FFDItems.CROSSBOW, "crossbow");
            ModelBakery.registerItemVariants((Item)FFDItems.CROSSBOW, (ResourceLocation[])new ResourceLocation[]{new ResourceLocation("farmers_future_delight", "crossbow_pulling_0"), new ResourceLocation("farmers_future_delight", "crossbow_pulling_1"), new ResourceLocation("farmers_future_delight", "crossbow_pulling_2"), new ResourceLocation("farmers_future_delight", "crossbow_arrow"), new ResourceLocation("farmers_future_delight", "crossbow_firework")});
        }
        if (FFDItems.isBlockRegistered(FFDBlocks.BUBBLE_COLUMN)) {
            ClientProxy.registerStateMapper(FFDBlocks.BUBBLE_COLUMN, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockBubbleColumn.DRAG}).func_178441_a());
        }
        if (FFDItems.isFishEnabled()) {
            ClientProxy.registerModel(FFDItems.COD_BUCKET, "cod_bucket");
            ClientProxy.registerModel(FFDItems.SALMON_BUCKET, "salmon_bucket");
            ClientProxy.registerModel(FFDItems.PUFFERFISH_BUCKET, "pufferfish_bucket");
            ClientProxy.registerModel(FFDItems.TROPICAL_FISH_BUCKET, "tropical_fish_bucket");
        }
        if (FFDItems.isTurtleEnabled()) {
            ClientProxy.registerModel(FFDItems.TURTLE_EGG, "turtle_egg");
            ClientProxy.registerModel(FFDItems.TURTLE_SCUTE, "turtle_scute");
            ClientProxy.registerModel(FFDItems.TURTLE_HELMET, "turtle_helmet");
        }
        if (FFDItems.isAxolotlEnabled()) {
            ClientProxy.registerModel(FFDItems.AXOLOTL_BUCKET, "axolotl_bucket");
        }
        if (FFDItems.isItemRegistered(FFDItems.GOAT_HORN)) {
            for (int instrument = 0; instrument < 8; ++instrument) {
                ModelLoader.setCustomModelResourceLocation((Item)FFDItems.GOAT_HORN, (int)instrument, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:goat_horn", "inventory"));
            }
            ModelBakery.registerItemVariants((Item)FFDItems.GOAT_HORN, (ResourceLocation[])new ResourceLocation[]{new ResourceLocation("farmers_future_delight", "goat_horn"), new ResourceLocation("farmers_future_delight", "tooting_goat_horn")});
        }
        if (FFDItems.isItemRegistered(FFDItems.PHANTOM_MEMBRANE)) {
            ModelLoader.setCustomModelResourceLocation((Item)FFDItems.PHANTOM_MEMBRANE, (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:phantom_membrane", "inventory"));
        }
        if (FFDItems.isOthersideEnabled()) {
            ClientProxy.registerModel(FFDItems.MUSIC_DISC_OTHERSIDE, "music_disc_otherside");
        }
        if (FFDItems.isAmethystEnabled()) {
            ClientProxy.registerModel(FFDItems.AMETHYST_BLOCK, "amethyst_block");
            ClientProxy.registerModel(FFDItems.BUDDING_AMETHYST, "budding_amethyst");
            ClientProxy.registerModel(FFDItems.SMALL_AMETHYST_BUD, "small_amethyst_bud");
            ClientProxy.registerModel(FFDItems.MEDIUM_AMETHYST_BUD, "medium_amethyst_bud");
            ClientProxy.registerModel(FFDItems.LARGE_AMETHYST_BUD, "large_amethyst_bud");
            ClientProxy.registerModel(FFDItems.AMETHYST_CLUSTER, "amethyst_cluster");
            ClientProxy.registerModel(FFDItems.CALCITE, "calcite");
            ClientProxy.registerModel(FFDItems.SMOOTH_BASALT, "smooth_basalt");
            ClientProxy.registerModel(FFDItems.TINTED_GLASS, "tinted_glass");
            ClientProxy.registerModel(FFDItems.AMETHYST_SHARD, "amethyst_shard");
            ClientProxy.registerStateMapper(FFDBlocks.SMALL_AMETHYST_BUD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockAmethystCluster.WATERLOGGED}).func_178441_a());
            ClientProxy.registerStateMapper(FFDBlocks.MEDIUM_AMETHYST_BUD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockAmethystCluster.WATERLOGGED}).func_178441_a());
            ClientProxy.registerStateMapper(FFDBlocks.LARGE_AMETHYST_BUD, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockAmethystCluster.WATERLOGGED}).func_178441_a());
            ClientProxy.registerStateMapper(FFDBlocks.AMETHYST_CLUSTER, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockAmethystCluster.WATERLOGGED}).func_178441_a());
        }
        if (FFDItems.isDripstoneEnabled()) {
            ClientProxy.registerModel(FFDItems.DRIPSTONE_BLOCK, "dripstone_block");
            ClientProxy.registerModel(FFDItems.POINTED_DRIPSTONE, "pointed_dripstone");
        }
        if (FFDItems.isIronChainEnabled()) {
            ClientProxy.registerModel(FFDItems.IRON_CHAIN, "iron_chain");
        }
        if (FFDItems.isLightEnabled()) {
            for (int level = 0; level <= 15; ++level) {
                String suffix = level < 10 ? "0" + level : Integer.toString(level);
                ModelLoader.setCustomModelResourceLocation((Item)FFDItems.LIGHT, (int)level, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:light_" + suffix, "inventory"));
            }
        }
        if (FFDItems.isCandleEnabled()) {
            ClientProxy.registerModels(FFDItems.CANDLE_ITEMS);
        }
        if (FFDItems.isPowderSnowEnabled()) {
            ClientProxy.registerModel(FFDItems.POWDER_SNOW, "powder_snow");
            ClientProxy.registerModel(FFDItems.POWDER_SNOW_BUCKET, "powder_snow_bucket");
        }
        if (FFDItems.isBlackstoneEnabled()) {
            ClientProxy.registerModel(FFDItems.BLACKSTONE, "blackstone");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE, "polished_blackstone");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_BRICKS, "polished_blackstone_bricks");
            ClientProxy.registerModel(FFDItems.CRACKED_POLISHED_BLACKSTONE_BRICKS, "cracked_polished_blackstone_bricks");
            ClientProxy.registerModel(FFDItems.CHISELED_POLISHED_BLACKSTONE, "chiseled_polished_blackstone");
            ClientProxy.registerModel(FFDItems.GILDED_BLACKSTONE, "gilded_blackstone");
            ClientProxy.registerModel(FFDItems.BLACKSTONE_STAIRS, "blackstone_stairs");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_STAIRS, "polished_blackstone_stairs");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_BRICK_STAIRS, "polished_blackstone_brick_stairs");
            ClientProxy.registerModel(FFDItems.BLACKSTONE_WALL, "blackstone_wall");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_WALL, "polished_blackstone_wall");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_BRICK_WALL, "polished_blackstone_brick_wall");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_BUTTON, "polished_blackstone_button");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_PRESSURE_PLATE, "polished_blackstone_pressure_plate");
            ClientProxy.registerModel(FFDItems.BLACKSTONE_SLAB, "blackstone_slab");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_SLAB, "polished_blackstone_slab");
            ClientProxy.registerModel(FFDItems.POLISHED_BLACKSTONE_BRICK_SLAB, "polished_blackstone_brick_slab");
        }
        ClientProxy.registerModel(FFDItems.BASALT, "basalt");
        ClientProxy.registerModel(FFDItems.POLISHED_BASALT, "polished_basalt");
        ClientProxy.registerModel(FFDItems.NETHER_GOLD_ORE, "nether_gold_ore");
        if (FFDItems.isQuartzBricksEnabled()) {
            ClientProxy.registerModel(FFDItems.QUARTZ_BRICKS, "quartz_bricks");
        }
        if (FFDItems.isCryingObsidianEnabled()) {
            ClientProxy.registerModel(FFDItems.CRYING_OBSIDIAN, "crying_obsidian");
        }
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.BLACKSTONE_STAIRS, FFDBlocks.POLISHED_BLACKSTONE_STAIRS, FFDBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS, FFDBlocks.BLACKSTONE_WALL, FFDBlocks.POLISHED_BLACKSTONE_WALL, FFDBlocks.POLISHED_BLACKSTONE_BRICK_WALL, FFDBlocks.BLACKSTONE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_BRICK_SLAB, FFDBlocks.BLACKSTONE_DOUBLE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB, FFDBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB});
        if (FFDItems.isDeepslateEnabled()) {
            ClientProxy.registerModel(FFDItems.DEEPSLATE, "deepslate");
            ClientProxy.registerModel(FFDItems.COBBLED_DEEPSLATE, "cobbled_deepslate");
            ClientProxy.registerModel(FFDItems.POLISHED_DEEPSLATE, "polished_deepslate");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_BRICKS, "deepslate_bricks");
            ClientProxy.registerModel(FFDItems.CRACKED_DEEPSLATE_BRICKS, "cracked_deepslate_bricks");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_TILES, "deepslate_tiles");
            ClientProxy.registerModel(FFDItems.CRACKED_DEEPSLATE_TILES, "cracked_deepslate_tiles");
            ClientProxy.registerModel(FFDItems.CHISELED_DEEPSLATE, "chiseled_deepslate");
            ClientProxy.registerModel(FFDItems.TUFF, "tuff");
            ClientProxy.registerModel(FFDItems.INFESTED_DEEPSLATE, "infested_deepslate");
            ClientProxy.registerModel(FFDItems.COBBLED_DEEPSLATE_STAIRS, "cobbled_deepslate_stairs");
            ClientProxy.registerModel(FFDItems.POLISHED_DEEPSLATE_STAIRS, "polished_deepslate_stairs");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_BRICK_STAIRS, "deepslate_brick_stairs");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_TILE_STAIRS, "deepslate_tile_stairs");
            ClientProxy.registerModel(FFDItems.COBBLED_DEEPSLATE_SLAB, "cobbled_deepslate_slab");
            ClientProxy.registerModel(FFDItems.POLISHED_DEEPSLATE_SLAB, "polished_deepslate_slab");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_BRICK_SLAB, "deepslate_brick_slab");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_TILE_SLAB, "deepslate_tile_slab");
            ClientProxy.registerModel(FFDItems.COBBLED_DEEPSLATE_WALL, "cobbled_deepslate_wall");
            ClientProxy.registerModel(FFDItems.POLISHED_DEEPSLATE_WALL, "polished_deepslate_wall");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_BRICK_WALL, "deepslate_brick_wall");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_TILE_WALL, "deepslate_tile_wall");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_COAL_ORE, "deepslate_coal_ore");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_IRON_ORE, "deepslate_iron_ore");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_GOLD_ORE, "deepslate_gold_ore");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_REDSTONE_ORE, "deepslate_redstone_ore");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_LAPIS_ORE, "deepslate_lapis_ore");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_DIAMOND_ORE, "deepslate_diamond_ore");
            ClientProxy.registerModel(FFDItems.DEEPSLATE_EMERALD_ORE, "deepslate_emerald_ore");
        }
        if (FFDItems.isRawOreEnabled()) {
            ClientProxy.registerRawOreModels(false);
        }
        ClientProxy.registerModel(FFDItems.COPPER_ORE, "copper_ore");
        if (FFDItems.isCopperEnabled()) {
            ClientProxy.registerRawOreModels(true);
            ClientProxy.registerModel(FFDItems.COPPER_INGOT, "copper_ingot");
        }
        ClientProxy.registerModels(FFDItems.COPPER_BLOCK_ITEMS);
        ClientProxy.registerModels(FFDItems.WAXED_COPPER_BLOCK_ITEMS);
        ClientProxy.registerModels(FFDItems.CUT_COPPER_ITEMS);
        ClientProxy.registerModels(FFDItems.WAXED_CUT_COPPER_ITEMS);
        ClientProxy.registerModels(FFDItems.CUT_COPPER_STAIR_ITEMS);
        ClientProxy.registerModels(FFDItems.WAXED_CUT_COPPER_STAIR_ITEMS);
        ClientProxy.registerModels(FFDItems.CUT_COPPER_SLAB_ITEMS);
        ClientProxy.registerModels(FFDItems.WAXED_CUT_COPPER_SLAB_ITEMS);
        ClientProxy.registerModels(FFDItems.LIGHTNING_ROD_ITEMS);
        ClientProxy.registerModels(FFDItems.WAXED_LIGHTNING_ROD_ITEMS);
        ClientProxy.registerMirroredStateMappers((Block[])FFDBlocks.LIGHTNING_RODS_WATERLOGGED, (Block[])FFDBlocks.LIGHTNING_RODS);
        ClientProxy.registerMirroredStateMappers((Block[])FFDBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED, (Block[])FFDBlocks.WAXED_LIGHTNING_RODS);
        ClientProxy.registerModel(FFDItems.SPYGLASS, "spyglass");
        if (FFDItems.isItemRegistered(FFDItems.SPYGLASS)) {
            ModelBakery.registerItemVariants((Item)FFDItems.SPYGLASS, (ResourceLocation[])new ResourceLocation[]{new ResourceLocation("farmers_future_delight", "spyglass_in_hand")});
        }
        if (FFDItems.isDeepslateEnabled()) {
            ClientProxy.registerModel(FFDItems.DEEPSLATE_COPPER_ORE, "deepslate_copper_ore");
        }
        if (FFDItems.isHoneyEnabled()) {
            ClientProxy.registerModel(FFDItems.HONEY_BOTTLE, "honey_bottle");
            ClientProxy.registerModel(FFDItems.HONEYCOMB, "honeycomb");
            ClientProxy.registerModel(FFDItems.HONEY_BLOCK, "honey_block");
            ClientProxy.registerModel(FFDItems.HONEYCOMB_BLOCK, "honeycomb_block");
            ClientProxy.registerModel(FFDItems.BEE_NEST, "bee_nest");
            ClientProxy.registerModel(FFDItems.BEEHIVE, "beehive");
        }
        if (FFDItems.isCrimsonEnabled()) {
            ClientProxy.registerModel(FFDItems.CRIMSON_NYLIUM, "crimson_nylium");
            ClientProxy.registerModel(FFDItems.CRIMSON_FUNGUS, "crimson_fungus");
            ClientProxy.registerModel(FFDItems.CRIMSON_ROOTS, "crimson_roots");
            ClientProxy.registerModel(FFDItems.WEEPING_VINES, "weeping_vines");
        }
        if (FFDItems.isWarpedEnabled()) {
            ClientProxy.registerModel(FFDItems.WARPED_NYLIUM, "warped_nylium");
            ClientProxy.registerModel(FFDItems.WARPED_FUNGUS, "warped_fungus");
            ClientProxy.registerModel(FFDItems.WARPED_ROOTS, "warped_roots");
            ClientProxy.registerModel(FFDItems.NETHER_SPROUTS, "nether_sprouts");
            ClientProxy.registerModel(FFDItems.TWISTING_VINES, "twisting_vines");
        }
        if (FFDItems.isCrimsonWoodEnabled()) {
            ClientProxy.registerModel(FFDItems.CRIMSON_STEM, "crimson_stem");
            ClientProxy.registerModel(FFDItems.STRIPPED_CRIMSON_STEM, "stripped_crimson_stem");
            ClientProxy.registerModel(FFDItems.CRIMSON_HYPHAE, "crimson_hyphae");
            ClientProxy.registerModel(FFDItems.STRIPPED_CRIMSON_HYPHAE, "stripped_crimson_hyphae");
            ClientProxy.registerModel(FFDItems.CRIMSON_PLANKS, "crimson_planks");
            ClientProxy.registerModel(FFDItems.CRIMSON_STAIRS, "crimson_stairs");
            ClientProxy.registerModel(FFDItems.CRIMSON_SLAB, "crimson_slab");
            ClientProxy.registerModel(FFDItems.CRIMSON_FENCE, "crimson_fence");
            ClientProxy.registerModel(FFDItems.CRIMSON_FENCE_GATE, "crimson_fence_gate");
            ClientProxy.registerModel(FFDItems.CRIMSON_DOOR, "crimson_door");
            ClientProxy.registerModel(FFDItems.CRIMSON_TRAPDOOR, "crimson_trapdoor");
            ClientProxy.registerMirroredStateMapper((Block)FFDBlocks.CRIMSON_TRAPDOOR_WATERLOGGED, (Block)FFDBlocks.CRIMSON_TRAPDOOR);
            ClientProxy.registerModel(FFDItems.CRIMSON_BUTTON, "crimson_button");
            ClientProxy.registerModel(FFDItems.CRIMSON_PRESSURE_PLATE, "crimson_pressure_plate");
            ClientProxy.registerStateMapper((Block)FFDBlocks.CRIMSON_FENCE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockNetherFence.WATERLOGGED}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.CRIMSON_DOOR, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockDoor.field_176522_N}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.CRIMSON_FENCE_GATE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFenceGate.field_176465_b}).func_178441_a());
        }
        if (FFDItems.isWarpedWoodEnabled()) {
            ClientProxy.registerModel(FFDItems.WARPED_STEM, "warped_stem");
            ClientProxy.registerModel(FFDItems.STRIPPED_WARPED_STEM, "stripped_warped_stem");
            ClientProxy.registerModel(FFDItems.WARPED_HYPHAE, "warped_hyphae");
            ClientProxy.registerModel(FFDItems.STRIPPED_WARPED_HYPHAE, "stripped_warped_hyphae");
            ClientProxy.registerModel(FFDItems.WARPED_WART_BLOCK, "warped_wart_block");
            ClientProxy.registerModel(FFDItems.WARPED_PLANKS, "warped_planks");
            ClientProxy.registerModel(FFDItems.WARPED_STAIRS, "warped_stairs");
            ClientProxy.registerModel(FFDItems.WARPED_SLAB, "warped_slab");
            ClientProxy.registerModel(FFDItems.WARPED_FENCE, "warped_fence");
            ClientProxy.registerModel(FFDItems.WARPED_FENCE_GATE, "warped_fence_gate");
            ClientProxy.registerModel(FFDItems.WARPED_DOOR, "warped_door");
            ClientProxy.registerModel(FFDItems.WARPED_TRAPDOOR, "warped_trapdoor");
            ClientProxy.registerMirroredStateMapper((Block)FFDBlocks.WARPED_TRAPDOOR_WATERLOGGED, (Block)FFDBlocks.WARPED_TRAPDOOR);
            ClientProxy.registerModel(FFDItems.WARPED_BUTTON, "warped_button");
            ClientProxy.registerModel(FFDItems.WARPED_PRESSURE_PLATE, "warped_pressure_plate");
            ClientProxy.registerStateMapper((Block)FFDBlocks.WARPED_FENCE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockNetherFence.WATERLOGGED}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.WARPED_DOOR, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockDoor.field_176522_N}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.WARPED_FENCE_GATE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFenceGate.field_176465_b}).func_178441_a());
        }
        if (FFDItems.isCrimsonWoodEnabled() || FFDItems.isWarpedWoodEnabled()) {
            ClientProxy.registerModel(FFDItems.SHROOMLIGHT, "shroomlight");
        }
        ClientProxy.registerStateMapper((Block)FFDBlocks.AZALEA_LEAVES, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLeaves.field_176237_a, BlockLeaves.field_176236_b, BlockAzaleaLeaves.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.FLOWERING_AZALEA_LEAVES, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLeaves.field_176237_a, BlockLeaves.field_176236_b, BlockAzaleaLeaves.WATERLOGGED}).func_178441_a());
        if (FFDItems.isKelpEnabled()) {
            ClientProxy.registerStateMapper((Block)FFDBlocks.KELP, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockKelp.AGE}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.KELP_YOUNG, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockKelpYoung.AGE}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.KELP_PLANT, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
        }
        if (FFDItems.isSeagrassEnabled()) {
            ClientProxy.registerStateMapper((Block)FFDBlocks.SEAGRASS, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
            ClientProxy.registerStateMapper((Block)FFDBlocks.TALL_SEAGRASS, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
        }
        if (FFDItems.isSeaPickleEnabled()) {
            ClientProxy.registerStateMapper((Block)FFDBlocks.SEA_PICKLE, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
        }
        ClientProxy.registerStateMapper(FFDBlocks.SMALL_DRIPLEAF, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockSmallDripleaf.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.BIG_DRIPLEAF_STEM, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b, BlockBigDripleafStem.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.BIG_DRIPLEAF, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.BIG_DRIPLEAF_WATERLOGGED, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLiquid.field_176367_b}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.IRON_CHAIN, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockIronChain.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.LANTERN, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockLantern.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.COBBLED_DEEPSLATE_WALL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFutureWall.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.POLISHED_DEEPSLATE_WALL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFutureWall.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.DEEPSLATE_BRICK_WALL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFutureWall.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper((Block)FFDBlocks.DEEPSLATE_TILE_WALL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFutureWall.WATERLOGGED}).func_178441_a());
        ClientProxy.registerStateMapper(FFDBlocks.MUD_BRICK_WALL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockModernWall.WATERLOGGED}).func_178441_a());
        for (BlockCandle blockCandle : FFDBlocks.CANDLES) {
            ClientProxy.registerStateMapper(blockCandle, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockCandle.WATERLOGGED}).func_178441_a());
        }
        ClientProxy.registerWaterloggedShapeMappers((Block[])FFDBlocks.PRISMARINE_STAIRS);
        ClientProxy.registerWaterloggedShapeMappers((Block[])FFDBlocks.PRISMARINE_SLABS);
        ClientProxy.registerWaterloggedShapeMappers((Block[])FFDBlocks.PRISMARINE_DOUBLE_SLABS);
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.COBBLED_DEEPSLATE_STAIRS, FFDBlocks.MUD_BRICK_STAIRS, FFDBlocks.POLISHED_DEEPSLATE_STAIRS, FFDBlocks.DEEPSLATE_BRICK_STAIRS, FFDBlocks.DEEPSLATE_TILE_STAIRS});
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.CRIMSON_STAIRS, FFDBlocks.WARPED_STAIRS});
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.COBBLED_DEEPSLATE_SLAB, FFDBlocks.MUD_BRICK_SLAB, FFDBlocks.POLISHED_DEEPSLATE_SLAB, FFDBlocks.DEEPSLATE_BRICK_SLAB, FFDBlocks.DEEPSLATE_TILE_SLAB, FFDBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB, FFDBlocks.MUD_BRICK_DOUBLE_SLAB, FFDBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB, FFDBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB, FFDBlocks.DEEPSLATE_TILE_DOUBLE_SLAB});
        ClientProxy.registerWaterloggedShapeMappersArrays(new Block[][]{FFDBlocks.CUT_COPPER_STAIRS, FFDBlocks.WAXED_CUT_COPPER_STAIRS});
        ClientProxy.registerWaterloggedShapeMappersArrays(new Block[][]{FFDBlocks.CUT_COPPER_SLABS, FFDBlocks.WAXED_CUT_COPPER_SLABS, FFDBlocks.CUT_COPPER_DOUBLE_SLABS, FFDBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS});
        ClientProxy.registerWaterloggedShapeMappers(new Block[]{FFDBlocks.CRIMSON_SLAB, FFDBlocks.CRIMSON_DOUBLE_SLAB, FFDBlocks.WARPED_SLAB, FFDBlocks.WARPED_DOUBLE_SLAB});
        ClientProxy.registerCustomRawOreModels();
        ClientProxy.registerModels(FFDItems.STONE_DECOR_ITEMS);
        ClientProxy.registerModel(FFDItems.CHISELED_NETHER_BRICKS, "chiseled_nether_bricks");
        ClientProxy.registerModel(FFDItems.CRACKED_NETHER_BRICKS, "cracked_nether_bricks");
        ClientProxy.registerModel(FFDItems.MUSIC_DISC_PIGSTEP, "music_disc_pigstep");
        ClientProxy.registerModel(FFDItems.MUSIC_DISC_5, "music_disc_5");
        ClientProxy.registerModel(FFDItems.MUSIC_DISC_RELIC, "music_disc_relic");
        ClientProxy.registerModel(FFDItems.TARGET, "target");
        ClientProxy.registerModel(FFDItems.LODESTONE, "lodestone");
        ClientProxy.registerModel(FFDItems.RESPAWN_ANCHOR, "respawn_anchor");
        ClientProxy.registerModels(FFDItems.WOOD_SIGN_ITEMS);
        ClientProxy.registerModel(FFDItems.CRIMSON_SIGN, "crimson_sign");
        ClientProxy.registerModel(FFDItems.WARPED_SIGN, "warped_sign");
        ClientProxy.registerWaterloggedShapeMappers(FFDStoneDecor.blocks().toArray(new Block[0]));
        ClientProxy.registerCustomStrippedWoodModels();
        FFDDeepslateOreCompatClient.registerModels();
    }

    private static void registerModel(Item item, String name) {
        if (!FFDItems.isItemRegistered(item)) {
            return;
        }
        ModelLoader.setCustomModelResourceLocation((Item)item, (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:" + name, "inventory"));
    }

    private static void registerModels(Item[] items) {
        for (Item item : items) {
            ClientProxy.registerModel(item, item.getRegistryName().func_110623_a());
        }
    }

    private static void registerRawOreModels(boolean copperOnly) {
        for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
            if (FFDRawOres.isCopper(FFDRawOres.NAMES[i]) != copperOnly) continue;
            if (FFDItems.isItemRegistered(FFDItems.RAW_ORE_ITEMS[i])) {
                ClientProxy.registerModel(FFDItems.RAW_ORE_ITEMS[i], FFDItems.RAW_ORE_ITEMS[i].getRegistryName().func_110623_a());
            }
            if (!FFDItems.isItemRegistered(FFDItems.RAW_ORE_BLOCK_ITEMS[i])) continue;
            ClientProxy.registerModel(FFDItems.RAW_ORE_BLOCK_ITEMS[i], FFDItems.RAW_ORE_BLOCK_ITEMS[i].getRegistryName().func_110623_a());
        }
    }

    private static void registerCustomRawOreModels() {
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (!entry.isRegistered() || !entry.isBlockRegistered()) continue;
            ModelLoader.setCustomModelResourceLocation((Item)entry.item(), (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:custom_raw_ore_item/" + entry.material(), "inventory"));
            ModelLoader.setCustomModelResourceLocation((Item)entry.blockItem(), (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:custom_raw_ore_block/" + entry.material(), "inventory"));
            ModelLoader.setCustomStateMapper((Block)entry.block(), block -> {
                HashMap<IBlockState, ModelResourceLocation> models = new HashMap<IBlockState, ModelResourceLocation>();
                ModelResourceLocation location = new ModelResourceLocation("farmers_future_delight:custom_raw_ore_block/" + entry.material(), "normal");
                for (IBlockState state : block.func_176194_O().func_177619_a()) {
                    models.put(state, location);
                }
                return models;
            });
        }
    }

    private static void registerCustomStrippedWoodModels() {
        if (!FFDItems.isStrippedWoodEnabled()) {
            return;
        }
        for (FFDCustomStrippedWoods.Entry entry : FFDCustomStrippedWoods.entries()) {
            if (!entry.isEnabled()) continue;
            if (entry.logItem() != null && entry.isLogRegistered()) {
                ModelLoader.setCustomModelResourceLocation((Item)entry.logItem(), (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:custom_stripped_wood_log/" + entry.material(), "inventory"));
                ClientProxy.registerCustomStrippedWoodStateMapper(entry.logBlock(), "custom_stripped_wood_log/" + entry.material());
            }
            if (entry.woodItem() == null || !entry.isWoodRegistered()) continue;
            ModelLoader.setCustomModelResourceLocation((Item)entry.woodItem(), (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:custom_stripped_wood_wood/" + entry.material(), "inventory"));
            ClientProxy.registerCustomStrippedWoodStateMapper(entry.woodBlock(), "custom_stripped_wood_wood/" + entry.material());
        }
    }

    private static void registerCustomStrippedWoodStateMapper(Block block, String modelPath) {
        if (!FFDItems.isBlockRegistered(block)) {
            return;
        }
        ModelLoader.setCustomStateMapper((Block)block, source -> {
            HashMap<IBlockState, ModelResourceLocation> models = new HashMap<IBlockState, ModelResourceLocation>();
            for (IBlockState state : source.func_176194_O().func_177619_a()) {
                String variant = "axis=" + ((EnumFacing.Axis)state.func_177229_b((IProperty)BlockRotatedPillar.field_176298_M)).func_176610_l();
                models.put(state, new ModelResourceLocation("farmers_future_delight:" + modelPath, variant));
            }
            return models;
        });
    }

    private static void registerStateMapper(Block block, IStateMapper mapper) {
        if (FFDItems.isBlockRegistered(block)) {
            ModelLoader.setCustomStateMapper((Block)block, (IStateMapper)mapper);
        }
    }

    private static void registerMirroredStateMapper(Block source, Block target) {
        if (!FFDItems.isBlockRegistered(source) || !FFDItems.isBlockRegistered(target)) {
            return;
        }
        StateMap mapper = new StateMap.Builder().func_178441_a();
        Map targetModels = mapper.func_178130_a(target);
        ModelLoader.setCustomStateMapper((Block)source, block -> {
            HashMap<IBlockState, ModelResourceLocation> models = new HashMap<IBlockState, ModelResourceLocation>();
            for (IBlockState state : block.func_176194_O().func_177619_a()) {
                IBlockState targetState = target.func_176203_a(block.func_176201_c(state));
                ModelResourceLocation location = (ModelResourceLocation)targetModels.get(targetState);
                if (location == null) continue;
                models.put(state, location);
            }
            return models;
        });
    }

    private static void registerMirroredStateMappers(Block[] sources, Block[] targets) {
        int count = Math.min(sources.length, targets.length);
        for (int index = 0; index < count; ++index) {
            ClientProxy.registerMirroredStateMapper(sources[index], targets[index]);
        }
    }

    private static void registerSculkSensorModels(BlockSculkSensor ... sensors) {
        for (BlockSculkSensor sensor : sensors) {
            ClientProxy.registerStateMapper(sensor, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{WaterloggedBlockApi.UNIVERSAL_WATERLOGGED}).func_178441_a());
        }
    }

    private static void registerSculkVeinModels() {
        for (BlockSculkVein vein : FFDBlocks.SCULK_VEINS) {
            ClientProxy.registerStateMapper(vein, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{WaterloggedBlockApi.UNIVERSAL_WATERLOGGED}).func_178441_a());
        }
    }

    private static void registerWaterloggedShapeMappers(Block ... blocks) {
        for (Block block : blocks) {
            if (block instanceof BlockFutureStairs) {
                ClientProxy.registerStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFutureStairs.WATERLOGGED}).func_178441_a());
                continue;
            }
            if (block instanceof BlockFutureSlab) {
                ClientProxy.registerStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockFutureSlab.WATERLOGGED}).func_178441_a());
                continue;
            }
            if (block instanceof BlockNetherSlab) {
                ClientProxy.registerStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockNetherSlab.WATERLOGGED}).func_178441_a());
                continue;
            }
            if (!(block instanceof BlockModernWall)) continue;
            ClientProxy.registerStateMapper(block, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[]{BlockModernWall.WATERLOGGED}).func_178441_a());
        }
    }

    private static void registerWaterloggedShapeMappersArrays(Block[] ... groups) {
        for (Block[] group : groups) {
            ClientProxy.registerWaterloggedShapeMappers(group);
        }
    }

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        ModernWaterRendering.installResourcePack(event.getSourceFile());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)CustomRawOreModelLoader.INSTANCE);
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)CustomDeepslateOreModelLoader.INSTANCE);
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)CustomStrippedWoodModelLoader.INSTANCE);
        RenderingRegistry.registerEntityRenderingHandler(EntitySquid.class, RenderAgeableSquid::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGlowSquid.class, RenderGlowSquid::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityBat.class, RenderCaveBat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityVex.class, RenderModernVex::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTurtle.class, RenderTurtle::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityAxolotl.class, RenderAxolotl::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGoat.class, RenderGoat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFrog.class, RenderFrog::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTadpole.class, RenderTadpole::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityWarden.class, RenderWarden::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySniffer.class, RenderSniffer::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCamel.class, RenderCamel::new);
        if (FFDEntities.isLocalAllayEnabled()) {
            RenderingRegistry.registerEntityRenderingHandler(EntityAllay.class, RenderAllay::new);
        }
        RenderingRegistry.registerEntityRenderingHandler(EntityCat.class, RenderCat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFox.class, RenderFox::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFutureBoat.class, RenderFutureBoat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityChestBoat.class, RenderFutureBoat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPiglin.class, RenderPiglin::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPiglinBrute.class, RenderPiglin::new);
        if (FFDPiglinEvents.modernZombified()) {
            RenderingRegistry.registerEntityRenderingHandler(EntityPigZombie.class, RenderPiglin::new);
        }
        RenderingRegistry.registerEntityRenderingHandler(EntityStrider.class, RenderStrider::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHoglin.class, manager -> new RenderHoglin(manager));
        RenderingRegistry.registerEntityRenderingHandler(EntityZoglin.class, manager -> new RenderHoglin(manager));
        RenderingRegistry.registerEntityRenderingHandler(EntityPanda.class, RenderPanda::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPillager.class, RenderPillager::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityRavager.class, RenderRavager::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityWanderingTrader.class, RenderWanderingTrader::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTraderLlama.class, RenderTraderLlama::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityBee.class, RenderBee::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPhantom.class, RenderPhantom::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGlowItemFrame.class, manager -> new RenderGlowItemFrame(manager));
        RenderingRegistry.registerEntityRenderingHandler(EntityCod.class, RenderCod::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySalmon.class, RenderSalmon::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPufferfish.class, RenderPufferfish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTropicalFish.class, RenderTropicalFish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDolphin.class, RenderDolphin::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDrowned.class, RenderDrowned::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTrident.class, RenderTrident::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCrossbowArrow.class, RenderCrossbowArrow::new);
        FFDItems.TRIDENT.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderTridentItem());
        FFDItems.DECORATED_POT.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderDecoratedPot.ItemRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityDecoratedPot.class, (TileEntitySpecialRenderer)new RenderDecoratedPot());
        FFDItems.PIGLIN_HEAD.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderPiglinHead.ItemRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityPiglinHead.class, (TileEntitySpecialRenderer)new RenderPiglinHead());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityHangingSign.class, (TileEntitySpecialRenderer)new RenderSign());
        if (FFDItems.isSignTextEnabled()) {
            ClientRegistry.bindTileEntitySpecialRenderer(TileEntitySign.class, (TileEntitySpecialRenderer)new RenderSign());
        }
    }

    @Override
    public void init() {
        FFDLodestoneNeedle.install(FFDItems.isBlockRegistered(FFDBlocks.LODESTONE));
        FFDCreativeInventory.refreshTabSnapshot();
        FFDModernMenus.install();
        FFDFriendsMenu.install();
        AquaAcrobaticsWaterCompat.registerBiomeColors();
        if (FFDItems.isItemRegistered(FFDItems.CONDUIT)) {
            ClientRegistry.bindTileEntitySpecialRenderer(TileEntityConduit.class, (TileEntitySpecialRenderer)new RenderConduit());
            FFDItems.CONDUIT.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderConduitItem());
        }
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityCampfire.class, (TileEntitySpecialRenderer)new RenderCampfireContents());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityBrushable.class, (TileEntitySpecialRenderer)new RenderBrushableContents());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityBell.class, (TileEntitySpecialRenderer)new RenderBell());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityLectern.class, (TileEntitySpecialRenderer)new RenderLecternBook());
        if (FFDItems.isItemRegistered(FFDItems.TRIDENT)) {
            for (RenderPlayer renderer : Minecraft.func_71410_x().func_175598_ae().getSkinMap().values()) {
                renderer.func_177094_a((LayerRenderer)new LayerRiptide(renderer));
            }
        }
    }

    @Override
    public void handleVillagerState(int dimension, int entityId, NBTTagCompound state) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world == null || world.field_73011_w.getDimension() != dimension) {
                return;
            }
            Entity entity = world.func_73045_a(entityId);
            if (entity != null && entity.getClass() == EntityVillager.class) {
                FFDVillagerTypes.receiveClientState((EntityVillager)entity, state);
            } else if (entity != null && entity.getClass() == EntityZombieVillager.class) {
                FFDZombieVillagerState.receiveClientState((EntityZombieVillager)entity, state);
            }
        });
    }

    @Override
    public void handleMapDecorations(String mapName, NBTTagCompound decorations) {
        Minecraft.func_71410_x().func_152344_a(() -> FFDMapDecorationRenderer.receive(mapName, decorations));
    }

    @Override
    public void spawnGlowParticle(EntityGlowSquid squid) {
        double x = squid.field_70165_t + (squid.func_70681_au().nextDouble() * 2.0 - 1.0) * 0.6 * (double)squid.field_70130_N;
        double y = squid.field_70163_u + squid.func_70681_au().nextDouble() * (double)squid.field_70131_O;
        double z = squid.field_70161_v + (squid.func_70681_au().nextDouble() * 2.0 - 1.0) * 0.6 * (double)squid.field_70130_N;
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleGlowSquid.ambient(squid.field_70170_p, x, y, z));
    }

    @Override
    public void spawnSoulParticle(EntityLivingBase entity) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleSoul(entity));
    }

    @Override
    public void spawnGlowInkParticles(EntityGlowSquid squid) {
        this.spawnInkParticles(squid, true);
    }

    @Override
    public void spawnSquidInkParticles(EntitySquid squid) {
        this.spawnInkParticles(squid, false);
    }

    private void spawnInkParticles(EntitySquid squid, boolean glow) {
        float pitch = squid.field_70862_e * ((float)Math.PI / 180);
        float yaw = -squid.field_70760_ar * ((float)Math.PI / 180);
        Vec3d originOffset = new Vec3d(0.0, -1.0, 0.0).func_178789_a(pitch).func_178785_b(yaw);
        Vec3d origin = originOffset.func_72441_c(squid.field_70165_t, squid.field_70163_u + 0.5, squid.field_70161_v);
        for (int i = 0; i < 30; ++i) {
            Vec3d direction = new Vec3d((double)(squid.func_70681_au().nextFloat() * 0.6f - 0.3f), -1.0, (double)(squid.func_70681_au().nextFloat() * 0.6f - 0.3f)).func_178789_a(pitch).func_178785_b(yaw);
            double scale = (squid.func_70631_g_() ? 0.1 : 0.3) + (double)squid.func_70681_au().nextFloat() * 2.0;
            direction = direction.func_186678_a(scale * 0.1);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)(glow ? ParticleGlowSquid.ink(squid.field_70170_p, origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, direction.field_72450_a, direction.field_72448_b, direction.field_72449_c) : ParticleGlowSquid.normalInk(squid.field_70170_p, origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, direction.field_72450_a, direction.field_72448_b, direction.field_72449_c)));
        }
    }

    @Override
    public void spawnSporeBlossomParticle(World world, double x, double y, double z, boolean ambient) {
        Minecraft minecraft = Minecraft.func_71410_x();
        int particleSetting = minecraft.field_71474_y.field_74362_aa;
        if (particleSetting == 2 || particleSetting == 1 && world.field_73012_v.nextInt(3) == 0) {
            return;
        }
        ParticleSporeBlossom particle = ParticleSporeBlossom.create(world, x, y, z, ambient);
        if (particle != null) {
            minecraft.field_71452_i.func_78873_a((Particle)particle);
        }
    }

    @Override
    public void spawnHoneyDripParticle(World world, double x, double y, double z) {
        if (!ClientProxy.shouldSpawnBeeParticle(world, x, y, z)) {
            return;
        }
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleHoneyDrip.create(world, x, y, z));
    }

    @Override
    public void spawnFallingNectarParticle(World world, double x, double y, double z) {
        if (!ClientProxy.shouldSpawnBeeParticle(world, x, y, z)) {
            return;
        }
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleFallingNectar.create(world, x, y, z));
    }

    public static boolean shouldSpawnBeeParticle(World world, double x, double y, double z) {
        Minecraft minecraft = Minecraft.func_71410_x();
        int particleSetting = minecraft.field_71474_y.field_74362_aa;
        return particleSetting != 2 && (particleSetting != 1 || world.field_73012_v.nextInt(3) != 0) && minecraft.func_175606_aa() != null && minecraft.func_175606_aa().func_70092_e(x, y, z) <= 1024.0;
    }

    @Override
    public void spawnDripstoneParticle(World world, double x, double y, double z, boolean lava) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleDripstone.create(world, x, y, z, lava));
    }

    @Override
    public void spawnReversePortalParticle(World world, double x, double y, double z, double speed) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71441_e == world && minecraft.field_71452_i != null && minecraft.field_71474_y.field_74362_aa < 2) {
            minecraft.field_71452_i.func_78873_a((Particle)new ParticleReversePortal(world, x, y, z, speed));
        }
    }

    @Override
    public void spawnCryingObsidianParticle(World world, double x, double y, double z) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleCryingObsidian.create(world, x, y, z));
    }

    @Override
    public void spawnSmallFlameParticle(World world, double x, double y, double z) {
        Minecraft minecraft = Minecraft.func_71410_x();
        int particleSetting = minecraft.field_71474_y.field_74362_aa;
        if (particleSetting == 2 || particleSetting == 1 && world.field_73012_v.nextInt(3) == 0 || minecraft.func_175606_aa() == null || minecraft.func_175606_aa().func_70092_e(x, y, z) > 1024.0) {
            return;
        }
        minecraft.field_71452_i.func_78873_a((Particle)ParticleSmallFlame.create(world, x, y, z));
    }

    @Override
    public void spawnSoulFlameParticle(World world, double x, double y, double z) {
        Minecraft minecraft = Minecraft.func_71410_x();
        int setting = minecraft.field_71474_y.field_74362_aa;
        if (setting == 2 || setting == 1 && world.field_73012_v.nextInt(3) == 0 || minecraft.func_175606_aa() == null || minecraft.func_175606_aa().func_70092_e(x, y, z) > 1024.0) {
            return;
        }
        minecraft.field_71452_i.func_78873_a((Particle)ParticleSoulFlame.create(world, x, y, z));
    }

    @Override
    public void spawnCampfireSmoke(World world, double x, double y, double z, boolean signalFire) {
        Minecraft minecraft = Minecraft.func_71410_x();
        int particleSetting = minecraft.field_71474_y.field_74362_aa;
        if (particleSetting == 2 || particleSetting == 1 && world.field_73012_v.nextInt(3) != 0 || minecraft.func_175606_aa() == null || minecraft.func_175606_aa().func_70092_e(x, y, z) > 4096.0) {
            return;
        }
        minecraft.field_71452_i.func_78873_a((Particle)ParticleCampfireSmoke.create(world, x, y, z, signalFire));
    }

    @Override
    public void spawnConduitParticle(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)ParticleConduit.create(world, x, y, z, motionX, motionY, motionZ));
    }

    @Override
    public void spawnBubbleColumnParticle(World world, double x, double y, double z, double motionX, double motionY, double motionZ, boolean dragDown) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a(dragDown ? ParticleCurrentDown.create(world, x, y, z) : ParticleBubbleColumnUp.create(world, x, y, z, motionX, motionY, motionZ));
    }

    @Override
    public void handleDripstoneParticle(double x, double y, double z, boolean lava) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world != null) {
                this.spawnDripstoneParticle((World)world, x, y, z, lava);
            }
        });
    }

    @Override
    public void handleVibration(int dimension, Vec3d origin, BlockPos target, int ticks) {
        Minecraft client = Minecraft.func_71410_x();
        client.func_152344_a(() -> {
            if (client.field_71441_e != null && client.field_71441_e.field_73011_w.getDimension() == dimension) {
                client.field_71452_i.func_78873_a((Particle)new ParticleVibration((World)client.field_71441_e, origin, FFDVibrations.center(target), ticks));
            }
        });
    }

    @Override
    public void handleSculkParticles(int dimension, BlockPos pos, int effect) {
        Minecraft client = Minecraft.func_71410_x();
        client.func_152344_a(() -> {
            if (client.field_71441_e != null && client.field_71441_e.field_73011_w.getDimension() == dimension) {
                ParticleSculk.spawn(client, pos, effect);
            }
        });
    }

    @Override
    public void handleSonicBoom(int dimension, Vec3d start, Vec3d direction) {
        Minecraft client = Minecraft.func_71410_x();
        client.func_152344_a(() -> {
            if (client.field_71441_e != null && client.field_71441_e.field_73011_w.getDimension() == dimension) {
                ParticleSculk.spawnSonicBoom(client, start, direction);
            }
        });
    }

    @Override
    public void handleVerticalBiomes(int dimension, int chunkX, int chunkZ, FFDVerticalBiomeData biomes) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world != null && world.field_73011_w.getDimension() == dimension) {
                FFDVerticalBiomeManager.receiveClientData((World)world, chunkX, chunkZ, biomes);
            }
        });
    }

    @Override
    public void handleRiptideState(int entityId, int ticks) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world == null) {
                return;
            }
            Entity entity = world.func_73045_a(entityId);
            if (entity instanceof EntityPlayer) {
                FFDRiptide.setClientTicks((EntityPlayer)entity, ticks);
            }
        });
    }

    @Override
    public void handleLastDeathLocation(int dimension, BlockPos pos) {
        Minecraft client = Minecraft.func_71410_x();
        client.func_152344_a(() -> {
            if (client.field_71439_g != null) {
                FFDLastDeathLocation.set((EntityPlayer)client.field_71439_g, dimension, pos);
            }
        });
    }

    @Override
    public void handleImmediateRespawnRule(boolean enabled) {
        Minecraft.func_71410_x().func_152344_a(() -> FFDClientGameRules.setImmediateRespawn(enabled));
    }

    @Override
    public void handleRavagerRoar(EntityRavager ravager) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            Minecraft minecraft = Minecraft.func_71410_x();
            EntityPlayerSP player = minecraft.field_71439_g;
            if (player != null && !player.field_70128_L && player.field_70170_p == ravager.field_70170_p && ravager.func_174813_aQ().func_186662_g(4.0).func_72326_a(player.func_174813_aQ())) {
                ravager.applyClientRoarKnockback((Entity)player);
            }
        });
    }

    @Override
    public void handleDrownedConverting(int dimension, int entityId, boolean converting) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world == null || world.field_73011_w.getDimension() != dimension) {
                return;
            }
            Entity entity = world.func_73045_a(entityId);
            if (entity instanceof EntityLivingBase) {
                entity.getEntityData().func_74757_a("farmers_future_delight.drownedConverting", converting);
            }
        });
    }

    @Override
    public void handleMooshroomState(int dimension, int entityId, boolean brown) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world == null || world.field_73011_w.getDimension() != dimension) {
                return;
            }
            Entity entity = world.func_73045_a(entityId);
            if (entity instanceof EntityMooshroom) {
                FFDMooshroomData.setBrown((EntityMooshroom)entity, brown);
            }
        });
    }

    @Override
    public boolean isRedstoneDot(BlockPos pos) {
        WorldClient world = Minecraft.func_71410_x().field_71441_e;
        return world != null && FFDRedstoneWire.isDot((World)world, pos);
    }

    @Override
    public void handleRedstoneDots(int dimension, int chunkX, int chunkZ, long[] positions) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world != null && world.field_73011_w.getDimension() == dimension) {
                FFDRedstoneWire.apply((World)world, chunkX, chunkZ, positions);
            }
        });
    }

    @Override
    public void handleAgeLockState(int dimension, int entityId, boolean locked, int timer) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world == null || world.field_73011_w.getDimension() != dimension) {
                return;
            }
            Entity entity = world.func_73045_a(entityId);
            if (entity instanceof EntityLivingBase) {
                FFDAgeLock.applyState((EntityLivingBase)entity, locked, timer);
            }
        });
    }

    @Override
    public void spawnAgeLockParticle(EntityLivingBase entity, boolean locked) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleAgeLock(entity, locked));
    }

    @Override
    public void handleFluidloggedChunk(int dimension, int chunkX, int chunkZ, Map<Long, String> fluids) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world != null && world.field_73011_w.getDimension() == dimension) {
                FFDFluidloggedData.receiveChunk((World)world, chunkX, chunkZ, fluids);
            }
        });
    }

    @Override
    public void handleFluidloggedUpdate(int dimension, BlockPos pos, String fluidName) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world != null && world.field_73011_w.getDimension() == dimension) {
                FFDFluidloggedData.receiveUpdate((World)world, pos, fluidName);
            }
        });
    }

    @Override
    public World getClientWorld() {
        return Minecraft.func_71410_x().field_71441_e;
    }

    @Override
    public void handleStoredFluidChunk(int dimension, int x, int z, NBTTagCompound data, boolean replace) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            WorldClient world = Minecraft.func_71410_x().field_71441_e;
            if (world != null && world.field_73011_w.getDimension() == dimension) {
                FFDStoredFluidStates.receive((World)world, x, z, data, replace);
            }
        });
    }

    @Override
    public void handleMigrationPrompt(String token, String host, String fluid, boolean convertible) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            if (Minecraft.func_71410_x().field_71441_e != null) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new FluidMigrationScreen(token, host, fluid, convertible));
            }
        });
    }

    @Override
    public String getLanguageCode() {
        return Minecraft.func_71410_x().func_135016_M().func_135041_c().func_135034_a();
    }
}

