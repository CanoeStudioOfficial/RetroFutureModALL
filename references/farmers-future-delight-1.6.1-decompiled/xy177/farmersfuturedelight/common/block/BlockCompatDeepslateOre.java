/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class BlockCompatDeepslateOre
extends BlockFutureStone {
    private final String material;
    private final IBlockState sourceState;
    private final ItemStack sourceStack;

    public BlockCompatDeepslateOre(String name, String material, IBlockState sourceState, ItemStack sourceStack, int harvestLevel) {
        super(name, 4.5f, 3.0f, SoundType.field_185851_d, harvestLevel);
        this.material = material;
        this.sourceState = sourceState;
        this.sourceStack = sourceStack.func_77946_l();
        String harvestTool = sourceState.func_177230_c().getHarvestTool(sourceState);
        int sourceHarvestLevel = sourceState.func_177230_c().getHarvestLevel(sourceState);
        if (harvestTool != null && sourceHarvestLevel >= 0) {
            this.setHarvestLevel(harvestTool, sourceHarvestLevel);
        }
    }

    public IBlockState sourceState() {
        return this.sourceState;
    }

    public String material() {
        return this.material;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }

    public float func_176195_g(IBlockState state, World world, BlockPos pos) {
        try {
            return this.sourceState.func_177230_c().func_176195_g(this.sourceState, world, pos);
        }
        catch (RuntimeException ignored) {
            return super.func_176195_g(state, world, pos);
        }
    }

    public SoundType getSoundType(IBlockState state, World world, BlockPos pos, Entity entity) {
        try {
            return this.sourceState.func_177230_c().getSoundType(this.sourceState, world, pos, entity);
        }
        catch (RuntimeException ignored) {
            return super.getSoundType(state, world, pos, entity);
        }
    }

    public float func_149638_a(Entity exploder) {
        try {
            return this.sourceState.func_177230_c().func_149638_a(exploder);
        }
        catch (RuntimeException ignored) {
            return super.func_149638_a(exploder);
        }
    }

    public float getExplosionResistance(World world, BlockPos pos, Entity exploder, Explosion explosion) {
        try {
            return this.sourceState.func_177230_c().getExplosionResistance(world, pos, exploder, explosion);
        }
        catch (RuntimeException ignored) {
            return super.getExplosionResistance(world, pos, exploder, explosion);
        }
    }

    public int getLightValue(IBlockState state, IBlockAccess world, BlockPos pos) {
        try {
            return this.sourceState.func_177230_c().getLightValue(this.sourceState, world, pos);
        }
        catch (RuntimeException ignored) {
            return super.getLightValue(state, world, pos);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        ItemStack raw = this.rawStack();
        if (!raw.func_190926_b()) {
            return raw.func_77973_b();
        }
        Item item = this.sourceState.func_177230_c().func_180660_a(this.sourceState, random, fortune);
        return item == null ? this.sourceStack.func_77973_b() : item;
    }

    public int func_149745_a(Random random) {
        ItemStack raw = this.rawStack();
        return raw.func_190926_b() ? this.sourceState.func_177230_c().func_149745_a(random) : FFDConfig.rawOreDropAmount;
    }

    public int func_149679_a(int fortune, Random random) {
        ItemStack raw = this.rawStack();
        if (raw.func_190926_b()) {
            return this.sourceState.func_177230_c().func_149679_a(fortune, random);
        }
        int count = this.func_149745_a(random);
        if (fortune <= 0) {
            return count;
        }
        int multiplier = random.nextInt(fortune + 2) - 1;
        return count * (Math.max(0, multiplier) + 1);
    }

    public int quantityDropped(IBlockState state, int fortune, Random random) {
        ItemStack raw = this.rawStack();
        return raw.func_190926_b() ? this.sourceState.func_177230_c().quantityDropped(this.sourceState, fortune, random) : this.func_149679_a(fortune, random);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (this.rawStack().func_190926_b()) {
            this.sourceState.func_177230_c().getDrops(drops, world, pos, this.sourceState, fortune);
        } else {
            super.getDrops(drops, world, pos, state, fortune);
        }
    }

    public int func_180651_a(IBlockState state) {
        ItemStack raw = this.rawStack();
        return raw.func_190926_b() ? this.sourceState.func_177230_c().func_180651_a(this.sourceState) : raw.func_77960_j();
    }

    public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos, int fortune) {
        return this.sourceState.func_177230_c().getExpDrop(this.sourceState, world, pos, fortune);
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack((Block)this);
    }

    private ItemStack rawStack() {
        for (int index = 0; index < FFDRawOres.NAMES.length; ++index) {
            if (!this.material.equals(FFDRawOres.NAMES[index])) continue;
            return FFDItems.effectiveStack(FFDItems.RAW_ORE_ITEMS[index]);
        }
        FFDCustomRawOres.Entry custom = FFDCustomRawOres.get(this.material);
        if (custom != null) {
            return custom.rawStack();
        }
        return ItemStack.field_190927_a;
    }
}

