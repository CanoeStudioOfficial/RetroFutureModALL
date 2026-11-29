/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.monster.EntityVindicator
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketSoundEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldEntitySpawner
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.raid.RaidDefaults;
import xy177.farmersfuturedelight.common.raid.RaidInstance;
import xy177.farmersfuturedelight.common.raid.RaidVillages;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;

final class RaidWaveSpawner {
    private RaidWaveSpawner() {
    }

    @Nullable
    static BlockPos findPosition(RaidInstance instance, int attempts) {
        return RaidWaveSpawner.findPosition(instance, attempts, instance.cooldown() / 20);
    }

    @Nullable
    static BlockPos findPosition(RaidInstance instance, int attempts, int seconds) {
        WorldServer world = instance.world();
        RaidScriptRules rules = instance.definition.getScriptRules();
        if (rules != null && rules.hasGeometry()) {
            for (int attempt = 0; attempt < attempts; ++attempt) {
                BlockPos position;
                double radius = rules.size() / 2.0;
                int horizontalX = instance.center.func_177958_n() + MathHelper.func_76128_c((double)((world.field_73012_v.nextDouble() * 2.0 - 1.0) * radius));
                int horizontalZ = instance.center.func_177952_p() + MathHelper.func_76128_c((double)((world.field_73012_v.nextDouble() * 2.0 - 1.0) * radius));
                if (!world.func_175667_e(new BlockPos(horizontalX, instance.center.func_177956_o(), horizontalZ)) || !instance.contains(position = new BlockPos(horizontalX, world.func_189649_b(horizontalX, horizontalZ), horizontalZ)) || !world.func_175723_af().func_177746_a(position) || !world.func_175707_a(position.func_177982_a(-1, 0, -1), position.func_177982_a(1, 1, 1)) || !FFDRaidManager.isTicking(world, position) || !WorldEntitySpawner.func_180267_a((EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND, (World)world, (BlockPos)position)) continue;
                return position;
            }
            return null;
        }
        float distance = Math.max(0.0f, 0.22f * (float)seconds - 0.24f);
        float start = world.field_73012_v.nextFloat() * ((float)Math.PI * 2);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            float angle = start + (float)Math.PI * (float)attempt / 8.0f;
            int spread = seconds <= 2 ? 8 : 1 + MathHelper.func_76123_f((float)(distance * 2.0f));
            int horizontalX = instance.center.func_177958_n() + MathHelper.func_76141_d((float)(MathHelper.func_76134_b((float)angle) * 32.0f * distance)) + world.field_73012_v.nextInt(spread * 2 + 1) - spread;
            int horizontalZ = instance.center.func_177952_p() + MathHelper.func_76141_d((float)(MathHelper.func_76126_a((float)angle) * 32.0f * distance)) + world.field_73012_v.nextInt(spread * 2 + 1) - spread;
            BlockPos column = new BlockPos(horizontalX, instance.center.func_177956_o(), horizontalZ);
            if (!world.func_175707_a(column.func_177982_a(-10, 0, -10), column.func_177982_a(10, 0, 10))) continue;
            BlockPos position = new BlockPos(horizontalX, world.func_189649_b(horizontalX, horizontalZ), horizontalZ);
            if (seconds > 7 && RaidVillages.isVillage(world, position) || !RaidWaveSpawner.validVillagePosition(instance, position)) continue;
            return position;
        }
        return null;
    }

