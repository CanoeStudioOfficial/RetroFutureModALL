package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsBrushableTileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsSuspiciousBlock extends Block {
    public static final PropertyInteger DUSTED =
            PropertyInteger.create("dusted", 0, 3);

    private final Block finished;
    private final MapColor color;
    private final SoundEvent brushSound;
    private final SoundEvent completeSound;

    public TrailsSuspiciousBlock(Block finished, MapColor color,
                                 SoundEvent brushSound,
                                 SoundEvent completeSound) {
        super(Material.SAND);
        this.finished = finished;
        this.color = color;
        this.brushSound = brushSound;
        this.completeSound = completeSound;
        setDefaultState(blockState.getBaseState().withProperty(DUSTED, 0));
        setHardness(0.25F);
        setSoundType(finished == net.minecraft.init.Blocks.GRAVEL
                ? net.minecraft.block.SoundType.GROUND
                : net.minecraft.block.SoundType.SAND);
        setHarvestLevel("shovel", 0);
        setTickRandomly(true);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, DUSTED);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(DUSTED, meta & 3);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(DUSTED);
    }

    @Override
    public MapColor getMapColor(IBlockState state, IBlockAccess world,
                                BlockPos pos) {
        return color;
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TrailsBrushableTileEntity();
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Items.AIR;
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (world.isRemote) {
            return;
        }
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof TrailsBrushableTileEntity) {
            TrailsBrushableTileEntity brushable =
                    (TrailsBrushableTileEntity) tile;
            if (brushable.retract()) {
                world.scheduleUpdate(pos, this, 2);
            }
        }
    }

    public IBlockState finishedState() {
        return finished.getDefaultState();
    }

    public SoundEvent getBrushSound() {
        return brushSound;
    }

    public SoundEvent getCompleteSound() {
        return completeSound;
    }
}
