/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.boss.EntityDragon
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;

public final class BlockCryingObsidian
extends BlockFutureStone {
    public BlockCryingObsidian() {
        super("crying_obsidian", 50.0f, 1200.0f, SoundType.field_185851_d, 3);
        this.func_149752_b(2000.0f);
        this.setMapColor(MapColor.field_151654_J);
        this.func_149715_a(0.6666667f);
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.BLOCK;
    }

    public boolean canEntityDestroy(IBlockState state, IBlockAccess world, BlockPos pos, Entity entity) {
        return !(entity instanceof EntityDragon) && super.canEntityDestroy(state, world, pos, entity);
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(5) != 0) {
            return;
        }
        EnumFacing side = EnumFacing.field_82609_l[random.nextInt(EnumFacing.field_82609_l.length)];
        if (side == EnumFacing.UP) {
            return;
        }
        BlockPos adjacent = pos.func_177972_a(side);
        if (world.func_180495_p(adjacent).func_193401_d((IBlockAccess)world, adjacent, side.func_176734_d()) == BlockFaceShape.SOLID) {
            return;
        }
        double x = (double)pos.func_177958_n() + (side.func_82601_c() == 0 ? random.nextDouble() : 0.5 + (double)side.func_82601_c() * 0.6);
        double y = (double)pos.func_177956_o() + (side.func_96559_d() == 0 ? random.nextDouble() : 0.5 + (double)side.func_96559_d() * 0.6);
        double z = (double)pos.func_177952_p() + (side.func_82599_e() == 0 ? random.nextDouble() : 0.5 + (double)side.func_82599_e() * 0.6);
        FarmerFutureDelight.proxy.spawnCryingObsidianParticle(world, x, y, z);
    }
}

