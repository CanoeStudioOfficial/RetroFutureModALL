/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemRecord
 *  net.minecraft.util.SoundEvent
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.item.ItemRecord;
import net.minecraft.util.SoundEvent;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public final class ItemMusicDisc
extends ItemRecord {
    public ItemMusicDisc(String name, SoundEvent sound) {
        super(name, sound);
        this.setRegistryName("farmers_future_delight", "music_disc_" + name);
        this.func_77655_b("farmers_future_delight.music_disc_" + name);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }
}

