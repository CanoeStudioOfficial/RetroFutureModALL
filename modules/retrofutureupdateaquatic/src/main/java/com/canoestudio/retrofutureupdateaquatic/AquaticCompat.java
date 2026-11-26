package com.canoestudio.retrofutureupdateaquatic;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class AquaticCompat {
    private static final String[] LOCAL_CORALS = {"tube", "brain", "bubble", "fire", "horn"};
    private static final String[] EXTERNAL_CORALS = {"blue", "pink", "purple", "red", "yellow"};

    private AquaticCompat() {
    }

    public static IBlockState getExternalBlockState(Feature feature, String path) {
        if (feature != Feature.CORAL || path == null) {
            return null;
        }
        String externalPath = coralPath(path);
        if (externalPath == null) {
            return null;
        }
        Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("oe", externalPath));
        return block == null ? null : block.getDefaultState();
    }

    private static String coralPath(String path) {
        boolean dead = path.startsWith("dead_");
        String name = dead ? path.substring("dead_".length()) : path;
        for (int index = 0; index < LOCAL_CORALS.length; index++) {
            String local = LOCAL_CORALS[index];
            if (!name.startsWith(local + "_coral")) {
                continue;
            }
            String external = EXTERNAL_CORALS[index] + name.substring(local.length());
            if (dead) {
                external += "_dead";
            }
            return external.replace("_coral_wall_fan", "_coral_fan");
        }
        return null;
    }

    public enum Feature {
        CORAL
    }
}
