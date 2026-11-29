/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockStandingSign
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.IBlockWoodSign;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockWoodStandingSign
extends BlockStandingSign
implements IBlockWoodSign {
    private final String woodName;

    public BlockWoodStandingSign(String woodName) {
        this(woodName, null);
    }

    public BlockWoodStandingSign(String woodName, SoundType sound) {
        this.woodName = woodName;
        this.setRegistryName("farmers_future_delight", woodName + "_sign");
        this.func_149663_c("farmers_future_delight." + woodName + "_sign");
        this.func_149711_c(1.0f);
        this.func_149672_a(sound != null ? sound : (this.isNetherWood() ? FFDSounds.NETHER_WOOD : SoundType.field_185848_a));
    }

    @Override
    public String getWoodName() {
        return this.woodName;
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return world.func_180495_p(pos.func_177977_b()).func_185904_a().func_76220_a() && super.func_176196_c(world, pos);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_111206_d((String)("farmers_future_delight:" + this.woodName + "_sign"));
    }

    public ItemStack func_185473_a(World world, BlockPos position, IBlockState state) {
        return new ItemStack(this.func_180660_a(state, world.field_73012_v, 0));
    }
}

