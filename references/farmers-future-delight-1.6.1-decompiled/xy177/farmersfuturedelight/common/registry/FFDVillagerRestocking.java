/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  javax.annotation.Nullable
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.MobEffects
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.ContainerMerchant
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.Packet
 *  net.minecraft.network.PacketBuffer
 *  net.minecraft.network.play.server.SPacketCustomPayload
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.registry;

import io.netty.buffer.Unpooled;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import javax.annotation.Nullable;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.SPacketCustomPayload;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDMerchantMenus;
import xy177.farmersfuturedelight.common.registry.FFDModernMerchantRecipe;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerReputation;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRoutines;
import xy177.farmersfuturedelight.common.registry.FFDVillagerWork;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationData;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationLifecycle;

public final class FFDVillagerRestocking {
    private static final Method POPULATE_OFFERS = ObfuscationReflectionHelper.findMethod(EntityVillager.class, (String)"func_175554_cu", Void.TYPE, (Class[])new Class[0]);
    static final String STATE_TAG = "farmers_future_delight:modern_trades";
    public static final String LAST_WORKED_TAG = "farmers_future_delight:last_worked";

    private FFDVillagerRestocking() {
    }

    public static void enable(EntityVillager villager) {
        MerchantRecipeList recipes;
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        if (villager.getClass() != EntityVillager.class) {
            return;
        }
        NBTTagCompound state = FFDVillagerRestocking.state(villager);
        state.func_74757_a("enabled", true);
        if (!state.func_150297_b("level", 99)) {
            state.func_74768_a("level", 1);
        }
        if ((recipes = FFDVillagerRestocking.currentOffers(villager)) != null && !recipes.isEmpty() && FFDModernVillagerTrades.canManage(villager) && !state.func_150297_b("generatedLevel", 99)) {
            state.func_74768_a("generatedLevel", FFDVillagerRestocking.getLevel(villager));
            state.func_74778_a("profileKey", FFDTradeConfiguration.getVillagerProfileKey(villager));
        }
        villager.getEntityData().func_74782_a(STATE_TAG, (NBTBase)state);
        FFDVillagerRestocking.wrapOffers(villager, recipes);
    }

