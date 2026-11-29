/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.entity.EntitySniffer;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public final class BlockSnifferEgg
extends Block {
    public static final PropertyInteger HATCH = PropertyInteger.func_177719_a((String)"hatch", (int)0, (int)2);
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.0625, 0.0, 0.125, 0.9375, 1.0, 0.875);

    public BlockSnifferEgg() {
        super(Material.field_151576_e);
        this.setRegistryName("farmers_future_delight", "sniffer_egg");
        this.func_149663_c("farmers_future_delight.sniffer_egg");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149711_c(0.5f);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)HATCH, (Comparable)Integer.valueOf(0)));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (world.field_72995_K) {
            return;
        }
        boolean boosted = BlockSnifferEgg.isBoosted(world, pos);
        if (boosted) {
            ((WorldServer)world).func_175739_a(EnumParticleTypes.VILLAGER_HAPPY, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.6, (double)pos.func_177952_p() + 0.5, 10, 0.4, 0.4, 0.4, 0.0, new int[0]);
        }
        this.scheduleHatch(world, pos, boosted);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || state.func_177230_c() != this) {
            return;
        }
        float pitch = 0.9f + random.nextFloat() * 0.2f;
        int cracks = (Integer)state.func_177229_b((IProperty)HATCH);
        if (cracks < 2) {
            world.func_184133_a(null, pos, FFDSounds.SNIFFER_EGG_CRACK, SoundCategory.BLOCKS, 0.7f, pitch);
            if (world.func_180501_a(pos, state.func_177226_a((IProperty)HATCH, (Comparable)Integer.valueOf(cracks + 1)), 2)) {
                this.scheduleHatch(world, pos, BlockSnifferEgg.isBoosted(world, pos));
            }
            return;
        }
        world.func_184133_a(null, pos, FFDSounds.SNIFFER_EGG_HATCH, SoundCategory.BLOCKS, 0.7f, pitch);
        world.func_175655_b(pos, false);
        EntitySniffer child = new EntitySniffer(world);
        child.func_70873_a(-48000);
        child.func_70012_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, MathHelper.func_76142_g((float)(random.nextFloat() * 360.0f)), 0.0f);
        world.func_72838_d((Entity)child);
    }

    private static boolean isBoosted(World world, BlockPos pos) {
        return FFDLushCaveBlockProvider.get().isMossBlock(world.func_180495_p(pos.func_177977_b()));
    }

    private void scheduleHatch(World world, BlockPos pos, boolean boosted) {
        world.func_175684_a(pos, (Block)this, (boosted ? 4000 : 8000) + world.field_73012_v.nextInt(300));
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{HATCH});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)HATCH, (Comparable)Integer.valueOf(Math.min(meta, 2)));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)HATCH);
    }
}

