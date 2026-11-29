/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemSword
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Locale;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSword;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockBamboo
extends Block
implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.func_177719_a((String)"age", (int)0, (int)1);
    public static final PropertyInteger STAGE = PropertyInteger.func_177719_a((String)"stage", (int)0, (int)1);
    public static final PropertyEnum<Leaves> LEAVES = PropertyEnum.func_177709_a((String)"leaves", Leaves.class);
    private static final AxisAlignedBB SMALL = new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 1.0, 0.6875);
    private static final AxisAlignedBB LARGE = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125);
    private static final AxisAlignedBB COLLISION = new AxisAlignedBB(0.40625, 0.0, 0.40625, 0.59375, 1.0, 0.59375);

    public BlockBamboo() {
        super(Material.field_151575_d, MapColor.field_151669_i);
        this.setRegistryName("farmers_future_delight", "bamboo");
        this.func_149663_c("farmers_future_delight.bamboo");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(1.0f);
        this.func_149713_g(0);
        this.func_149672_a(FFDSounds.BAMBOO);
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(0)).func_177226_a(LEAVES, (Comparable)((Object)Leaves.NONE)).func_177226_a((IProperty)STAGE, (Comparable)Integer.valueOf(0)));
    }

    public static boolean supportsBamboo(IBlockState state) {
        Block block = state.func_177230_c();
        FFDLushCaveBlockProvider provider = FFDLushCaveBlockProvider.get();
        return block == FFDBlocks.BAMBOO || block == FFDBlocks.BAMBOO_SAPLING || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150391_bh || block == Blocks.field_150354_m || block == Blocks.field_150351_n || provider.isMossBlock(state) || provider.isRootedDirt(state);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return super.func_176196_c(world, pos) && WaterloggedBlockApi.getContainedFluid((IBlockAccess)world, pos) == null && BlockBamboo.supportsBamboo(world.func_180495_p(pos.func_177977_b()));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        if (below.func_177230_c() == FFDBlocks.BAMBOO_SAPLING) {
            return this.func_176223_P();
        }
        if (below.func_177230_c() == this) {
            return this.func_176223_P().func_177226_a((IProperty)AGE, below.func_177229_b((IProperty)AGE));
        }
        IBlockState above = world.func_180495_p(pos.func_177984_a());
        return above.func_177230_c() == this ? this.func_176223_P().func_177226_a((IProperty)AGE, above.func_177229_b((IProperty)AGE)) : FFDBlocks.BAMBOO_SAPLING.func_176223_P();
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        IBlockState above;
        if (!BlockBamboo.supportsBamboo(world.func_180495_p(pos.func_177977_b()))) {
            world.func_175684_a(pos, (Block)this, 1);
        }
        if ((above = world.func_180495_p(pos.func_177984_a())).func_177230_c() == this && (Integer)above.func_177229_b((IProperty)AGE) > (Integer)state.func_177229_b((IProperty)AGE)) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(1)), 3);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!BlockBamboo.supportsBamboo(world.func_180495_p(pos.func_177977_b()))) {
            world.func_175655_b(pos, true);
        }
    }

    public void func_180645_a(World world, BlockPos pos, IBlockState state, Random random) {
        int height;
        if ((Integer)state.func_177229_b((IProperty)STAGE) == 0 && random.nextInt(3) == 0 && world.func_175623_d(pos.func_177984_a()) && !FFDHeightHooks.isOutsideBuildHeight(world, pos.func_177984_a()) && world.func_175671_l(pos.func_177984_a()) >= 9 && (height = this.count((IBlockAccess)world, pos, EnumFacing.DOWN) + 1) < 16 && ForgeHooks.onCropsGrowPre((World)world, (BlockPos)pos, (IBlockState)state, (boolean)true)) {
            this.growBamboo(world, pos, state, random, height);
            ForgeHooks.onCropsGrowPost((World)world, (BlockPos)pos, (IBlockState)state, (IBlockState)world.func_180495_p(pos));
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        int above = this.count((IBlockAccess)world, pos, EnumFacing.UP);
        BlockPos top = pos.func_177981_b(above);
        return above + this.count((IBlockAccess)world, pos, EnumFacing.DOWN) + 1 < 16 && (Integer)world.func_180495_p(top).func_177229_b((IProperty)STAGE) == 0 && !FFDHeightHooks.isOutsideBuildHeight(world, top.func_177984_a()) && world.func_175623_d(top.func_177984_a());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return true;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        int above = this.count((IBlockAccess)world, pos, EnumFacing.UP);
        int height = above + this.count((IBlockAccess)world, pos, EnumFacing.DOWN) + 1;
        int amount = 1 + random.nextInt(2);
        for (int index = 0; index < amount; ++index) {
            BlockPos top = pos.func_177981_b(above);
            IBlockState topState = world.func_180495_p(top);
            if (height >= 16 || (Integer)topState.func_177229_b((IProperty)STAGE) == 1 || !world.func_175623_d(top.func_177984_a()) || FFDHeightHooks.isOutsideBuildHeight(world, top.func_177984_a())) {
                return;
            }
            this.growBamboo(world, top, topState, random, height);
            ++above;
            ++height;
        }
    }

    private int count(IBlockAccess world, BlockPos pos, EnumFacing direction) {
        int height;
        for (height = 0; height < 16 && world.func_180495_p(pos.func_177967_a(direction, height + 1)).func_177230_c() == this; ++height) {
        }
        return height;
    }

    private void growBamboo(World world, BlockPos pos, IBlockState state, Random random, int height) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        IBlockState twoBelow = world.func_180495_p(pos.func_177979_c(2));
        Leaves leaves = Leaves.NONE;
        if (height >= 1) {
            if (below.func_177230_c() != this || below.func_177229_b(LEAVES) == Leaves.NONE) {
                leaves = Leaves.SMALL;
            } else {
                leaves = Leaves.LARGE;
                if (twoBelow.func_177230_c() == this) {
                    world.func_180501_a(pos.func_177977_b(), below.func_177226_a(LEAVES, (Comparable)((Object)Leaves.SMALL)), 3);
                    world.func_180501_a(pos.func_177979_c(2), twoBelow.func_177226_a(LEAVES, (Comparable)((Object)Leaves.NONE)), 3);
                }
            }
        }
        int age = (Integer)state.func_177229_b((IProperty)AGE) == 1 || twoBelow.func_177230_c() == this ? 1 : 0;
        int stage = height >= 11 && random.nextFloat() < 0.25f || height == 15 ? 1 : 0;
        world.func_180501_a(pos.func_177984_a(), this.func_176223_P().func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(age)).func_177226_a(LEAVES, (Comparable)((Object)leaves)).func_177226_a((IProperty)STAGE, (Comparable)Integer.valueOf(stage)), 3);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return (state.func_177229_b(LEAVES) == Leaves.LARGE ? LARGE : SMALL).func_191194_a(state.func_191059_e(world, pos));
    }

    public AxisAlignedBB func_180640_a(IBlockState state, World world, BlockPos pos) {
        return this.func_185496_a(state, (IBlockAccess)world, pos).func_186670_a(pos);
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return COLLISION.func_191194_a(state.func_191059_e(world, pos));
    }

    public float func_180647_a(IBlockState state, EntityPlayer player, World world, BlockPos pos) {
        return player.func_184614_ca().func_77973_b() instanceof ItemSword ? 1.0f : super.func_180647_a(state, player, world, pos);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return FFDItems.effectiveItem(FFDItems.BAMBOO);
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public int getFlammability(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return 60;
    }

    public int getFireSpreadSpeed(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return 60;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{AGE, LEAVES, STAGE});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(meta & 1)).func_177226_a(LEAVES, (Comparable)((Object)Leaves.values()[Math.min(meta >> 1 & 3, 2)])).func_177226_a((IProperty)STAGE, (Comparable)Integer.valueOf(meta >> 3 & 1));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)AGE) | ((Leaves)((Object)state.func_177229_b(LEAVES))).ordinal() << 1 | (Integer)state.func_177229_b((IProperty)STAGE) << 3;
    }

    public static enum Leaves implements IStringSerializable
    {
        NONE,
        SMALL,
        LARGE;


        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}

