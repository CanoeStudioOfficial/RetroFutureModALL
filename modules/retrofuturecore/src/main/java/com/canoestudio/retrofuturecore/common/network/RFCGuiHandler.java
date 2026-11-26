package com.canoestudio.retrofuturecore.common.network;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.inventory.ContainerCookingFurnace;
import com.canoestudio.retrofuturecore.common.inventory.ContainerStonecutter;
import com.canoestudio.retrofuturecore.common.inventory.ContainerSmithingTable;
import com.canoestudio.retrofuturecore.common.inventory.ContainerGrindstone;
import com.canoestudio.retrofuturecore.common.inventory.ContainerCartographyTable;
import com.canoestudio.retrofuturecore.common.inventory.ContainerLoom;
import com.canoestudio.retrofuturecore.common.inventory.ContainerLectern;
import com.canoestudio.retrofuturecore.common.tile.TileEntityLectern;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCookingFurnace;
import com.canoestudio.retrofuturecore.common.tile.TileEntityStonecutter;
import com.canoestudio.retrofuturecore.common.tile.TileEntityGrindstone;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCartographyTable;

public class RFCGuiHandler implements IGuiHandler {
    public static final int COOKING_FURNACE = 0;
    public static final int STONECUTTER = 1;
    public static final int GRINDSTONE = 2;
    public static final int CARTOGRAPHY_TABLE = 3;
    public static final int LOOM = 4;
    public static final int LECTERN = 5;
    public static final int SMITHING_TABLE = 6;

    @Override
    @Nullable
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        TileEntity tile = world.getTileEntity(new BlockPos(x, y, z));
        if (id == COOKING_FURNACE && tile instanceof TileEntityCookingFurnace
                && ((TileEntityCookingFurnace) tile).isUsableByPlayer(player)) {
            return new ContainerCookingFurnace(player.inventory, (TileEntityCookingFurnace) tile);
        }
        if (id == STONECUTTER && tile instanceof TileEntityStonecutter
                && ((TileEntityStonecutter) tile).isUsableByPlayer(player)) {
            return new ContainerStonecutter(player.inventory, (TileEntityStonecutter) tile);
        }
        if (id == GRINDSTONE && tile instanceof TileEntityGrindstone
                && ((TileEntityGrindstone) tile).isUsableByPlayer(player)) {
            return new ContainerGrindstone(player.inventory, (TileEntityGrindstone) tile);
        }
        if (id == CARTOGRAPHY_TABLE && tile instanceof TileEntityCartographyTable
                && ((TileEntityCartographyTable) tile).isUsableByPlayer(player)) {
            return new ContainerCartographyTable(player.inventory,
                    (TileEntityCartographyTable) tile);
        }
        if (id == LOOM) {
            return new ContainerLoom(player.inventory, world, new BlockPos(x, y, z));
        }
        if (id == LECTERN && tile instanceof TileEntityLectern
                && ((TileEntityLectern) tile).isUsableByPlayer(player)) {
            return new ContainerLectern((TileEntityLectern) tile);
        }
        if (id == SMITHING_TABLE) {
            ContainerSmithingTable container = new ContainerSmithingTable(player.inventory, world,
                    new BlockPos(x, y, z));
            return container.canInteractWith(player) ? container : null;
        }
        return null;
    }

    @Override
    @Nullable
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        return RetrofutureCore.proxy.getWorkstationGui(id, player, world, new BlockPos(x, y, z));
    }
}
