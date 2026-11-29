/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSerializationContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityMagmaCube
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.JsonUtils
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraft.world.storage.loot.LootEntry
 *  net.minecraft.world.storage.loot.LootEntryItem
 *  net.minecraft.world.storage.loot.LootPool
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraft.world.storage.loot.RandomValueRange
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.conditions.LootCondition$Serializer
 *  net.minecraft.world.storage.loot.conditions.LootConditionManager
 *  net.minecraft.world.storage.loot.conditions.RandomChanceWithLooting
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraft.world.storage.loot.functions.LootingEnchantBonus
 *  net.minecraft.world.storage.loot.functions.SetCount
 *  net.minecraft.world.storage.loot.functions.SetMetadata
 *  net.minecraft.world.storage.loot.functions.SetNBT
 *  net.minecraftforge.event.LootTableLoadEvent
 *  net.minecraftforge.event.entity.living.LivingDropsEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraft.world.storage.loot.conditions.RandomChanceWithLooting;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootingEnchantBonus;
import net.minecraft.world.storage.loot.functions.SetCount;
import net.minecraft.world.storage.loot.functions.SetMetadata;
import net.minecraft.world.storage.loot.functions.SetNBT;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.entity.EntityFrog;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDEntityLootTables {
    private static final Field ATTACKING_PLAYER = ObfuscationReflectionHelper.findField(EntityLivingBase.class, (String)"field_70717_bb");
    public static final ResourceLocation DROWNED = FFDEntityLootTables.table("drowned");
    public static final ResourceLocation COD = FFDEntityLootTables.table("cod");
    public static final ResourceLocation SALMON = FFDEntityLootTables.table("salmon");
    public static final ResourceLocation PUFFERFISH = FFDEntityLootTables.table("pufferfish");
    public static final ResourceLocation TROPICAL_FISH = FFDEntityLootTables.table("tropical_fish");
    public static final ResourceLocation DOLPHIN = FFDEntityLootTables.table("dolphin");
    public static final ResourceLocation PHANTOM = FFDEntityLootTables.table("phantom");
    public static final ResourceLocation TURTLE = FFDEntityLootTables.table("turtle");
    public static final ResourceLocation FROG = FFDEntityLootTables.table("frog");
    public static final ResourceLocation TADPOLE = FFDEntityLootTables.table("tadpole");
    public static final ResourceLocation WARDEN = FFDEntityLootTables.table("warden");
    public static final ResourceLocation FROGLIGHTS = FFDEntityLootTables.table("magma_cube_frog");
    public static final ResourceLocation GLOW_SQUID = FFDEntityLootTables.table("glow_squid");
    public static final ResourceLocation PANDA = FFDEntityLootTables.table("panda");
    public static final ResourceLocation CAT = FFDEntityLootTables.table("cat");
    public static final ResourceLocation PIGLIN = FFDEntityLootTables.table("piglin");
    public static final ResourceLocation PIGLIN_BRUTE = FFDEntityLootTables.table("piglin_brute");
    public static final ResourceLocation PIGLIN_BARTERING = new ResourceLocation("farmers_future_delight", "gameplay/piglin_bartering");
    public static final ResourceLocation STRIDER = FFDEntityLootTables.table("strider");
    public static final ResourceLocation HOGLIN = FFDEntityLootTables.table("hoglin");
    public static final ResourceLocation ZOGLIN = FFDEntityLootTables.table("zoglin");
    public static final ResourceLocation CAT_MORNING_GIFT = new ResourceLocation("farmers_future_delight", "gameplay/cat_morning_gift");
    public static final ResourceLocation PANDA_SNEEZE = new ResourceLocation("farmers_future_delight", "gameplay/panda_sneeze");
    public static final ResourceLocation SNIFFER_DIGGING = new ResourceLocation("farmers_future_delight", "gameplay/sniffer_digging");
    public static final ResourceLocation RAID_CAPTAIN = new ResourceLocation("farmers_future_delight", "gameplay/raid_captain");
    public static final ResourceLocation CREEPER_MUSIC_DISCS = new ResourceLocation("farmers_future_delight", "gameplay/creeper_music_discs");

    private FFDEntityLootTables() {
    }

    private static ResourceLocation table(String name) {
        return new ResourceLocation("farmers_future_delight", "entities/" + name);
    }

    public static void register() {
        for (ResourceLocation name : new ResourceLocation[]{DROWNED, COD, SALMON, PUFFERFISH, TROPICAL_FISH, DOLPHIN, PHANTOM, TURTLE, FROG, TADPOLE, WARDEN, FROGLIGHTS, GLOW_SQUID, PANDA, CAT, CAT_MORNING_GIFT, PANDA_SNEEZE, SNIFFER_DIGGING, RAID_CAPTAIN, CREEPER_MUSIC_DISCS, FFDEntityLootTables.table("pillager"), FFDEntityLootTables.table("ravager"), FFDEntityLootTables.table("camel"), HOGLIN, ZOGLIN, STRIDER, PIGLIN, PIGLIN_BRUTE, PIGLIN_BARTERING}) {
            if (LootTableList.func_186374_a().contains(name)) continue;
            LootTableList.func_186375_a((ResourceLocation)name);
        }
        LootConditionManager.func_186639_a((LootCondition.Serializer)new DamageType.Serializer());
        LootConditionManager.func_186639_a((LootCondition.Serializer)new PlayerCredit.Serializer());
        LootConditionManager.func_186639_a((LootCondition.Serializer)new FrogVariant.Serializer());
    }

    @SubscribeEvent
    public static void onFrogKill(LivingDropsEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        if (!(victim instanceof EntityMagmaCube && ((EntityMagmaCube)victim).func_70809_q() == 1 && event.getSource().func_76346_g() instanceof EntityFrog && victim.field_70170_p instanceof WorldServer && victim.field_70170_p.func_82736_K().func_82766_b("doMobLoot"))) {
            return;
        }
        WorldServer world = (WorldServer)victim.field_70170_p;
        LootContext context = FFDEntityLootTables.deathContext(world, victim, event.getSource(), event.isRecentlyHit());
        for (ItemStack stack : world.func_184146_ak().func_186521_a(FROGLIGHTS).func_186462_a(victim.func_70681_au(), context)) {
            EntityItem drop = new EntityItem((World)world, victim.field_70165_t, victim.field_70163_u, victim.field_70161_v, stack);
            drop.func_174869_p();
            event.getDrops().add(drop);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onLoad(LootTableLoadEvent event) {
        LootPool pool;
        if (DROWNED.equals((Object)event.getName())) {
            FFDEntityLootTables.addPool(event, "copper_ingot", FFDItems.effectiveStack(FFDItems.COPPER_INGOT), new LootFunction[0], new LootCondition[]{new PlayerCredit(), new RandomChanceWithLooting(0.11f, 0.02f)});
        } else if (PHANTOM.equals((Object)event.getName())) {
            FFDEntityLootTables.addPool(event, "phantom_membrane", FFDItems.effectiveStack(FFDItems.PHANTOM_MEMBRANE), FFDEntityLootTables.counted(0.0f, 1.0f), new LootCondition[]{new PlayerCredit()});
        } else if (GLOW_SQUID.equals((Object)event.getName())) {
            FFDEntityLootTables.addPool(event, "glow_ink_sac", FFDItems.effectiveStack(FFDItems.GLOW_INK_SAC), FFDEntityLootTables.counted(1.0f, 3.0f), new LootCondition[0]);
        } else if (TURTLE.equals((Object)event.getName())) {
            Item seagrass = EntityTurtle.getPrimarySeagrassItem();
            if (seagrass != null) {
                FFDEntityLootTables.addPool(event, "seagrass", new ItemStack(seagrass), FFDEntityLootTables.counted(0.0f, 2.0f), new LootCondition[0]);
            }
        } else if (PANDA.equals((Object)event.getName())) {
            FFDEntityLootTables.addPool(event, "bamboo", FFDItems.effectiveStack(FFDItems.BAMBOO), new LootFunction[0], new LootCondition[0]);
        } else if (CAT.equals((Object)event.getName())) {
            FFDEntityLootTables.addPool(event, "string", new ItemStack(Items.field_151007_F), FFDEntityLootTables.counted(0.0f, 2.0f), new LootCondition[0]);
        } else if (CAT_MORNING_GIFT.equals((Object)event.getName()) && (pool = event.getTable().getPool("main")) != null && pool.getEntry("phantom_membrane") == null) {
            ItemStack membrane = FFDItems.effectiveStack(FFDItems.PHANTOM_MEMBRANE);
            if (membrane.func_190926_b()) {
                membrane = new ItemStack(Items.field_151007_F);
            }
            pool.addEntry((LootEntry)FFDEntityLootTables.entry("phantom_membrane", membrane, 2, new LootFunction[0]));
        }
    }

    private static LootFunction[] counted(float min, float max) {
        return new LootFunction[]{new SetCount(new LootCondition[0], new RandomValueRange(min, max)), new LootingEnchantBonus(new LootCondition[0], new RandomValueRange(0.0f, 1.0f), 0)};
    }

    public static LootContext deathContext(WorldServer world, EntityLivingBase entity, DamageSource source, boolean recentlyHit) {
        LootContext.Builder context = new LootContext.Builder(world).func_186472_a((Entity)entity).func_186473_a(source);
        try {
            EntityPlayer player = (EntityPlayer)ATTACKING_PLAYER.get(entity);
            if (recentlyHit && player != null) {
                context.func_186470_a(player).func_186469_a(player.func_184817_da());
            }
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
        return context.func_186471_a();
    }

    private static void addPool(LootTableLoadEvent event, String name, ItemStack stack, LootFunction[] functions, LootCondition[] conditions) {
        if (stack.func_190926_b() || event.getTable().getPool(name) != null) {
            return;
        }
        event.getTable().addPool(new LootPool((LootEntry[])new LootEntryItem[]{FFDEntityLootTables.entry(name, stack, 1, functions)}, conditions, new RandomValueRange(1.0f), new RandomValueRange(0.0f), name));
    }

    private static LootEntryItem entry(String name, ItemStack stack, int weight, LootFunction[] functions) {
        ArrayList<Object> all = new ArrayList<Object>();
        if (stack.func_77960_j() != 0) {
            all.add(new SetMetadata(new LootCondition[0], new RandomValueRange((float)stack.func_77960_j())));
        }
        if (stack.func_77942_o()) {
            all.add(new SetNBT(new LootCondition[0], stack.func_77978_p().func_74737_b()));
        }
        all.addAll(Arrays.asList(functions));
        return new LootEntryItem(stack.func_77973_b(), weight, 0, all.toArray(new LootFunction[0]), new LootCondition[0], name);
    }

    private static final class DamageType
    implements LootCondition {
        private static final Field SOURCE = ObfuscationReflectionHelper.findField(LootContext.class, (String)"field_186503_f");
        private final String type;

        private DamageType(String type) {
            this.type = type;
        }

        public boolean func_186618_a(Random random, LootContext context) {
            try {
                DamageSource source = (DamageSource)SOURCE.get(context);
                return source != null && this.type.equals(source.func_76355_l());
            }
            catch (IllegalAccessException exception) {
                throw new IllegalStateException(exception);
            }
        }

        private static final class Serializer
        extends LootCondition.Serializer<DamageType> {
            private Serializer() {
                super(new ResourceLocation("farmers_future_delight", "damage_source"), DamageType.class);
            }

            public void serialize(JsonObject json, DamageType condition, JsonSerializationContext context) {
                json.addProperty("damage_type", condition.type);
            }

            public DamageType deserialize(JsonObject json, JsonDeserializationContext context) {
                return new DamageType(JsonUtils.func_151200_h((JsonObject)json, (String)"damage_type"));
            }
        }
    }

    private static final class FrogVariant
    implements LootCondition {
        private final String variant;

        private FrogVariant(String variant) {
            this.variant = variant;
        }

        public boolean func_186618_a(Random random, LootContext context) {
            Entity killer = context.func_186492_c();
            return killer instanceof EntityFrog && ((EntityFrog)killer).getVariant().id.equals(this.variant);
        }

        private static final class Serializer
        extends LootCondition.Serializer<FrogVariant> {
            private Serializer() {
                super(new ResourceLocation("farmers_future_delight", "frog_variant"), FrogVariant.class);
            }

            public void serialize(JsonObject json, FrogVariant condition, JsonSerializationContext context) {
                json.addProperty("variant", condition.variant);
            }

            public FrogVariant deserialize(JsonObject json, JsonDeserializationContext context) {
                return new FrogVariant(JsonUtils.func_151200_h((JsonObject)json, (String)"variant"));
            }
        }
    }

    private static final class PlayerCredit
    implements LootCondition {
        private static final Field RECENTLY_HIT = ObfuscationReflectionHelper.findField(EntityLivingBase.class, (String)"field_70718_bc");

        private PlayerCredit() {
        }

        public boolean func_186618_a(Random random, LootContext context) {
            if (context.func_186495_b() != null) {
                return true;
            }
            try {
                return context.func_186493_a() instanceof EntityLivingBase && RECENTLY_HIT.getInt(context.func_186493_a()) > 0;
            }
            catch (IllegalAccessException exception) {
                throw new IllegalStateException(exception);
            }
        }

        private static final class Serializer
        extends LootCondition.Serializer<PlayerCredit> {
            private Serializer() {
                super(new ResourceLocation("farmers_future_delight", "player_credit"), PlayerCredit.class);
            }

            public void serialize(JsonObject json, PlayerCredit condition, JsonSerializationContext context) {
            }

            public PlayerCredit deserialize(JsonObject json, JsonDeserializationContext context) {
                return new PlayerCredit();
            }
        }
    }
}

