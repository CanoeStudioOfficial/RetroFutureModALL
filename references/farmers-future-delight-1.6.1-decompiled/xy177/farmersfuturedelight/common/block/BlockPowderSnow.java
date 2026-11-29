/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.particle.ParticleManager
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.block;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.particle.ParticlePowderSnow;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.FFDPowderSnowEvents;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockPowderSnow
extends Block {
    private static final AxisAlignedBB FALLING_COLLISION = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.9, 1.0);

    public BlockPowderSnow() {
        super(Material.field_151597_y, MapColor.field_151666_j);
        this.setRegistryName("farmers_future_delight", "powder_snow");
        this.func_149663_c("farmers_future_delight.powder_snow");
        this.func_149711_c(0.25f);
        this.func_149672_a(FFDSounds.POWDER_SNOW);
        this.func_149713_g(0);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
    }

    public boolean func_176200_f(IBlockAccess world, BlockPos pos) {
        return false;
    }

    public void func_149666_a(CreativeTabs tab, NonNullList<ItemStack> items) {
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> boxes, @Nullable Entity entity, boolean actualState) {
        if (entity == null) {
            return;
        }
        if (entity instanceof EntityFallingBlock) {
            BlockPowderSnow.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)field_185505_j);
            return;
        }
        if (entity.field_70143_R > 2.5f) {
            BlockPowderSnow.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)FALLING_COLLISION);
            return;
        }
        if (BlockPowderSnow.canEntityWalkOnPowderSnow(entity) && !entity.func_70093_af() && entity.func_174813_aQ().field_72338_b >= (double)pos.func_177956_o() + 0.999) {
            BlockPowderSnow.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, boxes, (AxisAlignedBB)field_185505_j);
        }
    }

    public static boolean canEntityWalkOnPowderSnow(Entity entity) {
        if (FFDPowderSnowEvents.isWalkableMob(entity)) {
            return true;
        }
        return entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_184582_a(EntityEquipmentSlot.FEET).func_77973_b() == Items.field_151021_T || entity instanceof EntityLivingBase && FFDPowderSnowEvents.isWalkableBoots(((EntityLivingBase)entity).func_184582_a(EntityEquipmentSlot.FEET));
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!(entity instanceof EntityLivingBase)) {
            entity.field_70143_R = 0.0f;
            entity.field_70159_w *= 0.9;
            entity.field_70181_x *= 1.5;
            entity.field_70179_y *= 0.9;
            if (world.field_72995_K && (entity.field_70169_q != entity.field_70165_t || entity.field_70166_s != entity.field_70161_v) && world.field_73012_v.nextBoolean()) {
                world.func_175688_a(EnumParticleTypes.SNOW_SHOVEL, entity.field_70165_t, (double)pos.func_177956_o() + 1.0, entity.field_70161_v, (double)((world.field_73012_v.nextFloat() * 2.0f - 1.0f) / 12.0f), 0.05, (double)((world.field_73012_v.nextFloat() * 2.0f - 1.0f) / 12.0f), new int[0]);
            }
        }
        if (!world.field_72995_K && entity.func_70027_ad()) {
            if (entity instanceof EntityPlayer || world.func_82736_K().func_82766_b("mobGriefing")) {
                BlockPowderSnow.destroyPowderSnow(world, pos);
            }
            entity.func_70066_B();
        }
    }

    public static boolean destroyPowderSnow(World world, BlockPos pos) {
        return BlockPowderSnow.destroyPowderSnow(world, pos, FFDBlocks.POWDER_SNOW);
    }

    public static boolean destroyPowderSnow(World world, BlockPos pos, Block expectedBlock) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != expectedBlock || !world.func_175698_g(pos)) {
            return false;
        }
        if (!world.field_72995_K) {
            world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
        }
        return true;
    }

    public void func_176199_a(World world, BlockPos pos, Entity entity) {
        if (!world.field_72995_K && entity instanceof EntityPlayerMP && !entity.func_70093_af() && BlockPowderSnow.canEntityWalkOnPowderSnow(entity) && entity.func_174813_aQ().field_72338_b >= (double)pos.func_177956_o() + 0.999) {
            FFDAdvancements.WALK_ON_POWDER_SNOW_WITH_LEATHER_BOOTS.trigger((EntityPlayerMP)entity);
        }
        super.func_176199_a(world, pos, entity);
    }

    public void func_180658_a(World world, BlockPos pos, Entity entity, float fallDistance) {
        if (fallDistance >= 4.0f && entity instanceof EntityLivingBase) {
            entity.func_184185_a(fallDistance < 7.0f ? SoundEvents.field_187545_bE : SoundEvents.field_187655_bw, 1.0f, 1.0f);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150350_a);
    }

    public int func_149745_a(Random random) {
        return 0;
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.POWDER_SNOW_BUCKET);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean addDestroyEffects(World world, BlockPos pos, ParticleManager manager) {
        ParticlePowderSnow.addDestroyEffects(world, pos, this.func_176223_P(), manager);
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

    @SideOnly(value=Side.CLIENT)
    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return world.func_180495_p(pos.func_177972_a(side)).func_177230_c() != this && super.func_176225_a(state, world, pos, side);
    }

    public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
        return false;
    }

    public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
        return true;
    }

    @Nullable
    public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity) {
        return entity != null && BlockPowderSnow.canEntityWalkOnPowderSnow((Entity)entity) && !entity.func_70093_af() ? PathNodeType.BLOCKED : null;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

