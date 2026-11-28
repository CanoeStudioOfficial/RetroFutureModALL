package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.SoundType;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;

public class BlockAmethyst extends BlockFutureStone {
    public BlockAmethyst(String name, SoundType soundType) {
        this(LushCavesContentSupport.MODID, name, soundType);
    }

    public BlockAmethyst(String namespace, String name, SoundType soundType) {
        super(namespace, name, 1.5F, 1.5F, soundType);
    }
}
