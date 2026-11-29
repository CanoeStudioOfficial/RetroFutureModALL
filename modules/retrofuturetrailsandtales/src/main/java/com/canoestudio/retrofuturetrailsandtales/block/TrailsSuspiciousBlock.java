package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturetrailsandtales.Tags;
import com.canoestudio.retrofuturetrailsandtales.TrailsVibrations;
import com.canoestudio.retrofuturetrailsandtales.tile
        .TrailsBrushableTileEntity;

public final class TrailsSuspiciousBlock extends BlockFalling {
    public static final PropertyInteger DUSTED =
            PropertyInteger.create("dusted", 0, 3);
    private final Block sediment;
    private final MapColor color;
    private final SoundEvent brushSound;
    private final SoundEvent completedSound;

    public TrailsSuspiciousBlock(String name, Block sediment,
                                 MapColor color, SoundType sound,
                                 SoundEvent brushSound,
                                 SoundEvent completedSound) {
        super(Material.SAND);
        this.sediment = sediment;
        this.color = color;
        this.brushSound = brushSound;
        this.completedSound = completedSound;
        setDefaultState(blockState.getBaseState().withProperty(DUSTED, 0));
        setHardness(0.25F);
        setSoundType(sound);
        setHarvestLevel("shovel", 0);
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
    public Item getItemDropped(IBlockState state, Random random,
                               int fortune) {
        return Items.AIR;
    }

    @Override
    protected boolean canSilkHarvest() {
        return false;
    }

    @Override
    public EnumPushReaction getPushReaction(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    @Override
    public int tickRate(World world) {
        return 2;
    }

    @SuppressWarnings("deprecation")
    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (world.isRemote) {
            return;
        }
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof TrailsBrushableTileEntity) {
            ((TrailsBrushableTileEntity) tile).retract();
        }
        if (pos.getY() < RFCHeightHooks.minY(world)
                || !canFallThrough(world.getBlockState(pos.down()))) {
            return;
        }
        EntityFallingBlock falling = new EntityFallingBlock(world,
                pos.getX() + 0.5D, pos.getY(),
                pos.getZ() + 0.5D, world.getBlockState(pos));
        falling.setHurtEntities(false);
        ObfuscationReflectionHelper.setPrivateValue(
                EntityFallingBlock.class, falling, true,
                "field_145808_f");
        world.setBlockToAir(pos);
        falling.fallTime = 1;
        world.spawnEntity(falling);
    }

    public void onStopFalling(World world, BlockPos pos) {
        world.playEvent(2001, pos, Block.getStateId(getDefaultState()));
        TrailsVibrations.emit(world,
                TrailsVibrations.Event.BLOCK_DESTROY, pos, null,
                getDefaultState());
    }

    public IBlockState finishedState() {
        return sediment.getDefaultState();
    }

    public SoundEvent brushSound() {
        return brushSound;
    }

    public SoundEvent completedSound() {
        return completedSound;
    }

    public SoundEvent getBrushSound() {
        return brushSound();
    }

    public SoundEvent getCompleteSound() {
        return completedSound();
    }
}
