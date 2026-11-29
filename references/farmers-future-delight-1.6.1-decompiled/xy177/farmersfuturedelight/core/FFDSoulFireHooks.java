/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.core;

import com.google.common.base.Predicate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDSoulFireHooks {
    private static final List<List<AxisAlignedBB>> FIRE_OUTLINES = FFDSoulFireHooks.fireOutlines();

    private FFDSoulFireHooks() {
    }

    private static List<List<AxisAlignedBB>> fireOutlines() {
        ArrayList<List<AxisAlignedBB>> outlines = new ArrayList<List<AxisAlignedBB>>();
        AxisAlignedBB[] faces = new AxisAlignedBB[]{new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625), new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0), new AxisAlignedBB(0.0, 0.9375, 0.0, 1.0, 1.0, 1.0)};
        for (int mask = 0; mask < 32; ++mask) {
            ArrayList<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
            for (int face = 0; face < faces.length; ++face) {
                if ((mask & 1 << face) == 0) continue;
                boxes.add(faces[face]);
            }
            if (boxes.isEmpty()) {
                boxes.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0));
            }
            outlines.add(Collections.unmodifiableList(boxes));
        }
        return outlines;
    }

    public static List<AxisAlignedBB> fireOutline(IBlockState state, IBlockAccess world, BlockPos pos) {
        int mask = ((Boolean)(state = state.func_185899_b(world, pos)).func_177229_b((IProperty)BlockFire.field_176545_N) != false ? 1 : 0) | ((Boolean)state.func_177229_b((IProperty)BlockFire.field_176546_O) != false ? 2 : 0) | ((Boolean)state.func_177229_b((IProperty)BlockFire.field_176541_P) != false ? 4 : 0) | ((Boolean)state.func_177229_b((IProperty)BlockFire.field_176539_Q) != false ? 8 : 0) | ((Boolean)state.func_177229_b((IProperty)BlockFire.field_176542_R) != false ? 16 : 0);
        return FIRE_OUTLINES.get(mask);
    }

    public static AxisAlignedBB fireBounds(IBlockState state, IBlockAccess world, BlockPos pos) {
        List<AxisAlignedBB> boxes = FFDSoulFireHooks.fireOutline(state, world, pos);
        AxisAlignedBB bounds = boxes.get(0);
        for (int index = 1; index < boxes.size(); ++index) {
            bounds = bounds.func_111270_a(boxes.get(index));
        }
        return bounds;
    }

    public static RayTraceResult fireRayTrace(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult closest = null;
        double distance = Double.MAX_VALUE;
        for (AxisAlignedBB box : FFDSoulFireHooks.fireOutline(state, (IBlockAccess)world, pos)) {
            RayTraceResult hit = box.func_186670_a(pos).func_72327_a(start, end);
            if (hit == null || !(start.func_72436_e(hit.field_72307_f) < distance)) continue;
            distance = start.func_72436_e(hit.field_72307_f);
            closest = new RayTraceResult(hit.field_72307_f, hit.field_178784_b, pos);
        }
        return closest;
    }

    public static boolean isSoulBase(IBlockState state) {
        return state != null && (state.func_177230_c() == Blocks.field_150425_aM || state.func_177230_c() == FFDItems.effectiveBlock(FFDBlocks.SOUL_SOIL));
    }

    public static boolean canPlaceFire(World world, BlockPos pos) {
        return FFDSoulFireHooks.isSoulBase(world.func_180495_p(pos.func_177977_b())) && FFDItems.isBlockRegistered((Block)FFDBlocks.SOUL_FIRE);
    }

    public static boolean convertFire(World world, BlockPos pos) {
        if (!FFDItems.isBlockRegistered((Block)FFDBlocks.SOUL_FIRE) || world.func_180495_p(pos).func_177230_c() != Blocks.field_150480_ab || !FFDSoulFireHooks.isSoulBase(world.func_180495_p(pos.func_177977_b()))) {
            return false;
        }
        IBlockState fire = FFDBlocks.SOUL_FIRE.func_176223_P();
        if (world.field_73011_w.func_186058_p().func_186068_a() > 0 || !Blocks.field_150427_aO.func_176548_d(world, pos)) {
            world.func_180501_a(pos, fire, 3);
        }
        return true;
    }

    public static IBlockState placementState(World world, BlockPos pos, IBlockState state) {
        return state.func_177230_c() == Blocks.field_150480_ab && FFDSoulFireHooks.canPlaceFire(world, pos) ? FFDBlocks.SOUL_FIRE.func_176223_P() : state;
    }

    public static Predicate<IBlockState> witherBase(Predicate<IBlockState> original) {
        return state -> original.apply(state) || state != null && state.func_177230_c() == FFDItems.effectiveBlock(FFDBlocks.SOUL_SOIL);
    }

    public static boolean extinguishFire(World world, EntityPlayer player, BlockPos pos, EnumFacing side) {
        BlockPos firePos = pos.func_177972_a(side);
        if (world.func_180495_p(firePos).func_177230_c() != FFDBlocks.SOUL_FIRE) {
            return false;
        }
        world.func_180498_a(player, 1009, firePos, 0);
        world.func_175698_g(firePos);
        return true;
    }

    public static int fireDamage(int damage, Entity entity) {
        if (damage != 1 || !FFDItems.isBlockRegistered((Block)FFDBlocks.SOUL_FIRE)) {
            return damage;
        }
        AxisAlignedBB bounds = entity.func_174813_aQ().func_186664_h(0.001);
        for (BlockPos pos : BlockPos.func_191531_b((int)MathHelper.func_76128_c((double)bounds.field_72340_a), (int)MathHelper.func_76128_c((double)bounds.field_72338_b), (int)MathHelper.func_76128_c((double)bounds.field_72339_c), (int)(MathHelper.func_76143_f((double)bounds.field_72336_d) - 1), (int)(MathHelper.func_76143_f((double)bounds.field_72337_e) - 1), (int)(MathHelper.func_76143_f((double)bounds.field_72334_f) - 1))) {
            if (entity.field_70170_p.func_180495_p(pos).func_177230_c() != FFDBlocks.SOUL_FIRE) continue;
            return 2;
        }
        return damage;
    }
}

