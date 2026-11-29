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
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.item.ItemNetherVine;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityNetherVines;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockNetherVine
extends Block
implements IGrowable,
IShearable {
    private static final int MAX_AGE = 25;
    private static final double GROWTH_CHANCE = 0.1;
    private static final double BONEMEAL_DECAY = 0.826;
    private static final float[] DROP_CHANCES = new float[]{0.33f, 0.55f, 0.77f, 1.0f};
    private static final AxisAlignedBB TWISTING_HEAD_AABB = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.9375, 0.75);
    private static final AxisAlignedBB WEEPING_HEAD_AABB = new AxisAlignedBB(0.25, 0.5625, 0.25, 0.75, 1.0, 0.75);
    private final boolean growsUpward;
    private final boolean warped;

    public BlockNetherVine(String name, boolean growsUpward, boolean warped) {
        super(Material.field_151582_l);
        this.growsUpward = growsUpward;
        this.warped = warped;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(growsUpward ? FFDSounds.TWISTING_VINES : FFDSounds.WEEPING_VINES);
        this.func_149713_g(0);
        this.func_149675_a(true);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return this.isEnabled() && world.func_175623_d(pos) && this.canStay(world, pos);
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        IBlockState body = this.bodyState();
        return body != null && BlockNetherVine.isVineSegment(world.func_180495_p(pos.func_177972_a(this.growthDirection())), this.growsUpward) ? body : this.func_176223_P();
    }

    public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        if (!world.field_72995_K && world.func_180495_p(pos).func_177230_c() == this) {
            BlockNetherVine.setAge(world, pos, world.field_73012_v.nextInt(25));
        }
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        EnumActionResult result = ItemNetherVine.extendHeldVine(player, world, pos, hand, facing, this.growsUpward);
        return result == EnumActionResult.SUCCESS;
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        IBlockState body;
        if (world.field_72995_K) {
            return;
        }
        if (!this.canStay(world, pos)) {
            world.func_175655_b(pos, true);
        } else if (BlockNetherVine.isVineSegment(world.func_180495_p(pos.func_177972_a(this.growthDirection())), this.growsUpward) && (body = this.bodyState()) != null) {
            world.func_180501_a(pos, body, 2);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || !this.isEnabled()) {
            return;
        }
        int age = this.getOrInitializeAge(world, pos, random);
        BlockPos next = pos.func_177972_a(this.growthDirection());
        IBlockState body = this.bodyState();
        if (body != null && age < 25 && random.nextDouble() < 0.1 && world.func_175623_d(next)) {
            world.func_180501_a(pos, body, 2);
            world.func_180501_a(next, this.func_176223_P(), 2);
            BlockNetherVine.setAge(world, next, age + 1);
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        BlockPos growthPos = pos.func_177972_a(this.growthDirection());
        return this.isEnabled() && !FFDHeightHooks.isOutsideBuildHeight(world, growthPos) && world.func_175623_d(growthPos);
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        BlockPos growthPos = pos.func_177972_a(this.growthDirection());
        return this.isEnabled() && !FFDHeightHooks.isOutsideBuildHeight(world, growthPos) && world.func_175623_d(growthPos);
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        BlockPos next;
        if (!this.isEnabled()) {
            return;
        }
        int age = this.getOrInitializeAge(world, pos, random);
        int blocksToGrow = this.getBlocksToGrowWhenBonemealed(random);
        BlockPos current = pos;
        IBlockState body = this.bodyState();
        if (body == null) {
            return;
        }
        for (int i = 0; i < blocksToGrow && !FFDHeightHooks.isOutsideBuildHeight(world, next = current.func_177972_a(this.growthDirection())) && world.func_175623_d(next); ++i) {
            world.func_180501_a(current, body, 2);
            world.func_180501_a(next, this.func_176223_P(), 2);
            age = Math.min(age + 1, 25);
            BlockNetherVine.setAge(world, next, age);
            current = next;
        }
    }

    public boolean growsUpward() {
        return this.growsUpward;
    }

    public boolean isWarped() {
        return this.warped;
    }

    public static boolean isVineSegment(IBlockState state, boolean growsUpward) {
        return FFDNetherBlockProvider.get().isVine(state, growsUpward);
    }

    public static void setAge(World world, BlockPos pos, int age) {
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityNetherVines)) {
            tile = new TileEntityNetherVines();
            world.func_175690_a(pos, tile);
        }
        ((TileEntityNetherVines)tile).setAge(age);
    }

    public static boolean stopGrowth(World world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityNetherVines && ((TileEntityNetherVines)tile).getAge() >= 25) {
            return false;
        }
        BlockNetherVine.setAge(world, pos, 25);
        return true;
    }

    public static boolean shouldDrop(Random random, int fortune) {
        return random.nextFloat() < DROP_CHANCES[Math.min(Math.max(fortune, 0), 3)];
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityNetherVines();
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)this);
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
        return new ItemStack(Item.func_150898_a((Block)this));
    }

    public boolean isShearable(ItemStack item, IBlockAccess world, BlockPos pos) {
        return true;
    }

    public List<ItemStack> onSheared(ItemStack item, IBlockAccess world, BlockPos pos, int fortune) {
        return Collections.singletonList(new ItemStack(Item.func_150898_a((Block)this)));
    }

    public boolean isLadder(IBlockState state, IBlockAccess world, BlockPos pos, EntityLivingBase entity) {
        return true;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return this.growsUpward ? TWISTING_HEAD_AABB : WEEPING_HEAD_AABB;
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

    private int getOrInitializeAge(World world, BlockPos pos, Random random) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityNetherVines && ((TileEntityNetherVines)tile).getAge() >= 0) {
            return ((TileEntityNetherVines)tile).getAge();
        }
        int age = random.nextInt(25);
        BlockNetherVine.setAge(world, pos, age);
        return age;
    }

    private int getBlocksToGrowWhenBonemealed(Random random) {
        double probability = 1.0;
        int count = 0;
        while (random.nextDouble() < probability) {
            probability *= 0.826;
            ++count;
        }
        return count;
    }

    private boolean canStay(World world, BlockPos pos) {
        BlockPos anchorPos = pos.func_177972_a(this.growthDirection().func_176734_d());
        IBlockState anchor = world.func_180495_p(anchorPos);
        return BlockNetherVine.isVineSegment(anchor, this.growsUpward) || anchor.isSideSolid((IBlockAccess)world, anchorPos, this.growthDirection());
    }

    private EnumFacing growthDirection() {
        return this.growsUpward ? EnumFacing.UP : EnumFacing.DOWN;
    }

    private IBlockState bodyState() {
        return FFDNetherBlockProvider.get().vine(this.growsUpward, false);
    }

    private boolean isEnabled() {
        return this.warped ? FFDItems.isWarpedEnabled() : FFDItems.isCrimsonEnabled();
    }
}

