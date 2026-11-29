/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockContainer
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryHelper
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityChiseledBookshelf;

public final class BlockChiseledBookshelf
extends BlockContainer {
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    private static final PropertyBool[] OCCUPIED = new PropertyBool[]{PropertyBool.func_177716_a((String)"slot_0_occupied"), PropertyBool.func_177716_a((String)"slot_1_occupied"), PropertyBool.func_177716_a((String)"slot_2_occupied"), PropertyBool.func_177716_a((String)"slot_3_occupied"), PropertyBool.func_177716_a((String)"slot_4_occupied"), PropertyBool.func_177716_a((String)"slot_5_occupied")};

    public BlockChiseledBookshelf() {
        super(Material.field_151575_d);
        this.setRegistryName("farmers_future_delight", "chiseled_bookshelf");
        this.func_149663_c("farmers_future_delight.chiseled_bookshelf");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(1.5f);
        this.func_149752_b(2.5f);
        this.func_149672_a(FFDSounds.CHISELED_BOOKSHELF);
        IBlockState state = this.field_176227_L.func_177621_b().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH);
        for (PropertyBool occupied : OCCUPIED) {
            state = state.func_177226_a((IProperty)occupied, (Comparable)Boolean.valueOf(false));
        }
        this.func_180632_j(state);
    }

    protected BlockStateContainer func_180661_e() {
        IProperty[] properties = new IProperty[OCCUPIED.length + 1];
        properties[0] = FACING;
        System.arraycopy(OCCUPIED, 0, properties, 1, OCCUPIED.length);
        return new BlockStateContainer((Block)this, properties);
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        TileEntityChiseledBookshelf shelf = BlockChiseledBookshelf.shelfAt(world, pos);
        for (int slot = 0; slot < OCCUPIED.length; ++slot) {
            state = state.func_177226_a((IProperty)OCCUPIED[slot], (Comparable)Boolean.valueOf(shelf != null && shelf.isOccupied(slot)));
        }
        return state;
    }

    public IBlockState func_180642_a(World world, BlockPos pos, EnumFacing face, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(meta & 3)));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b();
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return this.func_185499_a(state, mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING)));
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public TileEntity func_149915_a(World world, int meta) {
        return new TileEntityChiseledBookshelf();
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        float horizontal;
        if (side != state.func_177229_b((IProperty)FACING)) {
            return false;
        }
        TileEntityChiseledBookshelf shelf = BlockChiseledBookshelf.shelfAt((IBlockAccess)world, pos);
        if (shelf == null) {
            return false;
        }
        switch (side) {
            case NORTH: {
                horizontal = 1.0f - hitX;
                break;
            }
            case SOUTH: {
                horizontal = hitX;
                break;
            }
            case WEST: {
                horizontal = hitZ;
                break;
            }
            case EAST: {
                horizontal = 1.0f - hitZ;
                break;
            }
            default: {
                return false;
            }
        }
        int column = horizontal < 0.375f ? 0 : (horizontal < 0.6875f ? 1 : 2);
        int slot = (hitY >= 0.5f ? 0 : 3) + column;
        ItemStack held = player.func_184586_b(hand);
        boolean occupied = shelf.isOccupied(slot);
        if (!occupied && hand == EnumHand.MAIN_HAND && !TileEntityChiseledBookshelf.isBook(held) && TileEntityChiseledBookshelf.isBook(player.func_184592_cb())) {
            return false;
        }
        if (!world.field_72995_K) {
            if (occupied) {
                boolean enchanted;
                ItemStack book = shelf.take(slot);
                boolean bl = enchanted = book.func_77973_b() == Items.field_151134_bR;
                if (!player.field_71071_by.func_70441_a(book) && !book.func_190926_b()) {
                    player.func_71019_a(book, false);
                }
                BlockChiseledBookshelf.play(world, pos, enchanted ? FFDSounds.BOOKSHELF_PICKUP_ENCHANTED : FFDSounds.BOOKSHELF_PICKUP);
            } else if (TileEntityChiseledBookshelf.isBook(held) && shelf.insert(slot, held)) {
                player.func_71029_a(StatList.func_188057_b((Item)held.func_77973_b()));
                BlockChiseledBookshelf.play(world, pos, held.func_77973_b() == Items.field_151134_bR ? FFDSounds.BOOKSHELF_INSERT_ENCHANTED : FFDSounds.BOOKSHELF_INSERT);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
            }
        }
        return true;
    }

    private static void play(World world, BlockPos pos, SoundEvent sound) {
        world.func_184133_a(null, pos, sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        TileEntityChiseledBookshelf shelf = BlockChiseledBookshelf.shelfAt((IBlockAccess)world, pos);
        return shelf == null || world.field_72995_K ? 0 : shelf.comparatorPower();
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Items.field_190931_a;
    }

    protected boolean func_149700_E() {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return new ItemStack((Block)this);
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        TileEntityChiseledBookshelf shelf = BlockChiseledBookshelf.shelfAt((IBlockAccess)world, pos);
        if (!world.field_72995_K && shelf != null) {
            for (int slot = 0; slot < OCCUPIED.length; ++slot) {
                ItemStack book = shelf.take(slot);
                if (book.func_190926_b()) continue;
                InventoryHelper.func_180173_a((World)world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (ItemStack)book);
            }
            world.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(world, pos, state);
    }

    @Nullable
    private static TileEntityChiseledBookshelf shelfAt(IBlockAccess world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntityChiseledBookshelf ? (TileEntityChiseledBookshelf)tile : null;
    }
}

