package com.canoestudio.retrofuturethewildupdate.item;

import java.util.List;

import com.canoestudio.retrofuturethewildupdate.Tags;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildRecoveryCompass extends Item {
    private static final String DEATH_X = "RFC.LastDeathX";
    private static final String DEATH_Y = "RFC.LastDeathY";
    private static final String DEATH_Z = "RFC.LastDeathZ";
    private static final String DEATH_DIMENSION = "RFC.LastDeathDimension";
    private static final String DEATH_DIMENSION_ID =
            "RFC.LastDeathDimensionId";
    private static final String CLIENT_X = "RFC.ClientLastDeathX";
    private static final String CLIENT_Y = "RFC.ClientLastDeathY";
    private static final String CLIENT_Z = "RFC.ClientLastDeathZ";
    private static final String CLIENT_DIMENSION =
            "RFC.ClientLastDeathDimension";
    private static final ResourceLocation ANGLE =
            new ResourceLocation(Tags.MOD_ID, "angle");

    public WildRecoveryCompass() {
        setMaxStackSize(1);
        addPropertyOverride(ANGLE, this::angle);
    }

    private float angle(ItemStack stack, World world, Entity entity) {
        if (!(entity instanceof EntityPlayer) || world == null) {
            return 0.0F;
        }
        EntityPlayer player = (EntityPlayer) entity;
        NBTTagCompound data = lastDeath(stack, player);
        if (data == null) {
            return 0.0F;
        }
        if (data.hasKey(DEATH_DIMENSION)
                && !world.provider.getDimensionType().getName().equals(
                data.getString(DEATH_DIMENSION))) {
            return 0.0F;
        }
        double dx = data.getDouble(DEATH_X) - player.posX;
        double dz = data.getDouble(DEATH_Z) - player.posZ;
        if (dx * dx + dz * dz < 1.0E-7D) {
            return 0.0F;
        }
        double value = Math.atan2(dz, dx) / (Math.PI * 2.0D) + 0.5D;
        return MathHelper.positiveModulo((float) value, 1.0F);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, World world, List<String> tooltip,
                               ITooltipFlag flag) {
        EntityPlayer player = world == null ? null
                : net.minecraft.client.Minecraft.getMinecraft().player;
        NBTTagCompound data = lastDeath(stack, player);
        if (data == null) {
            tooltip.add(TextFormatting.GRAY
                    + net.minecraft.client.resources.I18n.format(
                            "item.retrofuturethewildupdate.recovery_compass.none"));
            return;
        }
        tooltip.add(TextFormatting.GRAY
                + net.minecraft.client.resources.I18n.format(
                        "item.retrofuturethewildupdate.recovery_compass.location",
                        (int) Math.floor(data.getDouble(DEATH_X)),
                        (int) Math.floor(data.getDouble(DEATH_Y)),
                        (int) Math.floor(data.getDouble(DEATH_Z))));
        if (world != null && !world.provider.getDimensionType().getName().equals(
                data.getString(DEATH_DIMENSION))) {
            tooltip.add(TextFormatting.DARK_RED
                    + net.minecraft.client.resources.I18n.format(
                            "item.retrofuturethewildupdate.recovery_compass.other_dimension"));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)
                || event.getEntityLiving().world.isRemote) {
            return;
        }
        EntityPlayer player = (EntityPlayer) event.getEntityLiving();
        NBTTagCompound data = player.getEntityData().getCompoundTag(
                EntityPlayer.PERSISTED_NBT_TAG);
        data.setDouble(DEATH_X, player.posX);
        data.setDouble(DEATH_Y, player.posY);
        data.setDouble(DEATH_Z, player.posZ);
        data.setString(DEATH_DIMENSION,
                player.world.provider.getDimensionType().getName());
        data.setInteger(DEATH_DIMENSION_ID,
                player.world.provider.getDimension());
        player.getEntityData().setTag(EntityPlayer.PERSISTED_NBT_TAG, data);
        updateInventory(player, data);
        if (player instanceof net.minecraft.entity.player.EntityPlayerMP) {
            net.minecraft.entity.player.EntityPlayerMP serverPlayer =
                    (net.minecraft.entity.player.EntityPlayerMP) player;
            com.canoestudio.retrofuturethewildupdate.WildNetwork
                    .sendLastDeath(serverPlayer,
                            player.world.provider.getDimension(),
                            player.getPosition());
        }
    }

    private static void updateInventory(EntityPlayer player, NBTTagCompound data) {
        for (ItemStack stack : player.inventory.mainInventory) {
            copyDeathData(stack, data);
        }
        for (ItemStack stack : player.inventory.armorInventory) {
            copyDeathData(stack, data);
        }
        for (ItemStack stack : player.inventory.offHandInventory) {
            copyDeathData(stack, data);
        }
    }

    private static void copyDeathData(ItemStack stack, NBTTagCompound data) {
        if (!stack.isEmpty() && stack.getItem() instanceof WildRecoveryCompass) {
            NBTTagCompound tag = stack.getTagCompound();
            if (tag == null) {
                tag = new NBTTagCompound();
                stack.setTagCompound(tag);
            }
            tag.setDouble(DEATH_X, data.getDouble(DEATH_X));
            tag.setDouble(DEATH_Y, data.getDouble(DEATH_Y));
            tag.setDouble(DEATH_Z, data.getDouble(DEATH_Z));
            tag.setString(DEATH_DIMENSION, data.getString(DEATH_DIMENSION));
        }
    }

    private static NBTTagCompound lastDeath(ItemStack stack,
                                            EntityPlayer player) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.hasKey(DEATH_X, 6)) {
            return tag;
        }
        if (player == null) {
            return null;
        }
        NBTTagCompound persisted = player.getEntityData().getCompoundTag(
                EntityPlayer.PERSISTED_NBT_TAG);
        if (persisted.hasKey(DEATH_X, 6)
                && persisted.getString(DEATH_DIMENSION).equals(
                player.world.provider.getDimensionType().getName())) {
            return persisted;
        }
        NBTTagCompound client = player.getEntityData();
        if (!client.hasKey(CLIENT_X, 6)
                || client.getInteger(CLIENT_DIMENSION)
                != player.world.provider.getDimension()) {
            return null;
        }
        NBTTagCompound synced = new NBTTagCompound();
        synced.setDouble(DEATH_X, client.getDouble(CLIENT_X));
        synced.setDouble(DEATH_Y, client.getDouble(CLIENT_Y));
        synced.setDouble(DEATH_Z, client.getDouble(CLIENT_Z));
        synced.setString(DEATH_DIMENSION,
                player.world.provider.getDimensionType().getName());
        return synced;
    }

    public static void applySyncedDeath(EntityPlayer player, int dimension,
                                        BlockPos pos) {
        if (player == null) {
            return;
        }
        NBTTagCompound data = player.getEntityData();
        if (pos == null) {
            data.removeTag(CLIENT_X);
            data.removeTag(CLIENT_Y);
            data.removeTag(CLIENT_Z);
            data.removeTag(CLIENT_DIMENSION);
            return;
        }
        data.setInteger(CLIENT_DIMENSION, dimension);
        data.setDouble(CLIENT_X, pos.getX() + 0.5D);
        data.setDouble(CLIENT_Y, pos.getY());
        data.setDouble(CLIENT_Z, pos.getZ() + 0.5D);
    }

    @SubscribeEvent
    public static void sync(PlayerEvent.PlayerLoggedInEvent event) {
        sync(event.player);
    }

    @SubscribeEvent
    public static void sync(PlayerEvent.PlayerRespawnEvent event) {
        sync(event.player);
    }

    @SubscribeEvent
    public static void sync(PlayerEvent.PlayerChangedDimensionEvent event) {
        sync(event.player);
    }

    private static void sync(EntityPlayer player) {
        if (!(player instanceof net.minecraft.entity.player.EntityPlayerMP)) {
            return;
        }
        NBTTagCompound persisted = player.getEntityData().getCompoundTag(
                EntityPlayer.PERSISTED_NBT_TAG);
        if (!persisted.hasKey(DEATH_X, 6)) {
            com.canoestudio.retrofuturethewildupdate.WildNetwork
                    .sendLastDeath(
                            (net.minecraft.entity.player.EntityPlayerMP) player,
                            0, null);
            return;
        }
        BlockPos pos = new BlockPos(
                (int) Math.floor(persisted.getDouble(DEATH_X)),
                (int) Math.floor(persisted.getDouble(DEATH_Y)),
                (int) Math.floor(persisted.getDouble(DEATH_Z)));
        com.canoestudio.retrofuturethewildupdate.WildNetwork.sendLastDeath(
                (net.minecraft.entity.player.EntityPlayerMP) player,
                persisted.getInteger(DEATH_DIMENSION_ID), pos);
    }
}
