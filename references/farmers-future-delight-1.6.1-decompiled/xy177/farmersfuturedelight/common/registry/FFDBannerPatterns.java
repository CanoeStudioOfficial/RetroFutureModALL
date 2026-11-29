/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.BannerPattern
 *  net.minecraftforge.common.util.EnumHelper
 *  net.minecraftforge.fml.common.Loader
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.BannerPattern;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class FFDBannerPatterns {
    public static final BannerPattern GLOBE = FFDBannerPatterns.register("FFD_GLOBE", "globe", "glb");
    public static final BannerPattern PIGLIN = FFDBannerPatterns.register("FFD_PIGLIN", "piglin", "pig");
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Banner Patterns");
    private static Method quarkLayerCount;
    private static boolean checkedQuark;

    private FFDBannerPatterns() {
    }

    public static List<BannerPattern> ingredientPatterns(ItemStack stack) {
        ArrayList<BannerPattern> result = new ArrayList<BannerPattern>();
        if (stack.func_190926_b()) {
            return result;
        }
        for (BannerPattern pattern : BannerPattern.values()) {
            if (pattern == BannerPattern.CREEPER || pattern == BannerPattern.SKULL || pattern == BannerPattern.FLOWER || pattern == BannerPattern.MOJANG || pattern == BannerPattern.BRICKS || pattern == BannerPattern.CURLY_BORDER || !pattern.func_190999_e() || !stack.func_77969_a(pattern.func_190998_f())) continue;
            result.add(pattern);
        }
        return result;
    }

    public static int getLayerLimit() {
        if (!checkedQuark) {
            checkedQuark = true;
            if (Loader.isModLoaded((String)"quark")) {
                try {
                    quarkLayerCount = Class.forName("vazkii.quark.decoration.feature.MoreBannerLayers").getMethod("getLayerCount", new Class[0]);
                }
                catch (LinkageError | ReflectiveOperationException exception) {
                    LOGGER.warn("Cannot read Quark banner layer limit; using six layers", exception);
                }
            }
        }
        if (quarkLayerCount != null) {
            try {
                return Math.max(0, Math.min(Short.MAX_VALUE, ((Number)quarkLayerCount.invoke(null, new Object[0])).intValue()));
            }
            catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
                LOGGER.warn("Cannot read Quark banner layer limit; using six layers", exception);
                quarkLayerCount = null;
            }
        }
        return 6;
    }

    private static BannerPattern register(String identifier, String name, String hash) {
        for (BannerPattern pattern : BannerPattern.values()) {
            if (!hash.equals(pattern.func_190993_b())) continue;
            return pattern;
        }
        return (BannerPattern)EnumHelper.addEnum(BannerPattern.class, (String)identifier, (Class[])new Class[]{String.class, String.class, ItemStack.class}, (Object[])new Object[]{name, hash, ItemStack.field_190927_a});
    }
}

