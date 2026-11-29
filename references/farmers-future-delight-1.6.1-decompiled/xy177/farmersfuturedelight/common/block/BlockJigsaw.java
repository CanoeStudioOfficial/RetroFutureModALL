/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Locale;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;

public final class BlockJigsaw
extends Block {
    public static final PropertyEnum<Orientation> ORIENTATION = PropertyEnum.func_177709_a((String)"orientation", Orientation.class);

    public BlockJigsaw() {
        super(Material.field_151573_f);
        this.setRegistryName("farmers_future_delight", "jigsaw");
        this.func_149663_c("farmers_future_delight.jigsaw");
        this.func_149722_s();
        this.func_149752_b(3600000.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(ORIENTATION, (Comparable)((Object)Orientation.NORTH_UP)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{ORIENTATION});
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityJigsaw();
    }

    public int func_149745_a(Random random) {
        return 0;
    }

    public int func_176201_c(IBlockState state) {
        return ((Orientation)((Object)state.func_177229_b(ORIENTATION))).ordinal();
    }

    public IBlockState func_176203_a(int meta) {
        Orientation[] orientations = Orientation.values();
        return this.func_176223_P().func_177226_a(ORIENTATION, (Comparable)((Object)orientations[Math.floorMod(meta, orientations.length)]));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        EnumFacing top = facing.func_176740_k() == EnumFacing.Axis.Y ? placer.func_174811_aO().func_176734_d() : EnumFacing.UP;
        return this.func_176223_P().func_177226_a(ORIENTATION, (Comparable)((Object)Orientation.of(facing, top)));
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        Orientation orientation = (Orientation)((Object)state.func_177229_b(ORIENTATION));
        return state.func_177226_a(ORIENTATION, (Comparable)((Object)Orientation.of(rotation.func_185831_a(orientation.front), rotation.func_185831_a(orientation.top))));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        Orientation orientation = (Orientation)((Object)state.func_177229_b(ORIENTATION));
        return state.func_177226_a(ORIENTATION, (Comparable)((Object)Orientation.of(mirror.func_185803_b(orientation.front), mirror.func_185803_b(orientation.top))));
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!player.func_189808_dh()) {
            return false;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityJigsaw)) {
            return false;
        }
        if (world.field_72995_K) {
            FarmerFutureDelight.proxy.openJigsaw((TileEntityJigsaw)tile);
        }
        return true;
    }

    public static enum Orientation implements IStringSerializable
    {
        NORTH_UP(EnumFacing.NORTH, EnumFacing.UP),
        EAST_UP(EnumFacing.EAST, EnumFacing.UP),
        SOUTH_UP(EnumFacing.SOUTH, EnumFacing.UP),
        WEST_UP(EnumFacing.WEST, EnumFacing.UP),
        UP_NORTH(EnumFacing.UP, EnumFacing.NORTH),
        UP_EAST(EnumFacing.UP, EnumFacing.EAST),
        UP_SOUTH(EnumFacing.UP, EnumFacing.SOUTH),
        UP_WEST(EnumFacing.UP, EnumFacing.WEST),
        DOWN_NORTH(EnumFacing.DOWN, EnumFacing.NORTH),
        DOWN_EAST(EnumFacing.DOWN, EnumFacing.EAST),
        DOWN_SOUTH(EnumFacing.DOWN, EnumFacing.SOUTH),
        DOWN_WEST(EnumFacing.DOWN, EnumFacing.WEST);

        public final EnumFacing front;
        public final EnumFacing top;

        private Orientation(EnumFacing front, EnumFacing top) {
            this.front = front;
            this.top = top;
        }

        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }

        public static Orientation of(EnumFacing front, EnumFacing top) {
            for (Orientation orientation : Orientation.values()) {
                if (orientation.front != front || orientation.top != top) continue;
                return orientation;
            }
            throw new IllegalArgumentException("Invalid jigsaw orientation: " + front + "/" + top);
        }
    }
}

