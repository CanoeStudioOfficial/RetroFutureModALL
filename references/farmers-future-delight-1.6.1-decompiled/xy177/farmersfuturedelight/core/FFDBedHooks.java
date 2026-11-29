/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.BlockLeaves
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayer$SleepResult
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketChangeGameState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.player.PlayerSetSpawnEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.core;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChangeGameState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.player.PlayerSetSpawnEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockRespawnAnchor;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDBedHooks {
    private static final String ANCHOR_SPAWN = "FFDAnchorSpawn";
    private static final Map<EntityPlayerMP, Vec3d> ANCHOR_POSITIONS = new WeakHashMap<EntityPlayerMP, Vec3d>();

    private FFDBedHooks() {
    }

    public static boolean isAnchorSpawn(EntityPlayer player, BlockPos pos) {
        NBTTagCompound data = player.getEntityData().func_74775_l("PlayerPersisted");
        return pos != null && data.func_150297_b(ANCHOR_SPAWN, 4) && pos.func_177986_g() == data.func_74763_f(ANCHOR_SPAWN) && pos.equals((Object)player.getBedLocation(-1)) && !player.isSpawnForced(-1);
    }

    public static void setAnchorSpawn(EntityPlayer player, BlockPos pos) {
        NBTTagCompound data = player.getEntityData().func_74775_l("PlayerPersisted");
        data.func_74772_a(ANCHOR_SPAWN, pos.func_177986_g());
        player.getEntityData().func_74782_a("PlayerPersisted", (NBTBase)data);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onSpawnSet(PlayerSetSpawnEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!(player.field_70170_p.field_72995_K || player.field_71093_bK == -1 && !event.isForced() && FFDBedHooks.isAnchorSpawn(player, event.getNewSpawn()))) {
            player.getEntityData().func_74775_l("PlayerPersisted").func_82580_o(ANCHOR_SPAWN);
        }
    }

    public static int anchorRespawnDimension(EntityPlayerMP player, int original) {
        ANCHOR_POSITIONS.remove(player);
        BlockPos pos = player.getBedLocation(-1);
        if (!FFDBedHooks.isAnchorSpawn((EntityPlayer)player, pos)) {
            return original;
        }
        WorldServer nether = player.func_184102_h().func_71218_a(-1);
        if (nether != null && BlockRespawnAnchor.safePosition((World)nether, pos) != null) {
            return -1;
        }
        player.field_71135_a.func_147359_a((Packet)new SPacketChangeGameState(0, 0.0f));
        return 0;
    }

    public static BlockPos respawnPosition(EntityPlayerMP player, int dimension) {
        return dimension != -1 && FFDBedHooks.isAnchorSpawn((EntityPlayer)player, player.getBedLocation(-1)) ? null : player.getBedLocation(dimension);
    }

    public static BlockPos findRespawn(World world, BlockPos pos, boolean forced, EntityPlayerMP player, boolean conqueredEnd) {
        if (world.field_73011_w.getDimension() != -1 || !FFDBedHooks.isAnchorSpawn((EntityPlayer)player, pos)) {
            return EntityPlayer.func_180467_a((World)world, (BlockPos)pos, (boolean)forced);
        }
        Vec3d safe = BlockRespawnAnchor.safeLocation(world, pos);
        if (safe != null) {
            ANCHOR_POSITIONS.put(player, safe);
        }
        if (safe != null && !conqueredEnd) {
            BlockRespawnAnchor.consume(world, pos);
        }
        return safe == null ? null : new BlockPos(safe);
    }

    public static void placeRespawn(EntityPlayerMP recreated, double x, double y, double z, float yaw, float pitch, EntityPlayerMP previous) {
        Vec3d safe = ANCHOR_POSITIONS.remove(previous);
        if (safe == null) {
            recreated.func_70012_b(x, y, z, yaw, pitch);
        } else {
            recreated.func_70012_b(safe.field_72450_a, safe.field_72448_b, safe.field_72449_c, yaw, pitch);
        }
    }

    public static EntityPlayer.SleepResult prepareSleep(EntityPlayer.SleepResult result, EntityPlayer player, BlockPos pos) {
        if (result != null || player.field_70170_p.field_72995_K) {
            return result;
        }
        if (player.func_70089_S() && !player.func_70608_bn() && FFDVillagerHomes.wakeSleepingVillager(player.field_70170_p, pos)) {
            return EntityPlayer.SleepResult.OTHER_PROBLEM;
        }
        if (!(FFDConfig.modernBedSpawn && FFDBedHooks.isVanillaBed(player, pos) && player.field_70170_p.field_73011_w.func_76569_d())) {
            return result;
        }
        if (player.func_70608_bn() || !player.func_70089_S()) {
            return EntityPlayer.SleepResult.OTHER_PROBLEM;
        }
        EnumFacing facing = (EnumFacing)player.field_70170_p.func_180495_p(pos).func_177229_b((IProperty)BlockHorizontal.field_185512_D);
        if (!FFDBedHooks.reachable(player, pos, facing)) {
            return EntityPlayer.SleepResult.TOO_FAR_AWAY;
        }
        if (FFDBedHooks.obstructed(player, pos.func_177984_a()) || FFDBedHooks.obstructed(player, pos.func_177972_a(facing.func_176734_d()).func_177984_a())) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("farmers_future_delight.bed.obstructed", new Object[0]), true);
            return EntityPlayer.SleepResult.OTHER_PROBLEM;
        }
        BlockPos previous = player.getBedLocation(player.field_71093_bK);
        boolean forced = player.isSpawnForced(player.field_71093_bK);
        player.func_180473_a(pos, false);
        if (pos.equals((Object)player.getBedLocation(player.field_71093_bK)) && (!pos.equals((Object)previous) || forced) && !player.isSpawnForced(player.field_71093_bK)) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("farmers_future_delight.bed.spawn_set", new Object[0]));
        }
        return null;
    }

    public static boolean bedInRange(boolean original, EntityPlayer player, BlockPos pos) {
        return FFDConfig.modernBedSpawn && FFDBedHooks.isVanillaBed(player, pos) ? FFDBedHooks.reachable(player, pos, (EnumFacing)player.field_70170_p.func_180495_p(pos).func_177229_b((IProperty)BlockHorizontal.field_185512_D)) : original;
    }

    public static AxisAlignedBB monsterBounds(AxisAlignedBB original, EntityPlayer player, BlockPos pos) {
        return FFDConfig.modernBedSpawn && FFDBedHooks.isVanillaBed(player, pos) ? original.func_72317_d(0.5, 0.0, 0.5) : original;
    }

    public static boolean noMonsters(List<?> monsters, EntityPlayer player, BlockPos pos) {
        return monsters.isEmpty() || FFDConfig.modernBedSpawn && FFDBedHooks.isVanillaBed(player, pos) && player.field_71075_bZ.field_75098_d;
    }

    private static boolean isVanillaBed(EntityPlayer player, BlockPos pos) {
        return player.field_70170_p.func_175667_e(pos) && player.field_70170_p.func_180495_p(pos).func_177230_c() == Blocks.field_150324_C;
    }

    private static boolean reachable(EntityPlayer player, BlockPos pos, EnumFacing facing) {
        return FFDBedHooks.inRange(player, pos) || facing != null && FFDBedHooks.inRange(player, pos.func_177972_a(facing.func_176734_d()));
    }

    private static boolean inRange(EntityPlayer player, BlockPos pos) {
        return Math.abs(player.field_70165_t - (double)pos.func_177958_n() - 0.5) <= 3.0 && Math.abs(player.field_70163_u - (double)pos.func_177956_o()) <= 2.0 && Math.abs(player.field_70161_v - (double)pos.func_177952_p() - 0.5) <= 3.0;
    }

    private static boolean obstructed(EntityPlayer player, BlockPos pos) {
        IBlockState state = player.field_70170_p.func_180495_p(pos);
        if (state.func_185904_a() == Material.field_151592_s || state.func_177230_c() instanceof BlockLeaves) {
            return false;
        }
        return state.func_177230_c() == Blocks.field_150458_ak || state.func_177230_c() == Blocks.field_185774_da || state.func_191058_s();
    }
}

