/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.IShearable
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import xy177.farmersfuturedelight.common.block.BlockNetherVine;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockNetherVinePlant
extends Block
implements IGrowable,
IShearable {
    private static final AxisAlignedBB TWISTING_BODY_AABB = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75);
    private static final AxisAlignedBB WEEPING_BODY_AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375);
    private final boolean growsUpward;

    public BlockNetherVinePlant(String name, boolean growsUpward) {
        super(Material.field_151582_l);
        this.growsUpward = growsUpward;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149711_c(0.0f);
        this.func_149672_a(growsUpward ? FFDSounds.TWISTING_VINES : FFDSounds.WEEPING_VINES);
        this.func_149713_g(0);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        IBlockState head;
        if (world.field_72995_K) {
            return;
        }
        if (!this.canStay(world, pos)) {
            world.func_175655_b(pos, true);
            return;
        }
        if (!BlockNetherVine.isVineSegment(world.func_180495_p(pos.func_177972_a(this.growthDirection())), this.growsUpward) && (head = this.headState()) != null) {
            world.func_180501_a(pos, head, 2);
            if (head.func_177230_c() instanceof BlockNetherVine) {
                BlockNetherVine.setAge(world, pos, world.field_73012_v.nextInt(25));
            }
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        BlockPos headPos = this.findHead(world, pos);
        IBlockState head = headPos == null ? null : world.func_180495_p(headPos);
        return head != null && head.func_177230_c() instanceof IGrowable && ((IGrowable)head.func_177230_c()).func_176473_a(world, headPos, head, isClient);
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return this.findHead(world, pos) != null;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        IBlockState headState;
        BlockPos headPos = this.findHead(world, pos);
        if (headPos != null && (headState = world.func_180495_p(headPos)).func_177230_c() instanceof IGrowable) {
            ((IGrowable)headState.func_177230_c()).func_176474_b(world, random, headPos, headState);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        IBlockState head = this.headState();
        return head == null ? Item.func_150898_a((Block)Blocks.field_150350_a) : Item.func_150898_a((Block)head.func_177230_c());
    }

    public int func_149745_a(Random random) {
        return BlockNetherVine.shouldDrop(random, 0) ? 1 : 0;
    }

    public int func_149679_a(int fortune, Random random) {
        return BlockNetherVine.shouldDrop(random, fortune) ? 1 : 0;
    }

    protected boolean func_149700_E() {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack(this.func_180660_a(state, new Random(), 0));
    }

    public boolean isShearable(ItemStack item, IBlockAccess world, BlockPos pos) {
        return true;
    }

    public List<ItemStack> onSheared(ItemStack item, IBlockAccess world, BlockPos pos, int fortune) {
        return Collections.singletonList(new ItemStack(this.func_180660_a(BlockNetherVinePlant.stateAt(world, pos), new Random(), fortune)));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(this.func_180660_a(state, world.field_73012_v, 0));
    }

    public boolean isLadder(IBlockState state, IBlockAccess world, BlockPos pos, EntityLivingBase entity) {
        return true;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return this.growsUpward ? TWISTING_BODY_AABB : WEEPING_BODY_AABB;
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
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

    private BlockPos findHead(World world, BlockPos start) {
        BlockPos cursor = start;
        int limit = FFDHeightHooks.maxYExclusive(world) - FFDHeightHooks.minY(world);
        for (int distance = 0; distance < limit; ++distance) {
            if (FFDHeightHooks.isOutsideBuildHeight(world, cursor)) {
                return null;
            }
            IBlockState state = world.func_180495_p(cursor);
            IBlockState head = this.headState();
            if (head != null && state.func_177230_c() == head.func_177230_c()) {
                return cursor;
            }
            if (state.func_177230_c() != this) {
                return null;
            }
            cursor = cursor.func_177972_a(this.growthDirection());
        }
        return null;
    }

    private boolean canStay(World world, BlockPos pos) {
        BlockPos anchorPos = pos.func_177972_a(this.growthDirection().func_176734_d());
        IBlockState anchor = world.func_180495_p(anchorPos);
        return BlockNetherVine.isVineSegment(anchor, this.growsUpward) || anchor.isSideSolid((IBlockAccess)world, anchorPos, this.growthDirection());
    }

    private EnumFacing growthDirection() {
        return this.growsUpward ? EnumFacing.UP : EnumFacing.DOWN;
    }

    private IBlockState headState() {
        return FFDNetherBlockProvider.get().vine(this.growsUpward, true);
    }

    private static IBlockState stateAt(IBlockAccess world, BlockPos pos) {
        return world.func_180495_p(pos);
    }
}

