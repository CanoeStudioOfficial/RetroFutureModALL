/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.event.FMLPreInitializationEvent
 */
package xy177.farmersfuturedelight.proxy;

import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.network.PacketMerchantState;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;

public class CommonProxy {
    public boolean isRedstoneDot(BlockPos pos) {
        return false;
    }

    public void handleRedstoneDots(int dimension, int chunkX, int chunkZ, long[] positions) {
    }

    public void handleAgeLockState(int dimension, int entityId, boolean locked, int timer) {
    }

    public void spawnAgeLockParticle(EntityLivingBase entity, boolean locked) {
    }

    public void handleCookingBook(NBTTagCompound data) {
    }

    public void handleMapDecorations(String mapName, NBTTagCompound decorations) {
    }

    public void openJigsaw(TileEntityJigsaw tile) {
    }

    public void handleVillagerState(int dimension, int entityId, NBTTagCompound state) {
    }

    public void handleMerchantState(PacketMerchantState state) {
    }

    public Object getWorkstationGui(int id, EntityPlayer player, World world, BlockPos pos) {
        return null;
    }

    public boolean isHoldingScaffolding() {
        return false;
    }

    public void preInit(FMLPreInitializationEvent event) {
    }

    public void init() {
    }

    public void spawnGlowParticle(EntityGlowSquid squid) {
    }

    public void spawnGlowInkParticles(EntityGlowSquid squid) {
    }

    public void spawnSquidInkParticles(EntitySquid squid) {
    }

    public void spawnSporeBlossomParticle(World world, double x, double y, double z, boolean ambient) {
    }

    public void spawnHoneyDripParticle(World world, double x, double y, double z) {
    }

    public void spawnFallingNectarParticle(World world, double x, double y, double z) {
    }

    public void spawnDripstoneParticle(World world, double x, double y, double z, boolean lava) {
    }

    public void spawnSmallFlameParticle(World world, double x, double y, double z) {
    }

    public void spawnSoulFlameParticle(World world, double x, double y, double z) {
    }

    public void spawnCryingObsidianParticle(World world, double x, double y, double z) {
    }

    public void spawnReversePortalParticle(World world, double x, double y, double z, double speed) {
    }

    public void spawnCampfireSmoke(World world, double x, double y, double z, boolean signalFire) {
    }

    public void spawnConduitParticle(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
    }

    public void spawnBubbleColumnParticle(World world, double x, double y, double z, double motionX, double motionY, double motionZ, boolean dragDown) {
    }

    public void handleDripstoneParticle(double x, double y, double z, boolean lava) {
    }

    public void handleVibration(int dimension, Vec3d origin, BlockPos target, int ticks) {
    }

    public void handleSculkParticles(int dimension, BlockPos pos, int effect) {
    }

    public void handleSonicBoom(int dimension, Vec3d start, Vec3d direction) {
    }

    public void handleVerticalBiomes(int dimension, int chunkX, int chunkZ, FFDVerticalBiomeData biomes) {
    }

    public void handleRiptideState(int entityId, int ticks) {
    }

    public void handleImmediateRespawnRule(boolean enabled) {
    }

    public void handleLastDeathLocation(int dimension, BlockPos pos) {
    }

    public void handleRavagerRoar(EntityRavager ravager) {
    }

    public void handleDrownedConverting(int dimension, int entityId, boolean converting) {
    }

    public void handleMooshroomState(int dimension, int entityId, boolean brown) {
    }

    public void handleFluidloggedChunk(int dimension, int chunkX, int chunkZ, Map<Long, String> fluids) {
    }

    public void handleFluidloggedUpdate(int dimension, BlockPos pos, String fluidName) {
    }

    public World getClientWorld() {
        return null;
    }

    public void handleStoredFluidChunk(int dimension, int x, int z, NBTTagCompound data, boolean replace) {
    }

    public void handleMigrationPrompt(String token, String host, String fluid, boolean convertible) {
    }

    public AxisAlignedBB getLightSelectionBox(IBlockAccess world, BlockPos pos) {
        return Block.field_185506_k;
    }

    public String getLanguageCode() {
        return "en_us";
    }

    public void spawnSoulParticle(EntityLivingBase entity) {
    }
}

