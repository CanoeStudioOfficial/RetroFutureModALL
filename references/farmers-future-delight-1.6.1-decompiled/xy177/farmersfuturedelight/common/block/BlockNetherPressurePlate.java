/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockPressurePlate
 *  net.minecraft.block.BlockPressurePlate$Sensitivity
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNetherPressurePlate
extends BlockPressurePlate {
    private final SoundEvent clickOn;
    private final SoundEvent clickOff;

    public BlockNetherPressurePlate(String name) {
        this(name, FFDSounds.NETHER_WOOD, FFDSounds.NETHER_WOOD_PRESSURE_PLATE_CLICK_ON, FFDSounds.NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF);
    }

    public BlockNetherPressurePlate(String name, SoundType sound, SoundEvent clickOn, SoundEvent clickOff) {
        super(Material.field_151575_d, BlockPressurePlate.Sensitivity.EVERYTHING);
        this.clickOn = clickOn;
        this.clickOff = clickOff;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(sound);
    }

    protected void func_185507_b(World world, BlockPos pos) {
        world.func_184133_a(null, pos, this.clickOn, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    protected void func_185508_c(World world, BlockPos pos) {
        world.func_184133_a(null, pos, this.clickOff, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }
}

