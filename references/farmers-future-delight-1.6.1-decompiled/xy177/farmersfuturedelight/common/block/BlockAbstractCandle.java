/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public abstract class BlockAbstractCandle
extends Block {
    public static final PropertyBool LIT = PropertyBool.func_177716_a((String)"lit");

    protected BlockAbstractCandle(Material material) {
        super(material);
        this.func_149713_g(0);
    }

    protected abstract Vec3d[] getParticleOffsets(IBlockState var1);

    protected int getCandleCount(IBlockState state) {
        return 1;
    }

    public final boolean isLit(IBlockState state) {
        return state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)LIT) != false;
    }

    public boolean canLight(IBlockState state) {
        return state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)LIT) == false;
    }

    public final void setLit(World world, BlockPos pos, IBlockState state, boolean lit) {
        if (state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)LIT) != lit) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(lit)), 11);
        }
    }

    protected final boolean handleLightingInteraction(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (held.func_190926_b()) {
            if (!((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue() || !player.field_71075_bZ.field_75099_e) {
                return false;
            }
            this.extinguish(world, pos, state);
            return true;
        }
        if (!this.canLight(state) || held.func_77973_b() != Items.field_151033_d && held.func_77973_b() != Items.field_151059_bz) {
            return false;
        }
        if (!world.field_72995_K) {
            this.setLit(world, pos, state, true);
            world.func_184133_a(null, pos, held.func_77973_b() == Items.field_151033_d ? SoundEvents.field_187649_bu : SoundEvents.field_187616_bj, SoundCategory.BLOCKS, 1.0f, world.field_73012_v.nextFloat() * 0.4f + 0.8f);
            player.func_71029_a(StatList.func_188057_b((Item)held.func_77973_b()));
            if (!player.field_71075_bZ.field_75098_d) {
                if (held.func_77973_b() == Items.field_151033_d) {
                    held.func_77972_a(1, (EntityLivingBase)player);
                } else {
                    held.func_190918_g(1);
                }
            }
        }
        return true;
    }

    public final void extinguish(World world, BlockPos pos, IBlockState state) {
        if (world.field_72995_K) {
            for (Vec3d offset : this.getParticleOffsets(state)) {
                world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)pos.func_177958_n() + offset.field_72450_a, (double)pos.func_177956_o() + offset.field_72448_b, (double)pos.func_177952_p() + offset.field_72449_c, 0.0, 0.1, 0.0, new int[0]);
            }
            return;
        }
        this.setLit(world, pos, state, false);
        world.func_184133_a(null, pos, FFDSounds.CANDLE_EXTINGUISH, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue()) {
            return;
        }
        for (Vec3d offset : this.getParticleOffsets(state)) {
            double x = (double)pos.func_177958_n() + offset.field_72450_a;
            double y = (double)pos.func_177956_o() + offset.field_72448_b;
            double z = (double)pos.func_177952_p() + offset.field_72449_c;
            float chance = random.nextFloat();
            if (chance < 0.3f) {
                world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x, y, z, 0.0, 0.0, 0.0, new int[0]);
                if (chance < 0.17f) {
                    world.func_184134_a(x, y, z, FFDSounds.CANDLE_AMBIENT, SoundCategory.BLOCKS, 1.0f + random.nextFloat(), random.nextFloat() * 0.7f + 0.3f, false);
                }
            }
            FarmerFutureDelight.proxy.spawnSmallFlameParticle(world, x, y, z);
        }
    }

    public int func_149750_m(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)LIT) != false ? this.getCandleCount(state) * 3 : 0;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

