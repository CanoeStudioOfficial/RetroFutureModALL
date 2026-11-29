/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.GameRegistry
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import xy177.farmersfuturedelight.common.tile.TileEntityBarrel;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;
import xy177.farmersfuturedelight.common.tile.TileEntityBell;
import xy177.farmersfuturedelight.common.tile.TileEntityBrushable;
import xy177.farmersfuturedelight.common.tile.TileEntityCampfire;
import xy177.farmersfuturedelight.common.tile.TileEntityCartographyTable;
import xy177.farmersfuturedelight.common.tile.TileEntityCaveVines;
import xy177.farmersfuturedelight.common.tile.TileEntityChiseledBookshelf;
import xy177.farmersfuturedelight.common.tile.TileEntityComposter;
import xy177.farmersfuturedelight.common.tile.TileEntityConduit;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;
import xy177.farmersfuturedelight.common.tile.TileEntityDecoratedPot;
import xy177.farmersfuturedelight.common.tile.TileEntityGrindstone;
import xy177.farmersfuturedelight.common.tile.TileEntityHangingSign;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;
import xy177.farmersfuturedelight.common.tile.TileEntityLectern;
import xy177.farmersfuturedelight.common.tile.TileEntityNetherVines;
import xy177.farmersfuturedelight.common.tile.TileEntityPiglinHead;
import xy177.farmersfuturedelight.common.tile.TileEntitySculkCatalyst;
import xy177.farmersfuturedelight.common.tile.TileEntitySculkSensor;
import xy177.farmersfuturedelight.common.tile.TileEntitySculkShrieker;
import xy177.farmersfuturedelight.common.tile.TileEntityStonecutter;

public final class FFDTileEntities {
    private FFDTileEntities() {
    }

    public static void register() {
        GameRegistry.registerTileEntity(TileEntityBrushable.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "brushable_block"));
        GameRegistry.registerTileEntity(TileEntityDecoratedPot.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "decorated_pot"));
        GameRegistry.registerTileEntity(TileEntityChiseledBookshelf.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "chiseled_bookshelf"));
        GameRegistry.registerTileEntity(TileEntityPiglinHead.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "piglin_head"));
        GameRegistry.registerTileEntity(TileEntityHangingSign.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "hanging_sign"));
        GameRegistry.registerTileEntity(TileEntitySculkCatalyst.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "sculk_catalyst"));
        GameRegistry.registerTileEntity(TileEntitySculkSensor.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "sculk_sensor"));
        GameRegistry.registerTileEntity(TileEntitySculkShrieker.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "sculk_shrieker"));
        GameRegistry.registerTileEntity(TileEntityJigsaw.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "jigsaw"));
        GameRegistry.registerTileEntity(TileEntityCampfire.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "campfire"));
        GameRegistry.registerTileEntity(TileEntityCookingFurnace.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "cooking_furnace"));
        GameRegistry.registerTileEntity(TileEntityComposter.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "composter"));
        GameRegistry.registerTileEntity(TileEntityBarrel.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "barrel"));
        GameRegistry.registerTileEntity(TileEntityStonecutter.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "stonecutter"));
        GameRegistry.registerTileEntity(TileEntityGrindstone.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "grindstone"));
        GameRegistry.registerTileEntity(TileEntityCartographyTable.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "cartography_table"));
        GameRegistry.registerTileEntity(TileEntityLectern.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "lectern"));
        GameRegistry.registerTileEntity(TileEntityBell.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "bell"));
        GameRegistry.registerTileEntity(TileEntityBeehive.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "beehive"));
        GameRegistry.registerTileEntity(TileEntityCaveVines.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "cave_vines"));
        GameRegistry.registerTileEntity(TileEntityNetherVines.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "nether_vines"));
        GameRegistry.registerTileEntity(TileEntityConduit.class, (ResourceLocation)new ResourceLocation("farmers_future_delight", "conduit"));
    }
}

