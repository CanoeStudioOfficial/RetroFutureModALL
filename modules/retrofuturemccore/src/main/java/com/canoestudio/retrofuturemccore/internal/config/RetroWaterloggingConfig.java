package com.canoestudio.retrofuturemccore.internal.config;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBarrier;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidloggedData;

/** Configuration surface for the RetroFuture waterlogging implementation. */
public final class RetroWaterloggingConfig {
    public enum FluidloggingScope {
        WATER,
        ALL_FLUIDS,
        WHITELIST,
        BLACKLIST;

        public static FluidloggingScope parse(String value) {
            try {
                return valueOf(value.trim().toUpperCase());
            } catch (IllegalArgumentException | NullPointerException invalid) {
                return WATER;
            }
        }
    }

    private static final Set<Block> ADDITIONAL_BLOCKS =
            Collections.newSetFromMap(new IdentityHashMap<Block, Boolean>());
    private static final Map<World, NBTTagCompound> REMOTE_POLICIES = new WeakHashMap<>();
    private static volatile boolean waterloggingEnabled = true;
    private static volatile FluidloggingScope fluidloggingScope = FluidloggingScope.WATER;
    private static volatile String[] fluidloggingFluidList = new String[0];
    private static volatile String[] waterloggingAdditionalBlocks = new String[0];

    private RetroWaterloggingConfig() {
    }

    public static boolean isWaterloggingEnabled() {
        return waterloggingEnabled;
    }

    public static boolean isFluidAllowed(Fluid fluid) {
        if (!isWaterloggingEnabled() || fluid == null || fluid.getBlock() == null) {
            return false;
        }
        FluidloggingScope scope = fluidloggingScope == null
                ? FluidloggingScope.WATER : fluidloggingScope;
        if (scope == FluidloggingScope.WATER) {
            return fluid == FluidRegistry.WATER;
        }
        if (scope == FluidloggingScope.ALL_FLUIDS) {
            return true;
        }
        boolean listed = isFluidListed(fluid);
        return scope == FluidloggingScope.WHITELIST ? listed : !listed;
    }

    public static synchronized boolean isFluidAllowed(IBlockAccess access, Fluid fluid) {
        World world = RetroFluidloggedData.resolveWorld(access);
        NBTTagCompound policy = REMOTE_POLICIES.get(world);
        if (policy == null) {
            return isFluidAllowed(fluid);
        }
        if (!policy.getBoolean("Enabled") || fluid == null || fluid.getBlock() == null) {
            return false;
        }
        FluidloggingScope scope = FluidloggingScope.parse(policy.getString("Scope"));
        if (scope == FluidloggingScope.WATER) {
            return fluid == FluidRegistry.WATER;
        }
        if (scope == FluidloggingScope.ALL_FLUIDS) {
            return true;
        }
        boolean listed = false;
        NBTTagList list = policy.getTagList("Fluids", 8);
        for (int index = 0; index < list.tagCount(); index++) {
            String name = list.getStringTagAt(index).trim();
            listed |= name.equalsIgnoreCase(fluid.getName())
                    || name.equalsIgnoreCase(String.valueOf(fluid.getBlock().getRegistryName()));
        }
        return scope == FluidloggingScope.WHITELIST ? listed : !listed;
    }

    public static boolean isFluidAllowed(World world, Fluid fluid) {
        return isFluidAllowed((IBlockAccess) world, fluid);
    }

    public static boolean isAdditionalWaterloggingBlock(Block block) {
        return block != null && (ADDITIONAL_BLOCKS.contains(block)
                || block instanceof BlockButton
                || block instanceof BlockPressurePlate
                || block instanceof BlockFenceGate
                || block instanceof BlockDoor
                || block instanceof BlockTrapDoor
                || block instanceof BlockRailBase
                || block instanceof BlockEnderChest
                || block instanceof BlockBarrier
                || isBlockListed(block));
    }

    public static synchronized boolean isAdditionalWaterloggingBlock(
            IBlockAccess access, Block block) {
        World world = RetroFluidloggedData.resolveWorld(access);
        NBTTagCompound policy = REMOTE_POLICIES.get(world);
        if (policy == null) {
            return isAdditionalWaterloggingBlock(block);
        }
        if (!policy.getBoolean("Enabled") || block == null || block.getRegistryName() == null) {
            return false;
        }
        NBTTagList list = policy.getTagList("Blocks", 8);
        for (int index = 0; index < list.tagCount(); index++) {
            if (block.getRegistryName().toString().equals(list.getStringTagAt(index).trim())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAdditionalWaterloggingBlock(World world, Block block) {
        return isAdditionalWaterloggingBlock((IBlockAccess) world, block);
    }

    private static boolean isFluidListed(Fluid fluid) {
        if (fluidloggingFluidList == null) {
            return false;
        }
        String blockName = fluid.getBlock() == null ? null
                : String.valueOf(fluid.getBlock().getRegistryName());
        for (String entry : fluidloggingFluidList) {
            if (entry == null) {
                continue;
            }
            String normalized = entry.trim();
            if (normalized.equalsIgnoreCase(fluid.getName())
                    || blockName != null && normalized.equalsIgnoreCase(blockName)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isBlockListed(Block block) {
        if (block == null || block.getRegistryName() == null) {
            return false;
        }
        for (String name : waterloggingAdditionalBlocks) {
            if (name != null && block.getRegistryName().toString().equals(name.trim())) {
                return true;
            }
        }
        return false;
    }

    public static synchronized void receiveFluidPolicy(World world, NBTTagCompound policy) {
        if (world != null && world.isRemote && policy != null) {
            REMOTE_POLICIES.put(world, policy.copy());
        }
    }

    public static NBTTagCompound fluidPolicy() {
        NBTTagCompound policy = new NBTTagCompound();
        policy.setBoolean("Enabled", isWaterloggingEnabled());
        policy.setString("Scope", fluidloggingScope == null
                ? FluidloggingScope.WATER.name() : fluidloggingScope.name());
        NBTTagList blocks = new NBTTagList();
        for (String value : waterloggingAdditionalBlocks) {
            blocks.appendTag(new NBTTagString(value));
        }
        policy.setTag("Blocks", blocks);
        NBTTagList fluids = new NBTTagList();
        for (String value : fluidloggingFluidList) {
            fluids.appendTag(new NBTTagString(value));
        }
        policy.setTag("Fluids", fluids);
        return policy;
    }

    public static synchronized void allowMigratedFluid(Block host, Fluid fluid) throws IOException {
        if (fluid == null || fluid.getBlock() == null) {
            throw new IOException("Missing migrated fluid");
        }
        LinkedHashSet<String> fluids = new LinkedHashSet<>(
                Arrays.asList(fluidloggingFluidList));
        fluids.add(fluid.getName());
        fluidloggingFluidList = fluids.toArray(new String[0]);
        fluidloggingScope = FluidloggingScope.WHITELIST;
    }

    public static void registerAdditionalWaterloggingBlock(Block block) {
        if (block != null) {
            ADDITIONAL_BLOCKS.add(block);
        }
    }
}
