/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.items.ItemHandlerHelper;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public class BlockSweetBerryBush
extends BlockBush
implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.func_177719_a((String)"age", (int)0, (int)3);
    private static final AxisAlignedBB AGE_0_BOX = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.5, 0.8125);
    private static final AxisAlignedBB GROWING_BOX = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375);
    private static final DamageSource SWEET_BERRY_DAMAGE = new DamageSource("sweetBerryBush");

    public BlockSweetBerryBush() {
        this.setRegistryName("farmers_future_delight", "sweet_berry_bush");
        this.func_149663_c("farmers_future_delight.sweet_berry_bush");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(FFDSounds.SWEET_BERRY_BUSH);
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(0)));
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{AGE});
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)AGE);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(Math.min(meta, 3)));
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
        int age = (Integer)state.func_177229_b((IProperty)AGE);
        if (!world.field_72995_K && FFDItems.isSweetBerryEnabled() && age < 3 && world.func_175671_l(pos.func_177984_a()) >= 9 && ForgeHooks.onCropsGrowPre((World)world, (BlockPos)pos, (IBlockState)state, (rand.nextInt(FFDConfig.sweetBerryGrowthRoll) == 0 ? 1 : 0) != 0) && world.func_180495_p(pos) == state && world.func_180501_a(pos, state.func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(age + 1)), 2)) {
            ForgeHooks.onCropsGrowPost((World)world, (BlockPos)pos, (IBlockState)state, (IBlockState)world.func_180495_p(pos));
        }
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        int age = (Integer)state.func_177229_b((IProperty)AGE);
        if (age < 2) {
            return false;
        }
        ItemStack held = player.func_184586_b(hand);
        if (age < 3 && held.func_77973_b() == Items.field_151100_aR && held.func_77960_j() == 15) {
            return false;
        }
        if (!world.field_72995_K) {
            int count = 1 + world.field_73012_v.nextInt(2) + (age == 3 ? 1 : 0);
            ItemStack berries = FFDItems.effectiveStack(FFDItems.SWEET_BERRIES, count);
            if (FFDConfig.berryHarvestToInventory) {
                ItemHandlerHelper.giveItemToPlayer((EntityPlayer)player, (ItemStack)berries);
            } else {
                BlockSweetBerryBush.func_180635_a((World)world, (BlockPos)pos, (ItemStack)berries);
            }
            world.func_180501_a(pos, state.func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(1)), 2);
            world.func_184133_a(null, pos, FFDSounds.SWEET_BERRY_BUSH_PICK_BERRIES, SoundCategory.BLOCKS, 1.0f, 0.8f + world.field_73012_v.nextFloat() * 0.4f);
        }
        return true;
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!(entity instanceof EntityLivingBase) || BlockSweetBerryBush.isImmuneToBush(entity)) {
            return;
        }
        FFDGameplayHooks.markSweetBerrySlowdown(entity);
        if (!world.field_72995_K && (Integer)state.func_177229_b((IProperty)AGE) != 0 && (Math.abs(entity.field_70165_t - entity.field_70169_q) >= (double)0.003f || Math.abs(entity.field_70161_v - entity.field_70166_s) >= (double)0.003f)) {
            entity.func_70097_a(SWEET_BERRY_DAMAGE, 1.0f);
        }
    }

    public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity) {
        return entity != null && BlockSweetBerryBush.isImmuneToBush((Entity)entity) ? PathNodeType.OPEN : PathNodeType.DAMAGE_OTHER;
    }

    private static boolean isImmuneToBush(Entity entity) {
        if (entity instanceof EntityBee) {
            return true;
        }
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        return id != null && ("bee".equals(id.func_110623_a()) || "fox".equals(id.func_110623_a()));
    }

    protected boolean func_185514_i(IBlockState state) {
        return super.func_185514_i(state) || state.func_177230_c() == Blocks.field_150391_bh || FFDLushCaveBlockProvider.get().isMossBlock(state) || FFDLushCaveBlockProvider.get().isRootedDirt(state);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        switch ((Integer)state.func_177229_b((IProperty)AGE)) {
            case 1: 
            case 2: {
                return GROWING_BOX;
            }
            case 3: {
                return field_185505_j;
            }
        }
        return AGE_0_BOX;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player) {
        return FFDItems.effectiveStack(FFDItems.SWEET_BERRIES);
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        int age = (Integer)state.func_177229_b((IProperty)AGE);
        if (age >= 2) {
            Random random = world instanceof World ? ((World)world).field_73012_v : RANDOM;
            int count = (age == 3 ? 2 : 1) + random.nextInt(2);
            if (fortune > 0) {
                count += random.nextInt(fortune + 1);
            }
            drops.add((Object)FFDItems.effectiveStack(FFDItems.SWEET_BERRIES, count));
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return (Integer)state.func_177229_b((IProperty)AGE) < 3;
    }

    public boolean func_180670_a(World world, Random rand, BlockPos pos, IBlockState state) {
        return true;
    }

    public void func_176474_b(World world, Random rand, BlockPos pos, IBlockState state) {
        int age = Math.min(3, (Integer)state.func_177229_b((IProperty)AGE) + 1);
        world.func_180501_a(pos, state.func_177226_a((IProperty)AGE, (Comparable)Integer.valueOf(age)), 2);
    }
}

