/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class BeePollinationTargets {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Bee Pollination Targets");
    private static String[] loadedEntries = new String[0];
    private static List<Target> targets = Collections.emptyList();

    private BeePollinationTargets() {
    }

    public static boolean matches(IBlockState state) {
        BeePollinationTargets.reloadIfNeeded();
        for (Target target : targets) {
            if (!target.matches(state)) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void reloadIfNeeded() {
        Object[] configured = FFDConfig.beeAdditionalPollinationTargets;
        Object[] objectArray = configured = configured == null ? new String[]{} : configured;
        if (Arrays.equals(loadedEntries, configured)) {
            return;
        }
        Class<BeePollinationTargets> clazz = BeePollinationTargets.class;
        synchronized (BeePollinationTargets.class) {
            configured = FFDConfig.beeAdditionalPollinationTargets;
            Object[] objectArray2 = configured = configured == null ? new String[]{} : configured;
            if (Arrays.equals(loadedEntries, configured)) {
                // ** MonitorExit[var1_1] (shouldn't be in output)
                return;
            }
            loadedEntries = (String[])configured.clone();
            ArrayList<Target> parsed = new ArrayList<Target>();
            for (String entry : loadedEntries) {
                Target target = BeePollinationTargets.parse(entry);
                if (target == null) continue;
                parsed.add(target);
            }
            targets = Collections.unmodifiableList(parsed);
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return;
        }
    }

    private static Target parse(String configured) {
        String entry;
        String string = entry = configured == null ? "" : configured.trim();
        if (entry.isEmpty()) {
            return null;
        }
        try {
            Block block;
            String blockName = entry;
            Integer metadata = null;
            LinkedHashMap<String, String> propertyValues = new LinkedHashMap<String, String>();
            int bracket = entry.indexOf(91);
            if (bracket >= 0) {
                if (!entry.endsWith("]") || bracket == 0) {
                    throw new IllegalArgumentException("invalid property selector");
                }
                blockName = entry.substring(0, bracket).trim();
                String properties = entry.substring(bracket + 1, entry.length() - 1).trim();
                if (properties.isEmpty()) {
                    throw new IllegalArgumentException("empty property selector");
                }
                for (String propertyEntry : properties.split(",")) {
                    int equals = propertyEntry.indexOf(61);
                    if (equals <= 0 || equals == propertyEntry.length() - 1) {
                        throw new IllegalArgumentException("invalid property selector");
                    }
                    propertyValues.put(propertyEntry.substring(0, equals).trim(), propertyEntry.substring(equals + 1).trim());
                }
            } else {
                int metadataSeparator = entry.lastIndexOf(64);
                if (metadataSeparator > entry.indexOf(58)) {
                    blockName = entry.substring(0, metadataSeparator).trim();
                    metadata = Integer.parseInt(entry.substring(metadataSeparator + 1).trim());
                    if (metadata < 0 || metadata > 15) {
                        throw new IllegalArgumentException("metadata must be between 0 and 15");
                    }
                }
            }
            if ((block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(blockName))) == null) {
                throw new IllegalArgumentException("block is not registered");
            }
            LinkedHashMap expectedProperties = new LinkedHashMap();
            for (Map.Entry propertyEntry : propertyValues.entrySet()) {
                IProperty<?> property = BeePollinationTargets.findProperty(block, (String)propertyEntry.getKey());
                if (property == null) {
                    throw new IllegalArgumentException("unknown property " + (String)propertyEntry.getKey());
                }
                Comparable<?> value = BeePollinationTargets.parsePropertyValue(property, (String)propertyEntry.getValue());
                if (value == null) {
                    throw new IllegalArgumentException("invalid value " + (String)propertyEntry.getValue() + " for property " + (String)propertyEntry.getKey());
                }
                expectedProperties.put(property, value);
            }
            return new Target(block, metadata, expectedProperties);
        }
        catch (RuntimeException ex) {
            LOGGER.warn("Ignoring invalid bee pollination target '{}': {}", (Object)entry, (Object)ex.getMessage());
            return null;
        }
    }

    private static IProperty<?> findProperty(Block block, String name) {
        for (IProperty property : block.func_176194_O().func_177623_d()) {
            if (!property.func_177701_a().equals(name)) continue;
            return property;
        }
        return null;
    }

    private static Comparable<?> parsePropertyValue(IProperty<?> property, String value) {
        return (Comparable)property.func_185929_b(value).orNull();
    }

    private static final class Target {
        private final Block block;
        private final Integer metadata;
        private final Map<IProperty<?>, Comparable<?>> properties;

        private Target(Block block, Integer metadata, Map<IProperty<?>, Comparable<?>> properties) {
            this.block = block;
            this.metadata = metadata;
            this.properties = properties;
        }

        private boolean matches(IBlockState state) {
            if (state.func_177230_c() != this.block) {
                return false;
            }
            if (this.metadata != null && this.block.func_176201_c(state) != this.metadata.intValue()) {
                return false;
            }
            for (Map.Entry<IProperty<?>, Comparable<?>> entry : this.properties.entrySet()) {
                if (entry.getValue().equals(state.func_177228_b().get(entry.getKey()))) continue;
                return false;
            }
            return true;
        }
    }
}

