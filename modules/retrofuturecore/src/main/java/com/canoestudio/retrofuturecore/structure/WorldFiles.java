package com.canoestudio.retrofuturecore.structure;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.DimensionManager;

import javax.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class WorldFiles {

    private WorldFiles() {
    }

    @Nullable
    private static File root() {
        try {
            return DimensionManager.getCurrentSaveRootDirectory();
        } catch (RuntimeException e) {
            return null;
        }
    }

    @Nullable
    static File template(ResourceLocation id) {
        File root = root();
        if (root == null) {
            return null;
        }
        List<File> candidates = new ArrayList<File>();
        // 1.12.2's TemplateManager keeps only the path.
        candidates.add(new File(new File(root, "structures"), id.getPath() + ".nbt"));
        candidates.add(new File(root, "generated/" + id.getNamespace() + "/structures/" + id.getPath() + ".nbt"));
        candidates.add(new File(root, "generated/" + id.getNamespace() + "/structure/" + id.getPath() + ".nbt"));
        for (File pack : packs(root)) {
            candidates.add(new File(pack, "data/" + id.getNamespace() + "/structure/" + id.getPath() + ".nbt"));
            candidates.add(new File(pack, "data/" + id.getNamespace() + "/structures/" + id.getPath() + ".nbt"));
        }
        for (File f : candidates) {
            if (f.isFile()) {
                return f;
            }
        }
        return null;
    }

    @Nullable
    static File data(String folder, ResourceLocation id, String ext) {
        File root = root();
        if (root == null) {
            return null;
        }
        for (File pack : packs(root)) {
            File f = new File(pack, "data/" + id.getNamespace() + "/" + folder + "/" + id.getPath() + ext);
            if (f.isFile()) {
                return f;
            }
        }
        return null;
    }

    private static List<File> packs(File root) {
        File[] packs = new File(root, "datapacks").listFiles(File::isDirectory);
        if (packs == null) {
            return new ArrayList<File>();
        }
        Arrays.sort(packs);
        return Arrays.asList(packs);
    }
}
