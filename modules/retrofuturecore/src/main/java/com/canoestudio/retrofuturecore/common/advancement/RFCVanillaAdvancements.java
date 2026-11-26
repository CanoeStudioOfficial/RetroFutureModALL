package com.canoestudio.retrofuturecore.common.advancement;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.canoestudio.retrofuturecore.RetrofutureCore;

public final class RFCVanillaAdvancements {
    private static final String PREFIX = "/assets/minecraft/advancements/";
    private static final Set<String> OVERRIDES = new HashSet<>(Arrays.asList(
            "adventure/adventuring_time.json", "adventure/kill_a_mob.json",
            "adventure/kill_all_mobs.json", "husbandry/balanced_diet.json",
            "husbandry/bred_all_animals.json", "story/mine_stone.json",
            "husbandry/break_diamond_hoe.json"));

    private RFCVanillaAdvancements() {
    }

    public static BufferedReader newBufferedReader(Path path) throws IOException {
        return newBufferedReader(path, StandardCharsets.UTF_8);
    }

    public static BufferedReader newBufferedReader(Path path, Charset charset) throws IOException {
        String normalized = path.toString().replace('\\', '/');
        int prefixIndex = normalized.indexOf(PREFIX);
        if (prefixIndex >= 0) {
            String relative = normalized.substring(prefixIndex + PREFIX.length());
            if (OVERRIDES.contains(relative) && (!"husbandry/break_diamond_hoe.json".equals(relative)
                    || com.canoestudio.retrofuturecore.common.registry.RFCItems.isItemRegistered(
                            com.canoestudio.retrofuturecore.common.registry.RFCItems.NETHERITE_HOE))) {
                InputStream resource = RFCVanillaAdvancements.class.getResourceAsStream(
                        "/assets/" + RetrofutureCore.MODID + "/advancement_overrides/" + relative);
                if (resource != null) {
                    return new BufferedReader(new InputStreamReader(resource, charset));
                }
            }
        }
        return Files.newBufferedReader(path, charset);
    }
}
