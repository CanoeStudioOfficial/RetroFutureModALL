/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockAmethyst;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class BlockAmethystCluster
extends BlockAmethyst
implements IWaterloggableBlock {
    public static final PropertyDirection FACING = PropertyDirection.func_177714_a((String)"facing");
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private final AxisAlignedBB[] shapes = new AxisAlignedBB[6];
    private final boolean mature;

    public BlockAmethystCluster(String name, float height, float width, int lightValue, SoundType soundType, boolean mature) {
        super(name, soundType);
        this.mature = mature;
        this.func_149715_a((float)lightValue / 15.0f);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.UP).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
        double halfWidth = (double)width / 32.0;
        double min = 0.5 - halfWidth;
        double max = 0.5 + halfWidth;
        double length = (double)height / 16.0;
        this.shapes[EnumFacing.UP.func_176745_a()] = new AxisAlignedBB(min, 0.0, min, max, length, max);
        this.shapes[EnumFacing.DOWN.func_176745_a()] = new AxisAlignedBB(min, 1.0 - length, min, max, 1.0, max);
        this.shapes[EnumFacing.NORTH.func_176745_a()] = new AxisAlignedBB(min, min, 1.0 - length, max, max, 1.0);
        this.shapes[EnumFacing.SOUTH.func_176745_a()] = new AxisAlignedBB(min, min, 0.0, max, max, length);
        this.shapes[EnumFacing.WEST.func_176745_a()] = new AxisAlignedBB(1.0 - length, min, min, 1.0, max, max);
        this.shapes[EnumFacing.EAST.func_176745_a()] = new AxisAlignedBB(0.0, min, min, length, max, max);
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, FACING, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176745_a() | ((Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 8 : 0);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_82600_a((int)(meta & 7))).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 8) != 0));
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public Material func_149688_o(IBlockState state) {
        return BlockAmethystCluster.isWaterlogged(state) ? Material.field_151586_h : Material.field_151576_e;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return state.func_177230_c() instanceof BlockAmethystCluster && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return BlockAmethystCluster.isWaterlogged(state);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)FACING, (Comparable)facing).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.containsWater((IBlockAccess)world, pos)));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        for (EnumFacing facing : EnumFacing.values()) {
            if (!BlockAmethystCluster.canAttach((IBlockAccess)world, pos, facing)) continue;
            return true;
        }
        return false;
    }

    public boolean func_176198_a(World world, BlockPos pos, EnumFacing side) {
        return BlockAmethystCluster.canAttach((IBlockAccess)world, pos, side);
    }

    private static boolean canAttach(IBlockAccess world, BlockPos pos, EnumFacing facing) {
        BlockPos support = pos.func_177972_a(facing.func_176734_d());
        return world.func_180495_p(support).isSideSolid(world, support, facing);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        if (!BlockAmethystCluster.canAttach((IBlockAccess)world, pos, (EnumFacing)state.func_177229_b((IProperty)FACING))) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
            return;
        }
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && BlockAmethystCluster.isWaterlogged(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_180653_a(world, pos, state, 1.0f, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        int count;
        if (!this.mature || !FFDItems.isAmethystEnabled()) {
            return;
        }
        EntityPlayer player = (EntityPlayer)this.harvesters.get();
        ItemStack tool = player == null ? ItemStack.field_190927_a : player.func_184614_ca();
        boolean pickaxe = !tool.func_190926_b() && tool.func_77973_b().getToolClasses(tool).contains("pickaxe");
        int n = count = pickaxe ? 4 : 2;
        if (pickaxe && fortune > 0) {
            Random random = world instanceof World ? ((World)world).field_73012_v : new Random();
            int multiplier = random.nextInt(fortune + 2) - 1;
            count *= Math.max(0, multiplier) + 1;
        }
        drops.add((Object)FFDItems.effectiveStack(FFDItems.AMETHYST_SHARD, count));
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return this.shapes[((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176745_a()];
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.func_185496_a(state, world, pos);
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
        return layer == BlockRenderLayer.CUTOUT || BlockAmethystCluster.isWaterlogged(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (BlockAmethystCluster.isWaterlogged(state) && world.func_180495_p(pos.func_177972_a(side)).func_185904_a() == Material.field_151586_h) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

