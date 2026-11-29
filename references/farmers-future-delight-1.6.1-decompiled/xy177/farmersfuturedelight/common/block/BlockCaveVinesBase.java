/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.items.ItemHandlerHelper;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public abstract class BlockCaveVinesBase
extends Block
implements IGrowable {
    public static final PropertyBool BERRIES = PropertyBool.func_177716_a((String)"berries");
    private static final AxisAlignedBB VINE_AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375);

    protected BlockCaveVinesBase(String name) {
        super(Material.field_151582_l);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149711_c(0.0f);
        this.func_149672_a(FFDSounds.CAVE_VINES);
        this.func_149713_g(0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BERRIES, (Comparable)Boolean.valueOf(false)));
    }

    public IBlockState stateWithBerries(boolean berries) {
        return this.func_176223_P().func_177226_a((IProperty)BERRIES, (Comparable)Boolean.valueOf(berries));
    }

    public static boolean isCaveVine(IBlockState state) {
        return state.func_177230_c() == FFDBlocks.CAVE_VINES || state.func_177230_c() == FFDBlocks.CAVE_VINES_PLANT;
    }

    protected static boolean hasBerries(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)BERRIES);
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{BERRIES});
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)BERRIES) != false ? 1 : 0;
    }

    public IBlockState func_176203_a(int meta) {
        return this.stateWithBerries((meta & 1) != 0);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDItems.isGlowBerryEnabled() && BlockCaveVinesBase.canStay(world, pos);
    }

    protected static boolean canStay(World world, BlockPos pos) {
        IBlockState above = world.func_180495_p(pos.func_177984_a());
        return BlockCaveVinesBase.isCaveVine(above) || above.isSideSolid((IBlockAccess)world, pos.func_177984_a(), EnumFacing.DOWN);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (!world.field_72995_K && !BlockCaveVinesBase.canStay(world, pos)) {
            world.func_175655_b(pos, true);
        }
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!BlockCaveVinesBase.hasBerries(state)) {
            return false;
        }
        if (!world.field_72995_K) {
            ItemStack berries = FFDItems.effectiveStack(FFDItems.GLOW_BERRIES);
            if (FFDConfig.berryHarvestToInventory) {
                ItemHandlerHelper.giveItemToPlayer((EntityPlayer)player, (ItemStack)berries);
            } else {
                BlockCaveVinesBase.func_180635_a((World)world, (BlockPos)pos, (ItemStack)berries);
            }
            world.func_180501_a(pos, this.stateWithBerries(false), 2);
            world.func_184133_a(null, pos, FFDSounds.CAVE_VINES_PICK_BERRIES, SoundCategory.BLOCKS, 1.0f, 0.8f + world.field_73012_v.nextFloat() * 0.4f);
        }
        return true;
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isGlowBerryEnabled() && !BlockCaveVinesBase.hasBerries(state);
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return this.func_176473_a(world, pos, state, world.field_72995_K);
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (!BlockCaveVinesBase.hasBerries(state)) {
            world.func_180501_a(pos, this.stateWithBerries(true), 2);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return BlockCaveVinesBase.hasBerries(state) && FFDItems.isGlowBerryEnabled() ? FFDItems.GLOW_BERRIES : Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        if (BlockCaveVinesBase.hasBerries(state) && FFDItems.isGlowBerryEnabled()) {
            drops.add((Object)FFDItems.effectiveStack(FFDItems.GLOW_BERRIES));
        }
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.GLOW_BERRIES);
    }

    public int func_149750_m(IBlockState state) {
        return BlockCaveVinesBase.hasBerries(state) ? 14 : 0;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return VINE_AABB;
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

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public boolean isLadder(IBlockState state, IBlockAccess world, BlockPos pos, EntityLivingBase entity) {
        return true;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public void func_149666_a(CreativeTabs itemIn, NonNullList<ItemStack> items) {
    }
}

