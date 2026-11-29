/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockFutureOre;

public final class BlockFutureRedstoneOre
extends BlockFutureOre {
    public static final PropertyBool LIT = PropertyBool.func_177716_a((String)"lit");

    public BlockFutureRedstoneOre() {
        super("deepslate_redstone_ore", BlockFutureOre.Drop.REDSTONE, 2);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(false)));
        this.func_149675_a(true);
    }

    public void func_180649_a(World world, BlockPos pos, EntityPlayer player) {
        this.activate(world, pos);
        super.func_180649_a(world, pos, player);
    }

    public void func_176199_a(World world, BlockPos pos, Entity entity) {
        if (!entity.func_70093_af()) {
            this.activate(world, pos);
        }
        super.func_176199_a(world, pos, entity);
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        this.activate(world, pos);
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() instanceof ItemBlock) {
            BlockPos target;
            BlockPos blockPos = target = state.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(facing);
            if (world.func_180495_p(target).func_177230_c().func_176200_f((IBlockAccess)world, target)) {
                return false;
            }
        }
        return true;
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue()) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(false)), 3);
        }
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue()) {
            return;
        }
        BlockFutureRedstoneOre.spawnParticles(world, pos);
    }

    private static void spawnParticles(World world, BlockPos pos) {
        Random random = world.field_73012_v;
        for (EnumFacing facing : EnumFacing.values()) {
            BlockPos adjacent = pos.func_177972_a(facing);
            if (world.func_180495_p(adjacent).func_185914_p()) continue;
            int offsetX = facing.func_176730_m().func_177958_n();
            int offsetY = facing.func_176730_m().func_177956_o();
            int offsetZ = facing.func_176730_m().func_177952_p();
            double x = (double)pos.func_177958_n() + (offsetX == 0 ? random.nextDouble() : 0.5 + (double)offsetX * 0.5625);
            double y = (double)pos.func_177956_o() + (offsetY == 0 ? random.nextDouble() : 0.5 + (double)offsetY * 0.5625);
            double z = (double)pos.func_177952_p() + (offsetZ == 0 ? random.nextDouble() : 0.5 + (double)offsetZ * 0.5625);
            world.func_175688_a(EnumParticleTypes.REDSTONE, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public int func_149750_m(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)LIT) != false ? 9 : 0;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)LIT) != false ? 1 : 0;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{LIT});
    }

    private void activate(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        BlockFutureRedstoneOre.spawnParticles(world, pos);
        if (!((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue()) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(true)), 3);
        }
    }
}

