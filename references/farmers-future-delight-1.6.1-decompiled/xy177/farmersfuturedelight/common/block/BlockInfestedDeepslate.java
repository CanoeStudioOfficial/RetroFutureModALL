/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.monster.EntitySilverfish
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockDeepslate;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class BlockInfestedDeepslate
extends BlockDeepslate {
    public BlockInfestedDeepslate() {
        super("infested_deepslate");
        this.func_149711_c(1.5f);
    }

    @Override
    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    @Override
    protected ItemStack func_180643_i(IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.DEEPSLATE);
    }

    public void func_180653_a(World world, BlockPos pos, IBlockState state, float chance, int fortune) {
        if (!world.field_72995_K && world.func_82736_K().func_82766_b("doTileDrops")) {
            EntitySilverfish silverfish = new EntitySilverfish(world);
            silverfish.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, 0.0f, 0.0f);
            world.func_72838_d((Entity)silverfish);
            silverfish.func_70656_aK();
        }
    }
}

