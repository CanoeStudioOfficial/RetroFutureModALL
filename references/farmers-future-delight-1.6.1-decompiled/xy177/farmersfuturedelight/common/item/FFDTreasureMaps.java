/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.MapData
 *  net.minecraft.world.storage.MapDecoration$Type
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapDecoration;

public final class FFDTreasureMaps {
    private FFDTreasureMaps() {
    }

    public static ItemStack create(World world, BlockPos target) {
        ItemStack map = ItemMap.func_190906_a((World)world, (double)target.func_177958_n(), (double)target.func_177952_p(), (byte)2, (boolean)true, (boolean)true);
        ItemMap.func_190905_a((World)world, (ItemStack)map);
        MapData.func_191094_a((ItemStack)map, (BlockPos)target, (String)"+", (MapDecoration.Type)MapDecoration.Type.TARGET_X);
        map.func_190924_f("filled_map.buried_treasure");
        return map;
    }
}

