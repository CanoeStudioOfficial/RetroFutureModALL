/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDBubbleColumnEvents;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockBubbleColumn
extends Block
implements IWaterloggableBlock {
    public static final PropertyBool DRAG = PropertyBool.func_177716_a((String)"drag");

    public BlockBubbleColumn() {
        super(Material.field_151586_h);
        this.setRegistryName("farmers_future_delight", "bubble_column");
        this.func_149663_c("farmers_future_delight.bubble_column");
        this.func_149711_c(100.0f);
        this.func_149752_b(500.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DRAG, (Comparable)Boolean.valueOf(true)));
    }

    public int func_149717_k(IBlockState state) {
        return Blocks.field_150355_j.func_176223_P().func_185891_c();
    }

    public int getLightOpacity(IBlockState state, IBlockAccess world, BlockPos pos) {
        return Blocks.field_150355_j.func_176223_P().getLightOpacity(world, pos);
    }

    @SideOnly(value=Side.CLIENT)
    public int func_185484_c(IBlockState state, IBlockAccess world, BlockPos pos) {
        return Blocks.field_150355_j.func_176223_P().func_185889_a(world, pos);
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{DRAG}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public int func_176201_c(IBlockState state) {
        return (Boolean)state.func_177229_b((IProperty)DRAG) != false ? 1 : 0;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DRAG, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return waterlogged ? state : Blocks.field_150350_a.func_176223_P();
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (!world.field_72995_K) {
            world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
        }
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (!world.field_72995_K) {
            world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        BlockBubbleColumn.refreshColumn(world, pos);
    }

    public int func_149738_a(World world) {
        return 5;
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        boolean drag = (Boolean)state.func_177229_b((IProperty)DRAG);
        boolean surface = BlockBubbleColumn.isOpenAbove(world, pos);
        if (entity instanceof EntityBoat && surface) {
            FFDBubbleColumnEvents.touchBoat((EntityBoat)entity, drag);
            return;
        }
        if (surface) {
            double d = entity.field_70181_x = drag ? Math.max(-0.9, entity.field_70181_x - 0.03) : Math.min(1.8, entity.field_70181_x + 0.1);
            if (world.field_72995_K) {
                BlockBubbleColumn.spawnSurfaceParticles(world, pos);
            }
        } else {
            entity.field_70181_x = drag ? Math.max(-0.3, entity.field_70181_x - 0.03) : Math.min(0.7, entity.field_70181_x + 0.06);
            entity.field_70143_R = 0.0f;
        }
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        double x = pos.func_177958_n();
        double y = pos.func_177956_o();
        double z = pos.func_177952_p();
        if (((Boolean)state.func_177229_b((IProperty)DRAG)).booleanValue()) {
            FarmerFutureDelight.proxy.spawnBubbleColumnParticle(world, x + 0.5, y + 0.8, z, 0.0, 0.0, 0.0, true);
            if (random.nextInt(200) == 0) {
                world.func_184134_a(x, y, z, FFDSounds.BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, SoundCategory.BLOCKS, 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
            }
        } else {
            FarmerFutureDelight.proxy.spawnBubbleColumnParticle(world, x + 0.5, y, z + 0.5, 0.0, 0.04, 0.0, false);
            FarmerFutureDelight.proxy.spawnBubbleColumnParticle(world, x + (double)random.nextFloat(), y + (double)random.nextFloat(), z + (double)random.nextFloat(), 0.0, 0.04, 0.0, false);
            if (random.nextInt(200) == 0) {
                world.func_184134_a(x, y, z, FFDSounds.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundCategory.BLOCKS, 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
            }
        }
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return field_185506_k;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public boolean func_176209_a(IBlockState state, boolean hitIfLiquid) {
        return hitIfLiquid;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public EnumBlockRenderType func_149645_b(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.TRANSLUCENT;
    }

    public int func_149745_a(Random random) {
        return 0;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public static void refreshFromChange(World world, BlockPos pos) {
        if (world == null || world.field_72995_K || !FFDItems.isBlockRegistered(FFDBlocks.BUBBLE_COLUMN)) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        if (BlockBubbleColumn.isActivator(state)) {
            BlockBubbleColumn.refreshColumn(world, pos.func_177984_a());
        } else {
            BlockBubbleColumn.refreshColumn(world, pos);
            BlockBubbleColumn.refreshColumn(world, pos.func_177984_a());
        }
    }

    public static void refreshColumn(World world, BlockPos start) {
        if (world == null || world.field_72995_K || !FFDItems.isBlockRegistered(FFDBlocks.BUBBLE_COLUMN) || !world.func_175667_e(start)) {
            return;
        }
        Boolean drag = BlockBubbleColumn.directionFromBelow(world.func_180495_p(start.func_177977_b()));
        BlockPos.MutableBlockPos current = new BlockPos.MutableBlockPos(start);
        for (int checked = 0; checked < 1024 && world.func_175667_e((BlockPos)current); ++checked) {
            IBlockState state = world.func_180495_p((BlockPos)current);
            if (drag == null) {
                if (state.func_177230_c() != FFDBlocks.BUBBLE_COLUMN) break;
                world.func_180501_a((BlockPos)current, Blocks.field_150355_j.func_176223_P(), 2);
                current.func_185336_p(current.func_177956_o() + 1);
                continue;
            }
            if (state.func_177230_c() == FFDBlocks.BUBBLE_COLUMN) {
                if (state.func_177229_b((IProperty)DRAG) != drag) {
                    world.func_180501_a((BlockPos)current, state.func_177226_a((IProperty)DRAG, (Comparable)drag), 2);
                }
            } else {
                if (!BlockBubbleColumn.isVanillaWaterSource(state)) break;
                world.func_180501_a((BlockPos)current, FFDBlocks.BUBBLE_COLUMN.func_176223_P().func_177226_a((IProperty)DRAG, (Comparable)drag), 2);
            }
            current.func_185336_p(current.func_177956_o() + 1);
        }
    }

    private static Boolean directionFromBelow(IBlockState state) {
        if (state.func_177230_c() == FFDBlocks.BUBBLE_COLUMN) {
            return (Boolean)state.func_177229_b((IProperty)DRAG);
        }
        if (state.func_177230_c() == Blocks.field_150425_aM) {
            return Boolean.FALSE;
        }
        if (state.func_177230_c() == Blocks.field_189877_df) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static boolean isActivator(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150425_aM || state.func_177230_c() == Blocks.field_189877_df;
    }

    private static boolean isVanillaWaterSource(IBlockState state) {
        Block block = state.func_177230_c();
        return (block == Blocks.field_150355_j || block == Blocks.field_150358_i) && state.func_177227_a().contains(BlockLiquid.field_176367_b) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    private static boolean isOpenAbove(World world, BlockPos pos) {
        BlockPos abovePos = pos.func_177984_a();
        IBlockState above = world.func_180495_p(abovePos);
        return above.func_185890_d((IBlockAccess)world, abovePos) == field_185506_k && !above.func_185904_a().func_76224_d() && !WaterloggedBlockApi.containsWater(above);
    }

    private static void spawnSurfaceParticles(World world, BlockPos pos) {
        for (int i = 0; i < 2; ++i) {
            world.func_175688_a(EnumParticleTypes.WATER_SPLASH, (double)((float)pos.func_177958_n() + world.field_73012_v.nextFloat()), (double)pos.func_177956_o() + 1.0, (double)((float)pos.func_177952_p() + world.field_73012_v.nextFloat()), 0.0, 0.01, 0.0, new int[0]);
            world.func_175688_a(EnumParticleTypes.WATER_BUBBLE, (double)((float)pos.func_177958_n() + world.field_73012_v.nextFloat()), (double)pos.func_177956_o() + 1.0, (double)((float)pos.func_177952_p() + world.field_73012_v.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
        }
    }
}

