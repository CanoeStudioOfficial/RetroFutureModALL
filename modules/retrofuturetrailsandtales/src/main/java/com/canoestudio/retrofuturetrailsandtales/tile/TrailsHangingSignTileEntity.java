package com.canoestudio.retrofuturetrailsandtales.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntitySign;

public final class TrailsHangingSignTileEntity extends TileEntitySign {
    private boolean attached;

    public boolean isAttached() {
        return attached;
    }

    public void setAttached(boolean attached) {
        this.attached = attached;
        markDirty();
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setBoolean("Attached", attached);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        attached = compound.getBoolean("Attached");
    }

    @Override
    public void onDataPacket(NetworkManager network,
                             SPacketUpdateTileEntity packet) {
        super.onDataPacket(network, packet);
        if (world != null) {
            world.notifyBlockUpdate(pos, world.getBlockState(pos),
                    world.getBlockState(pos), 3);
        }
    }
}
