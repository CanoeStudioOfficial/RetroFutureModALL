package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsDecoratedPotTileEntity;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsDecoratedPotBlock extends BlockContainer {
    private static final AxisAlignedBB SHAPE =
            new AxisAlignedBB(0.0625D, 0.0D, 0.0625D,
                    0.9375D, 1.0D, 0.9375D);

    public TrailsDecoratedPotBlock() {
        super(Material.ROCK);
        setSoundType(SoundType.STONE);
        setHardness(0.0F);
        setLightOpacity(0);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TrailsDecoratedPotTileEntity();
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state,
                                    EntityPlayer player, EnumHand hand,
                                    EnumFacing side, float hitX, float hitY,
                                    float hitZ) {
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TrailsDecoratedPotTileEntity)) {
            return false;
        }
        TrailsDecoratedPotTileEntity pot =
                (TrailsDecoratedPotTileEntity) tile;
        ItemStack held = player.getHeldItem(hand);
        boolean inserted = pot.insert(held);
        pot.wobble(inserted);
        if (world.isRemote) {
            return true;
        }
        if (inserted) {
            if (!player.capabilities.isCreativeMode) {
                held.shrink(1);
            }
            world.playSound(null, pos, TrailsSounds.DECORATED_POT_INSERT,
                    SoundCategory.BLOCKS, 1.0F,
                    0.7F + 0.5F * pot.fullness());
        } else {
            world.playSound(null, pos, TrailsSounds.DECORATED_POT_INSERT_FAIL,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        return true;
    }

    @Override
    public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state,
                                EntityLivingBase placer, ItemStack stack) {
        if (!world.isRemote && stack.hasTagCompound()
                && stack.getTagCompound().hasKey("BlockEntityTag")) {
            TileEntity tile = world.getTileEntity(pos);
            if (tile instanceof TrailsDecoratedPotTileEntity) {
                ((TrailsDecoratedPotTileEntity) tile).setDecorations(
                        stack.getTagCompound().getCompoundTag(
                                "BlockEntityTag"));
            }
        }
    }

    @Override
    public boolean hasComparatorInputOverride(IBlockState state) {
        return true;
    }

    @Override
    public int getComparatorInputOverride(IBlockState state, World world,
                                          BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        return tile instanceof TrailsDecoratedPotTileEntity
                ? ((TrailsDecoratedPotTileEntity) tile).comparatorPower() : 0;
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
        TileEntity tile = world.getTileEntity(pos);
        drops.add(tile instanceof TrailsDecoratedPotTileEntity
                ? TrailsDecoratedPotTileEntity.createStack(
                        ((TrailsDecoratedPotTileEntity) tile)
                                .getDecorations())
                : new ItemStack(TrailsItems.DECORATED_POT));
    }

    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.getTileEntity(pos);
        if (!world.isRemote && tile instanceof TrailsDecoratedPotTileEntity) {
            ItemStack stored =
                    ((TrailsDecoratedPotTileEntity) tile).takeContents();
            if (!stored.isEmpty()) {
                InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(),
                        pos.getZ(), stored);
            }
        }
        super.breakBlock(world, pos, state);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return SHAPE;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }
}
