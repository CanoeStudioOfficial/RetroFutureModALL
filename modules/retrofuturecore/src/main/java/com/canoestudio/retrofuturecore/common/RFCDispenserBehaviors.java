package com.canoestudio.retrofuturecore.common;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import com.canoestudio.retrofuturecore.common.block.BlockPowderSnow;
import com.canoestudio.retrofuturecore.common.block.BlockBeehive;
import com.canoestudio.retrofuturecore.common.block.BlockCampfire;
import com.canoestudio.retrofuturecore.common.item.ItemAxolotlBucket;
import com.canoestudio.retrofuturecore.common.item.ItemFishBucket;
import com.canoestudio.retrofuturecore.common.tile.TileEntityBeehive;

public final class RFCDispenserBehaviors {
    private RFCDispenserBehaviors() {
    }

    public static void register() {
        registerStriderSaddle();
        registerMountEquipment();
        registerUnderwaterBonemeal();
        registerWaterBottles();
        registerShearing();
        registerFireworks();
        registerCampfireIgnition();
        registerRespawnAnchorCharge();
        for (Item item : new Item[] {RFCItems.COD_BUCKET, RFCItems.SALMON_BUCKET,
                RFCItems.PUFFERFISH_BUCKET, RFCItems.TROPICAL_FISH_BUCKET}) {
            if (RFCItems.isItemRegistered(item)) {
                registerFishBucket((ItemFishBucket) item);
            }
        }
        if (RFCItems.isBlockRegistered(RFCBlocks.BEE_NEST)
                || RFCItems.isBlockRegistered(RFCBlocks.BEEHIVE)) {
            registerBeehiveHarvest(Items.SHEARS, true);
            registerBeehiveHarvest(Items.GLASS_BOTTLE, false);
        }
        if (RFCItems.isItemRegistered(RFCItems.AXOLOTL_BUCKET)) {
            BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(RFCItems.AXOLOTL_BUCKET,
                    new BehaviorDefaultDispenseItem() {
                        @Override
                        protected ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                            BlockPos target = source.getBlockPos().offset(facing);
                            World world = source.getWorld();
                            ItemStack entityData = stack.copy();
                            if (!((ItemAxolotlBucket) RFCItems.AXOLOTL_BUCKET)
                                    .tryPlaceContainedLiquid(null, world, target)) {
                                return super.dispenseStack(source, stack);
                            }
                            if (!world.isRemote) {
                                ItemAxolotlBucket.spawnAxolotl(world, target, entityData);
                            }
                            stack.shrink(1);
                            return stack.isEmpty() ? new ItemStack(Items.BUCKET) : stack;
                        }
                    });
        }

