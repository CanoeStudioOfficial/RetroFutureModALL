/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDispenser
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.dispenser.BehaviorDefaultDispenseItem
 *  net.minecraft.dispenser.IBehaviorDispenseItem
 *  net.minecraft.dispenser.IBlockSource
 *  net.minecraft.dispenser.IPosition
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityFireworkRocket
 *  net.minecraft.entity.passive.AbstractChestHorse
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityLlama
 *  net.minecraft.entity.passive.EntityMule
 *  net.minecraft.entity.passive.EntityPig
 *  net.minecraft.entity.passive.HorseArmorType
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.init.PotionTypes
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.PotionType
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityDispenser
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.IShearable
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common;

import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.passive.AbstractChestHorse;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.init.PotionTypes;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDUnderwaterBonemeal;
import xy177.farmersfuturedelight.common.block.BlockBeehive;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.block.BlockMud;
import xy177.farmersfuturedelight.common.block.BlockPowderSnow;
import xy177.farmersfuturedelight.common.block.BlockRespawnAnchor;
import xy177.farmersfuturedelight.common.entity.EntityStrider;
import xy177.farmersfuturedelight.common.item.ItemAxolotlBucket;
import xy177.farmersfuturedelight.common.item.ItemFishBucket;
import xy177.farmersfuturedelight.common.item.ItemFutureBoat;
import xy177.farmersfuturedelight.common.item.ItemVanillaSpawnEgg;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;
import xy177.farmersfuturedelight.core.FFDFireworkHooks;

public final class FFDDispenserBehaviors {
    private FFDDispenserBehaviors() {
    }

    private static void registerBoats() {
        for (Item item : FFDItems.FUTURE_BOATS) {
            if (!FFDItems.isItemRegistered(item)) continue;
            final ItemFutureBoat boat = (ItemFutureBoat)item;
            BlockDispenser.field_149943_a.func_82595_a((Object)item, (Object)new BehaviorDefaultDispenseItem(){

                protected ItemStack func_82487_b(IBlockSource source, ItemStack stack) {
                    double lift;
                    EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                    BlockPos target = source.func_180699_d().func_177972_a(facing);
                    World world = source.func_82618_k();
                    if (WaterloggedBlockApi.getFluidState((IBlockAccess)world, target).func_185904_a() == Material.field_151586_h) {
                        lift = 1.0;
                    } else if (world.func_175623_d(target) && WaterloggedBlockApi.getFluidState((IBlockAccess)world, target.func_177977_b()).func_185904_a() == Material.field_151586_h) {
                        lift = 0.0;
                    } else {
                        return super.func_82487_b(source, stack);
                    }
                    double x = source.func_82615_a() + (double)facing.func_82601_c() * 1.25;
                    double y = source.func_82617_b() + (double)facing.func_96559_d() * 1.125 + lift;
                    double z = source.func_82616_c() + (double)facing.func_82599_e() * 1.25;
                    if (world.func_72838_d((Entity)boat.createBoat(world, stack, x, y, z, facing.func_185119_l()))) {
                        stack.func_190918_g(1);
                    }
                    return stack;
                }
            });
        }
    }

