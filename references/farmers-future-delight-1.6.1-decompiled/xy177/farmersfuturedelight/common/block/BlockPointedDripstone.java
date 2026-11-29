/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.BlockCauldron
 *  net.minecraft.block.BlockFalling
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyDirection
 *  net.minecraft.block.properties.PropertyEnum
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.IStringSerializable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Predicate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockFutureCauldron;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;

public class BlockPointedDripstone
extends BlockFalling {
    public static final PropertyDirection VERTICAL_DIRECTION = PropertyDirection.func_177712_a((String)"vertical_direction", (Predicate)new Predicate<EnumFacing>(){

        public boolean apply(@Nullable EnumFacing facing) {
            return facing != null && facing.func_176740_k() == EnumFacing.Axis.Y;
        }
    });
    public static final PropertyEnum<Thickness> THICKNESS = PropertyEnum.func_177709_a((String)"thickness", Thickness.class);
    private static final int MAX_DRIP_SEARCH = 11;
    private static final int MAX_GROWTH_LENGTH = 7;
    private static final int MAX_STALAGMITE_SEARCH = 10;
    private static final AxisAlignedBB TIP_MERGE_SHAPE = BlockPointedDripstone.column(6.0, 0.0, 16.0);
    private static final AxisAlignedBB TIP_UP_SHAPE = BlockPointedDripstone.column(6.0, 0.0, 11.0);
    private static final AxisAlignedBB TIP_DOWN_SHAPE = BlockPointedDripstone.column(6.0, 5.0, 16.0);
    private static final AxisAlignedBB FRUSTUM_SHAPE = BlockPointedDripstone.column(8.0, 0.0, 16.0);
    private static final AxisAlignedBB MIDDLE_SHAPE = BlockPointedDripstone.column(10.0, 0.0, 16.0);
    private static final AxisAlignedBB BASE_SHAPE = BlockPointedDripstone.column(12.0, 0.0, 16.0);
    private static final AxisAlignedBB DRIP_CLEARANCE = BlockPointedDripstone.column(4.0, 0.0, 16.0);
    private static final double MAX_HORIZONTAL_OFFSET = BlockPointedDripstone.BASE_SHAPE.field_72340_a;

    public BlockPointedDripstone() {
        super(Material.field_151576_e);
        this.setRegistryName("farmers_future_delight", "pointed_dripstone");
        this.func_149663_c("farmers_future_delight.pointed_dripstone");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(1.5f);
        this.func_149752_b(1.0f);
        this.func_149672_a(FFDSounds.POINTED_DRIPSTONE);
        this.func_149675_a(true);
        this.func_149713_g(0);
        this.setHarvestLevel("pickaxe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)VERTICAL_DIRECTION, (Comparable)EnumFacing.UP).func_177226_a(THICKNESS, (Comparable)((Object)Thickness.TIP)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{VERTICAL_DIRECTION, THICKNESS});
    }

    public int func_176201_c(IBlockState state) {
        int direction = state.func_177229_b((IProperty)VERTICAL_DIRECTION) == EnumFacing.DOWN ? 1 : 0;
        return ((Thickness)((Object)state.func_177229_b(THICKNESS))).ordinal() * 2 + direction;
    }

    public IBlockState func_176203_a(int meta) {
        int thickness = Math.max(0, Math.min(Thickness.values().length - 1, meta / 2));
        return this.func_176223_P().func_177226_a((IProperty)VERTICAL_DIRECTION, (Comparable)((meta & 1) == 0 ? EnumFacing.UP : EnumFacing.DOWN)).func_177226_a(THICKNESS, (Comparable)((Object)Thickness.values()[thickness]));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        EnumFacing direction = this.chooseDirection((IBlockAccess)world, pos, facing, placer);
        if (direction == null) {
            direction = EnumFacing.UP;
        }
        return this.func_176223_P().func_177226_a((IProperty)VERTICAL_DIRECTION, (Comparable)direction).func_177226_a(THICKNESS, (Comparable)((Object)this.calculateThickness((IBlockAccess)world, pos, direction, !placer.func_70093_af())));
    }

    @Nullable
    private EnumFacing chooseDirection(IBlockAccess world, BlockPos pos, EnumFacing clickedFace, EntityLivingBase placer) {
        EnumFacing preferred;
        EnumFacing enumFacing = clickedFace.func_176740_k() == EnumFacing.Axis.Y ? clickedFace : (preferred = placer.field_70125_A < 0.0f ? EnumFacing.DOWN : EnumFacing.UP);
        if (this.isValidPlacement(world, pos, preferred)) {
            return preferred;
        }
        EnumFacing opposite = preferred.func_176734_d();
        return this.isValidPlacement(world, pos, opposite) ? opposite : null;
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return this.isValidPlacement((IBlockAccess)world, pos, EnumFacing.UP) || this.isValidPlacement((IBlockAccess)world, pos, EnumFacing.DOWN);
    }

    public boolean func_176198_a(World world, BlockPos pos, EnumFacing side) {
        return side.func_176740_k() == EnumFacing.Axis.Y && this.isValidPlacement((IBlockAccess)world, pos, side) || this.func_176196_c(world, pos);
    }

    private boolean isValidPlacement(IBlockAccess world, BlockPos pos, EnumFacing direction) {
        BlockPos supportPos = pos.func_177972_a(direction.func_176734_d());
        IBlockState support = world.func_180495_p(supportPos);
        return support.isSideSolid(world, supportPos, direction) || BlockPointedDripstone.isPointedWithDirection(support, direction);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (!world.field_72995_K) {
            this.refreshState(world, pos);
            this.refreshState(world, pos.func_177984_a());
            this.refreshState(world, pos.func_177977_b());
        }
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        super.func_180663_b(world, pos, state);
        if (!world.field_72995_K) {
            this.refreshState(world, pos.func_177984_a());
            this.refreshState(world, pos.func_177977_b());
        }
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        EnumFacing direction = (EnumFacing)state.func_177229_b((IProperty)VERTICAL_DIRECTION);
        if (!this.isValidPlacement((IBlockAccess)world, pos, direction)) {
            world.func_175684_a(pos, (Block)this, direction == EnumFacing.DOWN ? 2 : 1);
            return;
        }
        this.refreshState(world, pos);
    }

    private void refreshState(World world, BlockPos pos) {
        IBlockState current = world.func_180495_p(pos);
        if (current.func_177230_c() != this) {
            return;
        }
        EnumFacing direction = (EnumFacing)current.func_177229_b((IProperty)VERTICAL_DIRECTION);
        Thickness thickness = this.calculateThickness((IBlockAccess)world, pos, direction, current.func_177229_b(THICKNESS) == Thickness.TIP_MERGE);
        if (current.func_177229_b(THICKNESS) != thickness) {
            world.func_180501_a(pos, current.func_177226_a(THICKNESS, (Comparable)((Object)thickness)), 3);
        }
    }

    private Thickness calculateThickness(IBlockAccess world, BlockPos pos, EnumFacing direction, boolean mergeOpposingTips) {
        IBlockState inFront = world.func_180495_p(pos.func_177972_a(direction));
        if (BlockPointedDripstone.isPointedWithDirection(inFront, direction.func_176734_d())) {
            return mergeOpposingTips || inFront.func_177229_b(THICKNESS) == Thickness.TIP_MERGE ? Thickness.TIP_MERGE : Thickness.TIP;
        }
        if (!BlockPointedDripstone.isPointedWithDirection(inFront, direction)) {
            return Thickness.TIP;
        }
        Thickness frontThickness = (Thickness)((Object)inFront.func_177229_b(THICKNESS));
        if (frontThickness == Thickness.TIP || frontThickness == Thickness.TIP_MERGE) {
            return Thickness.FRUSTUM;
        }
        IBlockState behind = world.func_180495_p(pos.func_177972_a(direction.func_176734_d()));
        return BlockPointedDripstone.isPointedWithDirection(behind, direction) ? Thickness.MIDDLE : Thickness.BASE;
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        state = world.func_180495_p(pos);
        EnumFacing direction = (EnumFacing)state.func_177229_b((IProperty)VERTICAL_DIRECTION);
        if (!this.isValidPlacement((IBlockAccess)world, pos, direction)) {
            if (direction == EnumFacing.UP) {
                world.func_175655_b(pos, true);
            } else {
                this.spawnFallingStalactite(world, pos);
            }
            return;
        }
        if (BlockPointedDripstone.isFreeHangingStalactite(state)) {
            this.fillCauldronFromTip(world, pos);
        }
    }

    private void spawnFallingStalactite(World world, BlockPos start) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(start);
        ArrayList<BlockPos> positions = new ArrayList<BlockPos>();
        ArrayList<IBlockState> states = new ArrayList<IBlockState>();
        while (BlockPointedDripstone.isPointedWithDirection(world.func_180495_p((BlockPos)cursor), EnumFacing.DOWN)) {
            positions.add(cursor.func_185334_h());
            states.add(world.func_180495_p((BlockPos)cursor));
            cursor.func_189536_c(EnumFacing.DOWN);
        }
        int size = states.size();
        for (BlockPos pos : positions) {
            WaterloggedBlockApi.restoreFluid(world, pos, world.func_180495_p(pos), 2);
        }
        for (int index = 0; index < size; ++index) {
            BlockPos pos;
            pos = (BlockPos)positions.get(index);
            IBlockState fallingState = (IBlockState)states.get(index);
            IBlockState dry = WaterloggedBlockApi.withWaterlogged(fallingState, false);
            if (dry != null) {
                fallingState = dry;
            }
            EntityFallingBlock falling = new EntityFallingBlock(world, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, fallingState);
            falling.field_145812_b = 1;
            if (index == size - 1) {
                BlockPointedDripstone.configureFallingDamage(falling, Math.max(1, size));
            }
            world.func_72838_d((Entity)falling);
        }
        for (BlockPos pos : positions) {
            world.func_175685_c(pos, (Block)this, false);
        }
    }

    private static void configureFallingDamage(EntityFallingBlock falling, int size) {
        NBTTagCompound data = falling.func_189511_e(new NBTTagCompound());
        data.func_74757_a("HurtEntities", true);
        data.func_74776_a("FallHurtAmount", (float)Math.max(6, size));
        data.func_74768_a("FallHurtMax", 40);
        falling.func_70020_e(data);
    }

    public void func_176502_a_(World world, BlockPos pos, IBlockState fallingState, IBlockState hitState) {
        EnumFacing direction = (EnumFacing)fallingState.func_177229_b((IProperty)VERTICAL_DIRECTION);
        if (this.isValidPlacement((IBlockAccess)world, pos, direction)) {
            return;
        }
        world.func_175698_g(pos);
        if (!world.func_82736_K().func_82766_b("doEntityDrops")) {
            return;
        }
        ItemStack drop = new ItemStack(Item.func_150898_a((Block)this), 1, this.func_180651_a(fallingState));
        if (!drop.func_190926_b()) {
            EntityItem entityItem = new EntityItem(world, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, drop);
            entityItem.func_174869_p();
            world.func_72838_d((Entity)entityItem);
        }
        world.func_184133_a(null, pos, FFDSounds.POINTED_DRIPSTONE_LAND, SoundCategory.BLOCKS, 2.0f, 1.0f);
    }

    public void func_180645_a(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || !BlockPointedDripstone.isStalactiteStart(state, (IBlockAccess)world, pos)) {
            return;
        }
        float transferRoll = random.nextFloat();
        this.maybeScheduleFluidTransfer(world, pos, state, transferRoll);
        if (random.nextFloat() < FFDConfig.dripstoneGrowthChance) {
            this.growStalactiteOrStalagmite(world, pos, state, random);
        }
    }

    private void maybeScheduleFluidTransfer(World world, BlockPos start, IBlockState state, float roll) {
        float chance;
        BlockPos source = start.func_177981_b(2);
        if (world.func_180495_p(source).func_177230_c() == FFDBlocks.MUD && !world.field_73011_w.func_177500_n()) {
            BlockPos tip;
            if (roll < FFDConfig.dripstoneWaterTransferChance && (tip = this.findTip(world, start, EnumFacing.DOWN, 11, false)) != null && world.func_180501_a(source, Blocks.field_150435_aG.func_176223_P(), 3)) {
                this.spawnDripParticle(world, tip, FluidKind.WATER);
                world.func_175718_b(2001, source, Block.func_176210_f((IBlockState)Blocks.field_150435_aG.func_176223_P()));
            }
            return;
        }
        if (!FFDConfig.modernCauldronFeatures) {
            return;
        }
        FluidKind fluid = this.getFluidAboveStalactite(world, start);
        float f = fluid == FluidKind.WATER ? FFDConfig.dripstoneWaterTransferChance : (chance = fluid == FluidKind.LAVA ? FFDConfig.dripstoneLavaTransferChance : 0.0f);
        if (roll >= chance) {
            return;
        }
        BlockPos tip = this.findTip(world, start, (EnumFacing)state.func_177229_b((IProperty)VERTICAL_DIRECTION), 11, false);
        if (tip == null) {
            return;
        }
        BlockPos cauldron = this.findFillableCauldronBelow(world, tip, fluid);
        if (cauldron == null) {
            return;
        }
        this.spawnDripParticle(world, tip, fluid);
        world.func_175684_a(tip, (Block)this, 50 + tip.func_177956_o() - cauldron.func_177956_o());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void fillCauldronFromTip(World world, BlockPos tip) {
        if (!FFDConfig.modernCauldronFeatures || WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, tip)) {
            return;
        }
        FluidKind fluid = this.getFluidAboveStalactite(world, tip);
        if (fluid == FluidKind.NONE) {
            return;
        }
        BlockPos cauldron = this.findFillableCauldronBelow(world, tip, fluid);
        if (cauldron == null) {
            return;
        }
        IBlockState state = world.func_180495_p(cauldron);
        if (state.func_177230_c() == Blocks.field_150383_bp) {
            int level = (Integer)state.func_177229_b((IProperty)BlockCauldron.field_176591_a);
            if (fluid == FluidKind.WATER && level < 3) {
                world.func_180501_a(cauldron, state.func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)Integer.valueOf(level + 1)), 3);
            } else {
                if (fluid != FluidKind.LAVA || level != 0) return;
                world.func_180501_a(cauldron, FFDBlocks.LAVA_CAULDRON.func_176223_P(), 3);
            }
        } else {
            if (!(state.func_177230_c() instanceof BlockFutureCauldron)) return;
            if (!((BlockFutureCauldron)state.func_177230_c()).receiveDrip(world, cauldron, state, fluid == FluidKind.WATER)) {
                return;
            }
        }
        world.func_175666_e(cauldron, world.func_180495_p(cauldron).func_177230_c());
        world.func_184133_a(null, cauldron, fluid == FluidKind.WATER ? FFDSounds.POINTED_DRIPSTONE_DRIP_WATER_CAULDRON : FFDSounds.POINTED_DRIPSTONE_DRIP_LAVA_CAULDRON, SoundCategory.BLOCKS, 2.0f, 1.0f);
    }

    @Nullable
    private BlockPos findFillableCauldronBelow(World world, BlockPos tip, FluidKind fluid) {
        for (int distance = 1; distance < 11; ++distance) {
            BlockPos current = tip.func_177979_c(distance);
            IBlockState state = world.func_180495_p(current);
            if (state.func_177230_c() == Blocks.field_150383_bp) {
                int level = (Integer)state.func_177229_b((IProperty)BlockCauldron.field_176591_a);
                if (fluid == FluidKind.WATER && level < 3 || fluid == FluidKind.LAVA && level == 0) {
                    return current;
                }
                return null;
            }
            if (state.func_177230_c() instanceof BlockFutureCauldron) {
                return ((BlockFutureCauldron)state.func_177230_c()).canReceiveDrip(state, fluid == FluidKind.WATER) ? current : null;
            }
            if (BlockPointedDripstone.canDripThrough((IBlockAccess)world, current, state)) continue;
            return null;
        }
        return null;
    }

    private static boolean canDripThrough(IBlockAccess world, BlockPos pos, IBlockState state) {
        if (state.func_185904_a() == Material.field_151579_a) {
            return true;
        }
        if (state.func_185904_a().func_76224_d()) {
            return false;
        }
        AxisAlignedBB collision = state.func_185890_d(world, pos);
        return collision == null || !collision.func_72326_a(DRIP_CLEARANCE);
    }

    private FluidKind getFluidAboveStalactite(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (!BlockPointedDripstone.isPointedWithDirection(state, EnumFacing.DOWN)) {
            return FluidKind.NONE;
        }
        BlockPos cursor = pos;
        for (int distance = 0; distance < 11; ++distance) {
            BlockPos above = cursor.func_177984_a();
            if (!BlockPointedDripstone.isPointedWithDirection(world.func_180495_p(above), EnumFacing.DOWN)) {
                IBlockState fluidState = world.func_180495_p(above.func_177984_a());
                if (fluidState.func_177230_c() == Blocks.field_150355_j || fluidState.func_177230_c() == Blocks.field_150358_i) {
                    return FluidKind.WATER;
                }
                if (fluidState.func_177230_c() == Blocks.field_150353_l || fluidState.func_177230_c() == Blocks.field_150356_k) {
                    return FluidKind.LAVA;
                }
                return FluidKind.NONE;
            }
            cursor = above;
        }
        return FluidKind.NONE;
    }

    private boolean canGrow(World world, BlockPos start) {
        if (!FFDModernStoneProvider.get().isDripstoneBlock(world.func_180495_p(start.func_177984_a()))) {
            return false;
        }
        IBlockState source = world.func_180495_p(start.func_177981_b(2));
        return (source.func_177230_c() == Blocks.field_150355_j || source.func_177230_c() == Blocks.field_150358_i) && source.func_177230_c().func_176201_c(source) == 0;
    }

    private void growStalactiteOrStalagmite(World world, BlockPos start, IBlockState startState, Random random) {
        if (!this.canGrow(world, start)) {
            return;
        }
        BlockPos tip = this.findTip(world, start, (EnumFacing)startState.func_177229_b((IProperty)VERTICAL_DIRECTION), 7, false);
        if (tip == null) {
            return;
        }
        IBlockState tipState = world.func_180495_p(tip);
        if (!BlockPointedDripstone.isFreeHangingStalactite(tipState) || !this.canTipGrow(world, tip, EnumFacing.DOWN)) {
            return;
        }
        if (random.nextBoolean()) {
            this.grow(world, tip, EnumFacing.DOWN);
        } else {
            this.growStalagmiteBelow(world, tip);
        }
    }

    @Nullable
    private BlockPos findTip(World world, BlockPos start, EnumFacing direction, int maxLength, boolean includeMerged) {
        BlockPos cursor = start;
        for (int step = 0; step < maxLength; ++step) {
            Thickness thickness;
            IBlockState state = world.func_180495_p(cursor);
            Thickness thickness2 = thickness = state.func_177230_c() == this ? (Thickness)((Object)state.func_177229_b(THICKNESS)) : null;
            if (thickness == Thickness.TIP || includeMerged && thickness == Thickness.TIP_MERGE) {
                return cursor;
            }
            BlockPos next = cursor.func_177972_a(direction);
            if (!BlockPointedDripstone.isPointedWithDirection(world.func_180495_p(next), direction)) {
                return null;
            }
            cursor = next;
        }
        return null;
    }

    private boolean canTipGrow(World world, BlockPos tip, EnumFacing direction) {
        IBlockState target = world.func_180495_p(tip.func_177972_a(direction));
        return target.func_185904_a() == Material.field_151579_a || this.isUnmergedTipWithDirection(target, direction.func_176734_d());
    }

    private void grow(World world, BlockPos from, EnumFacing direction) {
        BlockPos target = from.func_177972_a(direction);
        IBlockState existing = world.func_180495_p(target);
        if (this.isUnmergedTipWithDirection(existing, direction.func_176734_d())) {
            world.func_180501_a(from, world.func_180495_p(from).func_177226_a(THICKNESS, (Comparable)((Object)Thickness.TIP_MERGE)), 2);
            world.func_180501_a(target, existing.func_177226_a(THICKNESS, (Comparable)((Object)Thickness.TIP_MERGE)), 2);
        } else if (existing.func_185904_a() == Material.field_151579_a) {
            world.func_180501_a(target, this.func_176223_P().func_177226_a((IProperty)VERTICAL_DIRECTION, (Comparable)direction).func_177226_a(THICKNESS, (Comparable)((Object)Thickness.TIP)), 3);
            this.refreshState(world, from);
        }
    }

    private void growStalagmiteBelow(World world, BlockPos stalactiteTip) {
        for (int distance = 1; distance <= 10; ++distance) {
            BlockPos current = stalactiteTip.func_177979_c(distance);
            IBlockState state = world.func_180495_p(current);
            if (state.func_185904_a().func_76224_d()) {
                return;
            }
            if (this.isUnmergedTipWithDirection(state, EnumFacing.UP) && this.canTipGrow(world, current, EnumFacing.UP)) {
                this.grow(world, current, EnumFacing.UP);
                return;
            }
            if (state.func_185904_a() == Material.field_151579_a && this.isValidPlacement((IBlockAccess)world, current, EnumFacing.UP) && world.func_180495_p(current.func_177977_b()).func_185904_a() != Material.field_151586_h) {
                world.func_180501_a(current, this.func_176223_P().func_177226_a((IProperty)VERTICAL_DIRECTION, (Comparable)EnumFacing.UP).func_177226_a(THICKNESS, (Comparable)((Object)Thickness.TIP)), 3);
                return;
            }
            if (BlockPointedDripstone.canDripThrough((IBlockAccess)world, current, state)) continue;
            return;
        }
    }

    private boolean isUnmergedTipWithDirection(IBlockState state, EnumFacing direction) {
        return BlockPointedDripstone.isPointedWithDirection(state, direction) && state.func_177229_b(THICKNESS) == Thickness.TIP;
    }

    private static boolean isStalactiteStart(IBlockState state, IBlockAccess world, BlockPos pos) {
        return BlockPointedDripstone.isPointedWithDirection(state, EnumFacing.DOWN) && !BlockPointedDripstone.isPointedWithDirection(world.func_180495_p(pos.func_177984_a()), EnumFacing.DOWN);
    }

    public static boolean isFreeHangingStalactite(IBlockState state) {
        return BlockPointedDripstone.isPointedWithDirection(state, EnumFacing.DOWN) && state.func_177229_b(THICKNESS) == Thickness.TIP;
    }

    public static boolean isPointedWithDirection(IBlockState state, EnumFacing direction) {
        return state.func_177230_c() instanceof BlockPointedDripstone && state.func_177229_b((IProperty)VERTICAL_DIRECTION) == direction;
    }

    private void spawnDripParticle(World world, BlockPos tip, FluidKind fluid) {
        if (!(world instanceof WorldServer) || WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, tip)) {
            return;
        }
        IBlockState state = world.func_180495_p(tip);
        Vec3d offset = this.func_190949_e(state, (IBlockAccess)world, tip);
        FFDNetwork.sendDripstoneParticle((WorldServer)world, (double)tip.func_177958_n() + 0.5 + offset.field_72450_a, (double)tip.func_177956_o() + 0.25, (double)tip.func_177952_p() + 0.5 + offset.field_72449_c, fluid == FluidKind.LAVA);
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!BlockPointedDripstone.isFreeHangingStalactite(state) || WaterloggedBlockApi.isWaterlogged((IBlockAccess)world, pos)) {
            return;
        }
        float roll = random.nextFloat();
        if (roll > 0.12f) {
            return;
        }
        FluidKind fluid = this.getFluidAboveStalactite(world, pos);
        if (fluid != FluidKind.NONE) {
            Vec3d offset = this.func_190949_e(state, (IBlockAccess)world, pos);
            FarmerFutureDelight.proxy.spawnDripstoneParticle(world, (double)pos.func_177958_n() + 0.5 + offset.field_72450_a, (double)pos.func_177956_o() + 0.25, (double)pos.func_177952_p() + 0.5 + offset.field_72449_c, fluid == FluidKind.LAVA);
        }
    }

    public void func_180658_a(World world, BlockPos pos, Entity entity, float fallDistance) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this && state.func_177229_b((IProperty)VERTICAL_DIRECTION) == EnumFacing.UP && state.func_177229_b(THICKNESS) == Thickness.TIP) {
            entity.func_180430_e(fallDistance + 2.5f, 2.0f);
        } else {
            super.func_180658_a(world, pos, entity, fallDistance);
        }
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        AxisAlignedBB shape;
        switch ((Thickness)((Object)state.func_177229_b(THICKNESS))) {
            case TIP_MERGE: {
                shape = TIP_MERGE_SHAPE;
                break;
            }
            case TIP: {
                shape = state.func_177229_b((IProperty)VERTICAL_DIRECTION) == EnumFacing.DOWN ? TIP_DOWN_SHAPE : TIP_UP_SHAPE;
                break;
            }
            case FRUSTUM: {
                shape = FRUSTUM_SHAPE;
                break;
            }
            case MIDDLE: {
                shape = MIDDLE_SHAPE;
                break;
            }
            default: {
                shape = BASE_SHAPE;
            }
        }
        Vec3d offset = this.func_190949_e(state, source, pos);
        return shape.func_72317_d(offset.field_72450_a, 0.0, offset.field_72449_c);
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }

    public Vec3d func_190949_e(IBlockState state, IBlockAccess world, BlockPos pos) {
        long seed = MathHelper.func_180187_c((int)pos.func_177958_n(), (int)0, (int)pos.func_177952_p());
        double x = BlockPointedDripstone.clamp(((double)(seed & 0xFL) / 15.0 - 0.5) * 0.5, -MAX_HORIZONTAL_OFFSET, MAX_HORIZONTAL_OFFSET);
        double z = BlockPointedDripstone.clamp(((double)(seed >> 8 & 0xFL) / 15.0 - 0.5) * 0.5, -MAX_HORIZONTAL_OFFSET, MAX_HORIZONTAL_OFFSET);
        return new Vec3d(x, 0.0, z);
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

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)this);
    }

    private static AxisAlignedBB column(double width, double minY, double maxY) {
        double inset = (16.0 - width) / 32.0;
        return new AxisAlignedBB(inset, minY / 16.0, inset, 1.0 - inset, maxY / 16.0, 1.0 - inset);
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private static enum FluidKind {
        NONE,
        WATER,
        LAVA;

    }

    public static enum Thickness implements IStringSerializable
    {
        TIP_MERGE,
        TIP,
        FRUSTUM,
        MIDDLE,
        BASE;


        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}

