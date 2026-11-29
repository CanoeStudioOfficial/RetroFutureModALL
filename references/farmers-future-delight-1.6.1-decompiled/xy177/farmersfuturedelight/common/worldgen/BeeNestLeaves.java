/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.InvalidBlockStateException
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.common.base.Predicate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.InvalidBlockStateException;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class BeeNestLeaves {
    private static String[] loadedEntries = new String[0];
    private static Set<IBlockState> states = Collections.emptySet();

    private BeeNestLeaves() {
    }

    public static synchronized boolean matches(IBlockState state) {
        Object[] configured = FFDConfig.beeNestAllowedLeaves;
        Object[] objectArray = configured = configured == null ? new String[]{} : configured;
        if (!Arrays.equals(loadedEntries, configured)) {
            HashSet<IBlockState> parsed = new HashSet<IBlockState>();
            for (Object entry : configured) {
                BeeNestLeaves.addStates((String)entry, parsed);
            }
            states = parsed;
            loadedEntries = (String[])configured.clone();
        }
        return states.contains(state);
    }

    private static void addStates(String configured, Set<IBlockState> parsed) {
        String entry;
        String string = entry = configured == null ? "" : configured.trim();
        if (entry.isEmpty()) {
            return;
        }
        try {
            ResourceLocation id;
            String blockName = entry;
            String selector = "*";
            int bracket = entry.indexOf(91);
            int at = entry.lastIndexOf(64);
            if (bracket >= 0) {
                if (!entry.endsWith("]") || bracket == 0) {
                    throw new IllegalArgumentException("invalid property selector");
                }
                blockName = entry.substring(0, bracket).trim();
                selector = entry.substring(bracket + 1, entry.length() - 1).trim();
                if (selector.isEmpty() || selector.indexOf(61) < 1) {
                    throw new IllegalArgumentException("empty property selector");
                }
            } else if (at >= 0) {
                blockName = entry.substring(0, at).trim();
                int metadata = Integer.parseInt(entry.substring(at + 1).trim());
                if (metadata < 0 || metadata > 15) {
                    throw new IllegalArgumentException("metadata must be between 0 and 15");
                }
                selector = Integer.toString(metadata);
            }
            if (!ForgeRegistries.BLOCKS.containsKey(id = new ResourceLocation(blockName))) {
                throw new IllegalArgumentException("block is not registered");
            }
            Block block = (Block)ForgeRegistries.BLOCKS.getValue(id);
            Predicate predicate = CommandBase.func_190791_b((Block)block, (String)selector);
            for (IBlockState candidate : block.func_176194_O().func_177619_a()) {
                if (!predicate.apply((Object)candidate)) continue;
                parsed.add(candidate);
            }
        }
        catch (IllegalArgumentException | InvalidBlockStateException ex) {
            LogManager.getLogger((String)"FFD Bee Nest Leaves").warn("Ignoring invalid bee nest leaf selector '{}': {}", (Object)entry, (Object)ex.getMessage());
        }
    }
}

