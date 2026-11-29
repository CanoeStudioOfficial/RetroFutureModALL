/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Mirror;
import net.minecraft.util.NonNullList;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockGlowLichen
extends Block
implements IGrowable,
IWaterloggableBlock {
    public static final PropertyBool DOWN = PropertyBool.func_177716_a((String)"down");
    public static final PropertyBool UP = PropertyBool.func_177716_a((String)"up");
    public static final PropertyBool NORTH = PropertyBool.func_177716_a((String)"north");
    public static final PropertyBool SOUTH = PropertyBool.func_177716_a((String)"south");
    private static final int FACE_MASK = 63;
    private static final int WATER_BIT = 64;
    private static final AxisAlignedBB DOWN_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
    private static final AxisAlignedBB UP_AABB = new AxisAlignedBB(0.0, 0.9375, 0.0, 1.0, 1.0, 1.0);
    private static final AxisAlignedBB NORTH_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625);
    private static final AxisAlignedBB SOUTH_AABB = new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0);
    private static final AxisAlignedBB WEST_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0);
    private static final AxisAlignedBB EAST_AABB = new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0);
    private final int variantIndex;

    public BlockGlowLichen(String registryName, int variantIndex) {
        super(Material.field_151582_l);
        this.variantIndex = variantIndex;
        this.setRegistryName("farmers_future_delight", registryName);
        this.func_149663_c("farmers_future_delight.glow_lichen");
        this.func_149711_c(0.2f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149713_g(0);
        this.func_149715_a(0.46666667f);
        this.func_149675_a(true);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)DOWN, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)UP, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)NORTH, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)SOUTH, (Comparable)Boolean.valueOf(false)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{BlockLiquid.field_176367_b, DOWN, UP, NORTH, SOUTH}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return BlockGlowLichen.isWaterlogged(state) ? Material.field_151586_h : Material.field_151582_l;
    }

    public int func_176201_c(IBlockState state) {
        int meta = 0;
        if (((Boolean)state.func_177229_b((IProperty)DOWN)).booleanValue()) {
            meta |= BlockGlowLichen.faceBit(EnumFacing.DOWN);
        }
        if (((Boolean)state.func_177229_b((IProperty)UP)).booleanValue()) {
            meta |= BlockGlowLichen.faceBit(EnumFacing.UP);
        }
        if (((Boolean)state.func_177229_b((IProperty)NORTH)).booleanValue()) {
            meta |= BlockGlowLichen.faceBit(EnumFacing.NORTH);
        }
        if (((Boolean)state.func_177229_b((IProperty)SOUTH)).booleanValue()) {
            meta |= BlockGlowLichen.faceBit(EnumFacing.SOUTH);
        }
        return meta;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)DOWN, (Comparable)Boolean.valueOf((meta & BlockGlowLichen.faceBit(EnumFacing.DOWN)) != 0)).func_177226_a((IProperty)UP, (Comparable)Boolean.valueOf((meta & BlockGlowLichen.faceBit(EnumFacing.UP)) != 0)).func_177226_a((IProperty)NORTH, (Comparable)Boolean.valueOf((meta & BlockGlowLichen.faceBit(EnumFacing.NORTH)) != 0)).func_177226_a((IProperty)SOUTH, (Comparable)Boolean.valueOf((meta & BlockGlowLichen.faceBit(EnumFacing.SOUTH)) != 0));
    }

    public static boolean isGlowLichen(IBlockState state) {
        return state.func_177230_c() instanceof BlockGlowLichen;
    }

    public static boolean isWaterlogged(IBlockState state) {
        return BlockGlowLichen.isGlowLichen(state) && (((BlockGlowLichen)state.func_177230_c()).variantIndex & 4) != 0;
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return BlockGlowLichen.isWaterlogged(state);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return BlockGlowLichen.stateFor(BlockGlowLichen.getFaceMask(state), waterlogged);
    }

    public static int getFaceMask(IBlockState state) {
        if (!BlockGlowLichen.isGlowLichen(state)) {
            return 0;
        }
        BlockGlowLichen block = (BlockGlowLichen)state.func_177230_c();
        int mask = (block.variantIndex & 3) << 4;
        if (((Boolean)state.func_177229_b((IProperty)DOWN)).booleanValue()) {
            mask |= BlockGlowLichen.faceBit(EnumFacing.DOWN);
        }
        if (((Boolean)state.func_177229_b((IProperty)UP)).booleanValue()) {
            mask |= BlockGlowLichen.faceBit(EnumFacing.UP);
        }
        if (((Boolean)state.func_177229_b((IProperty)NORTH)).booleanValue()) {
            mask |= BlockGlowLichen.faceBit(EnumFacing.NORTH);
        }
        if (((Boolean)state.func_177229_b((IProperty)SOUTH)).booleanValue()) {
            mask |= BlockGlowLichen.faceBit(EnumFacing.SOUTH);
        }
        return mask;
    }

    public static boolean hasFace(IBlockState state, EnumFacing face) {
        return (BlockGlowLichen.getFaceMask(state) & BlockGlowLichen.faceBit(face)) != 0;
    }

    public static int faceBit(EnumFacing face) {
        return 1 << face.func_176745_a();
    }

    public static IBlockState stateFor(int faceMask, boolean waterlogged) {
        int normalizedMask = faceMask & 0x3F;
        if (normalizedMask == 0) {
            return waterlogged ? Blocks.field_150355_j.func_176223_P() : Blocks.field_150350_a.func_176223_P();
        }
        int packed = normalizedMask | (waterlogged ? 64 : 0);
        BlockGlowLichen block = FFDBlocks.GLOW_LICHEN_VARIANTS[packed >>> 4];
        return block.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)DOWN, (Comparable)Boolean.valueOf((normalizedMask & BlockGlowLichen.faceBit(EnumFacing.DOWN)) != 0)).func_177226_a((IProperty)UP, (Comparable)Boolean.valueOf((normalizedMask & BlockGlowLichen.faceBit(EnumFacing.UP)) != 0)).func_177226_a((IProperty)NORTH, (Comparable)Boolean.valueOf((normalizedMask & BlockGlowLichen.faceBit(EnumFacing.NORTH)) != 0)).func_177226_a((IProperty)SOUTH, (Comparable)Boolean.valueOf((normalizedMask & BlockGlowLichen.faceBit(EnumFacing.SOUTH)) != 0));
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        if (!FFDItems.isGlowLichenEnabled() || !BlockGlowLichen.canOccupy((IBlockAccess)world, pos)) {
            return false;
        }
        return BlockGlowLichen.findPlacementFace((IBlockAccess)world, pos, null) != null;
    }

    public boolean func_176198_a(World world, BlockPos pos, EnumFacing side) {
        return FFDItems.isGlowLichenEnabled() && BlockGlowLichen.canOccupy((IBlockAccess)world, pos) && BlockGlowLichen.findPlacementFace((IBlockAccess)world, pos, side.func_176734_d()) != null;
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        IBlockState oldState = world.func_180495_p(pos);
        EnumFacing face = BlockGlowLichen.findPlacementFace((IBlockAccess)world, pos, facing.func_176734_d());
        if (face == null) {
            return oldState;
        }
        int mask = BlockGlowLichen.getFaceMask(oldState) | BlockGlowLichen.faceBit(face);
        boolean waterlogged = BlockGlowLichen.isGlowLichen(oldState) ? BlockGlowLichen.isWaterlogged(oldState) : WaterloggedBlockApi.containsWater(oldState);
        return BlockGlowLichen.stateFor(mask, waterlogged);
    }

    private static boolean canOccupy(IBlockAccess world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return state.func_185904_a() == Material.field_151579_a || BlockGlowLichen.isGlowLichen(state) || WaterloggedBlockApi.containsWater(state);
    }

    @Nullable
    private static EnumFacing findPlacementFace(IBlockAccess world, BlockPos pos, @Nullable EnumFacing preferred) {
        IBlockState state = world.func_180495_p(pos);
        int mask = BlockGlowLichen.getFaceMask(state);
        if (preferred != null && (mask & BlockGlowLichen.faceBit(preferred)) == 0 && BlockGlowLichen.canAttachTo(world, pos, preferred)) {
            return preferred;
        }
        for (EnumFacing face : EnumFacing.values()) {
            if (face == preferred || (mask & BlockGlowLichen.faceBit(face)) != 0 || !BlockGlowLichen.canAttachTo(world, pos, face)) continue;
            return face;
        }
        return null;
    }

    public static boolean canAttachTo(IBlockAccess world, BlockPos pos, EnumFacing face) {
        EnumFacing supportFace;
        BlockPos supportPos = pos.func_177972_a(face);
        IBlockState support = world.func_180495_p(supportPos);
        return support.isSideSolid(world, supportPos, supportFace = face.func_176734_d()) || support.func_193401_d(world, supportPos, supportFace) == BlockFaceShape.SOLID;
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        BlockGlowLichen.refreshSupport(world, pos);
        IBlockState current = world.func_180495_p(pos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, current.func_177230_c());
    }

    public static void refreshSupport(World world, BlockPos pos) {
        int oldMask;
        if (world.field_72995_K || !world.func_175667_e(pos)) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        if (!BlockGlowLichen.isGlowLichen(state)) {
            return;
        }
        int validMask = oldMask = BlockGlowLichen.getFaceMask(state);
        for (EnumFacing face : EnumFacing.values()) {
            BlockPos supportPos;
            if ((validMask & BlockGlowLichen.faceBit(face)) == 0 || (supportPos = pos.func_177972_a(face)).func_177956_o() >= FFDHeightHooks.minY(world) && supportPos.func_177956_o() < FFDHeightHooks.maxYExclusive(world) && (!world.func_175667_e(supportPos) || BlockGlowLichen.canAttachTo((IBlockAccess)world, pos, face))) continue;
            validMask &= ~BlockGlowLichen.faceBit(face);
        }
        if (validMask == 0) {
            WaterloggedBlockApi.restoreFluid(world, pos, state, 2);
        } else if (validMask != oldMask) {
            IBlockState fluid = FFDStoredFluidStates.get((IBlockAccess)world, pos);
            if (world.func_180501_a(pos, BlockGlowLichen.stateFor(validMask, BlockGlowLichen.isWaterlogged(state)), 2) && fluid != null) {
                FFDStoredFluidStates.set(world, pos, fluid);
            }
        }
    }

    public void func_180645_a(World world, BlockPos pos, IBlockState state, Random random) {
        BlockGlowLichen.refreshSupport(world, pos);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        BlockGlowLichen.refreshSupport(world, pos);
        if (!world.field_72995_K && BlockGlowLichen.isWaterlogged(world.func_180495_p(pos))) {
            WaterloggedBlockApi.updateTick(world, pos, world.func_180495_p(pos));
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tile, ItemStack tool) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (!world.field_72995_K && FFDItems.isGlowLichenEnabled() && tool.func_77973_b() == Items.field_151097_aZ) {
            BlockGlowLichen.func_180635_a((World)world, (BlockPos)pos, (ItemStack)new ItemStack(FFDItems.GLOW_LICHEN, Integer.bitCount(BlockGlowLichen.getFaceMask(state))));
        }
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(FFDItems.GLOW_LICHEN);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return BlockGlowLichen.canSpreadFromAnyFace((IBlockAccess)world, pos, state);
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return true;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        BlockGlowLichen.spreadFromRandomFace(world, pos, state, random);
    }

    public static boolean spreadFromRandomFace(World world, BlockPos pos, IBlockState state, Random random) {
        List<EnumFacing> sourceFaces = BlockGlowLichen.presentFaces(state);
        Collections.shuffle(sourceFaces, random);
        for (EnumFacing sourceFace : sourceFaces) {
            List<EnumFacing> directions = BlockGlowLichen.allFaces();
            Collections.shuffle(directions, random);
            for (EnumFacing direction : directions) {
                if (direction.func_176740_k() == sourceFace.func_176740_k() || !BlockGlowLichen.trySpread((IBlockAccess)world, pos, sourceFace, direction, true)) continue;
                return true;
            }
        }
        return false;
    }

    private static boolean canSpreadFromAnyFace(IBlockAccess world, BlockPos pos, IBlockState state) {
        for (EnumFacing sourceFace : BlockGlowLichen.presentFaces(state)) {
            for (EnumFacing direction : EnumFacing.values()) {
                if (direction.func_176740_k() == sourceFace.func_176740_k() || !BlockGlowLichen.trySpread(world, pos, sourceFace, direction, false)) continue;
                return true;
            }
        }
        return false;
    }

    private static boolean trySpread(IBlockAccess world, BlockPos pos, EnumFacing sourceFace, EnumFacing direction, boolean place) {
        IBlockState sourceState = world.func_180495_p(pos);
        if (direction.func_176740_k() == sourceFace.func_176740_k() || BlockGlowLichen.hasFace(sourceState, direction)) {
            return false;
        }
        if (BlockGlowLichen.tryPlaceFace(world, pos, direction, place)) {
            return true;
        }
        if (BlockGlowLichen.tryPlaceFace(world, pos.func_177972_a(direction), sourceFace, place)) {
            return true;
        }
        return BlockGlowLichen.tryPlaceFace(world, pos.func_177972_a(direction).func_177972_a(sourceFace), direction.func_176734_d(), place);
    }

    private static boolean tryPlaceFace(IBlockAccess world, BlockPos pos, EnumFacing face, boolean place) {
        IBlockState oldState = world.func_180495_p(pos);
        if (!BlockGlowLichen.canOccupy(world, pos) || BlockGlowLichen.hasFace(oldState, face) || !BlockGlowLichen.canAttachTo(world, pos, face)) {
            return false;
        }
        if (place && world instanceof World) {
            boolean waterlogged = BlockGlowLichen.isGlowLichen(oldState) ? BlockGlowLichen.isWaterlogged(oldState) : WaterloggedBlockApi.containsWater(oldState);
            ((World)world).func_180501_a(pos, BlockGlowLichen.stateFor(BlockGlowLichen.getFaceMask(oldState) | BlockGlowLichen.faceBit(face), waterlogged), 2);
        }
        return true;
    }

    private static List<EnumFacing> presentFaces(IBlockState state) {
        ArrayList<EnumFacing> faces = new ArrayList<EnumFacing>();
        for (EnumFacing face : EnumFacing.values()) {
            if (!BlockGlowLichen.hasFace(state, face)) continue;
            faces.add(face);
        }
        return faces;
    }

    private static List<EnumFacing> allFaces() {
        ArrayList<EnumFacing> faces = new ArrayList<EnumFacing>();
        Collections.addAll(faces, EnumFacing.values());
        return faces;
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        int rotatedMask = 0;
        for (EnumFacing face : EnumFacing.values()) {
            if (!BlockGlowLichen.hasFace(state, face)) continue;
            rotatedMask |= BlockGlowLichen.faceBit(BlockGlowLichen.rotate(face, rotation));
        }
        return BlockGlowLichen.stateFor(rotatedMask, BlockGlowLichen.isWaterlogged(state));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        int mirroredMask = 0;
        for (EnumFacing face : EnumFacing.values()) {
            if (!BlockGlowLichen.hasFace(state, face)) continue;
            mirroredMask |= BlockGlowLichen.faceBit(BlockGlowLichen.mirror(face, mirror));
        }
        return BlockGlowLichen.stateFor(mirroredMask, BlockGlowLichen.isWaterlogged(state));
    }

    private static EnumFacing rotate(EnumFacing face, Rotation rotation) {
        if (!face.func_176740_k().func_176722_c()) {
            return face;
        }
        switch (rotation) {
            case CLOCKWISE_90: {
                return face.func_176746_e();
            }
            case CLOCKWISE_180: {
                return face.func_176734_d();
            }
            case COUNTERCLOCKWISE_90: {
                return face.func_176735_f();
            }
        }
        return face;
    }

    private static EnumFacing mirror(EnumFacing face, Mirror mirror) {
        if (mirror == Mirror.LEFT_RIGHT && face.func_176740_k() == EnumFacing.Axis.Z || mirror == Mirror.FRONT_BACK && face.func_176740_k() == EnumFacing.Axis.X) {
            return face.func_176734_d();
        }
        return face;
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        AxisAlignedBB result = null;
        for (EnumFacing face : EnumFacing.values()) {
            if (!BlockGlowLichen.hasFace(state, face)) continue;
            AxisAlignedBB faceBox = BlockGlowLichen.boxFor(face);
            result = result == null ? faceBox : result.func_111270_a(faceBox);
        }
        return result == null ? field_185505_j : result;
    }

    private static AxisAlignedBB boxFor(EnumFacing face) {
        switch (face) {
            case DOWN: {
                return DOWN_AABB;
            }
            case UP: {
                return UP_AABB;
            }
            case NORTH: {
                return NORTH_AABB;
            }
            case SOUTH: {
                return SOUTH_AABB;
            }
            case WEST: {
                return WEST_AABB;
            }
        }
        return EAST_AABB;
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
    }

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || BlockGlowLichen.isWaterlogged(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (BlockGlowLichen.isWaterlogged(state) && world.func_180495_p(pos.func_177972_a(side)).func_185904_a() == Material.field_151586_h) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }

    public int getFlammability(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return 100;
    }

    public int getFireSpreadSpeed(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return 15;
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

