/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Locale;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockSculk;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntitySculkSensor;

public class BlockSculkSensor
extends BlockSculk {
    public static final PropertyEnum<Phase> PHASE = PropertyEnum.func_177709_a((String)"sculk_sensor_phase", Phase.class);
    public static final PropertyDirection FACING = BlockHorizontal.field_185512_D;
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);

    public BlockSculkSensor() {
        this("sculk_sensor");
    }

    private BlockSculkSensor(String name) {
        super(name, MapColor.field_151679_y, 1.5f, FFDSounds.SCULK_SENSOR, 5);
        IBlockState state = this.field_176227_L.func_177621_b().func_177226_a(PHASE, (Comparable)((Object)Phase.INACTIVE)).func_177226_a((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(false));
        this.func_180632_j(this.calibrated() ? state.func_177226_a((IProperty)FACING, (Comparable)EnumFacing.NORTH) : state);
        this.func_149713_g(0);
        this.field_149783_u = true;
    }

    public boolean calibrated() {
        return false;
    }

    protected BlockStateContainer func_180661_e() {
        IProperty[] iPropertyArray;
        if (this.calibrated()) {
            IProperty[] iPropertyArray2 = new IProperty[3];
            iPropertyArray2[0] = FACING;
            iPropertyArray2[1] = PHASE;
            iPropertyArray = iPropertyArray2;
            iPropertyArray2[2] = WaterloggedBlockApi.UNIVERSAL_WATERLOGGED;
        } else {
            IProperty[] iPropertyArray3 = new IProperty[2];
            iPropertyArray3[0] = PHASE;
            iPropertyArray = iPropertyArray3;
            iPropertyArray3[1] = WaterloggedBlockApi.UNIVERSAL_WATERLOGGED;
        }
        IProperty[] properties = iPropertyArray;
        return new ExtendedBlockState((Block)this, properties, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState func_176203_a(int metadata) {
        IBlockState state = this.func_176223_P().func_177226_a(PHASE, (Comparable)((Object)Phase.read(metadata & 3)));
        return this.calibrated() ? state.func_177226_a((IProperty)FACING, (Comparable)EnumFacing.func_176731_b((int)(metadata >> 2 & 3))) : state;
    }

    public int func_176201_c(IBlockState state) {
        return ((Phase)((Object)state.func_177229_b(PHASE))).ordinal() | (this.calibrated() ? ((EnumFacing)state.func_177229_b((IProperty)FACING)).func_176736_b() << 2 : 0);
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ, int metadata, EntityLivingBase placer, EnumHand hand) {
        IBlockState state = this.func_176223_P();
        if (this.calibrated()) {
            state = state.func_177226_a((IProperty)FACING, (Comparable)placer.func_174811_aO());
        }
        IBlockState wet = WaterloggedBlockApi.containsWater((IBlockAccess)world, pos) ? WaterloggedBlockApi.withWaterlogged(state, true) : null;
        return wet == null ? state : wet;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return this.calibrated() ? state.func_177226_a((IProperty)FACING, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)FACING))) : state;
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return this.calibrated() ? state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)FACING))) : state;
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return face == EnumFacing.DOWN ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT && WaterloggedBlockApi.isWaterlogged(state);
    }

    public int func_149750_m(IBlockState state) {
        return state.func_177229_b(PHASE) == Phase.ACTIVE ? 1 : 0;
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Nullable
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntitySculkSensor();
    }

    public boolean func_149744_f(IBlockState state) {
        return true;
    }

    public int func_180656_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return this.calibrated() && side == state.func_177229_b((IProperty)FACING) ? 0 : BlockSculkSensor.strength(state, world, pos, false);
    }

    public int func_176211_b(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return side == EnumFacing.UP ? BlockSculkSensor.strength(state, world, pos, false) : 0;
    }

    public boolean func_149740_M(IBlockState state) {
        return true;
    }

    public int func_180641_l(IBlockState state, World world, BlockPos pos) {
        return BlockSculkSensor.strength(state, (IBlockAccess)world, pos, true);
    }

    private static int strength(IBlockState state, IBlockAccess world, BlockPos pos, boolean comparator) {
        if (state.func_177229_b(PHASE) != Phase.ACTIVE) {
            return 0;
        }
        TileEntity tile = world.func_175625_s(pos);
        return tile instanceof TileEntitySculkSensor ? ((TileEntitySculkSensor)tile).strength(comparator) : 0;
    }

    public void func_176199_a(World world, BlockPos pos, Entity entity) {
        if (world.field_72995_K) {
            return;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntitySculkSensor) {
            ((TileEntitySculkSensor)tile).onStep(entity);
        }
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (WaterloggedBlockApi.isWaterlogged(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        WaterloggedBlockApi.restoreFluid(world, pos, world.func_180495_p(pos), 3);
        this.func_180652_a(world, pos, explosion);
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        if (!world.field_72995_K && state.func_177229_b(PHASE) == Phase.ACTIVE) {
            world.func_175685_c(pos.func_177977_b(), (Block)this, false);
        }
        super.func_180663_b(world, pos, state);
    }

    public static final class Calibrated
    extends BlockSculkSensor {
        public Calibrated() {
            super("calibrated_sculk_sensor");
        }

        @Override
        public boolean calibrated() {
            return true;
        }
    }

    public static enum Phase implements IStringSerializable
    {
        INACTIVE,
        ACTIVE,
        COOLDOWN;


        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }

        private static Phase read(int metadata) {
            return metadata == 1 ? ACTIVE : (metadata == 2 ? COOLDOWN : INACTIVE);
        }
    }
}