    public static void register() {
        FFDDispenserBehaviors.registerStriderSaddle();
        FFDDispenserBehaviors.registerMountEquipment();
        FFDDispenserBehaviors.registerUnderwaterBonemeal();
        FFDDispenserBehaviors.registerWaterBottles();
        FFDDispenserBehaviors.registerMudConversion();
        FFDDispenserBehaviors.registerShearing();
        FFDDispenserBehaviors.registerFireworks();
        FFDDispenserBehaviors.registerCampfireIgnition();
        FFDDispenserBehaviors.registerRespawnAnchorCharge();
        FFDDispenserBehaviors.registerBoats();
        for (final ItemVanillaSpawnEgg itemVanillaSpawnEgg : FFDItems.VANILLA_SPAWN_EGGS) {
            BlockDispenser.field_149943_a.func_82595_a((Object)itemVanillaSpawnEgg, (Object)new BehaviorDefaultDispenseItem(){

                protected ItemStack func_82487_b(IBlockSource source, ItemStack stack) {
                    EnumFacing face = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                    if (itemVanillaSpawnEgg.spawn(source.func_82618_k(), null, stack, source.func_180699_d().func_177972_a(face), face == EnumFacing.UP)) {
                        stack.func_190918_g(1);
                    }
                    return stack;
                }
            });
        }
        for (ItemVanillaSpawnEgg itemVanillaSpawnEgg : new Item[]{FFDItems.COD_BUCKET, FFDItems.SALMON_BUCKET, FFDItems.PUFFERFISH_BUCKET, FFDItems.TROPICAL_FISH_BUCKET, FFDItems.TADPOLE_BUCKET}) {
            if (!FFDItems.isItemRegistered((Item)itemVanillaSpawnEgg)) continue;
            FFDDispenserBehaviors.registerFishBucket((ItemFishBucket)((Object)itemVanillaSpawnEgg));
        }
        if (FFDItems.isBlockRegistered(FFDBlocks.BEE_NEST) || FFDItems.isBlockRegistered(FFDBlocks.BEEHIVE)) {
            FFDDispenserBehaviors.registerBeehiveHarvest((Item)Items.field_151097_aZ, true);
            FFDDispenserBehaviors.registerBeehiveHarvest(Items.field_151069_bo, false);
        }
        if (FFDItems.isItemRegistered(FFDItems.AXOLOTL_BUCKET)) {
            BlockDispenser.field_149943_a.func_82595_a((Object)FFDItems.AXOLOTL_BUCKET, (Object)new BehaviorDefaultDispenseItem(){

                protected ItemStack func_82487_b(IBlockSource source, ItemStack stack) {
                    EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                    BlockPos target = source.func_180699_d().func_177972_a(facing);
                    World world = source.func_82618_k();
                    ItemStack entityData = stack.func_77946_l();
                    if (!((ItemAxolotlBucket)FFDItems.AXOLOTL_BUCKET).func_180616_a(null, world, target)) {
                        return super.func_82487_b(source, stack);
                    }
                    if (!world.field_72995_K) {
                        ItemAxolotlBucket.spawnAxolotl(world, target, entityData);
                    }
                    stack.func_190918_g(1);
                    return stack.func_190926_b() ? new ItemStack(Items.field_151133_ar) : stack;
                }
            });
        }
        final Block powderSnow = FFDItems.effectiveBlock(FFDBlocks.POWDER_SNOW);
        final ItemStack powderSnowBucket = FFDItems.effectiveStack(FFDItems.POWDER_SNOW_BUCKET);
        if (powderSnow == null || powderSnowBucket.func_190926_b()) {
            return;
        }
        if (FFDItems.isItemRegistered(FFDItems.POWDER_SNOW_BUCKET)) {
            BlockDispenser.field_149943_a.func_82595_a((Object)FFDItems.POWDER_SNOW_BUCKET, (Object)new BehaviorDefaultDispenseItem(){

                protected ItemStack func_82487_b(IBlockSource source, ItemStack stack) {
                    EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                    BlockPos target = source.func_180699_d().func_177972_a(facing);
                    World world = source.func_82618_k();
                    if (!world.func_190527_a(powderSnow, target, true, facing, null)) {
                        return super.func_82487_b(source, stack);
                    }
                    world.func_180501_a(target, powderSnow.func_176223_P(), 3);
                    world.func_184133_a(null, target, FFDSounds.BUCKET_EMPTY_POWDER_SNOW, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    stack.func_190918_g(1);
                    return stack.func_190926_b() ? new ItemStack(Items.field_151133_ar) : stack;
                }
            });
        }
        final IBehaviorDispenseItem previousBucketBehavior = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151133_ar);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151133_ar, (Object)new IBehaviorDispenseItem(){
            private final BehaviorDefaultDispenseItem fallback = new BehaviorDefaultDispenseItem();

            public ItemStack func_82482_a(IBlockSource source, ItemStack stack) {
                EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                BlockPos target = source.func_180699_d().func_177972_a(facing);
                World world = source.func_82618_k();
                if (world.func_180495_p(target).func_177230_c() != powderSnow) {
                    return previousBucketBehavior.func_82482_a(source, stack);
                }
                if (!BlockPowderSnow.destroyPowderSnow(world, target, powderSnow)) {
                    return previousBucketBehavior.func_82482_a(source, stack);
                }
                world.func_184133_a(null, target, FFDSounds.BUCKET_FILL_POWDER_SNOW, SoundCategory.BLOCKS, 1.0f, 1.0f);
                world.func_175718_b(1000, source.func_180699_d(), 0);
                world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
                stack.func_190918_g(1);
                ItemStack filled = powderSnowBucket.func_77946_l();
                if (stack.func_190926_b()) {
                    return filled;
                }
                if (((TileEntityDispenser)source.func_150835_j()).func_146019_a(filled) < 0) {
                    this.fallback.func_82482_a(source, filled);
                }
                return stack;
            }
        });
    }

    private static void registerCampfireIgnition() {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151033_d);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151033_d, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            World world = source.func_82618_k();
            IBlockState state = world.func_180495_p(target);
            if (!(state.func_177230_c() instanceof BlockCampfire) || ((Boolean)state.func_177229_b((IProperty)BlockCampfire.LIT)).booleanValue() || BlockCampfire.hasContainedFluid((IBlockAccess)world, target)) {
                return previous.func_82482_a(source, stack);
            }
            world.func_180501_a(target, state.func_177226_a((IProperty)BlockCampfire.LIT, (Comparable)Boolean.valueOf(true)), 11);
            if (stack.func_96631_a(1, world.field_73012_v, null)) {
                stack.func_190920_e(0);
            }
            world.func_175718_b(1000, source.func_180699_d(), 0);
            world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
            return stack;
        });
    }

    private static void registerRespawnAnchorCharge() {
        Item glowstone = Item.func_150898_a((Block)Blocks.field_150426_aN);
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)glowstone);
        BlockDispenser.field_149943_a.func_82595_a((Object)glowstone, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            World world = source.func_82618_k();
            if (!FFDItems.isBlockRegistered(FFDBlocks.RESPAWN_ANCHOR) || world.func_180495_p(target).func_177230_c() != FFDBlocks.RESPAWN_ANCHOR) {
                return previous.func_82482_a(source, stack);
            }
            IBlockState state = world.func_180495_p(target);
            int charge = (Integer)state.func_177229_b((IProperty)BlockRespawnAnchor.CHARGE);
            if (charge >= 4) {
                world.func_175718_b(1001, source.func_180699_d(), 0);
                world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
                return stack;
            }
            world.func_180501_a(target, state.func_177226_a((IProperty)BlockRespawnAnchor.CHARGE, (Comparable)Integer.valueOf(charge + 1)), 3);
            stack.func_190918_g(1);
            world.func_184133_a(null, target, FFDSounds.RESPAWN_ANCHOR_CHARGE, SoundCategory.BLOCKS, 1.0f, 1.0f);
            world.func_175718_b(1000, source.func_180699_d(), 0);
            world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
            return stack;
        });
    }

    private static void registerFireworks() {
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151152_bP, (Object)new BehaviorDefaultDispenseItem(){

            protected ItemStack func_82487_b(IBlockSource source, ItemStack stack) {
                EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                World world = source.func_82618_k();
                ItemStack projectile = stack.func_77946_l();
                projectile.func_190920_e(1);
                EntityFireworkRocket rocket = new EntityFireworkRocket(world, source.func_82615_a() + (double)facing.func_82601_c() * 0.5000099999997474, source.func_82617_b() + (double)facing.func_96559_d() * 0.5000099999997474, source.func_82616_c() + (double)facing.func_82599_e() * 0.5000099999997474, projectile);
                FFDFireworkHooks.setShotAtAngle(rocket, true);
                double spread = 0.0172275;
                rocket.field_70159_w = ((double)facing.func_82601_c() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * spread) * 0.5;
                rocket.field_70181_x = ((double)facing.func_96559_d() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * spread) * 0.5;
                rocket.field_70179_y = ((double)facing.func_82599_e() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * spread) * 0.5;
                world.func_72838_d((Entity)rocket);
                stack.func_190918_g(1);
                return stack;
            }

            protected void func_82485_a(IBlockSource source) {
                source.func_82618_k().func_175718_b(1004, source.func_180699_d(), 0);
            }
        });
    }

    private static void registerWaterBottles() {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151069_bo);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151069_bo, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            IBlockState fluid = WaterloggedBlockApi.getFluidState((IBlockAccess)source.func_82618_k(), target);
            if (fluid.func_185904_a() != Material.field_151586_h) {
                if (previous.getClass() == BehaviorDefaultDispenseItem.class) {
                    BehaviorDefaultDispenseItem.func_82486_a((World)source.func_82618_k(), (ItemStack)stack.func_77979_a(1), (int)6, (EnumFacing)facing, (IPosition)BlockDispenser.func_149939_a((IBlockSource)source));
                    source.func_82618_k().func_175718_b(1001, source.func_180699_d(), 0);
                    source.func_82618_k().func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
                    return stack;
                }
                return previous.func_82482_a(source, stack);
            }
            ItemStack filled = PotionUtils.func_185188_a((ItemStack)new ItemStack((Item)Items.field_151068_bn), (PotionType)PotionTypes.field_185230_b);
            source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
            source.func_82618_k().func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
            return FFDDispenserBehaviors.consumeWithRemainder(source, stack, filled);
        });
    }

    private static void registerMudConversion() {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151068_bn);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151068_bn, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            if (!BlockMud.moisten(source.func_82618_k(), source.func_180699_d().func_177972_a(facing), stack)) {
                return previous.func_82482_a(source, stack);
            }
            source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
            source.func_82618_k().func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
            return FFDDispenserBehaviors.consumeWithRemainder(source, stack, new ItemStack(Items.field_151069_bo));
        });
    }

    private static void registerShearing() {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151097_aZ);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151097_aZ, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            World world = source.func_82618_k();
            for (EntityLivingBase entity : world.func_72872_a(EntityLivingBase.class, new AxisAlignedBB(target))) {
                IShearable shearable;
                if (!entity.func_70089_S() || !(entity instanceof IShearable) || !(shearable = (IShearable)entity).isShearable(stack, (IBlockAccess)world, target)) continue;
                for (ItemStack drop : shearable.onSheared(stack, (IBlockAccess)world, target, EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185308_t, (ItemStack)stack))) {
                    entity.func_70099_a(drop, 1.0f);
                }
                FFDDispenserBehaviors.damageDispensedShears(stack, world);
                world.func_175718_b(1000, source.func_180699_d(), 0);
                world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
                return stack;
            }
            if (previous.getClass() != BehaviorDefaultDispenseItem.class) {
                return previous.func_82482_a(source, stack);
            }
            world.func_175718_b(1001, source.func_180699_d(), 0);
            world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
            return stack;
        });
    }

    private static void registerUnderwaterBonemeal() {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151100_aR);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151100_aR, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            World world = source.func_82618_k();
            if (stack.func_77960_j() != 15 || !FFDUnderwaterBonemeal.grow(stack, world, target, null)) {
                return previous.func_82482_a(source, stack);
            }
            world.func_175718_b(2005, target, 0);
            world.func_184133_a(null, target, FFDSounds.BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f);
            world.func_175718_b(1000, source.func_180699_d(), 0);
            world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
            return stack;
        });
    }

    private static void registerFishBucket(final ItemFishBucket bucket) {
        BlockDispenser.field_149943_a.func_82595_a((Object)bucket, (Object)new BehaviorDefaultDispenseItem(){

            protected ItemStack func_82487_b(IBlockSource source, ItemStack stack) {
                EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                BlockPos target = source.func_180699_d().func_177972_a(facing);
                World world = source.func_82618_k();
                ItemStack entityData = stack.func_77946_l();
                if (!bucket.func_180616_a(null, world, target)) {
                    return super.func_82487_b(source, stack);
                }
                if (!world.field_72995_K) {
                    bucket.spawnFish(world, target, entityData);
                }
                return FFDDispenserBehaviors.consumeWithRemainder(source, stack, new ItemStack(Items.field_151133_ar));
            }
        });
    }

    private static void registerBeehiveHarvest(Item item, final boolean shears) {
        final IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)item);
        BlockDispenser.field_149943_a.func_82595_a((Object)item, (Object)new IBehaviorDispenseItem(){

            public ItemStack func_82482_a(IBlockSource source, ItemStack stack) {
                boolean success;
                EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                BlockPos target = source.func_180699_d().func_177972_a(facing);
                World world = source.func_82618_k();
                TileEntity tile = world.func_175625_s(target);
                if (!(world.func_180495_p(target).func_177230_c() instanceof BlockBeehive) || !(tile instanceof TileEntityBeehive)) {
                    return previous.func_82482_a(source, stack);
                }
                TileEntityBeehive hive = (TileEntityBeehive)tile;
                ItemStack harvested = FFDItems.effectiveStack(shears ? FFDItems.HONEYCOMB : FFDItems.HONEY_BOTTLE);
                boolean bl = success = hive.getHoneyLevel() >= 5 && !harvested.func_190926_b();
                if (!success && !shears) {
                    return previous.func_82482_a(source, stack);
                }
                if (success) {
                    hive.setHoneyLevel(0);
                    hive.releaseAll(TileEntityBeehive.ReleaseStatus.BEE_RELEASED, null);
                    if (shears) {
                        world.func_184133_a(null, target, FFDSounds.BEEHIVE_SHEAR, SoundCategory.BLOCKS, 1.0f, 1.0f);
                        for (int count = 0; count < 3; ++count) {
                            Block.func_180635_a((World)world, (BlockPos)target, (ItemStack)harvested.func_77946_l());
                        }
                        FFDDispenserBehaviors.damageDispensedShears(stack, world);
                    } else {
                        stack = FFDDispenserBehaviors.consumeWithRemainder(source, stack, harvested);
                    }
                }
                world.func_175718_b(success ? 1000 : 1001, source.func_180699_d(), 0);
                world.func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
                return stack;
            }
        });
    }

    private static void damageDispensedShears(ItemStack stack, World world) {
        if (stack.func_96631_a(1, world.field_73012_v, null) || stack.func_77952_i() >= stack.func_77958_k()) {
            stack.func_190918_g(1);
            stack.func_77964_b(0);
        }
    }

    private static ItemStack consumeWithRemainder(IBlockSource source, ItemStack stack, ItemStack remainder) {
        stack.func_190918_g(1);
        if (stack.func_190926_b()) {
            return remainder;
        }
        if (((TileEntityDispenser)source.func_150835_j()).func_146019_a(remainder) < 0) {
            BehaviorDefaultDispenseItem.func_82486_a((World)source.func_82618_k(), (ItemStack)remainder, (int)6, (EnumFacing)((EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a)), (IPosition)BlockDispenser.func_149939_a((IBlockSource)source));
        }
        return stack;
    }

    private static void registerStriderSaddle() {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151141_av);
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151141_av, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            Iterator iterator = source.func_82618_k().func_175647_a(EntityStrider.class, new AxisAlignedBB(target), entity -> entity.func_70089_S() && !entity.func_70631_g_() && !entity.isSaddled()).iterator();
            if (iterator.hasNext()) {
                EntityStrider strider = (EntityStrider)((Object)((Object)iterator.next()));
                strider.equipSaddle(stack);
                stack.func_190918_g(1);
                source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
                source.func_82618_k().func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
                return stack;
            }
            iterator = source.func_82618_k().func_175647_a(EntityPig.class, new AxisAlignedBB(target), entity -> entity.func_70089_S() && !entity.func_70631_g_() && !entity.func_70901_n()).iterator();
            if (iterator.hasNext()) {
                EntityPig pig = (EntityPig)iterator.next();
                pig.func_70900_e(true);
                pig.func_184185_a(SoundEvents.field_187706_dO, 0.5f, 1.0f);
                stack.func_190918_g(1);
                FFDDispenserBehaviors.dispenseFeedback(source, facing);
                return stack;
            }
            for (AbstractHorse horse : source.func_82618_k().func_175647_a(AbstractHorse.class, new AxisAlignedBB(target), entity -> entity.func_70089_S() && entity.func_110248_bS() && !entity.func_70631_g_() && entity.func_190685_dA() && !entity.func_110257_ck())) {
                if (!horse.func_174820_d(400, FFDDispenserBehaviors.copyOne(stack))) continue;
                stack.func_190918_g(1);
                FFDDispenserBehaviors.dispenseFeedback(source, facing);
                return stack;
            }
            return previous.func_82482_a(source, stack);
        });
    }

    private static ItemStack copyOne(ItemStack stack) {
        ItemStack copy = stack.func_77946_l();
        copy.func_190920_e(1);
        return copy;
    }

    private static void dispenseFeedback(IBlockSource source, EnumFacing facing) {
        source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
        source.func_82618_k().func_175718_b(2000, source.func_180699_d(), FFDDispenserBehaviors.particleData(facing));
    }

    private static void registerMountEquipment() {
        for (Item item : ForgeRegistries.ITEMS) {
            if (item != Item.func_150898_a((Block)Blocks.field_150404_cg) && item != Item.func_150898_a((Block)Blocks.field_150486_ae) && item != Item.func_150898_a((Block)Blocks.field_150447_bR) && item.getHorseArmorType(new ItemStack(item)) == HorseArmorType.NONE) continue;
            FFDDispenserBehaviors.registerMountItem(item);
        }
    }

    private static void registerMountItem(Item item) {
        IBehaviorDispenseItem previous = (IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)item);
        BlockDispenser.field_149943_a.func_82595_a((Object)item, (source, stack) -> {
            EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            BlockPos target = source.func_180699_d().func_177972_a(facing);
            for (AbstractHorse horse : source.func_82618_k().func_175647_a(AbstractHorse.class, new AxisAlignedBB(target), entity -> entity.func_70089_S() && entity.func_110248_bS() && !entity.func_70631_g_())) {
                boolean chest;
                boolean bl = chest = item == Item.func_150898_a((Block)Blocks.field_150486_ae) || item == Item.func_150898_a((Block)Blocks.field_150447_bR);
                if (chest) {
                    if (!(horse instanceof AbstractChestHorse) || ((AbstractChestHorse)horse).func_190695_dh() || !horse.func_174820_d(499, FFDDispenserBehaviors.copyOne(stack))) continue;
                    horse.func_184185_a(horse instanceof EntityLlama ? SoundEvents.field_191251_dB : (horse instanceof EntityMule ? SoundEvents.field_191259_dX : SoundEvents.field_187584_ax), 1.0f, 1.0f);
                } else {
                    IInventory inventory = (IInventory)ObfuscationReflectionHelper.getPrivateValue(AbstractHorse.class, (Object)horse, (String)"field_110296_bG");
                    if (inventory.func_70302_i_() < 2 || !inventory.func_70301_a(1).func_190926_b() || !horse.func_190682_f(stack) || !horse.func_174820_d(401, FFDDispenserBehaviors.copyOne(stack))) continue;
                }
                stack.func_190918_g(1);
                FFDDispenserBehaviors.dispenseFeedback(source, facing);
                return stack;
            }
            return previous.func_82482_a(source, stack);
        });
    }

    private static int particleData(EnumFacing facing) {
        return facing.func_82601_c() + 1 + (facing.func_82599_e() + 1) * 3;
    }
}

