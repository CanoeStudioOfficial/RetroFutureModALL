/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockSand
 *  net.minecraft.block.BlockSand$EnumType
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.EntityBat
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fml.common.registry.EntityEntry
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSand;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.registry.EntityEntry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockTurtleEgg
extends Block {
    public static final PropertyInteger HATCH = PropertyInteger.func_177719_a((String)"hatch", (int)0, (int)2);
    public static final PropertyInteger EGGS = PropertyInteger.func_177719_a((String)"eggs", (int)1, (int)4);
    private static final long NIGHT_HATCH_START = 21062L;
    private static final long NIGHT_HATCH_END = 21905L;
    private static final AxisAlignedBB SINGLE_EGG_AABB = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.75, 0.4375, 0.75);
    private static final AxisAlignedBB MULTIPLE_EGGS_AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.4375, 0.9375);

    public BlockTurtleEgg() {
        super(Material.field_151594_q);
        this.setRegistryName("farmers_future_delight", "turtle_egg");
        this.func_149663_c("farmers_future_delight.turtle_egg");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)HATCH, (Comparable)Integer.valueOf(0)).func_177226_a((IProperty)EGGS, (Comparable)Integer.valueOf(1)));
    }

    public void func_176199_a(World world, BlockPos pos, Entity entity) {
        if (!entity.func_70093_af()) {
            this.tryDestroyEgg(world, pos, world.func_180495_p(pos), entity, 100);
        }
        super.func_176199_a(world, pos, entity);
    }

    public void func_180658_a(World world, BlockPos pos, Entity entity, float fallDistance) {
        if (!(entity instanceof EntityZombie)) {
            this.tryDestroyEgg(world, pos, world.func_180495_p(pos), entity, 3);
        }
        super.func_180658_a(world, pos, entity, fallDistance);
    }

    private void tryDestroyEgg(World world, BlockPos pos, IBlockState state, Entity entity, int chance) {
        if (world.field_72995_K || state.func_177230_c() != this || world.field_73012_v.nextInt(chance) != 0 || !this.canDestroyEgg(world, pos, entity)) {
            return;
        }
        this.decreaseEggs(world, pos, state);
    }

    private boolean canDestroyEgg(World world, BlockPos pos, Entity entity) {
        if (FFDConfig.isTurtleEntity(entity) || entity instanceof EntityTurtle || entity instanceof EntityBat) {
            return false;
        }
        if (entity instanceof EntityPlayer) {
            return !world.func_73046_m().func_175579_a(world, pos, (EntityPlayer)entity);
        }
        return entity instanceof EntityLivingBase && ForgeEventFactory.getMobGriefingEvent((World)world, (Entity)entity);
    }

    public void decreaseEggs(World world, BlockPos pos, IBlockState state) {
        world.func_184133_a(null, pos, FFDSounds.TURTLE_EGG_BREAK, SoundCategory.BLOCKS, 0.7f, 0.9f + world.field_73012_v.nextFloat() * 0.2f);
        world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
        int eggs = (Integer)state.func_177229_b((IProperty)EGGS);
        if (eggs <= 1) {
            world.func_175698_g(pos);
        } else {
            world.func_180501_a(pos, state.func_177226_a((IProperty)EGGS, (Comparable)Integer.valueOf(eggs - 1)), 2);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!(FFDItems.isTurtleEnabled() && BlockTurtleEgg.isOnSand((IBlockAccess)world, pos) && BlockTurtleEgg.shouldUpdateHatchLevel(world, random))) {
            return;
        }
        int hatch = (Integer)state.func_177229_b((IProperty)HATCH);
        if (hatch < 2) {
            world.func_184133_a(null, pos, FFDSounds.TURTLE_EGG_CRACK, SoundCategory.BLOCKS, 0.7f, 0.9f + random.nextFloat() * 0.2f);
            world.func_180501_a(pos, state.func_177226_a((IProperty)HATCH, (Comparable)Integer.valueOf(hatch + 1)), 2);
            return;
        }
        world.func_184133_a(null, pos, FFDSounds.TURTLE_EGG_HATCH, SoundCategory.BLOCKS, 0.7f, 0.9f + random.nextFloat() * 0.2f);
        int eggs = (Integer)state.func_177229_b((IProperty)EGGS);
        world.func_175698_g(pos);
        for (int index = 0; index < eggs; ++index) {
            world.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)state));
            Entity turtle = BlockTurtleEgg.createTurtle(world);
            if (turtle == null) continue;
            if (turtle instanceof EntityAgeable) {
                ((EntityAgeable)turtle).func_70873_a(-24000);
            }
            if (turtle instanceof EntityTurtle) {
                ((EntityTurtle)turtle).setHomePos(pos);
            }
            turtle.func_70012_b((double)pos.func_177958_n() + 0.3 + (double)index * 0.2, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.3, 0.0f, 0.0f);
            world.func_72838_d(turtle);
        }
    }

    @Nullable
    private static Entity createTurtle(World world) {
        if (FFDEntities.isLocalTurtleEnabled()) {
            return new EntityTurtle(world);
        }
        EntityEntry external = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.TURTLE, "turtle");
        return external == null ? null : external.newInstance(world);
    }

    private static boolean shouldUpdateHatchLevel(World world, Random random) {
        long dayTime = Math.floorMod(world.func_72820_D(), 24000L);
        float chance = dayTime >= 21062L && dayTime < 21905L ? 1.0f : FFDConfig.turtleEggHatchChance;
        return random.nextFloat() < chance;
    }

    public static boolean isOnSand(IBlockAccess world, BlockPos pos) {
        return BlockTurtleEgg.isSand(world, pos.func_177977_b());
    }

    public static boolean isSand(IBlockAccess world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c() == Blocks.field_150354_m && (state.func_177229_b((IProperty)BlockSand.field_176504_a) == BlockSand.EnumType.SAND || state.func_177229_b((IProperty)BlockSand.field_176504_a) == BlockSand.EnumType.RED_SAND);
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        if (!world.field_72995_K && BlockTurtleEgg.isOnSand((IBlockAccess)world, pos)) {
            world.func_175718_b(2005, pos, 15);
        }
    }

    public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity tileEntity, ItemStack tool) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (!world.field_72995_K && FFDItems.isTurtleEnabled() && EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185306_r, (ItemStack)tool) > 0) {
            BlockTurtleEgg.func_180635_a((World)world, (BlockPos)pos, (ItemStack)FFDItems.effectiveStack(FFDItems.TURTLE_EGG));
        }
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        if (player.field_71075_bZ.field_75098_d) {
            return super.removedByPlayer(state, world, pos, player, willHarvest);
        }
        if (!world.field_72995_K) {
            this.decreaseEggs(world, pos, state);
        }
        return true;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Items.field_190931_a;
    }

    public int func_149745_a(Random random) {
        return 0;
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return FFDItems.effectiveStack(FFDItems.TURTLE_EGG);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return (Integer)state.func_177229_b((IProperty)EGGS) == 1 ? SINGLE_EGG_AABB : MULTIPLE_EGGS_AABB;
    }

    @Nullable
    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.func_185496_a(state, world, pos);
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)EGGS, (Comparable)Integer.valueOf((meta & 3) + 1)).func_177226_a((IProperty)HATCH, (Comparable)Integer.valueOf(meta >> 2 & 3));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)EGGS) - 1 | (Integer)state.func_177229_b((IProperty)HATCH) << 2;
    }

    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[]{HATCH, EGGS});
    }
}

