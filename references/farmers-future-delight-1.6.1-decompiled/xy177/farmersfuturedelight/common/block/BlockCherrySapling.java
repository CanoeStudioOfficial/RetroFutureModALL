/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.terraingen.TerrainGen
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.TerrainGen;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.BeeNestTreeGeneration;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenCherryTree;

public final class BlockCherrySapling
extends BlockBush
implements IGrowable {
    public static final PropertyBool READY = PropertyBool.func_177716_a((String)"ready");
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.1, 0.0, 0.1, 0.9, 0.8, 0.9);

    public BlockCherrySapling() {
        this.setRegistryName("farmers_future_delight", "cherry_sapling");
        this.func_149663_c("farmers_future_delight.cherry_sapling");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(FFDSounds.BAMBOO_SAPLING);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)READY, (Comparable)Boolean.valueOf(false)));
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    protected boolean func_185514_i(IBlockState state) {
        return super.func_185514_i(state) || FFDLushCaveBlockProvider.get().isMossBlock(state) || FFDLushCaveBlockProvider.get().isRootedDirt(state);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        super.func_180650_b(world, pos, state, random);
        if (!world.field_72995_K && world.func_180495_p(pos) == state && world.func_175671_l(pos.func_177984_a()) >= 9 && random.nextInt(7) == 0) {
            this.func_176474_b(world, random, pos, state);
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean client) {
        return true;
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return random.nextFloat() < 0.45f;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (!((Boolean)state.func_177229_b((IProperty)READY)).booleanValue()) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)READY, (Comparable)Boolean.valueOf(true)), 4);
        } else if (TerrainGen.saplingGrowTree((World)world, (Random)random, (BlockPos)pos)) {
            BeeNestTreeGeneration.generateSapling(WorldGenCherryTree.INSTANCE, world, random, pos);
        }
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return this.func_185514_i(world.func_180495_p(pos.func_177977_b())) || super.func_180671_f(world, pos, state);
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{READY});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)READY, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)READY) != false ? 1 : 0;
    }
}

