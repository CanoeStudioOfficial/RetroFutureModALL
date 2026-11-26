package com.canoestudio.retrofutureupdateaquatic;

import java.io.File;
import net.minecraftforge.common.config.Configuration;

public final class AquaticConfig {
    private static final String FEATURES = "features";
    private static final String GROWTH = "growth";

    private static FeatureMode kelpMode = FeatureMode.AUTO;
    private static FeatureMode seagrassMode = FeatureMode.AUTO;
    private static FeatureMode seaPickleMode = FeatureMode.AUTO;
    private static FeatureMode coralMode = FeatureMode.AUTO;
    private static FeatureMode bubbleColumnMode = FeatureMode.AUTO;
    public static float kelpGrowthChance = 0.14F;
    public static int seaPickleSpreadChanceRoll = 6;

    private AquaticConfig() {
    }

    public static synchronized void load(File file) {
        Configuration config = new Configuration(file);
        kelpMode = readMode(config, "kelpMode", "海带内容开关");
        seagrassMode = readMode(config, "seagrassMode", "海草内容开关");
        seaPickleMode = readMode(config, "seaPickleMode", "海泡菜内容开关");
        coralMode = readMode(config, "coralMode", "珊瑚、珊瑚块与珊瑚扇内容开关");
        bubbleColumnMode = readMode(config, "bubbleColumnMode", "气泡柱内容开关");
        kelpGrowthChance = config.getFloat("kelpGrowthChance", GROWTH, 0.14F, 0.0F, 1.0F,
                "海带每次随机刻生长的概率，1.13.2 默认为 0.14。");
        seaPickleSpreadChanceRoll = config.getInt("seaPickleSpreadChanceRoll", GROWTH,
                6, 1, 1000,
                "海泡菜使用骨粉时每个候选位置扩散成功概率的分母，默认 6。");
        if (config.hasChanged()) {
            config.save();
        }
    }

    public static boolean isKelpEnabled() {
        return kelpMode != FeatureMode.DISABLED;
    }

    public static boolean isSeagrassEnabled() {
        return seagrassMode != FeatureMode.DISABLED;
    }

    public static boolean isSeaPickleEnabled() {
        return seaPickleMode != FeatureMode.DISABLED;
    }

    public static boolean isCoralEnabled() {
        return coralMode != FeatureMode.DISABLED;
    }

    public static boolean isBubbleColumnEnabled() {
        return bubbleColumnMode != FeatureMode.DISABLED;
    }

    private static FeatureMode readMode(Configuration config, String key, String comment) {
        String value = config.getString(key, FEATURES, FeatureMode.AUTO.name(),
                comment + "。默认值为 AUTO。可选值：ENABLED、DISABLED、AUTO。",
                new String[] {"ENABLED", "DISABLED", "AUTO"});
        return FeatureMode.parse(value);
    }

    private enum FeatureMode {
        ENABLED,
        DISABLED,
        AUTO;

        private static FeatureMode parse(String value) {
            if (value != null) {
                for (FeatureMode mode : values()) {
                    if (mode.name().equalsIgnoreCase(value.trim())) {
                        return mode;
                    }
                }
            }
            return AUTO;
        }
    }
}
