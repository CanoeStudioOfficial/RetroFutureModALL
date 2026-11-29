/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockButtonWood
 *  net.minecraft.block.SoundType
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import javax.annotation.Nullable;
import net.minecraft.block.BlockButtonWood;
import net.minecraft.block.SoundType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNetherButton
extends BlockButtonWood {
    private final SoundEvent clickOn;
    private final SoundEvent clickOff;

    public BlockNetherButton(String name) {
        this(name, FFDSounds.NETHER_WOOD, FFDSounds.NETHER_WOOD_BUTTON_CLICK_ON, FFDSounds.NETHER_WOOD_BUTTON_CLICK_OFF);
    }

    public BlockNetherButton(String name, SoundType sound, SoundEvent clickOn, SoundEvent clickOff) {
        this.clickOn = clickOn;
        this.clickOff = clickOff;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(sound);
    }

    protected void func_185615_a(@Nullable EntityPlayer player, World world, BlockPos pos) {
        world.func_184133_a(player, pos, this.clickOn, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    protected void func_185617_b(World world, BlockPos pos) {
        world.func_184133_a(null, pos, this.clickOff, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }
}

