/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.compat;

import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockComposter;
import xy177.farmersfuturedelight.common.block.BlockFutureCauldron;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;

public final class FFDProbeCompat {
    private FFDProbeCompat() {
    }

    public static boolean legacyVillagerInfo(Entity entity, Object info) {
        if (!FFDConfig.modernVillagerSystem || !(entity instanceof EntityVillager)) {
            return false;
        }
        if (entity.getClass() != EntityVillager.class) {
            return true;
        }
        EntityVillager villager = (EntityVillager)entity;
        FFDProbeCompat.text(info, "{*ffd.probe.profession*}: {*" + FFDVillagerTypes.professionNameKey(villager) + "*}");
        if (!FFDProfessionWorkstations.isProfessionUnassigned(villager) && FFDVillagerRestocking.isManaged(villager)) {
            FFDProbeCompat.text(info, "{*ffd.probe.level*}: {*ffd.merchant.level." + Math.max(1, Math.min(5, FFDVillagerRestocking.getLevel(villager))) + "*}");
        }
        return false;
    }

    public static List<String> wailaVillager(Entity entity, List<String> lines) {
        if (!FFDConfig.modernVillagerSystem || entity.getClass() != EntityVillager.class) {
            return null;
        }
        lines.add(new TextComponentTranslation("hud.msg.career", new Object[]{new TextComponentTranslation(FFDVillagerTypes.professionNameKey((EntityVillager)entity), new Object[0])}).func_150260_c());
        return lines;
    }

    public static boolean cauldron(Object info, IBlockState state) {
        if (!(state.func_177230_c() instanceof BlockFutureCauldron)) {
            return false;
        }
        BlockFutureCauldron block = (BlockFutureCauldron)state.func_177230_c();
        ItemStack content = new ItemStack(block.getContent() == BlockFutureCauldron.Content.LAVA ? Items.field_151129_at : FFDItems.POWDER_SNOW_BUCKET);
        FFDProbeCompat.invoke(info, "item", ItemStack.class, content);
        FFDProbeCompat.text(info, "{*" + content.func_77977_a() + ".name*}: " + state.func_177229_b((IProperty)BlockFutureCauldron.field_176591_a) + "/3");
        return true;
    }

    public static List<String> wailaBeehive(List<String> lines, NBTTagCompound data) {
        NBTTagCompound hiveData = data.func_74775_l("FFDProbeHive");
        int bees = data.func_150297_b("FFDProbeHive", 10) ? hiveData.func_74762_e("Bees") : data.func_150295_c("Bees", 10).func_74745_c();
        int honey = data.func_150297_b("FFDProbeHive", 10) ? hiveData.func_74762_e("HoneyLevel") : data.func_74762_e("HoneyLevel");
        lines.add(new TextComponentTranslation("ffd.probe.bees", new Object[0]).func_150260_c() + ": " + bees + "/" + 3);
        lines.add(new TextComponentTranslation("ffd.probe.honey", new Object[0]).func_150260_c() + ": " + honey + "/" + 5);
        return lines;
    }

    public static NBTTagCompound wailaBeehiveData(TileEntity tile, NBTTagCompound data) {
        if (tile instanceof TileEntityBeehive) {
            TileEntityBeehive hive = (TileEntityBeehive)tile;
            NBTTagCompound hiveData = new NBTTagCompound();
            hiveData.func_74768_a("Bees", hive.getOccupantCount());
            hiveData.func_74768_a("HoneyLevel", hive.getHoneyLevel());
            data.func_74782_a("FFDProbeHive", (NBTBase)hiveData);
        }
        return data;
    }

    public static void blockInfo(Object info, World world, IBlockState state, Object hit, boolean nativeCauldronInfo) {
        if (!nativeCauldronInfo) {
            FFDProbeCompat.cauldron(info, state);
        }
        if (state.func_177230_c() instanceof BlockComposter) {
            FFDProbeCompat.text(info, "{*ffd.probe.compost*}: " + state.func_177229_b((IProperty)BlockComposter.LEVEL) + "/8");
        }
        if (hit == null) {
            return;
        }
        try {
            BlockPos position = (BlockPos)hit.getClass().getMethod("getPos", new Class[0]).invoke(hit, new Object[0]);
            TileEntity tile = world.func_175625_s(position);
            if (tile instanceof TileEntityCookingFurnace) {
                TileEntityCookingFurnace furnace = (TileEntityCookingFurnace)tile;
                FFDProbeCompat.text(info, "{*ffd.probe.progress*}: " + furnace.func_174887_a_(2) + "/" + furnace.func_174887_a_(3));
                FFDProbeCompat.text(info, "{*ffd.probe.fuel*}: " + furnace.func_174887_a_(0));
            } else if (tile instanceof TileEntityBeehive) {
                TileEntityBeehive hive = (TileEntityBeehive)tile;
                FFDProbeCompat.text(info, "{*ffd.probe.bees*}: " + hive.getOccupantCount() + "/" + 3);
                FFDProbeCompat.text(info, "{*ffd.probe.honey*}: " + hive.getHoneyLevel() + "/" + 5);
            }
        }
        catch (ReflectiveOperationException exception) {
            LogManager.getLogger((String)"FFD Probe Compatibility").debug("Cannot read probe hit", (Throwable)exception);
        }
    }

    private static void text(Object target, String value) {
        FFDProbeCompat.invoke(target, "text", String.class, value);
    }

    private static void invoke(Object target, String name, Class<?> type, Object value) {
        try {
            Method method = target.getClass().getMethod(name, type);
            method.invoke(target, value);
        }
        catch (ReflectiveOperationException exception) {
            LogManager.getLogger((String)"FFD Probe Compatibility").debug("Cannot append probe info", (Throwable)exception);
        }
    }
}

