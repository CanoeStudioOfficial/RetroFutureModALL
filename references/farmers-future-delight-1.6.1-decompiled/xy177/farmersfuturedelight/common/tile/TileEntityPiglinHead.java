/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 */
package xy177.farmersfuturedelight.common.tile;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;

public final class TileEntityPiglinHead
extends TileEntity
implements ITickable {
    private int rotation;
    private int animationTicks;
    private boolean animating;

    public int getRotation() {
        return this.rotation;
    }

    public void setRotation(int rotation) {
        this.rotation = rotation & 0xF;
        this.func_70296_d();
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
    }

    public float animationProgress(float partialTicks) {
        return (float)this.animationTicks + (this.animating ? partialTicks : 0.0f);
    }

    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            this.animating = this.field_145850_b.func_175640_z(this.field_174879_c);
            if (this.animating) {
                ++this.animationTicks;
            }
        }
    }

    public void func_189667_a(Rotation rotation) {
        this.rotation = rotation.func_185833_a(this.rotation, 16);
    }

    public void func_189668_a(Mirror mirror) {
        this.rotation = mirror.func_185802_a(this.rotation, 16);
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        tag.func_74774_a("Rot", (byte)this.rotation);
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.rotation = tag.func_74771_c("Rot") & 0xF;
    }

    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }

    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.handleUpdateTag(packet.func_148857_g());
    }
}

