/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagDouble
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.template.PlacementSettings
 *  net.minecraft.world.gen.structure.template.Template
 *  net.minecraft.world.gen.structure.template.Template$EntityInfo
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.List;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;
import xy177.farmersfuturedelight.common.registry.FFDZombieVillagerState;

final class FFDJigsawEntities {
    private FFDJigsawEntities() {
    }

    static void place(World world, Template template, BlockPos origin, PlacementSettings settings) {
        if (settings.func_186221_e()) {
            return;
        }
        List entities = (List)ObfuscationReflectionHelper.getPrivateValue(Template.class, (Object)template, (String)"field_186271_b");
        StructureBoundingBox bounds = settings.func_186213_g();
        for (Template.EntityInfo info : entities) {
            BlockPos blockPosition = origin.func_177971_a((Vec3i)Template.func_186266_a((PlacementSettings)settings, (BlockPos)info.field_186248_b));
            if (bounds != null && !bounds.func_175898_b((Vec3i)blockPosition)) continue;
            Vec3d local = FFDJigsawEntities.transform(info.field_186247_a, settings.func_186212_b(), settings.func_186215_c());
            Vec3d position = local.func_72441_c((double)origin.func_177958_n(), (double)origin.func_177956_o(), (double)origin.func_177952_p());
            FFDJigsawEntities.spawn(world, info.field_186249_c.func_74737_b(), position, settings.func_186212_b(), settings.func_186215_c(), null, 0);
        }
    }

    private static void spawn(World world, NBTTagCompound data, Vec3d position, Mirror mirror, Rotation rotation, Entity mount, int depth) {
        FFDCompat.Feature provider;
        if (depth > 16) {
            throw new IllegalArgumentException("Structure entity passenger limit exceeded");
        }
        String identifier = data.func_74779_i("id");
        boolean allay = FFDEntities.ALLAY_ID.toString().equals(identifier);
        if (allay && FFDConfig.allayMode == FFDConfig.FeatureMode.DISABLED) {
            return;
        }
        boolean piglin = FFDEntities.PIGLIN_ID.toString().equals(identifier);
        boolean brute = FFDEntities.PIGLIN_BRUTE_ID.toString().equals(identifier);
        boolean hoglin = FFDEntities.HOGLIN_ID.toString().equals(identifier);
        FFDCompat.Feature feature = allay && !FFDEntities.isLocalAllayEnabled() ? FFDCompat.Feature.ALLAY : (piglin && !FFDEntities.isLocalPiglinEnabled() ? FFDCompat.Feature.PIGLIN : (brute && !FFDEntities.isLocalPiglinBruteEnabled() ? FFDCompat.Feature.PIGLIN_BRUTE : (hoglin && !FFDEntities.isLocalHoglinEnabled() ? FFDCompat.Feature.HOGLIN : (provider = FFDEntities.CAT_ID.toString().equals(identifier) && !FFDEntities.isLocalCatEnabled() ? FFDCompat.Feature.CAT : null))));
        if (provider != null) {
            EntityEntry external = FFDCompat.getExternalEntityEntry(provider, new ResourceLocation(identifier).func_110623_a());
            if (external == null) {
                return;
            }
            data.func_74778_a("id", external.getRegistryName().toString());
        }
        data.func_82580_o("UUIDMost");
        data.func_82580_o("UUIDLeast");
        data.func_82580_o("UUID");
        NBTTagList coordinates = new NBTTagList();
        coordinates.func_74742_a((NBTBase)new NBTTagDouble(position.field_72450_a));
        coordinates.func_74742_a((NBTBase)new NBTTagDouble(position.field_72448_b));
        coordinates.func_74742_a((NBTBase)new NBTTagDouble(position.field_72449_c));
        data.func_74782_a("Pos", (NBTBase)coordinates);
        Entity entity = EntityList.func_75615_a((NBTTagCompound)data, (World)world);
        if (entity == null) {
            throw new IllegalArgumentException("Unknown structure entity " + identifier);
        }
        entity.func_184221_a(UUID.randomUUID());
        float yaw = entity.func_184217_a(mirror) + entity.field_70177_z - entity.func_184229_a(rotation);
        entity.func_70012_b(position.field_72450_a, position.field_72448_b, position.field_72449_c, yaw, entity.field_70125_A);
        if (entity instanceof EntityLiving) {
            EntityLiving living = (EntityLiving)entity;
            living.field_70761_aq = yaw;
            living.field_70759_as = yaw;
            if (entity instanceof EntityPillager) {
                FFDRaidCaptains.prepareSpawn(living, "structure");
            }
            if (entity instanceof EntityVillager) {
                ((EntityVillager)entity).func_190672_a(world.func_175649_E(entity.func_180425_c()), null, false);
            } else if (entity.getClass() == EntityZombieVillager.class) {
                EntityZombieVillager zombie = (EntityZombieVillager)entity;
                VillagerRegistry.VillagerProfession profession = zombie.getForgeProfession();
                living.func_180482_a(world.func_175649_E(entity.func_180425_c()), null);
                if (data.func_150297_b("Profession", 99) || data.func_150297_b("ProfessionName", 8)) {
                    zombie.setForgeProfession(profession);
                }
                FFDZombieVillagerState.initializeStructure(zombie, data);
            } else {
                living.func_180482_a(world.func_175649_E(entity.func_180425_c()), null);
                if (piglin || brute || hoglin) {
                    if (data.func_74767_n("PersistenceRequired")) {
                        living.func_110163_bv();
                    }
                    if (living instanceof EntityPiglin) {
                        ((EntityPiglin)living).setBaby(data.func_74767_n("IsBaby"));
                    }
                    if (living instanceof EntityHoglin) {
                        ((EntityHoglin)living).func_70873_a(data.func_74762_e("Age"));
                    }
                    FFDJigsawEntities.restoreEquipment(living, data.func_150295_c("HandItems", 10), EntityEquipmentSlot.MAINHAND, EntityEquipmentSlot.OFFHAND);
                    FFDJigsawEntities.restoreEquipment(living, data.func_150295_c("ArmorItems", 10), EntityEquipmentSlot.FEET, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.HEAD);
                }
            }
        }
        if (!world.func_72838_d(entity)) {
            return;
        }
        if (mount != null) {
            entity.func_184205_a(mount, true);
        }
        NBTTagList passengers = data.func_150295_c("Passengers", 10);
        for (int index = 0; index < passengers.func_74745_c(); ++index) {
            FFDJigsawEntities.spawn(world, passengers.func_150305_b(index).func_74737_b(), position, mirror, rotation, entity, depth + 1);
        }
    }

