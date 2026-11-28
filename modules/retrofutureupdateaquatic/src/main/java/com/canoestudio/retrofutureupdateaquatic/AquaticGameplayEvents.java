package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.api.aquatic.AquaticBonemealBridge;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.RFCUnderwaterBonemeal;
import com.canoestudio.retrofuturecore.common.block.BlockKelpHead;
import com.canoestudio.retrofuturecore.common.entity.EntityDrowned;
import com.canoestudio.retrofuturecore.common.entity.ai.EntityAITrampleTurtleEgg;
import com.canoestudio.retrofuturecore.common.network.RFCNetwork;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import java.util.Iterator;
import com.google.common.base.Predicate;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.canoestudio.retrofuturecore.common.item.ItemFishBucket;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeManager;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityCreature;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticGameplayEvents {
    private static final String SUBMERGED_TICKS = Tags.MOD_ID + ".drownedSubmergedTicks";
    private static final String CONVERSION_TICKS = Tags.MOD_ID + ".drownedConversionTicks";
    public static final String CONVERTING = Tags.MOD_ID + ".drownedConverting";
    private static final String TURTLE_AI = Tags.MOD_ID + ".turtleZombieAi";
    private static Biome.SpawnListEntry dripstoneDrownedSpawn;

    private AquaticGameplayEvents() {
    }

    public static void installBridges() {
        AquaticBonemealBridge.install((stack, world, pos, state) ->
                RFCUnderwaterBonemeal.grow(stack, world, pos, null));
        registerDispenserBuckets();
    }

    @SubscribeEvent
    public static void onEntityJoinWorld(EntityJoinWorldEvent event) {
        if (!(event.getEntity() instanceof EntityCreature)
                || event.getEntity() instanceof EntityPigZombie
                || !AquaticItems.isTurtleEnabled()) {
            return;
        }
        EntityCreature creature =
                (EntityCreature) event.getEntity();
        if (RFCConfig.isConfiguredEntity(RFCConfig.turtleEggDestroyingMobs, creature)
                || RFCConfig.isConfiguredEntity(RFCConfig.turtleBabyPredatorMobs, creature)) {
            addTurtleTargeting(creature);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onPotentialSpawns(WorldEvent.PotentialSpawns event) {
        if (event.getType() != EnumCreatureType.MONSTER
                || !AquaticEntities.isLocalDrownedEnabled()
                || RFCConfig.drownedDripstoneCaveSpawnWeight <= 0
                || RFCVerticalBiomeManager
                .getBiome(event.getWorld(), event.getPos())
                != RFCVerticalBiome.DRIPSTONE_CAVES) {
            return;
        }
        Iterator<Biome.SpawnListEntry> iterator = event.getList().iterator();
        while (iterator.hasNext()) {
            if (iterator.next().entityClass == EntityDrowned.class) {
                iterator.remove();
            }
        }
        event.getList().add(dripstoneSpawn());
    }

    @SubscribeEvent
    public static void onZombieDrownedConversion(LivingUpdateEvent event) {
        if (event.getEntityLiving().world.isRemote) {
            return;
        }
        EntityLivingBase source = event.getEntityLiving();
        if (!source.isEntityAlive()
                || source instanceof EntityLiving && ((EntityLiving) source).isAIDisabled()) {
            return;
        }
        ResourceLocation targetId = RFCConfig.getDrownedTransformationTarget(source);
        if (targetId == null || targetId.equals(AquaticEntities.DROWNED_ID)
                && !AquaticEntities.isLocalDrownedEnabled()) {
            syncDrowned(source, false);
            return;
        }
        NBTTagCompound data = source.getEntityData();
        if (!source.isInsideOfMaterial(Material.WATER)) {
            data.setInteger(SUBMERGED_TICKS, -1);
            data.removeTag(CONVERSION_TICKS);
            syncDrowned(source, false);
            return;
        }
        if (data.hasKey(CONVERSION_TICKS, 3)) {
            syncDrowned(source, true);
            int ticks = data.getInteger(CONVERSION_TICKS) - 1;
            if (ticks < 0) {
                if (EntityDrowned.convertFrom(source, targetId)) {
                    if (!source.isSilent()) {
                        source.world.playSound(null, new BlockPos(source),
                                AquaticSounds.ZOMBIE_CONVERTED_TO_DROWNED,
                                SoundCategory.HOSTILE, 1.0F, 1.0F);
                    }
                } else {
                    data.setInteger(CONVERSION_TICKS, ticks);
                }
            } else {
                data.setInteger(CONVERSION_TICKS, ticks);
            }
            return;
        }
        int submerged = data.getInteger(SUBMERGED_TICKS) + 1;
        data.setInteger(SUBMERGED_TICKS, submerged);
        if (submerged >= 600) {
            data.setInteger(CONVERSION_TICKS, 300);
            syncDrowned(source, true);
        } else {
            syncDrowned(source, false);
        }
    }

    @SubscribeEvent
    public static void onTrackDrowned(PlayerEvent.StartTracking event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP
                && event.getTarget() instanceof EntityLivingBase) {
            RFCNetwork.sendDrownedConverting((EntityPlayerMP) event.getEntityPlayer(),
                    (EntityLivingBase) event.getTarget(),
                    event.getTarget().getEntityData().getBoolean(CONVERTING));
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onShearsStopKelp(PlayerInteractEvent.RightClickBlock event) {
        if (!RFCConfig.shearsStopPlantGrowth
                || !(event.getItemStack().getItem() instanceof ItemShears)
                || event.getWorld().isRemote) {
            return;
        }
        IBlockState state = event.getWorld().getBlockState(event.getPos());
        if (!(state.getBlock() instanceof BlockKelpHead)
                || !BlockKelpHead.stopGrowth(event.getWorld(), event.getPos(), state)) {
            return;
        }
        event.getWorld().playSound(null, event.getPos(),
                SoundEvents.ENTITY_SHEEP_SHEAR,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
        if (!event.getEntityPlayer().capabilities.isCreativeMode) {
            event.getItemStack().damageItem(1, event.getEntityPlayer());
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    private static void syncDrowned(EntityLivingBase entity, boolean converting) {
        if (entity.getEntityData().getBoolean(CONVERTING) != converting) {
            entity.getEntityData().setBoolean(CONVERTING, converting);
            RFCNetwork.sendDrownedConverting(entity, converting);
        }
    }

    private static Biome.SpawnListEntry dripstoneSpawn() {
        if (dripstoneDrownedSpawn == null
                || dripstoneDrownedSpawn.itemWeight != RFCConfig.drownedDripstoneCaveSpawnWeight) {
            dripstoneDrownedSpawn = new Biome.SpawnListEntry(EntityDrowned.class,
                    RFCConfig.drownedDripstoneCaveSpawnWeight, 4, 4);
        }
        return dripstoneDrownedSpawn;
    }

    private static void addTurtleTargeting(EntityCreature creature) {
        if (creature.getEntityData().getBoolean(TURTLE_AI)) {
            return;
        }
        if (RFCConfig.isConfiguredEntity(RFCConfig.turtleEggDestroyingMobs, creature)) {
            creature.tasks.addTask(4, new EntityAITrampleTurtleEgg(creature));
        }
        if (RFCConfig.isConfiguredEntity(RFCConfig.turtleBabyPredatorMobs, creature)) {
            creature.targetTasks.addTask(5,
                    new EntityAINearestAttackableTarget<EntityLivingBase>(creature,
                            EntityLivingBase.class, 10, true, false,
                            new Predicate<EntityLivingBase>() {
                                @Override
                                public boolean apply(EntityLivingBase target) {
                                    return RFCConfig.isTurtleEntity(target)
                                            && target instanceof EntityAgeable
                                            && ((EntityAgeable) target).isChild()
                                            && !target.isInWater();
                                }
                            }));
        }
        creature.getEntityData().setBoolean(TURTLE_AI, true);
    }

    private static void registerDispenserBuckets() {
        for (Item item : AquaticItems.FISH_BUCKETS) {
            final ItemFishBucket bucket =
                    (ItemFishBucket) item;
            BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(item,
                    new BehaviorDefaultDispenseItem() {
                        @Override
                        protected ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                            EnumFacing facing = source.getBlockState()
                                    .getValue(BlockDispenser.FACING);
                            BlockPos target = source.getBlockPos().offset(facing);
                            World world = source.getWorld();
                            ItemStack data = stack.copy();
                            if (!bucket.tryPlaceContainedLiquid(null, world, target)) {
                                return super.dispenseStack(source, stack);
                            }
                            if (!world.isRemote) {
                                bucket.spawnFish(world, target, data);
                            }
                            stack.shrink(1);
                            if (stack.isEmpty()) {
                                return new ItemStack(Items.BUCKET);
                            }
                            ItemStack remainder = new ItemStack(Items.BUCKET);
                            if (source.getBlockState().getBlock() instanceof BlockDispenser) {
                                return super.dispenseStack(source, stack);
                            }
                            return remainder;
                        }
                    });
        }
    }
}
