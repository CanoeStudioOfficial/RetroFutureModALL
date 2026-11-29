/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.DimensionType
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.common.DimensionManager
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.world.deep;

import java.io.File;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.DimensionType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.world.deep.WorldProviderDeepCaves;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class DeepCaves {
    public static final int OFFSET = 64;
    public static final int ROOF = 126;
    public static final int TOP = 128;
    public static final BlockPos ENTRANCE = new BlockPos(8, 124, 8);
    private static final String RETURN_POS = "FFDDeepCavesReturn";
    private static final String NON_CAVES_AND_CLIFFS = "NON_CAVES_AND_CLIFFS";
    private static final String ALL_WORLD_TYPES = "ALL";
    private static DimensionType dimensionType;
    private static boolean allowAllWorldTypes;

    private DeepCaves() {
    }

    public static void register(File configDirectory) {
        File directory = new File(new File(configDirectory, "farmers_future_delight"), "deep_caves");
        Configuration enabledConfig = new Configuration(new File(directory, "enabled.cfg"));
        boolean enabled = enabledConfig.getBoolean("enabled", "general", true, "\u542f\u7528\u6df1\u6d1e\u7ef4\u5ea6\u3002\u5ba2\u6237\u7aef\u548c\u670d\u52a1\u7aef\u4f7f\u7528\u76f8\u540c\u503c\uff0c\u91cd\u542f\u540e\u751f\u6548\u3002\nEnable the Deep Caves dimension. Use the same value on the client and server. Restart to apply.");
        if (enabledConfig.hasChanged()) {
            enabledConfig.save();
        }
        Configuration worldTypesConfig = new Configuration(new File(directory, "world_types.cfg"));
        String scope = worldTypesConfig.getString("scope", "general", NON_CAVES_AND_CLIFFS, "\u6df1\u6d1e\u5165\u53e3\u9002\u7528\u7684\u4e3b\u4e16\u754c\u7c7b\u578b\u3002NON_CAVES_AND_CLIFFS \u4ec5\u975e\u6d1e\u7a74\u4e0e\u5c71\u5d16\uff0cALL \u5168\u90e8\u4e16\u754c\u7c7b\u578b\u3002\u91cd\u542f\u540e\u751f\u6548\u3002\nOverworld types eligible for Deep Caves entry. NON_CAVES_AND_CLIFFS allows all types except Caves & Cliffs. ALL allows every Overworld type. Restart to apply.", new String[]{NON_CAVES_AND_CLIFFS, ALL_WORLD_TYPES});
        allowAllWorldTypes = ALL_WORLD_TYPES.equals(scope);
        if (worldTypesConfig.hasChanged()) {
            worldTypesConfig.save();
        }
        if (!enabled) {
            return;
        }
        int id = FFDConfig.deepCavesDimensionId;
        if (DimensionManager.isDimensionRegistered((int)id)) {
            LogManager.getLogger((String)"FFD Deep Caves").error("Dimension ID {} is occupied. Set deepCavesDimensionId to a free ID and restart.", (Object)id);
            return;
        }
        dimensionType = DimensionType.register((String)"farmers_future_delight:deep_caves", (String)"_ffd_deep_caves", (int)id, WorldProviderDeepCaves.class, (boolean)false);
        DimensionManager.registerDimension((int)id, (DimensionType)dimensionType);
    }

    static DimensionType type() {
        return dimensionType;
    }

    public static boolean isDeepCaves(World world) {
        return world != null && world.field_73011_w instanceof WorldProviderDeepCaves;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBedrockUse(PlayerInteractEvent.RightClickBlock event) {
        if (dimensionType == null || event.getHand() != EnumHand.MAIN_HAND || event.getUseBlock() == Event.Result.DENY || !(event.getEntityPlayer() instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
        BlockPos block = event.getPos();
        WorldServer source = player.func_71121_q();
        if (!player.func_70093_af() || player.func_175149_v() || !player.func_70089_S() || player.field_71088_bW > 0 || player.func_184218_aH() || player.func_184207_aI() || source.func_180495_p(block).func_177230_c() != Blocks.field_150357_h || !source.func_175660_a((EntityPlayer)player, block)) {
            return;
        }
        boolean returning = DeepCaves.isDeepCaves((World)source);
        if (returning) {
            if (block.func_177956_o() != 126 || event.getFace() != EnumFacing.DOWN) {
                return;
            }
        } else {
            int floor = FFDHeightHooks.minY((World)source);
            if (source.field_73011_w.getDimension() != 0 || !allowAllWorldTypes && FFDHeightHooks.isExtended((World)source) || block.func_177956_o() < floor || block.func_177956_o() >= floor + 5) {
                return;
            }
        }
        event.setCancellationResult(EnumActionResult.SUCCESS);
        event.setCanceled(true);
        if (!DeepCaves.transfer(player, block, returning)) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("ffd.deep_caves.no_safe_landing", new Object[0]), true);
        }
    }

    private static boolean transfer(EntityPlayerMP player, BlockPos clicked, boolean returning) {
        BlockPos landing;
        int targetId;
        MinecraftServer server = player.func_71121_q().func_73046_m();
        WorldServer target = server.func_71218_a(targetId = returning ? 0 : dimensionType.func_186068_a());
        if (target == null) {
            return false;
        }
        NBTTagCompound entityData = player.getEntityData();
        NBTTagCompound persisted = entityData.func_74775_l("PlayerPersisted");
        BlockPos previous = player.func_180425_c();
        if (returning) {
            BlockPos origin = persisted.func_150297_b(RETURN_POS, 4) ? BlockPos.func_177969_a((long)persisted.func_74763_f(RETURN_POS)) : target.func_175694_M();
            target.func_175726_f(origin);
            landing = DeepCaves.findLanding(target, origin, 8, origin.func_177956_o() - 4, origin.func_177956_o() + 8);
            if (landing == null) {
                BlockPos spawn = target.func_175694_M();
                target.func_175726_f(spawn);
                BlockPos surface = target.func_175672_r(spawn);
                landing = DeepCaves.findLanding(target, surface, 8, surface.func_177956_o() - 4, surface.func_177956_o() + 4);
            }
        } else {
            BlockPos belowRoof = new BlockPos(clicked.func_177958_n(), 124, clicked.func_177952_p());
            target.func_175726_f(belowRoof);
            landing = DeepCaves.findLanding(target, belowRoof, 12, 86, 124);
            if (landing == null) {
                target.func_175726_f(ENTRANCE);
                landing = DeepCaves.findLanding(target, ENTRANCE, 12, 86, 124);
            }
        }
        if (landing == null) {
            return false;
        }
        BlockPos destination = landing;
        player.changeDimension(targetId, (world, entity, yaw) -> {
            entity.func_70012_b((double)destination.func_177958_n() + 0.5, (double)destination.func_177956_o(), (double)destination.func_177952_p() + 0.5, yaw, entity.field_70125_A);
            entity.field_70159_w = 0.0;
            entity.field_70181_x = 0.0;
            entity.field_70179_y = 0.0;
            entity.field_70143_R = 0.0f;
        });
        if (player.func_71121_q() != target) {
            return false;
        }
        if (returning) {
            persisted.func_82580_o(RETURN_POS);
        } else {
            persisted.func_74772_a(RETURN_POS, previous.func_177986_g());
            player.func_146105_b((ITextComponent)new TextComponentTranslation("ffd.deep_caves.name", new Object[0]), true);
        }
        entityData.func_74782_a("PlayerPersisted", (NBTBase)persisted);
        player.field_71088_bW = 20;
        return true;
    }

    @Nullable
    private static BlockPos findLanding(WorldServer world, BlockPos origin, int radius, int bottom, int top) {
        BlockPos best = null;
        int bestDistance = Integer.MAX_VALUE;
        BlockPos.MutableBlockPos feet = new BlockPos.MutableBlockPos();
        for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
            for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
                int horizontalDistance = offsetX * offsetX + offsetZ * offsetZ;
                if (horizontalDistance > radius * radius || horizontalDistance >= bestDistance) continue;
                int blockX = origin.func_177958_n() + offsetX;
                int blockZ = origin.func_177952_p() + offsetZ;
                if (!world.func_175668_a((BlockPos)feet.func_181079_c(blockX, origin.func_177956_o(), blockZ), false)) continue;
                for (int height = top; height >= bottom; --height) {
                    int offsetY = height - origin.func_177956_o();
                    int distance = horizontalDistance + offsetY * offsetY;
                    if (distance >= bestDistance) continue;
                    feet.func_181079_c(blockX, height, blockZ);
                    if (!world.func_175723_af().func_177746_a((BlockPos)feet) || !DeepCaves.safeFloor((World)world, feet.func_177977_b()) || world.func_180495_p((BlockPos)feet).func_177230_c() != Blocks.field_150350_a || world.func_180495_p(feet.func_177984_a()).func_177230_c() != Blocks.field_150350_a) continue;
                    best = feet.func_185334_h();
                    bestDistance = distance;
                }
            }
        }
        return best;
    }

    private static boolean safeFloor(World world, BlockPos pos) {
        IBlockState floor = world.func_180495_p(pos);
        return floor.isSideSolid((IBlockAccess)world, pos, EnumFacing.UP) && floor.func_177230_c() != Blocks.field_189877_df && floor.func_177230_c() != Blocks.field_150434_aF;
    }
}

