package com.canoestudio.retrofuturecore.presentation.client;

import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.presentation.Presentation;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.MetadataSerializer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

@SideOnly(Side.CLIENT)
public final class VanillaAssetPack implements IResourcePack {

    static final VanillaAssetPack INSTANCE = new VanillaAssetPack();
    private static final Set<String> DOMAINS = Collections.singleton("minecraft");
    private static boolean installed;

    private VanillaAssetPack() {
    }

    @SuppressWarnings("unchecked")
    public static synchronized void install() {
        if (installed) {
            return;
        }
        try {
            List<IResourcePack> packs = (List<IResourcePack>) ReflectionHelper.findField(Minecraft.class,
                    "defaultResourcePacks", "field_110449_ao").get(Minecraft.getMinecraft());
            packs.add(INSTANCE);
            installed = true;
        } catch (Exception e) {
            RetroFutureCore.LOGGER.error("Presentation: could not add the vanilla asset pack; vanilla's assets and text stay 1.12.2's", e);
        }
    }

    public static boolean isInstalled() {
        return installed;
    }

    @Nullable
    private static String langCode(ResourceLocation location) {
        String p = location.getPath();
        if ("minecraft".equals(location.getNamespace()) && p.startsWith("lang/") && p.endsWith(".lang") && p.indexOf('/', 5) < 0) {
            return p.substring(5, p.length() - 5).toLowerCase(Locale.ROOT);
        }
        return null;
    }

    @Nullable
    public static byte[] composedLang(String code) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        boolean any = false;
        for (ResourceLocation folder : Presentation.vanillaTexts()) {
            byte[] file = read(new ResourceLocation(folder.getNamespace(), folder.getPath() + "/" + code + ".lang"));
            if (file != null) {
                out.write(file, 0, file.length);
                out.write('\n');
                any = true;
            }
        }
        return any ? out.toByteArray() : null;
    }

    @Nullable
    private static byte[] read(ResourceLocation source) {
        String path = "assets/" + source.getNamespace() + "/" + source.getPath();
        try (InputStream in = VanillaAssetPack.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                return null;
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int r;
            while ((r = in.read(buf)) > 0) {
                out.write(buf, 0, r);
            }
            return out.toByteArray();
        } catch (IOException e) {
            return null;
        }
    }

    @Nullable
    private static ResourceLocation source(ResourceLocation location) {
        if (!"minecraft".equals(location.getNamespace())) {
            return null;
        }
        return Presentation.asset(location.getPath());
    }

    @Override
    public InputStream getInputStream(ResourceLocation location) throws IOException {
        String code = langCode(location);
        byte[] bytes;
        if (code != null) {
            bytes = composedLang(code);
        } else {
            ResourceLocation src = source(location);
            bytes = src == null ? null : read(src);
        }
        if (bytes == null) {
            throw new FileNotFoundException(location.toString());
        }
        return new ByteArrayInputStream(bytes);
    }

    @Override
    public boolean resourceExists(ResourceLocation location) {
        String code = langCode(location);
        if (code != null) {
            return composedLang(code) != null;
        }
        ResourceLocation src = source(location);
        return src != null && VanillaAssetPack.class.getClassLoader().getResource("assets/" + src.getNamespace() + "/" + src.getPath()) != null;
    }

    @Override
    public Set<String> getResourceDomains() {
        return DOMAINS;
    }

    @Nullable
    @Override
    public <T extends IMetadataSection> T getPackMetadata(MetadataSerializer serializer, String section) {
        return null;
    }

    @Override
    public BufferedImage getPackImage() throws IOException {
        throw new FileNotFoundException("pack.png");
    }

    @Override
    public String getPackName() {
        return RetroFutureCore.MOD_ID + ":vanilla_by_version";
    }

    public static void afterLoading(Minecraft mc) {
        if (!installed) {
            return;
        }
        if (!Presentation.vanillaTexts().isEmpty()) {
            mc.getLanguageManager().onResourceManagerReload(mc.getResourceManager());
        }
        int textures = 0;
        for (String path : Presentation.assets().keySet()) {
            ResourceLocation rl = new ResourceLocation(path);
            net.minecraft.client.renderer.texture.ITextureObject tex = mc.getTextureManager().getTexture(rl);
            if (tex instanceof net.minecraft.client.renderer.texture.SimpleTexture) {
                try {
                    ((net.minecraft.client.renderer.texture.SimpleTexture) tex).loadTexture(mc.getResourceManager());
                    textures++;
                } catch (IOException e) {
                    RetroFutureCore.LOGGER.warn("Presentation: could not reload {}", rl, e);
                }
            }
        }
        RetroFutureCore.LOGGER.info("Presentation: vanilla text from {} folder(s) and {} asset(s) in place ({} reloaded textures)",
                Presentation.vanillaTexts().size(), Presentation.assets().size(), textures);
    }

    public static Map<String, ResourceLocation> served() {
        return Presentation.assets();
    }
}
