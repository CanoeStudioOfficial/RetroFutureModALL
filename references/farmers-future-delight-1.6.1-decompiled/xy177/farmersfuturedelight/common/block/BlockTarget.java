/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityThrowable
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;

public final class BlockTarget
extends Block {
    public static final PropertyInteger POWER = PropertyInteger.func_177719_a((String)"power", (int)0, (int)15);

    public BlockTarget() {
        super(Material.field_151577_b);
        this.setRegistryName("farmers_future_delight", "target");
        this.func_149663_c("farmers_future_delight.target");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)POWER, (Comparable)Integer.valueOf(0)));
    }

    public void hit(World world, IBlockState state, RayTraceResult hit, Entity projectile) {
        Entity shooter;
        BlockPos pos = hit.func_178782_a();
        if (world.func_184145_b(pos, (Block)this) || (Integer)state.func_177229_b((IProperty)POWER) != 0) {
            return;
        }
        Vec3d point = hit.field_72307_f;
        double x = Math.abs(point.field_72450_a - Math.floor(point.field_72450_a) - 0.5);
        double y = Math.abs(point.field_72448_b - Math.floor(point.field_72448_b) - 0.5);
        double z = Math.abs(point.field_72449_c - Math.floor(point.field_72449_c) - 0.5);
        EnumFacing.Axis axis = hit.field_178784_b.func_176740_k();
        double distance = axis == EnumFacing.Axis.X ? Math.max(y, z) : (axis == EnumFacing.Axis.Y ? Math.max(x, z) : Math.max(x, y));
        int strength = Math.max(1, MathHelper.func_76143_f((double)(15.0 * (1.0 - 2.0 * distance))));
        Object object = projectile instanceof EntityArrow ? ((EntityArrow)projectile).field_70250_c : (shooter = projectile instanceof EntityThrowable ? ((EntityThrowable)projectile).func_85052_h() : null);
        if (!world.field_72995_K && strength == 15 && shooter instanceof EntityPlayerMP && (shooter.field_70165_t - point.field_72450_a) * (shooter.field_70165_t - point.field_72450_a) + (shooter.field_70161_v - point.field_72449_c) * (shooter.field_70161_v - point.field_72449_c) >= 900.0) {
            FFDAdvancements.BULLSEYE.trigger((EntityPlayerMP)shooter);
        }
        world.func_180501_a(pos, state.func_177226_a((IProperty)POWER, (Comparable)Integer.valueOf(strength)), 3);
        world.func_175684_a(pos, (Block)this, projectile instanceof EntityArrow ? 20 : 8);
    }

    public boolean func_149744_f(IBlockState state) {
        return true;
    }

    public int func_180656_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return (Integer)state.func_177229_b((IProperty)POWER);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if ((Integer)state.func_177229_b((IProperty)POWER) != 0) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)POWER, (Comparable)Integer.valueOf(0)), 3);
        }
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (!world.field_72995_K && (Integer)state.func_177229_b((IProperty)POWER) != 0 && !world.func_184145_b(pos, (Block)this)) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)POWER, (Comparable)Integer.valueOf(0)), 18);
        }
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{POWER});
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)POWER);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)POWER, (Comparable)Integer.valueOf(meta & 0xF));
    }
}

