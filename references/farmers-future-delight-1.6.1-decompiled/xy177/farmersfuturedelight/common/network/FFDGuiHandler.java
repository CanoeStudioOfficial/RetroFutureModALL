/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.IGuiHandler
 */
package xy177.farmersfuturedelight.common.network;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.inventory.ContainerCartographyTable;
import xy177.farmersfuturedelight.common.inventory.ContainerCookingFurnace;
import xy177.farmersfuturedelight.common.inventory.ContainerGrindstone;
import xy177.farmersfuturedelight.common.inventory.ContainerLectern;
import xy177.farmersfuturedelight.common.inventory.ContainerLoom;
import xy177.farmersfuturedelight.common.inventory.ContainerSmithingTable;
import xy177.farmersfuturedelight.common.inventory.ContainerStonecutter;
import xy177.farmersfuturedelight.common.tile.TileEntityCartographyTable;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;
import xy177.farmersfuturedelight.common.tile.TileEntityGrindstone;
import xy177.farmersfuturedelight.common.tile.TileEntityLectern;
import xy177.farmersfuturedelight.common.tile.TileEntityStonecutter;

public class FFDGuiHandler
implements IGuiHandler {
    public static final int COOKING_FURNACE = 0;
    public static final int STONECUTTER = 1;
    public static final int GRINDSTONE = 2;
    public static final int CARTOGRAPHY_TABLE = 3;
    public static final int LOOM = 4;
    public static final int LECTERN = 5;
    public static final int SMITHING_TABLE = 6;

    @Nullable
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
        if (id == 0 && tile instanceof TileEntityCookingFurnace && ((TileEntityCookingFurnace)tile).func_70300_a(player)) {
            return new ContainerCookingFurnace(player.field_71071_by, (TileEntityCookingFurnace)tile);
        }
        if (id == 1 && tile instanceof TileEntityStonecutter && ((TileEntityStonecutter)tile).func_70300_a(player)) {
            return new ContainerStonecutter(player.field_71071_by, (TileEntityStonecutter)tile);
        }
        if (id == 2 && tile instanceof TileEntityGrindstone && ((TileEntityGrindstone)tile).func_70300_a(player)) {
            return new ContainerGrindstone(player.field_71071_by, (TileEntityGrindstone)tile);
        }
        if (id == 3 && tile instanceof TileEntityCartographyTable && ((TileEntityCartographyTable)tile).func_70300_a(player)) {
            return new ContainerCartographyTable(player.field_71071_by, (TileEntityCartographyTable)tile);
        }
        if (id == 4) {
            return new ContainerLoom(player.field_71071_by, world, new BlockPos(x, y, z));
        }
        if (id == 5 && tile instanceof TileEntityLectern && ((TileEntityLectern)tile).isUsableByPlayer(player)) {
            return new ContainerLectern((TileEntityLectern)tile);
        }
        if (id == 6) {
            ContainerSmithingTable container = new ContainerSmithingTable(player.field_71071_by, world, new BlockPos(x, y, z));
            return container.func_75145_c(player) ? container : null;
        }
        return null;
    }

    @Nullable
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        return FarmerFutureDelight.proxy.getWorkstationGui(id, player, world, new BlockPos(x, y, z));
    }
}

