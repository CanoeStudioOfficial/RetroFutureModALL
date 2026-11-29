/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;

public class BlockCookingFurnace
extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.func_177712_a((String)"facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    public static final PropertyBool LIT = PropertyBool.func_177716_a((String)"lit");
    private final boolean smoking;

    public BlockCookingFurnace(boolean smoking) {
        super(Material.field_151576_e);
        this.smoking = smoking;
        String name = smoking ? "smoker" : "blast_furnace";
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(3.5f);
        this.func_149752_b(1.1666666f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(false)));
    }

    public TileEntity func_149915_a(World world, int metadata) {
        return new TileEntityCookingFurnace(this.smoking);
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        TileEntity tile;
        if (!world.field_72995_K && (tile = world.func_175625_s(pos)) instanceof TileEntityCookingFurnace && !player.func_175149_v()) {
            TileEntityCookingFurnace furnace = (TileEntityCookingFurnace)tile;
            if (furnace.func_174893_q_() && !furnace.func_174891_i().func_180159_b().equals(player.func_184614_ca().func_82833_r())) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("container.isLocked", new Object[]{furnace.func_145748_c_()}), true);
                world.func_184133_a(null, pos, SoundEvents.field_187654_U, SoundCategory.BLOCKS, 1.0f, 1.0f);
            } else {
                player.openGui((Object)FarmerFutureDelight.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                player.func_71029_a(this.smoking ? FFDStats.SMOKER_INTERACTION : FFDStats.BLAST_FURNACE_INTERACTION);
            }
        }
        return true;
    }

    public void func_180633_a(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        TileEntity tile = world.func_175625_s(pos);
        if (stack.func_82837_s() && tile instanceof TileEntityCookingFurnace) {
            ((TileEntityCookingFurnace)tile).setCustomName(stack.func_82833_r());
        }
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int metadata, EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityCookingFurnace) {
            TileEntityCookingFurnace furnace = (TileEntityCookingFurnace)tile;
            InventoryHelper.func_180175_a((World)world, (BlockPos)pos, (IInventory)furnace);
            furnace.releaseExperience((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5);
            world.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(world, pos, state);
    }

    public int getLightValue(IBlockState state, IBlockAccess world, BlockPos pos) {
        return (Boolean)state.func_177229_b((IProperty)LIT) != false ? 13 : 0;
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        return Container.func_178144_a((TileEntity)world.func_175625_s(pos));
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!((Boolean)state.func_177229_b((IProperty)LIT)).booleanValue()) {
            return;
        }
        double x = (double)pos.func_177958_n() + 0.5;
        double y = pos.func_177956_o();
        double z = (double)pos.func_177952_p() + 0.5;
        if (random.nextDouble() < 0.1) {
            world.func_184134_a(x, y, z, this.smoking ? FFDSounds.SMOKER_SMOKE : FFDSounds.BLAST_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
        }
        if (this.smoking) {
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x, y + 1.1, z, 0.0, 0.0, 0.0, new int[0]);
        } else {
            EnumFacing direction = (EnumFacing)state.func_177229_b((IProperty)FACING);
            double spread = random.nextDouble() * 0.6 - 0.3;
            double offsetX = direction.func_176740_k() == EnumFacing.Axis.X ? (double)direction.func_82601_c() * 0.52 : spread;
            double offsetZ = direction.func_176740_k() == EnumFacing.Axis.Z ? (double)direction.func_82599_e() * 0.52 : spread;
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x + offsetX, y + random.nextDouble() * 9.0 / 16.0, z + offsetZ, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public IBlockState func_176203_a(int metadata) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(metadata & 3))).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf((metadata & 4) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() | ((Boolean)state.func_177229_b((IProperty)LIT) != false ? 4 : 0);
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{FACING, LIT});
    }
}

