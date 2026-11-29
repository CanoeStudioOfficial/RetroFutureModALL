/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.AbstractIllager
 *  net.minecraft.entity.monster.EntityWitch
 *  net.minecraft.entity.monster.IMob
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingDropsEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.raid;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityRavager;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.core.FFDToroQuestSpawnTransformer;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRaidCaptains {
    private static final String LEADER_TAG = "farmers_future_delight:patrol_leader";
    private static final String SPAWN_REASON_TAG = "farmers_future_delight:patrol_spawn_reason";
    private static final String TORO_QUEST_SPAWN_TAG = "farmers_future_delight:toroquest_raid_or_patrol";
    private static final String COMPONENTS_TAG = "farmers_future_delight:structure_components";
    private static final String DIED_IN_RAID_TAG = "farmers_future_delight:died_in_raid";

    private FFDRaidCaptains() {
    }

    public static boolean isRaider(EntityLivingBase entity) {
        return entity instanceof AbstractIllager || entity instanceof EntityWitch || FFDRaidManager.isParticipant(entity);
    }

    public static boolean canLead(EntityLivingBase entity) {
        return entity instanceof AbstractIllager && !(entity instanceof EntityRavager);
    }

    public static void prepareSpawn(EntityLiving entity, String reason) {
        entity.getEntityData().func_74778_a(SPAWN_REASON_TAG, reason);
    }

    static void markToroQuestRaidOrPatrol(EntityLiving entity) {
        if (FFDToroQuestSpawnTransformer.isActive() && entity instanceof IMob) {
            entity.getEntityData().func_74757_a(TORO_QUEST_SPAWN_TAG, true);
        }
    }

    public static boolean isToroQuestRaidOrPatrol(EntityJoinWorldEvent event) {
        Entity entity = event.getEntity();
        return entity instanceof IMob && entity.getEntityData().func_74767_n(TORO_QUEST_SPAWN_TAG);
    }

    public static boolean isEventSpawn(EntityLivingBase entity) {
        return "event".equals(entity.getEntityData().func_74779_i(SPAWN_REASON_TAG));
    }

    public static boolean isPatrolSpawn(EntityLivingBase entity) {
        return "patrol".equals(entity.getEntityData().func_74779_i(SPAWN_REASON_TAG));
    }

    public static void onInitialSpawn(EntityLiving entity) {
        NBTTagCompound data = entity.getEntityData();
        String reason = data.func_74779_i(SPAWN_REASON_TAG);
        data.func_82580_o(SPAWN_REASON_TAG);
        if (!"patrol".equals(reason) && !"event".equals(reason) && !"structure".equals(reason) && FFDRaidCaptains.canLead((EntityLivingBase)entity) && entity.func_70681_au().nextFloat() < 0.06f) {
            data.func_74757_a(LEADER_TAG, true);
        }
        if (FFDRaidCaptains.isLeader((EntityLivingBase)entity)) {
            FFDRaidCaptains.equipBanner(entity);
        }
    }

    public static boolean isLeader(EntityLivingBase entity) {
        return entity.getEntityData().func_74767_n(LEADER_TAG);
    }

    public static boolean isCaptain(EntityLivingBase entity) {
        return FFDRaidCaptains.isLeader(entity) && ItemStack.func_77989_b((ItemStack)entity.func_184582_a(EntityEquipmentSlot.HEAD), (ItemStack)FFDRaidCaptains.createBanner());
    }

    public static boolean hasOminousBanner(EntityLivingBase entity) {
        ItemStack banner = entity.func_184582_a(EntityEquipmentSlot.HEAD);
        if (banner.func_77973_b() != Items.field_179564_cE || banner.func_77960_j() != EnumDyeColor.WHITE.func_176767_b()) {
            return false;
        }
        NBTTagCompound block = banner.func_179543_a("BlockEntityTag");
        NBTTagCompound expected = FFDRaidCaptains.createBanner().func_179543_a("BlockEntityTag");
        return block != null && expected.func_150295_c("Patterns", 10).equals((Object)block.func_150295_c("Patterns", 10)) && "block.minecraft.ominous_banner".equals(block.func_74775_l("ForgeData").func_74775_l(COMPONENTS_TAG).func_74775_l("minecraft:item_name").func_74779_i("translate"));
    }

    public static void setLeader(EntityLiving entity, boolean leader) {
        entity.getEntityData().func_74757_a(LEADER_TAG, leader);
        if (leader) {
            FFDRaidCaptains.equipBanner(entity);
        }
    }

    private static void equipBanner(EntityLiving entity) {
        entity.func_184201_a(EntityEquipmentSlot.HEAD, FFDRaidCaptains.createBanner());
        entity.func_184642_a(EntityEquipmentSlot.HEAD, 2.0f);
    }

    public static ItemStack createBanner() {
        ItemStack banner = new ItemStack(Items.field_179564_cE, 1, EnumDyeColor.WHITE.func_176767_b());
        NBTTagList patterns = new NBTTagList();
        FFDRaidCaptains.addPattern(patterns, "mr", EnumDyeColor.CYAN);
        FFDRaidCaptains.addPattern(patterns, "bs", EnumDyeColor.SILVER);
        FFDRaidCaptains.addPattern(patterns, "cs", EnumDyeColor.GRAY);
        FFDRaidCaptains.addPattern(patterns, "bo", EnumDyeColor.SILVER);
        FFDRaidCaptains.addPattern(patterns, "ms", EnumDyeColor.BLACK);
        FFDRaidCaptains.addPattern(patterns, "hh", EnumDyeColor.SILVER);
        FFDRaidCaptains.addPattern(patterns, "mc", EnumDyeColor.SILVER);
        FFDRaidCaptains.addPattern(patterns, "bo", EnumDyeColor.BLACK);
        NBTTagCompound block = banner.func_190925_c("BlockEntityTag");
        block.func_74782_a("Patterns", (NBTBase)patterns);
        NBTTagCompound components = new NBTTagCompound();
        NBTTagCompound name = new NBTTagCompound();
        name.func_74778_a("translate", "block.minecraft.ominous_banner");
        components.func_74782_a("minecraft:item_name", (NBTBase)name);
        components.func_74778_a("minecraft:rarity", "uncommon");
        NBTTagCompound tooltip = new NBTTagCompound();
        NBTTagList hidden = new NBTTagList();
        hidden.func_74742_a((NBTBase)new NBTTagString("minecraft:banner_patterns"));
        tooltip.func_74782_a("hidden_components", (NBTBase)hidden);
        components.func_74782_a("minecraft:tooltip_display", (NBTBase)tooltip);
        NBTTagCompound custom = new NBTTagCompound();
        custom.func_74782_a(COMPONENTS_TAG, (NBTBase)components);
        block.func_74782_a("ForgeData", (NBTBase)custom);
        return banner;
    }

    private static void addPattern(NBTTagList patterns, String pattern, EnumDyeColor color) {
        NBTTagCompound entry = new NBTTagCompound();
        entry.func_74778_a("Pattern", pattern);
        entry.func_74768_a("Color", color.func_176767_b());
        patterns.func_74742_a((NBTBase)entry);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDrops(LivingDropsEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.field_70170_p.field_72995_K || !FFDRaidCaptains.isCaptain(entity) || FFDRaidManager.isParticipant(entity) || entity.getEntityData().func_74767_n(DIED_IN_RAID_TAG) || entity.field_70170_p instanceof WorldServer && FFDRaidManager.hasActiveRaid((WorldServer)entity.field_70170_p, entity.func_180425_c()) || !entity.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
            return;
        }
        WorldServer world = (WorldServer)entity.field_70170_p;
        LootContext context = FFDEntityLootTables.deathContext(world, entity, event.getSource(), event.isRecentlyHit());
        for (ItemStack stack : world.func_184146_ak().func_186521_a(FFDEntityLootTables.RAID_CAPTAIN).func_186462_a(entity.func_70681_au(), context)) {
            event.getDrops().add(new EntityItem((World)world, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, stack));
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onDying(LivingDeathEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!entity.field_70170_p.field_72995_K) {
            entity.getEntityData().func_74757_a(DIED_IN_RAID_TAG, FFDRaidManager.isParticipant(entity));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onKilled(LivingDeathEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!entity.field_70170_p.field_72995_K && FFDRaidCaptains.isRaider(entity) && FFDRaidCaptains.hasOminousBanner(entity) && event.getSource().func_76346_g() instanceof EntityPlayerMP) {
            FFDAdvancements.VOLUNTARY_EXILE.trigger((EntityPlayerMP)event.getSource().func_76346_g());
        }
    }
}

