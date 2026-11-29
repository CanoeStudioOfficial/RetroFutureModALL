/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSeagrass;
import xy177.farmersfuturedelight.common.block.BlockUnderwaterPlant;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class BlockTallSeagrass
extends BlockUnderwaterPlant {
    public static final PropertyEnum<BlockDoublePlant.EnumBlockHalf> HALF = BlockDoublePlant.field_176492_b;
    private static final AxisAlignedBB TALL_SEAGRASS_AABB = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);

    public BlockTallSeagrass() {
        this.setRegistryName("farmers_future_delight", "tall_seagrass");
        this.func_149663_c("farmers_future_delight.tall_seagrass");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER));
    }

    @Override
    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, HALF}, WaterloggedBlockApi.extendedProperties());
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isSeagrassEnabled();
    }

    @Override
    protected boolean canPlaceInto(World world, BlockPos pos) {
        return BlockTallSeagrass.isSourceWater((IBlockAccess)world, pos);
    }

    @Override
    public boolean func_176196_c(World world, BlockPos pos) {
        return this.isFeatureEnabled() && BlockTallSeagrass.isSourceWater((IBlockAccess)world, pos) && BlockTallSeagrass.isSourceWater((IBlockAccess)world, pos.func_177984_a()) && BlockSeagrass.hasSeagrassSupport(world.func_180495_p(pos.func_177977_b()), (IBlockAccess)world, pos.func_177977_b());
    }

    @Override
    protected boolean canBlockStayAt(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return BlockSeagrass.hasSeagrassSupport(world.func_180495_p(pos.func_177977_b()), (IBlockAccess)world, pos.func_177977_b());
        }
        if (state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            IBlockState below = world.func_180495_p(pos.func_177977_b());
            return below.func_177230_c() == this && below.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER;
        }
        IBlockState above = world.func_180495_p(pos.func_177984_a());
        return above.func_177230_c() == this && above.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER && BlockSeagrass.hasSeagrassSupport(world.func_180495_p(pos.func_177977_b()), (IBlockAccess)world, pos.func_177977_b());
    }

    public boolean placeAt(World world, BlockPos lowerPos, int flags) {
        boolean validLower;
        IBlockState lowerCurrent = world.func_180495_p(lowerPos);
        boolean bl = validLower = BlockTallSeagrass.isSourceWater((IBlockAccess)world, lowerPos) || lowerCurrent.func_177230_c() == FFDBlocks.SEAGRASS;
        if (!(this.isFeatureEnabled() && validLower && BlockTallSeagrass.isVanillaWaterBlock((IBlockAccess)world, lowerPos.func_177984_a()) && BlockSeagrass.hasSeagrassSupport(world.func_180495_p(lowerPos.func_177977_b()), (IBlockAccess)world, lowerPos.func_177977_b()))) {
            return false;
        }
        world.func_180501_a(lowerPos, this.func_176223_P().func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER), flags & 0xFFFFFFFE);
        world.func_180501_a(lowerPos.func_177984_a(), this.func_176223_P().func_177226_a(HALF, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER), flags);
        return true;
    }

    @Override
    protected void func_176475_e(World world, BlockPos pos, IBlockState state) {
        if (!this.canBlockStayAt(world, pos)) {
            this.restoreBothWater(world, pos, state);
        }
    }

    private void restoreBothWater(World world, BlockPos pos, IBlockState state) {
        BlockPos lower = state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? pos.func_177977_b() : pos;
        BlockPos upper = lower.func_177984_a();
        if (world.func_180495_p(lower).func_177230_c() == this) {
            WaterloggedBlockApi.restoreFluid(world, lower, world.func_180495_p(lower), 2);
        }
        if (world.func_180495_p(upper).func_177230_c() == this) {
            WaterloggedBlockApi.restoreFluid(world, upper, world.func_180495_p(upper), 3);
        }
    }

    @Override
    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        this.restoreBothWater(world, pos, state);
        return true;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return TALL_SEAGRASS_AABB;
    }

    @Override
    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return Items.field_190931_a;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tile, ItemStack tool) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (!world.field_72995_K && this.isFeatureEnabled() && tool.func_77973_b() == Items.field_151097_aZ) {
            BlockTallSeagrass.func_180635_a((World)world, (BlockPos)pos, (ItemStack)FFDItems.effectiveStack(FFDItems.SEAGRASS, 2));
        }
    }

    @Override
    public int func_176201_c(IBlockState state) {
        return state.func_177229_b(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER ? 1 : 0;
    }

    @Override
    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a(HALF, (Comparable)((meta & 1) == 1 ? BlockDoublePlant.EnumBlockHalf.UPPER : BlockDoublePlant.EnumBlockHalf.LOWER));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.SEAGRASS);
    }
}

