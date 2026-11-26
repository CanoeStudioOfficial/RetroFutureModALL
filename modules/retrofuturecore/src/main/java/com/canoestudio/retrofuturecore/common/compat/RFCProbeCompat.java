package com.canoestudio.retrofuturecore.common.compat;

import java.lang.reflect.Method;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.common.block.BlockComposter;
import com.canoestudio.retrofuturecore.common.block.BlockFutureCauldron;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCProfessionWorkstations;
import com.canoestudio.retrofuturecore.common.registry.RFCVillagerRestocking;
import com.canoestudio.retrofuturecore.common.registry.RFCVillagerTypes;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCookingFurnace;

public final class RFCProbeCompat {
    private RFCProbeCompat() {
    }

    public static boolean legacyVillagerInfo(Entity entity, Object info) {
        if (!com.canoestudio.retrofuturecore.common.RFCConfig.modernVillagerSystem
                || !(entity instanceof EntityVillager)) return false;
        if (entity.getClass() != EntityVillager.class) return true;
        EntityVillager villager = (EntityVillager) entity;
        text(info, "{*rfc.probe.profession*}: {*" + RFCVillagerTypes.professionNameKey(villager) + "*}");
        if (!RFCProfessionWorkstations.isProfessionUnassigned(villager) && RFCVillagerRestocking.isManaged(villager)) {
            text(info, "{*rfc.probe.level*}: {*rfc.merchant.level."
                    + Math.max(1, Math.min(5, RFCVillagerRestocking.getLevel(villager))) + "*}");
        }
        return false;
    }

    public static java.util.List<String> wailaVillager(Entity entity, java.util.List<String> lines) {
        if (!com.canoestudio.retrofuturecore.common.RFCConfig.modernVillagerSystem
                || entity.getClass() != EntityVillager.class) return null;
        lines.add(new net.minecraft.util.text.TextComponentTranslation("hud.msg.career",
                new net.minecraft.util.text.TextComponentTranslation(
                        RFCVillagerTypes.professionNameKey((EntityVillager) entity))).getUnformattedText());
        return lines;
    }

    public static boolean cauldron(Object info, IBlockState state) {
        if (!(state.getBlock() instanceof BlockFutureCauldron)) return false;
        BlockFutureCauldron block = (BlockFutureCauldron) state.getBlock();
        ItemStack content = new ItemStack(block.getContent() == BlockFutureCauldron.Content.LAVA
                ? Items.LAVA_BUCKET : RFCItems.POWDER_SNOW_BUCKET);
        invoke(info, "item", ItemStack.class, content);
        text(info, "{*" + content.getTranslationKey() + ".name*}: "
                + state.getValue(BlockFutureCauldron.LEVEL) + "/3");
        return true;
    }

    public static void blockInfo(Object info, World world, IBlockState state, Object hit, boolean nativeCauldronInfo) {
        if (!nativeCauldronInfo) cauldron(info, state);
        if (state.getBlock() instanceof BlockComposter) {
            text(info, "{*rfc.probe.compost*}: " + state.getValue(BlockComposter.LEVEL) + "/8");
        }
        if (hit == null) return;
        try {
            BlockPos position = (BlockPos) hit.getClass().getMethod("getPos").invoke(hit);
            TileEntity tile = world.getTileEntity(position);
            if (tile instanceof TileEntityCookingFurnace) {
                TileEntityCookingFurnace furnace = (TileEntityCookingFurnace) tile;
                text(info, "{*rfc.probe.progress*}: " + furnace.getField(2) + "/" + furnace.getField(3));
                text(info, "{*rfc.probe.fuel*}: " + furnace.getField(0));
            }
        } catch (ReflectiveOperationException exception) {
            org.apache.logging.log4j.LogManager.getLogger("RFC Probe Compatibility").debug("Cannot read probe hit", exception);
        }
    }

    private static void text(Object target, String value) {
        invoke(target, "text", String.class, value);
    }

    private static void invoke(Object target, String name, Class<?> type, Object value) {
        try {
            Method method = target.getClass().getMethod(name, type);
            method.invoke(target, value);
        } catch (ReflectiveOperationException exception) {
            org.apache.logging.log4j.LogManager.getLogger("RFC Probe Compatibility").debug("Cannot append probe info", exception);
        }
    }
}