    private static void restoreEquipment(EntityLiving entity, NBTTagList equipment, EntityEquipmentSlot ... slots) {
        for (int index = 0; index < slots.length && index < equipment.func_74745_c(); ++index) {
            NBTTagCompound encoded = equipment.func_150305_b(index);
            if (!encoded.func_150297_b("id", 8)) continue;
            ItemStack stack = new ItemStack(encoded);
            if (stack.func_190926_b()) {
                stack = FFDModernItemLookup.resolve(encoded.func_74779_i("id"));
            }
            if (stack.func_190926_b()) continue;
            entity.func_184201_a(slots[index], stack);
        }
    }

    private static Vec3d transform(Vec3d vector, Mirror mirror, Rotation rotation) {
        double horizontal = mirror == Mirror.FRONT_BACK ? 1.0 - vector.field_72450_a : vector.field_72450_a;
        double depth = mirror == Mirror.LEFT_RIGHT ? 1.0 - vector.field_72449_c : vector.field_72449_c;
        switch (rotation) {
            case CLOCKWISE_90: {
                return new Vec3d(1.0 - depth, vector.field_72448_b, horizontal);
            }
            case COUNTERCLOCKWISE_90: {
                return new Vec3d(depth, vector.field_72448_b, 1.0 - horizontal);
            }
            case CLOCKWISE_180: {
                return new Vec3d(1.0 - horizontal, vector.field_72448_b, 1.0 - depth);
            }
        }
        return new Vec3d(horizontal, vector.field_72448_b, depth);
    }
}