    public static boolean isManaged(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem || !FFDVillagerRestocking.supportsOffers(villager)) {
            return false;
        }
        if (!FFDVillagerRestocking.state(villager).func_74767_n("enabled")) {
            FFDVillagerRestocking.enable(villager);
        }
        return FFDVillagerRestocking.state(villager).func_74767_n("enabled");
    }

    private static boolean supportsOffers(EntityVillager villager) {
        return villager.getClass() == EntityVillager.class && !villager.field_70170_p.field_72995_K && !FFDProfessionWorkstations.isProfessionUnassigned(villager) && villager.getProfessionForge() != null && villager.getProfessionForge().getRegistryName() != null && !"minecraft:nitwit".equals(villager.getProfessionForge().getRegistryName().toString());
    }

    public static int getLevel(EntityVillager villager) {
        return Math.max(1, Math.min(5, FFDVillagerRestocking.state(villager).func_74762_e("level")));
    }

    public static int getExperience(EntityVillager villager) {
        return Math.max(0, FFDVillagerRestocking.state(villager).func_74762_e("experience"));
    }

    private static NBTTagCompound state(EntityVillager villager) {
        return villager.getEntityData().func_74775_l(STATE_TAG);
    }

    static NBTTagCompound getState(EntityVillager villager) {
        return FFDVillagerRestocking.state(villager);
    }

    @Nullable
    private static MerchantRecipeList currentOffers(EntityVillager villager) {
        return (MerchantRecipeList)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_70963_i");
    }

    @Nullable
    public static MerchantRecipeList wrapOffers(EntityVillager villager, @Nullable MerchantRecipeList recipes) {
        MerchantRecipe replacement;
        MerchantRecipe recipe;
        int index;
        if (!FFDConfig.modernVillagerSystem) {
            return recipes;
        }
        if (recipes == null || !FFDVillagerRestocking.isManaged(villager)) {
            return recipes;
        }
        MerchantRecipeList stored = FFDVillagerRestocking.currentOffers(villager);
        IdentityHashMap<MerchantRecipe, MerchantRecipe> replacements = new IdentityHashMap<MerchantRecipe, MerchantRecipe>();
        if (stored != null) {
            for (index = 0; index < stored.size(); ++index) {
                recipe = (MerchantRecipe)stored.get(index);
                if (recipe.getClass() != MerchantRecipe.class) continue;
                replacement = new FFDModernMerchantRecipe(recipe.func_77395_g());
                replacements.put(recipe, replacement);
                stored.set(index, (Object)replacement);
            }
        }
        for (index = 0; index < recipes.size(); ++index) {
            recipe = (MerchantRecipe)recipes.get(index);
            if (recipe.getClass() != MerchantRecipe.class) continue;
            replacement = (MerchantRecipe)replacements.get(recipe);
            recipes.set(index, (Object)(replacement == null ? new FFDModernMerchantRecipe(recipe.func_77395_g()) : replacement));
        }
        FFDVillagerReputation.applyPrices(villager, recipes, villager.func_70931_l_());
        return recipes;
    }

    public static boolean useRecipe(EntityVillager villager, MerchantRecipe recipe) {
        boolean increased;
        if (!FFDConfig.modernVillagerSystem) {
            return false;
        }
        if (!villager.field_70170_p.field_72995_K) {
            villager.getEntityData().func_74757_a("farmers_future_delight:has_traded", true);
        }
        if (!FFDVillagerRestocking.isManaged(villager)) {
            return false;
        }
        recipe.func_77399_f();
        villager.func_184185_a(SoundEvents.field_187915_go, 1.0f, 1.0f + (villager.func_70681_au().nextFloat() - villager.func_70681_au().nextFloat()) * 0.2f);
        NBTTagCompound state = FFDVillagerRestocking.state(villager);
        int experience = recipe instanceof FFDModernMerchantRecipe ? ((FFDModernMerchantRecipe)recipe).getVillagerExperience() : 1;
        state.func_74768_a("experience", state.func_74762_e("experience") + experience);
        state.func_74757_a("hasTraded", true);
        int level = Math.max(1, state.func_74762_e("level"));
        int[] thresholds = new int[]{0, 10, 70, 150, 250};
        boolean bl = increased = FFDModernVillagerTrades.canManage(villager) && level < 5 && state.func_74762_e("experience") >= thresholds[level];
        if (increased) {
            state.func_74768_a("level", level + 1);
            FFDModernVillagerTrades.populate(villager);
            FFDVillagerRestocking.onCustomerChanged(villager);
            villager.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 200, 0));
            MerchantRecipeList recipes = FFDVillagerRestocking.currentOffers(villager);
            if (recipes != null) {
                FFDVillagerRestocking.resendOffers(villager, recipes);
            }
        }
        if (recipe.func_180322_j()) {
            villager.field_70170_p.func_72838_d((Entity)new EntityXPOrb(villager.field_70170_p, villager.field_70165_t, villager.field_70163_u + 0.5, villager.field_70161_v, 3 + villager.func_70681_au().nextInt(4) + (increased ? 5 : 0)));
        }
        if (villager.func_70931_l_() instanceof EntityPlayerMP) {
            FFDVillagerReputation.traded(villager);
            CriteriaTriggers.field_192138_r.func_192234_a((EntityPlayerMP)villager.func_70931_l_(), villager, recipe.func_77397_d());
            FFDMerchantMenus.send((EntityPlayerMP)villager.func_70931_l_());
        }
        return true;
    }

    public static void tickWork(EntityVillager villager, @Nullable BlockPos position) {
        if (position == null || !FFDVillagerRestocking.isManaged(villager) || villager.func_175446_cd() || villager.func_70940_q() || villager.func_70631_g_() || FFDVillagerHomes.isSleeping(villager) || FFDVillagerRoutines.isPanicking(villager)) {
            return;
        }
        long dayTime = Math.floorMod(villager.field_70170_p.func_72820_D(), 24000L);
        if (dayTime < 2000L || dayTime >= 9000L) {
            return;
        }
        NBTTagCompound data = FFDVillagerRestocking.state(villager);
        long gameTime = villager.field_70170_p.func_82737_E();
        if (gameTime - data.func_74763_f("lastWorkCheck") < 300L || villager.func_70681_au().nextInt(2) != 0) {
            return;
        }
        data.func_74772_a("lastWorkCheck", gameTime);
        if (!villager.field_70170_p.func_175667_e(position) || !FFDWorkstationLifecycle.isWorkstationValid(villager, position) || villager.func_174831_c(position) >= 2.9929 || !FFDWorkstationData.get((WorldServer)villager.field_70170_p).claim(position, villager.func_110124_au())) {
            return;
        }
        villager.getEntityData().func_74772_a(LAST_WORKED_TAG, gameTime);
        FFDVillagerWork.use(villager, position);
        villager.func_70671_ap().func_75650_a((double)position.func_177958_n() + 0.5, (double)position.func_177956_o() + 0.5, (double)position.func_177952_p() + 0.5, 10.0f, (float)villager.func_70646_bf());
        MerchantRecipeList recipes = FFDVillagerRestocking.wrapOffers(villager, FFDVillagerRestocking.currentOffers(villager));
        if (recipes != null && FFDVillagerRestocking.shouldRestock(villager, recipes)) {
            FFDVillagerRestocking.restock(villager, recipes);
        }
    }

    private static boolean shouldRestock(EntityVillager villager, MerchantRecipeList recipes) {
        NBTTagCompound data = FFDVillagerRestocking.state(villager);
        long gameTime = villager.field_70170_p.func_82737_E();
        long lastRestock = data.func_74763_f("lastRestock");
        long currentDay = Math.floorDiv(villager.field_70170_p.func_72820_D(), 24000L);
        long checkedDay = data.func_74763_f("lastCheckDay");
        int restocks = data.func_74762_e("restocksToday");
        if (gameTime > lastRestock + 12000L || checkedDay > 0L && currentDay > checkedDay) {
            int missedUpdates = 2 - restocks;
            if (missedUpdates > 0) {
                for (MerchantRecipe recipe : recipes) {
                    if (!(recipe instanceof FFDModernMerchantRecipe)) continue;
                    ((FFDModernMerchantRecipe)recipe).resetUses();
                }
            }
            for (int update = 0; update < missedUpdates; ++update) {
                FFDVillagerRestocking.updateDemand(recipes);
            }
            data.func_74772_a("lastRestock", gameTime);
            data.func_74768_a("restocksToday", 0);
            lastRestock = gameTime;
            restocks = 0;
            FFDVillagerRestocking.resendOffers(villager, recipes);
        }
        data.func_74772_a("lastCheckDay", currentDay);
        if (restocks != 0 && (restocks >= 2 || gameTime <= lastRestock + 2400L)) {
            return false;
        }
        for (MerchantRecipe recipe : recipes) {
            if (recipe.func_180321_e() <= 0) continue;
            return true;
        }
        return false;
    }

    private static void updateDemand(MerchantRecipeList recipes) {
        for (MerchantRecipe recipe : recipes) {
            if (!(recipe instanceof FFDModernMerchantRecipe)) continue;
            ((FFDModernMerchantRecipe)recipe).updateDemand();
        }
    }

    private static void restock(EntityVillager villager, MerchantRecipeList recipes) {
        FFDVillagerRestocking.updateDemand(recipes);
        for (MerchantRecipe recipe : recipes) {
            if (recipe instanceof FFDModernMerchantRecipe) {
                ((FFDModernMerchantRecipe)recipe).resetUses();
                continue;
            }
            if (!recipe.func_82784_g()) continue;
            recipe.func_82783_a(villager.func_70681_au().nextInt(6) + villager.func_70681_au().nextInt(6) + 2);
        }
        if (!FFDModernVillagerTrades.canManage(villager)) {
            try {
                POPULATE_OFFERS.invoke((Object)villager, new Object[0]);
            }
            catch (ReflectiveOperationException exception) {
                throw new IllegalStateException("Cannot advance external villager offers", exception);
            }
            recipes = FFDVillagerRestocking.wrapOffers(villager, FFDVillagerRestocking.currentOffers(villager));
        }
        NBTTagCompound data = FFDVillagerRestocking.state(villager);
        data.func_74772_a("lastRestock", villager.field_70170_p.func_82737_E());
        data.func_74768_a("restocksToday", data.func_74762_e("restocksToday") + 1);
        FFDVillagerRestocking.resendOffers(villager, recipes);
    }

    private static void resendOffers(EntityVillager villager, MerchantRecipeList recipes) {
        if (!(villager.func_70931_l_() instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)villager.func_70931_l_();
        if (!(player.field_71070_bA instanceof ContainerMerchant)) {
            return;
        }
        PacketBuffer packet = new PacketBuffer(Unpooled.buffer());
        packet.writeInt(player.field_71070_bA.field_75152_c);
        recipes.func_151391_a(packet);
        player.field_71135_a.func_147359_a((Packet)new SPacketCustomPayload("MC|TrList", packet));
        FFDMerchantMenus.send(player);
    }

    public static void onCustomerChanged(EntityVillager villager) {
        MerchantRecipeList recipes = FFDVillagerRestocking.wrapOffers(villager, FFDVillagerRestocking.currentOffers(villager));
        if (!FFDVillagerRestocking.isManaged(villager)) {
            return;
        }
        if (recipes != null) {
            FFDVillagerReputation.applyPrices(villager, recipes, villager.func_70931_l_());
        }
    }

    public static void refreshPrices(EntityVillager villager) {
        if (!FFDVillagerRestocking.isManaged(villager) || villager.func_70931_l_() == null) {
            return;
        }
        FFDVillagerRestocking.onCustomerChanged(villager);
        MerchantRecipeList recipes = FFDVillagerRestocking.currentOffers(villager);
        if (recipes != null) {
            FFDVillagerRestocking.resendOffers(villager, recipes);
        }
    }

    public static void prepareRead(NBTTagCompound compound) {
        if (compound.func_150297_b("ForgeData", 10)) {
            compound.func_74782_a("ForgeData", (NBTBase)compound.func_74775_l("ForgeData").func_74737_b());
        }
    }

    public static void readVillager(EntityVillager villager, NBTTagCompound compound) {
        FFDProfessionWorkstations.restoreUnassigned(villager, compound);
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        if (!(FFDProfessionWorkstations.isProfessionUnassigned(villager) || !compound.func_150297_b("Offers", 10) || compound.func_150297_b(STATE_TAG, 10) || compound.func_74775_l("ForgeData").func_150297_b("farmers_future_delight:profession_retention", 10) || villager.getEntityData().func_150297_b("farmers_future_delight:has_traded", 1))) {
            villager.getEntityData().func_74757_a("farmers_future_delight:legacy_trade_history_unknown", true);
        }
        if (!compound.func_150297_b(STATE_TAG, 10)) {
            return;
        }
        villager.getEntityData().func_74782_a(STATE_TAG, (NBTBase)compound.func_74775_l(STATE_TAG).func_74737_b());
        if (!FFDVillagerRestocking.isManaged(villager)) {
            return;
        }
        MerchantRecipeList recipes = FFDVillagerRestocking.currentOffers(villager);
        NBTTagList saved = compound.func_74775_l("Offers").func_150295_c("Recipes", 10);
        if (recipes == null) {
            return;
        }
        for (int index = 0; index < Math.min(recipes.size(), saved.func_74745_c()); ++index) {
            NBTTagCompound current;
            NBTTagCompound entry = saved.func_150305_b(index);
            if (!entry.func_150297_b("farmers_future_delight:offer", 10) || ((MerchantRecipe)recipes.get(index)).getClass() != MerchantRecipe.class || !(current = ((MerchantRecipe)recipes.get(index)).func_77395_g()).func_74775_l("buy").equals((Object)entry.func_74775_l("buy")) || !current.func_74775_l("buyB").equals((Object)entry.func_74775_l("buyB")) || !current.func_74775_l("sell").equals((Object)entry.func_74775_l("sell"))) continue;
            recipes.set(index, (Object)new FFDModernMerchantRecipe(entry));
        }
    }

    public static void writeVillager(EntityVillager villager, NBTTagCompound compound) {
        if (FFDVillagerRestocking.isManaged(villager)) {
            compound.func_74782_a(STATE_TAG, (NBTBase)FFDVillagerRestocking.state(villager).func_74737_b());
        }
    }
}

