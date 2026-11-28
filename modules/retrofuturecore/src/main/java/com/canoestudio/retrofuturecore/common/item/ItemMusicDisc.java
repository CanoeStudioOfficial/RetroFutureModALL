package com.canoestudio.retrofuturecore.common.item;

import net.minecraft.item.ItemRecord;
import net.minecraft.util.SoundEvent;
import com.canoestudio.retrofuturecore.RetrofutureCore;

public final class ItemMusicDisc extends ItemRecord {
    public ItemMusicDisc(String name, SoundEvent sound) {
        super(name, sound);
        String namespace = "pigstep".equals(name)
                ? com.canoestudio.retrofuturecore.api.netherupdate
                        .NetherUpdateContentSupport.MODID
                : RetrofutureCore.MODID;
        setRegistryName(namespace, "music_disc_" + name);
        setTranslationKey(namespace + ".music_disc_" + name);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }
}
