/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCake
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCake;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockAbstractCandle;
import xy177.farmersfuturedelight.common.block.BlockCandle;

public class BlockCandleCake
extends BlockAbstractCandle {
    private static final AxisAlignedBB OUTLINE = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
    private static final AxisAlignedBB CAKE = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.5, 0.9375);
    private static final AxisAlignedBB CANDLE = new AxisAlignedBB(0.4375, 0.5, 0.4375, 0.5625, 0.875, 0.5625);
    private static final List<AxisAlignedBB> SHAPE = Collections.unmodifiableList(Arrays.asList(CAKE, CANDLE));
    private static final Vec3d[] PARTICLE_OFFSETS = new Vec3d[]{new Vec3d(0.5, 1.0, 0.5)};
    private final BlockCandle candle;

    public BlockCandleCake(String name, BlockCandle candle) {
        super(Material.field_151568_F);
        this.candle = candle;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(false)));
    }

    public BlockCandle getCandle() {
        return this.candle;
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack held = player.func_184586_b(hand);
        if ((!held.func_190926_b() || hitY > 0.5f) && this.handleLightingInteraction(world, pos, state, player, hand)) {
            return true;
        }
        if (world.field_72995_K) {
            return player.func_71043_e(false) || held.func_190926_b();
        }
        if (!player.func_71043_e(false)) {
            return false;
        }
        player.func_71029_a(StatList.field_188076_J);
        player.func_71024_bL().func_75122_a(2, 0.1f);
        world.func_180501_a(pos, Blocks.field_150414_aQ.func_176223_P().func_177226_a((IProperty)BlockCake.field_176589_a, (Comparable)Integer.valueOf(1)), 3);
        Block.func_180635_a((World)world, (BlockPos)pos, (ItemStack)new ItemStack(Item.func_150898_a((Block)this.candle)));
        return true;
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return BlockCandleCake.canStay(world, pos);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (!world.field_72995_K && !BlockCandleCake.canStay(world, pos)) {
            world.func_175655_b(pos, true);
        }
    }

    private static boolean canStay(World world, BlockPos pos) {
        return world.func_180495_p(pos.func_177977_b()).func_185904_a().func_76220_a();
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return OUTLINE;
    }

    public static List<AxisAlignedBB> outline() {
        return SHAPE;
    }

    @Nullable
    public RayTraceResult func_180636_a(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult closest = null;
        double distance = Double.MAX_VALUE;
        for (AxisAlignedBB box : SHAPE) {
            RayTraceResult hit = box.func_186670_a(pos).func_72327_a(start, end);
            if (hit == null || !(start.func_72436_e(hit.field_72307_f) < distance)) continue;
            distance = start.func_72436_e(hit.field_72307_f);
            closest = new RayTraceResult(hit.field_72307_f, hit.field_178784_b, pos);
        }
        return closest;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entity, boolean isActualState) {
        BlockCandleCake.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, collidingBoxes, (AxisAlignedBB)CAKE);
        BlockCandleCake.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, collidingBoxes, (AxisAlignedBB)CANDLE);
    }

    @Override
    protected Vec3d[] getParticleOffsets(IBlockState state) {
        return PARTICLE_OFFSETS;
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return Item.func_150898_a((Block)this.candle);
    }

    public int func_149745_a(Random random) {
        return 1;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        Item item = Item.func_150898_a((Block)this.candle);
        if (item != Items.field_190931_a) {
            drops.add((Object)new ItemStack(item));
        }
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(Items.field_151105_aU);
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        return 14;
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)LIT) != false ? 1 : 0;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{LIT});
    }
}