    static boolean validVillagePosition(RaidInstance instance, BlockPos position) {
        WorldServer world = instance.world();
        return Math.abs(position.func_177956_o() - instance.center.func_177956_o()) <= 96 && world.func_175723_af().func_177746_a(position) && FFDRaidManager.isTicking(world, position) && (WorldEntitySpawner.func_180267_a((EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND, (World)world, (BlockPos)position) || world.func_180495_p(position.func_177977_b()).func_177230_c() == Blocks.field_150431_aC && world.func_175623_d(position));
    }

    static List<Spawned> spawn(RaidInstance instance, RaidEventDefinition.Wave wave, BlockPos position) {
        ArrayList<Spawned> entities = new ArrayList<Spawned>();
        WorldServer world = instance.world();
        try {
            for (RaidEventDefinition.Participant participant : wave.getParticipants()) {
                RaidWaveSpawner.create(instance, participant, position, null, entities);
            }
            for (Spawned spawned : entities) {
                if (instance.manager.owns(spawned.entity.func_110124_au())) {
                    throw new IllegalStateException("Duplicate raid participant UUID");
                }
                FFDRaidCaptains.markToroQuestRaidOrPatrol(spawned.entity);
                if (world.func_72838_d((Entity)spawned.entity)) continue;
                throw new RejectedSpawn("Raid entity join was rejected: " + EntityList.func_191301_a((Entity)spawned.entity) + " at " + position);
            }
            return entities;
        }
        catch (RuntimeException exception) {
            for (Spawned spawned : entities) {
                spawned.entity.func_184210_p();
                spawned.entity.func_70106_y();
                world.func_72900_e((Entity)spawned.entity);
            }
            throw exception;
        }
    }

    private static void create(RaidInstance instance, RaidEventDefinition.Participant participant, BlockPos position, @Nullable EntityLiving vehicle, List<Spawned> entities) {
        WorldServer world = instance.world();
        for (int count = 0; count < participant.getCount(); ++count) {
            Entity created = EntityList.func_188429_b((ResourceLocation)participant.getEntity(), (World)world);
            if (!(created instanceof EntityLiving)) {
                throw new IllegalArgumentException("Cannot instantiate raid mob " + participant.getEntity());
            }
            EntityLiving entity = (EntityLiving)created;
            entities.add(new Spawned(entity, participant.isLeader()));
            entity.func_70012_b((double)position.func_177958_n() + 0.5, (double)position.func_177956_o() + 1.0, (double)position.func_177952_p() + 0.5, 0.0f, 0.0f);
            FFDRaidCaptains.prepareSpawn(entity, "event");
            Event.Result allowed = ForgeEventFactory.canEntitySpawn((EntityLiving)entity, (World)world, (float)((float)entity.field_70165_t), (float)((float)entity.field_70163_u), (float)((float)entity.field_70161_v), null);
            if (allowed == Event.Result.DENY) {
                throw new RejectedSpawn("Raid spawn rejected by spawn rules: " + participant.getEntity() + " at " + position);
            }
            if (!ForgeEventFactory.doSpecialSpawn((EntityLiving)entity, (World)world, (float)((float)entity.field_70165_t), (float)((float)entity.field_70163_u), (float)((float)entity.field_70161_v), null)) {
                entity.func_180482_a(world.func_175649_E(position), null);
            }
            if (instance.builtIn) {
                RaidWaveSpawner.buffs(instance, entity);
            }
            NBTTagCompound nbt = entity.func_189511_e(new NBTTagCompound());
            nbt.func_179237_a(participant.getNbt());
            entity.func_70020_e(nbt);
            if (!entity.func_70089_S() || !Float.isFinite(entity.func_110143_aJ())) {
                throw new IllegalArgumentException("Raid NBT produced invalid health " + participant.getEntity());
            }
            if (!entity.func_70058_J()) {
                throw new ObstructedSpawn();
            }
            entity.field_70122_E = true;
            if (participant.isLeader()) {
                FFDRaidCaptains.setLeader(entity, true);
            }
            if (vehicle != null && !entity.func_184205_a((Entity)vehicle, true)) {
                throw new IllegalArgumentException("Raid passenger could not mount its vehicle");
            }
            for (RaidEventDefinition.Participant passenger : participant.getPassengers()) {
                RaidWaveSpawner.create(instance, passenger, position, entity, entities);
            }
        }
    }

    private static void buffs(RaidInstance instance, EntityLiving entity) {
        float odds = instance.omenLevel >= 5 ? 0.75f : (instance.omenLevel == 4 ? 0.5f : (instance.omenLevel == 3 ? 0.25f : (instance.omenLevel == 2 ? 0.1f : 0.0f)));
        int wave = instance.wave + 1;
        if (entity instanceof EntityPillager || RaidDefaults.isPillager(entity)) {
            if (entity.func_70681_au().nextFloat() <= odds && wave > 3) {
                ItemStack crossbow = FFDItems.effectiveStack(FFDItems.CROSSBOW);
                if (crossbow.func_190926_b()) {
                    return;
                }
                Enchantment enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(FFDEnchantments.QUICK_CHARGE.getRegistryName());
                if (enchantment == null) {
                    enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation("futuremc:quick_charge"));
                }
                if (enchantment != null) {
                    crossbow.func_77966_a(enchantment, wave > 5 ? 2 : 1);
                }
                entity.func_184201_a(EntityEquipmentSlot.MAINHAND, crossbow);
            }
        } else if (entity instanceof EntityVindicator) {
            ItemStack axe = new ItemStack(Items.field_151036_c);
            if (entity.func_70681_au().nextFloat() <= odds) {
                axe.func_77966_a(Enchantments.field_185302_k, wave > 5 ? 2 : 1);
            }
            entity.func_184201_a(EntityEquipmentSlot.MAINHAND, axe);
        }
    }

    static void horn(RaidInstance instance, BlockPos position) {
        WorldServer world = instance.world();
        for (EntityPlayerMP player : world.func_175661_b(EntityPlayerMP.class, candidate -> true)) {
            double horizontalZ;
            double horizontalX = (double)position.func_177958_n() + 0.5 - player.field_70165_t;
            double distance = Math.sqrt(horizontalX * horizontalX + (horizontalZ = (double)position.func_177952_p() + 0.5 - player.field_70161_v) * horizontalZ);
            if (distance > 64.0 && instance.manager.nearby(player.func_180425_c(), null, true) != instance) continue;
            double soundX = distance == 0.0 ? player.field_70165_t : player.field_70165_t + 13.0 * horizontalX / distance;
            double soundZ = distance == 0.0 ? player.field_70161_v : player.field_70161_v + 13.0 * horizontalZ / distance;
            player.field_71135_a.func_147359_a((Packet)new SPacketSoundEffect(FFDRaidContent.RAID_HORN, SoundCategory.NEUTRAL, soundX, player.field_70163_u, soundZ, 64.0f, 1.0f));
        }
    }

    static final class Spawned {
        final EntityLiving entity;
        final boolean leader;

        Spawned(EntityLiving entity, boolean leader) {
            this.entity = entity;
            this.leader = leader;
        }
    }

    static final class RejectedSpawn
    extends IllegalStateException {
        private RejectedSpawn(String message) {
            super(message);
        }
    }

    static final class ObstructedSpawn
    extends IllegalStateException {
        private ObstructedSpawn() {
            super("Raid spawn position is obstructed");
        }
    }
}

