/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.worldgen;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class FFDOceanStructureLocator {
    private static Locator locator;

    private FFDOceanStructureLocator() {
    }

    public static void setLocator(@Nullable Locator next) {
        locator = next;
    }

    @Nullable
    public static BlockPos findDolphinTreasure(World world, BlockPos origin, int radius) {
        return locator == null ? null : locator.findDolphinTreasure(world, origin, radius);
    }

    @Nullable
    public static BlockPos findBuriedTreasure(World world, BlockPos origin, int radius) {
        return locator == null ? null : locator.findBuriedTreasure(world, origin, radius);
    }

    public static interface Locator {
        @Nullable
        public BlockPos findDolphinTreasure(World var1, BlockPos var2, int var3);

        @Nullable
        public BlockPos findBuriedTreasure(World var1, BlockPos var2, int var3);
    }
}

