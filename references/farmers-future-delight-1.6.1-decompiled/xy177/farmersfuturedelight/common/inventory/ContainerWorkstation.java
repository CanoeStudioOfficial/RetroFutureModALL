/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketSetSlot
 */
package xy177.farmersfuturedelight.common.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSetSlot;

public abstract class ContainerWorkstation
extends Container {
    private final int workstationSlots;

    protected ContainerWorkstation(int workstationSlots) {
        this.workstationSlots = workstationSlots;
    }

    public ItemStack func_184996_a(int slotId, int dragType, ClickType clickType, EntityPlayer player) {
        ItemStack result = super.func_184996_a(slotId, dragType, clickType, player);
        if (player instanceof EntityPlayerMP) {
            EntityPlayerMP serverPlayer = (EntityPlayerMP)player;
            for (int index = 0; index < this.workstationSlots; ++index) {
                serverPlayer.field_71135_a.func_147359_a((Packet)new SPacketSetSlot(this.field_75152_c, index, ((Slot)this.field_75151_b.get(index)).func_75211_c()));
            }
        }
        return result;
    }
}

