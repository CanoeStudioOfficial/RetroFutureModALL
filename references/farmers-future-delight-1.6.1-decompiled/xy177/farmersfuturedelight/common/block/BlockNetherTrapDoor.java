/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockTrapDoor
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNetherTrapDoor
extends BlockTrapDoor
implements IWaterloggableBlock {
    private final boolean waterlogged;
    private final Function<Boolean, BlockNetherTrapDoor> variants;
    private final SoundEvent openSound;
    private final SoundEvent closeSound;

    public BlockNetherTrapDoor(String name) {
        this(name, false);
    }

    public BlockNetherTrapDoor(String name, boolean waterlogged) {
        this(name, waterlogged, wet -> name.startsWith("crimson_") ? (wet.booleanValue() ? FFDBlocks.CRIMSON_TRAPDOOR_WATERLOGGED : FFDBlocks.CRIMSON_TRAPDOOR) : (wet != false ? FFDBlocks.WARPED_TRAPDOOR_WATERLOGGED : FFDBlocks.WARPED_TRAPDOOR), FFDSounds.NETHER_WOOD, FFDSounds.NETHER_WOOD_TRAPDOOR_OPEN, FFDSounds.NETHER_WOOD_TRAPDOOR_CLOSE);
    }

    public BlockNetherTrapDoor(String name, boolean waterlogged, Function<Boolean, BlockNetherTrapDoor> variants, SoundType sound, SoundEvent openSound, SoundEvent closeSound) {
        super(Material.field_151575_d);
        this.waterlogged = waterlogged;
        this.variants = variants;
        this.openSound = openSound;
        this.closeSound = closeSound;
        this.setRegistryName("farmers_future_delight", waterlogged ? name + "_waterlogged" : name);
        this.func_149663_c("farmers_future_delight." + name);
        if (!waterlogged) {
            this.func_149647_a(FFDCreativeTab.INSTANCE);
        }
        this.func_149711_c(3.0f);
        this.func_149752_b(3.0f);
        this.func_149672_a(sound);
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        IBlockState state = super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
        return this.setWaterloggedState(state, WaterloggedBlockApi.containsWater((IBlockAccess)world, pos));
    }

    protected void func_185731_a(@Nullable EntityPlayer player, World world, BlockPos pos, boolean open) {
        world.func_184133_a(player, pos, open ? this.openSound : this.closeSound, SoundCategory.BLOCKS, 1.0f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{field_176284_a, field_176283_b, field_176285_M}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : super.func_149688_o(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this && this.waterlogged;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return this.variants.apply(waterlogged).func_176223_P().func_177226_a((IProperty)field_176284_a, state.func_177229_b((IProperty)field_176284_a)).func_177226_a((IProperty)field_176283_b, state.func_177229_b((IProperty)field_176283_b)).func_177226_a((IProperty)field_176285_M, state.func_177229_b((IProperty)field_176285_M));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (this.isWaterloggedState(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)((Block)this.variants.apply(false)));
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        Item item = this.func_180660_a(state, world.field_73012_v, 0);
        return item == null ? ItemStack.field_190927_a : new ItemStack(item);
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_176226_b(world, pos, state, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }
}

