/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFalling
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.tile.TileEntityBrushable;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class BlockSuspiciousSediment
extends BlockFalling {
    public static final PropertyInteger DUSTED = PropertyInteger.func_177719_a((String)"dusted", (int)0, (int)3);
    private final Block sediment;
    private final MapColor color;
    private final SoundEvent brushSound;
    private final SoundEvent completedSound;

    public BlockSuspiciousSediment(String name, Block sediment, MapColor color, SoundType sound, SoundEvent brushSound, SoundEvent completedSound) {
        super(Material.field_151595_p);
        this.sediment = sediment;
        this.color = color;
        this.brushSound = brushSound;
        this.completedSound = completedSound;
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DUSTED, (Comparable)Integer.valueOf(0)));
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.25f);
        this.func_149672_a(sound);
        this.setHarvestLevel("shovel", 0);
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{DUSTED});
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DUSTED, (Comparable)Integer.valueOf(meta & 3));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)DUSTED);
    }

    public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.color;
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityBrushable();
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Items.field_190931_a;
    }

    protected boolean func_149700_E() {
        return false;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public int func_149738_a(World world) {
        return 2;
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K) {
            return;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBrushable) {
            ((TileEntityBrushable)tile).retract();
        }
        if (pos.func_177956_o() < FFDHeightHooks.minY(world) || !BlockSuspiciousSediment.func_185759_i((IBlockState)world.func_180495_p(pos.func_177977_b()))) {
            return;
        }
        EntityFallingBlock falling = new EntityFallingBlock(world, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, world.func_180495_p(pos));
        falling.field_145813_c = false;
        ObfuscationReflectionHelper.setPrivateValue(EntityFallingBlock.class, (Object)falling, (Object)true, (String)"field_145808_f");
        world.func_175698_g(pos);
        falling.field_145812_b = 1;
        world.func_72838_d((Entity)falling);
    }

    public void func_190974_b(World world, BlockPos pos) {
        BlockSuspiciousSediment.breakAfterFall(world, pos, this.func_176223_P());
    }

    private static void breakAfterFall(World world, BlockPos pos, IBlockState state) {
        world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
        FFDVibrations.emit(world, FFDVibrations.Event.BLOCK_DESTROY, pos, null, state);
    }

    public IBlockState finishedState() {
        return this.sediment.func_176223_P();
    }

    public SoundEvent brushSound() {
        return this.brushSound;
    }

    public SoundEvent completedSound() {
        return this.completedSound;
    }
}