        final Block powderSnow = RFCItems.effectiveBlock(RFCBlocks.POWDER_SNOW);
        final ItemStack powderSnowBucket = RFCItems.effectiveStack(RFCItems.POWDER_SNOW_BUCKET);
        if (powderSnow == null || powderSnowBucket.isEmpty()) {
            return;
        }
        if (RFCItems.isItemRegistered(RFCItems.POWDER_SNOW_BUCKET)) {
            BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(RFCItems.POWDER_SNOW_BUCKET,
                    new BehaviorDefaultDispenseItem() {
                        @Override
                        protected ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                            BlockPos target = source.getBlockPos().offset(facing);
                            World world = source.getWorld();
                            if (!world.mayPlace(powderSnow, target, true, facing, null)) {
                                return super.dispenseStack(source, stack);
                            }
                            world.setBlockState(target, powderSnow.getDefaultState(), 3);
                            world.playSound(null, target, RFCSounds.BUCKET_EMPTY_POWDER_SNOW,
                                    SoundCategory.BLOCKS, 1.0F, 1.0F);
                            stack.shrink(1);
                            return stack.isEmpty() ? new ItemStack(Items.BUCKET) : stack;
                        }
                    });
        }

        final IBehaviorDispenseItem previousBucketBehavior =
                BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(Items.BUCKET);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.BUCKET,
                new IBehaviorDispenseItem() {
                    private final BehaviorDefaultDispenseItem fallback =
                            new BehaviorDefaultDispenseItem();

                    @Override
                    public ItemStack dispense(IBlockSource source, ItemStack stack) {
                        EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                        BlockPos target = source.getBlockPos().offset(facing);
                        World world = source.getWorld();
                        if (world.getBlockState(target).getBlock() != powderSnow) {
                            return previousBucketBehavior.dispense(source, stack);
                        }

                        if (!BlockPowderSnow.destroyPowderSnow(world, target, powderSnow)) {
                            return previousBucketBehavior.dispense(source, stack);
                        }
                        world.playSound(null, target, RFCSounds.BUCKET_FILL_POWDER_SNOW,
                                SoundCategory.BLOCKS, 1.0F, 1.0F);
                        world.playEvent(1000, source.getBlockPos(), 0);
                        world.playEvent(2000, source.getBlockPos(), particleData(facing));
                        stack.shrink(1);
                        ItemStack filled = powderSnowBucket.copy();
                        if (stack.isEmpty()) {
                            return filled;
                        }
                        if (((TileEntityDispenser) source.getBlockTileEntity())
                                .addItemStack(filled) < 0) {
                            fallback.dispense(source, filled);
                        }
                        return stack;
                    }
                });
    }

    private static void registerCampfireIgnition() {
        final IBehaviorDispenseItem previous =
                BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(Items.FLINT_AND_STEEL);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.FLINT_AND_STEEL, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            World world = source.getWorld();
            net.minecraft.block.state.IBlockState state = world.getBlockState(target);
            if (!(state.getBlock() instanceof BlockCampfire) || state.getValue(BlockCampfire.LIT)
                    || BlockCampfire.hasContainedFluid(world, target)) return previous.dispense(source, stack);
            world.setBlockState(target, state.withProperty(BlockCampfire.LIT, true), 11);
            if (stack.attemptDamageItem(1, world.rand, null)) stack.setCount(0);
            world.playEvent(1000, source.getBlockPos(), 0);
            world.playEvent(2000, source.getBlockPos(), particleData(facing));
            return stack;
        });
    }

    private static void registerRespawnAnchorCharge() {
        final Item glowstone = Item.getItemFromBlock(net.minecraft.init.Blocks.GLOWSTONE);
        final IBehaviorDispenseItem previous =
                BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(glowstone);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(glowstone, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            World world = source.getWorld();
            if (!RFCItems.isBlockRegistered(RFCBlocks.RESPAWN_ANCHOR)
                    || world.getBlockState(target).getBlock() != RFCBlocks.RESPAWN_ANCHOR) {
                return previous.dispense(source, stack);
            }
            net.minecraft.block.state.IBlockState state = world.getBlockState(target);
            int charge = state.getValue(
                    com.canoestudio.retrofuturecore.common.block.BlockRespawnAnchor.CHARGE);
            if (charge >= 4) {
                world.playEvent(1001, source.getBlockPos(), 0);
                world.playEvent(2000, source.getBlockPos(), particleData(facing));
                return stack;
            }
            world.setBlockState(target, state.withProperty(
                    com.canoestudio.retrofuturecore.common.block.BlockRespawnAnchor.CHARGE,
                    charge + 1), 3);
            stack.shrink(1);
            world.playSound(null, target, RFCSounds.RESPAWN_ANCHOR_CHARGE,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
            world.playEvent(1000, source.getBlockPos(), 0);
            world.playEvent(2000, source.getBlockPos(), particleData(facing));
            return stack;
        });
    }

    private static void registerFireworks() {
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.FIREWORKS,
                new BehaviorDefaultDispenseItem() {
                    @Override
                    protected ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                        EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                        World world = source.getWorld();
                        ItemStack projectile = stack.copy();
                        projectile.setCount(1);
                        net.minecraft.entity.item.EntityFireworkRocket rocket =
                                new net.minecraft.entity.item.EntityFireworkRocket(world,
                                        source.getX() + facing.getXOffset() * 0.5000099999997474D,
                                        source.getY() + facing.getYOffset() * 0.5000099999997474D,
                                        source.getZ() + facing.getZOffset() * 0.5000099999997474D,
                                        projectile);
                        com.canoestudio.retrofuturecore.core.RFCFireworkHooks.setShotAtAngle(rocket, true);
                        double spread = 0.0172275D;
                        rocket.motionX = (facing.getXOffset()
                                + (world.rand.nextDouble() - world.rand.nextDouble()) * spread) * 0.5D;
                        rocket.motionY = (facing.getYOffset()
                                + (world.rand.nextDouble() - world.rand.nextDouble()) * spread) * 0.5D;
                        rocket.motionZ = (facing.getZOffset()
                                + (world.rand.nextDouble() - world.rand.nextDouble()) * spread) * 0.5D;
                        world.spawnEntity(rocket);
                        stack.shrink(1);
                        return stack;
                    }

                    @Override
                    protected void playDispenseSound(IBlockSource source) {
                        source.getWorld().playEvent(1004, source.getBlockPos(), 0);
                    }
                });
    }

    private static void registerWaterBottles() {
        final IBehaviorDispenseItem previous =
                BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(Items.GLASS_BOTTLE);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.GLASS_BOTTLE, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            net.minecraft.block.state.IBlockState fluid =
                    com.canoestudio.retrofuturecore.api.WaterloggedBlockApi
                            .getFluidState(source.getWorld(), target);
            if (fluid.getMaterial() != net.minecraft.block.material.Material.WATER) {
                if (previous.getClass() == BehaviorDefaultDispenseItem.class) {
                    BehaviorDefaultDispenseItem.doDispense(source.getWorld(), stack.splitStack(1),
                            6, facing, BlockDispenser.getDispensePosition(source));
                    source.getWorld().playEvent(1001, source.getBlockPos(), 0);
                    source.getWorld().playEvent(2000, source.getBlockPos(), particleData(facing));
                    return stack;
                }
                return previous.dispense(source, stack);
            }
            ItemStack filled = net.minecraft.potion.PotionUtils.addPotionToItemStack(
                    new ItemStack(Items.POTIONITEM), net.minecraft.init.PotionTypes.WATER);
            source.getWorld().playEvent(1000, source.getBlockPos(), 0);
            source.getWorld().playEvent(2000, source.getBlockPos(), particleData(facing));
            return consumeWithRemainder(source, stack, filled);
        });
    }

    private static void registerShearing() {
        final IBehaviorDispenseItem previous =
                BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(Items.SHEARS);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.SHEARS, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            World world = source.getWorld();
            for (net.minecraft.entity.EntityLivingBase entity : world.getEntitiesWithinAABB(
                    net.minecraft.entity.EntityLivingBase.class,
                    new net.minecraft.util.math.AxisAlignedBB(target))) {
                if (!entity.isEntityAlive() || !(entity instanceof net.minecraftforge.common.IShearable)) {
                    continue;
                }
                net.minecraftforge.common.IShearable shearable =
                        (net.minecraftforge.common.IShearable) entity;
                if (!shearable.isShearable(stack, world, target)) {
                    continue;
                }
                for (ItemStack drop : shearable.onSheared(stack, world, target,
                        net.minecraft.enchantment.EnchantmentHelper.getEnchantmentLevel(
                                net.minecraft.init.Enchantments.FORTUNE, stack))) {
                    entity.entityDropItem(drop, 1.0F);
                }
                damageDispensedShears(stack, world);
                world.playEvent(1000, source.getBlockPos(), 0);
                world.playEvent(2000, source.getBlockPos(), particleData(facing));
                return stack;
            }
            if (previous.getClass() != BehaviorDefaultDispenseItem.class) {
                return previous.dispense(source, stack);
            }
            world.playEvent(1001, source.getBlockPos(), 0);
            world.playEvent(2000, source.getBlockPos(), particleData(facing));
            return stack;
        });
    }

    private static void registerUnderwaterBonemeal() {
        IBehaviorDispenseItem previous = BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(Items.DYE);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.DYE, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            World world = source.getWorld();
            if (stack.getMetadata() != 15 || !RFCUnderwaterBonemeal.grow(stack, world, target, null)) {
                return previous.dispense(source, stack);
            }
            world.playEvent(2005, target, 0);
            world.playSound(null, target, RFCSounds.BONE_MEAL_USE,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
            world.playEvent(1000, source.getBlockPos(), 0);
            world.playEvent(2000, source.getBlockPos(), particleData(facing));
            return stack;
        });
    }

    private static void registerFishBucket(final ItemFishBucket bucket) {
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(bucket,
                new BehaviorDefaultDispenseItem() {
                    @Override
                    protected ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                        EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                        BlockPos target = source.getBlockPos().offset(facing);
                        World world = source.getWorld();
                        ItemStack entityData = stack.copy();
                        if (!bucket.tryPlaceContainedLiquid(null, world, target)) {
                            return super.dispenseStack(source, stack);
                        }
                        if (!world.isRemote) {
                            bucket.spawnFish(world, target, entityData);
                        }
                        return consumeWithRemainder(source, stack, new ItemStack(Items.BUCKET));
                    }
                });
    }

    private static void registerBeehiveHarvest(Item item, final boolean shears) {
        final IBehaviorDispenseItem previous = BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(item);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(item,
                new IBehaviorDispenseItem() {
                    @Override
                    public ItemStack dispense(IBlockSource source, ItemStack stack) {
                        EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                        BlockPos target = source.getBlockPos().offset(facing);
                        World world = source.getWorld();
                        TileEntity tile = world.getTileEntity(target);
                        if (!(world.getBlockState(target).getBlock() instanceof BlockBeehive)
                                || !(tile instanceof TileEntityBeehive)) {
                            return previous.dispense(source, stack);
                        }
                        TileEntityBeehive hive = (TileEntityBeehive) tile;
                        ItemStack harvested = RFCItems.effectiveStack(
                                shears ? RFCItems.HONEYCOMB : RFCItems.HONEY_BOTTLE);
                        boolean success = hive.getHoneyLevel() >= TileEntityBeehive.MAX_HONEY_LEVEL
                                && !harvested.isEmpty();
                        if (!success && !shears) {
                            return previous.dispense(source, stack);
                        }
                        if (success) {
                            hive.setHoneyLevel(0);
                            hive.releaseAll(TileEntityBeehive.ReleaseStatus.BEE_RELEASED, null);
                            if (shears) {
                                world.playSound(null, target, RFCSounds.BEEHIVE_SHEAR,
                                        SoundCategory.BLOCKS, 1.0F, 1.0F);
                                for (int count = 0; count < 3; count++) {
                                    Block.spawnAsEntity(world, target, harvested.copy());
                                }
                                damageDispensedShears(stack, world);
                            } else {
                                stack = consumeWithRemainder(source, stack, harvested);
                            }
                        }
                        world.playEvent(success ? 1000 : 1001, source.getBlockPos(), 0);
                        world.playEvent(2000, source.getBlockPos(), particleData(facing));
                        return stack;
                    }
                });
    }

    private static void damageDispensedShears(ItemStack stack, World world) {
        if (stack.attemptDamageItem(1, world.rand, null)
                || stack.getItemDamage() >= stack.getMaxDamage()) {
            stack.shrink(1);
            stack.setItemDamage(0);
        }
    }

    private static ItemStack consumeWithRemainder(IBlockSource source, ItemStack stack,
                                                   ItemStack remainder) {
        stack.shrink(1);
        if (stack.isEmpty()) {
            return remainder;
        }
        if (((TileEntityDispenser) source.getBlockTileEntity()).addItemStack(remainder) < 0) {
            BehaviorDefaultDispenseItem.doDispense(source.getWorld(), remainder, 6,
                    source.getBlockState().getValue(BlockDispenser.FACING),
                    BlockDispenser.getDispensePosition(source));
        }
        return stack;
    }

    private static void registerStriderSaddle() {
        final IBehaviorDispenseItem previous = BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(Items.SADDLE);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.SADDLE, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            for (com.canoestudio.retrofuturecore.common.entity.EntityStrider strider : source.getWorld().getEntitiesWithinAABB(
                    com.canoestudio.retrofuturecore.common.entity.EntityStrider.class,
                    new net.minecraft.util.math.AxisAlignedBB(target),
                    entity -> entity.isEntityAlive() && !entity.isChild() && !entity.isSaddled())) {
                strider.equipSaddle(stack);
                stack.shrink(1);
                source.getWorld().playEvent(1000, source.getBlockPos(), 0);
                source.getWorld().playEvent(2000, source.getBlockPos(), particleData(facing));
                return stack;
            }
            for (net.minecraft.entity.passive.EntityPig pig : source.getWorld().getEntitiesWithinAABB(
                    net.minecraft.entity.passive.EntityPig.class, new net.minecraft.util.math.AxisAlignedBB(target),
                    entity -> entity.isEntityAlive() && !entity.isChild() && !entity.getSaddled())) {
                pig.setSaddled(true);
                pig.playSound(net.minecraft.init.SoundEvents.ENTITY_PIG_SADDLE, 0.5F, 1.0F);
                stack.shrink(1);
                dispenseFeedback(source, facing);
                return stack;
            }
            for (net.minecraft.entity.passive.AbstractHorse horse : source.getWorld().getEntitiesWithinAABB(
                    net.minecraft.entity.passive.AbstractHorse.class, new net.minecraft.util.math.AxisAlignedBB(target),
                    entity -> entity.isEntityAlive() && entity.isTame() && !entity.isChild()
                            && entity.canBeSaddled() && !entity.isHorseSaddled())) {
                if (horse.replaceItemInInventory(400, copyOne(stack))) {
                    stack.shrink(1);
                    dispenseFeedback(source, facing);
                    return stack;
                }
            }
            return previous.dispense(source, stack);
        });
    }

    private static ItemStack copyOne(ItemStack stack) {
        ItemStack copy = stack.copy();
        copy.setCount(1);
        return copy;
    }

    private static void dispenseFeedback(IBlockSource source, EnumFacing facing) {
        source.getWorld().playEvent(1000, source.getBlockPos(), 0);
        source.getWorld().playEvent(2000, source.getBlockPos(), particleData(facing));
    }

    private static void registerMountEquipment() {
        for (Item item : net.minecraftforge.fml.common.registry.ForgeRegistries.ITEMS) {
            if (item == Item.getItemFromBlock(net.minecraft.init.Blocks.CARPET)
                    || item == Item.getItemFromBlock(net.minecraft.init.Blocks.CHEST)
                    || item == Item.getItemFromBlock(net.minecraft.init.Blocks.TRAPPED_CHEST)
                    || item.getHorseArmorType(new ItemStack(item)) != net.minecraft.entity.passive.HorseArmorType.NONE) {
                registerMountItem(item);
            }
        }
    }

    private static void registerMountItem(Item item) {
        IBehaviorDispenseItem previous = BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.getObject(item);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(item, (source, stack) -> {
            EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
            BlockPos target = source.getBlockPos().offset(facing);
            for (net.minecraft.entity.passive.AbstractHorse horse : source.getWorld().getEntitiesWithinAABB(
                    net.minecraft.entity.passive.AbstractHorse.class, new net.minecraft.util.math.AxisAlignedBB(target),
                    entity -> entity.isEntityAlive() && entity.isTame() && !entity.isChild())) {
                boolean chest = item == Item.getItemFromBlock(net.minecraft.init.Blocks.CHEST)
                        || item == Item.getItemFromBlock(net.minecraft.init.Blocks.TRAPPED_CHEST);
                if (chest) {
                    if (!(horse instanceof net.minecraft.entity.passive.AbstractChestHorse)
                            || ((net.minecraft.entity.passive.AbstractChestHorse) horse).hasChest()) continue;
                    if (!horse.replaceItemInInventory(499, copyOne(stack))) continue;
                    horse.playSound(horse instanceof net.minecraft.entity.passive.EntityLlama
                            ? net.minecraft.init.SoundEvents.ENTITY_LLAMA_CHEST
                            : horse instanceof net.minecraft.entity.passive.EntityMule
                            ? net.minecraft.init.SoundEvents.ENTITY_MULE_CHEST
                            : net.minecraft.init.SoundEvents.ENTITY_DONKEY_CHEST, 1.0F, 1.0F);
                } else {
                    net.minecraft.inventory.IInventory inventory = net.minecraftforge.fml.common.ObfuscationReflectionHelper
                            .getPrivateValue(net.minecraft.entity.passive.AbstractHorse.class, horse, "field_110296_bG");
                    if (inventory.getSizeInventory() < 2 || !inventory.getStackInSlot(1).isEmpty()
                            || !horse.isArmor(stack) || !horse.replaceItemInInventory(401, copyOne(stack))) continue;
                }
                stack.shrink(1);
                dispenseFeedback(source, facing);
                return stack;
            }
            return previous.dispense(source, stack);
        });
    }

    private static int particleData(EnumFacing facing) {
        return facing.getXOffset() + 1 + (facing.getZOffset() + 1) * 3;
    }
}
