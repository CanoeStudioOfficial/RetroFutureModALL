package com.canoestudio.retrofuturetrailsandtales.block;

import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsChiseledBookshelfTileEntity;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsChiseledBookshelfBlock extends BlockContainer {
    public static final PropertyDirection FACING =
            BlockHorizontal.FACING;
    public static final PropertyBool[] OCCUPIED = {
            PropertyBool.create("slot_0_occupied"),
            PropertyBool.create("slot_1_occupied"),
            PropertyBool.create("slot_2_occupied"),
            PropertyBool.create("slot_3_occupied"),
            PropertyBool.create("slot_4_occupied"),
            PropertyBool.create("slot_5_occupied")
    };

    public TrailsChiseledBookshelfBlock() {
        super(Material.WOOD);
        setSoundType(SoundType.WOOD);
        setHardness(1.5F);
        setResistance(2.5F);
        IBlockState state = blockState.getBaseState()
                .withProperty(FACING, EnumFacing.NORTH);
        for (PropertyBool occupied : OCCUPIED) {
            state = state.withProperty(occupied, false);
        }
        setDefaultState(state);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        IProperty<?>[] properties = new IProperty<?>[OCCUPIED.length + 1];
        properties[0] = FACING;
        System.arraycopy(OCCUPIED, 0, properties, 1, OCCUPIED.length);
        return new BlockStateContainer(this, properties);
    }

    @Override
    public IBlockState getActualState(IBlockState state, IBlockAccess world,
                                      BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        TrailsChiseledBookshelfTileEntity shelf =
                tile instanceof TrailsChiseledBookshelfTileEntity
                        ? (TrailsChiseledBookshelfTileEntity) tile : null;
        for (int slot = 0; slot < OCCUPIED.length; ++slot) {
            state = state.withProperty(OCCUPIED[slot],
                    shelf != null && shelf.isOccupied(slot));
        }
        return state;
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing face, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer,
                                            EnumHand hand) {
        return getDefaultState().withProperty(FACING,
                placer.getHorizontalFacing().getOpposite());
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(FACING,
                EnumFacing.byHorizontalIndex(meta & 3));
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(FACING).getHorizontalIndex();
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TrailsChiseledBookshelfTileEntity();
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state,
                                    EntityPlayer player, EnumHand hand,
                                    EnumFacing side, float hitX, float hitY,
                                    float hitZ) {
        EnumFacing facing = state.getValue(FACING);
        if (side != facing) {
            return false;
        }
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TrailsChiseledBookshelfTileEntity)) {
            return false;
        }
        float horizontal;
        switch (side) {
            case NORTH:
                horizontal = 1.0F - hitX;
                break;
            case SOUTH:
                horizontal = hitX;
                break;
            case WEST:
                horizontal = hitZ;
                break;
            case EAST:
                horizontal = 1.0F - hitZ;
                break;
            default:
                return false;
        }
        int column = horizontal < 0.375F ? 0 : horizontal < 0.6875F ? 1 : 2;
        int slot = (hitY >= 0.5F ? 0 : 3) + column;
        TrailsChiseledBookshelfTileEntity shelf =
                (TrailsChiseledBookshelfTileEntity) tile;
        ItemStack held = player.getHeldItem(hand);
        if (world.isRemote) {
            return true;
        }
        if (shelf.isOccupied(slot)) {
            ItemStack book = shelf.take(slot);
            boolean enchanted = book.getItem() == Items.ENCHANTED_BOOK;
            if (!player.inventory.addItemStackToInventory(book)) {
                player.dropItem(book, false);
            }
            world.playSound(null, pos, enchanted
                    ? TrailsSounds.BOOKSHELF_PICKUP_ENCHANTED
                    : TrailsSounds.BOOKSHELF_PICKUP,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
        } else if (shelf.insert(slot, held)) {
            boolean enchanted = held.getItem() == Items.ENCHANTED_BOOK;
            world.playSound(null, pos, enchanted
                    ? TrailsSounds.BOOKSHELF_INSERT_ENCHANTED
                    : TrailsSounds.BOOKSHELF_INSERT,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
            if (!player.capabilities.isCreativeMode) {
                held.shrink(1);
            }
        }
        return true;
    }

    @Override
    public boolean hasComparatorInputOverride(IBlockState state) {
        return true;
    }

    @Override
    public int getComparatorInputOverride(IBlockState state, World world,
                                          BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        return tile instanceof TrailsChiseledBookshelfTileEntity
                ? ((TrailsChiseledBookshelfTileEntity) tile)
                        .comparatorPower() : 0;
    }

    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.getTileEntity(pos);
        if (!world.isRemote && tile instanceof TrailsChiseledBookshelfTileEntity) {
            ((TrailsChiseledBookshelfTileEntity) tile).dropAll(world, pos);
        }
        super.breakBlock(world, pos, state);
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
