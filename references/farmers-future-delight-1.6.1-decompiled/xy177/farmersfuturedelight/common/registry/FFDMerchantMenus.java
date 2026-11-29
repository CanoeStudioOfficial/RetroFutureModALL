/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.IMerchant
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.inventory.ContainerMerchant
 *  net.minecraft.inventory.InventoryMerchant
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTUtil
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.network.PacketMerchantState;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDMerchantMenus {
    private static final Map<EntityPlayerMP, Integer> WINDOWS = new WeakHashMap<EntityPlayerMP, Integer>();

    private FFDMerchantMenus() {
    }

    @Nullable
    private static IMerchant merchant(EntityPlayerMP player) {
        if (player.field_71070_bA == null || player.field_71070_bA.getClass() != ContainerMerchant.class) {
            return null;
        }
        IMerchant merchant = (IMerchant)ObfuscationReflectionHelper.getPrivateValue(ContainerMerchant.class, (Object)((ContainerMerchant)player.field_71070_bA), (String)"field_75178_e");
        if (merchant == null || merchant.func_70931_l_() != player) {
            return null;
        }
        if (merchant instanceof EntityWanderingTrader) {
            return merchant;
        }
        return merchant instanceof EntityVillager && FFDVillagerRestocking.isManaged((EntityVillager)merchant) ? merchant : null;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        int window = player.field_71070_bA == null ? -1 : player.field_71070_bA.field_75152_c;
        Integer last = WINDOWS.put(player, window);
        if (last == null || last != window) {
            FFDMerchantMenus.send(player);
        }
    }

    public static void send(EntityPlayerMP player) {
        IMerchant merchant = FFDMerchantMenus.merchant(player);
        if (merchant == null) {
            return;
        }
        MerchantRecipeList recipes = merchant.func_70934_b((EntityPlayer)player);
        if (recipes != null && recipes.size() <= 255) {
            FFDNetwork.sendMerchantState(player, new PacketMerchantState(player.field_71070_bA.field_75152_c, merchant, recipes));
        }
    }

    public static void select(EntityPlayerMP player, int windowId, int selection) {
        IMerchant merchant = FFDMerchantMenus.merchant(player);
        if (merchant == null || player.field_71070_bA.field_75152_c != windowId) {
            return;
        }
        MerchantRecipeList recipes = merchant.func_70934_b((EntityPlayer)player);
        if (recipes == null || selection < 0 || selection >= recipes.size()) {
            return;
        }
        ContainerMerchant menu = (ContainerMerchant)player.field_71070_bA;
        menu.func_75175_c(selection);
        InventoryMerchant inventory = menu.func_75174_d();
        for (int slot = 0; slot < 2; ++slot) {
            ItemStack remaining = inventory.func_70301_a(slot);
            if (remaining.func_190926_b()) continue;
            boolean moved = FFDMerchantMenus.returnPayment(menu, remaining);
            inventory.func_70299_a(slot, remaining.func_190926_b() ? ItemStack.field_190927_a : remaining);
            if (moved) continue;
            menu.func_75142_b();
            return;
        }
        MerchantRecipe offer = (MerchantRecipe)recipes.get(selection);
        if (inventory.func_70301_a(0).func_190926_b() && inventory.func_70301_a(1).func_190926_b()) {
            FFDMerchantMenus.fill(menu, inventory, 0, offer.func_77394_a());
            FFDMerchantMenus.fill(menu, inventory, 1, offer.func_77396_b());
        }
        inventory.func_70470_g();
        player.field_71071_by.func_70296_d();
        menu.func_75142_b();
    }

    private static boolean returnPayment(ContainerMerchant menu, ItemStack payment) {
        int original = payment.func_190916_E();
        for (int pass = 0; pass < 2 && !payment.func_190926_b(); ++pass) {
            for (int index = 38; index >= 3 && !payment.func_190926_b(); --index) {
                Slot slot = menu.func_75139_a(index);
                ItemStack stored = slot.func_75211_c();
                if (pass == 0 && (stored.func_190926_b() || !ItemStack.func_179545_c((ItemStack)stored, (ItemStack)payment) || !ItemStack.func_77970_a((ItemStack)stored, (ItemStack)payment)) || pass == 1 && !stored.func_190926_b()) continue;
                int maximum = Math.min(payment.func_77976_d(), slot.func_178170_b(payment));
                int amount = Math.min(payment.func_190916_E(), maximum - stored.func_190916_E());
                if (amount <= 0) continue;
                if (stored.func_190926_b()) {
                    slot.func_75215_d(payment.func_77979_a(amount));
                    continue;
                }
                stored.func_190917_f(amount);
                payment.func_190918_g(amount);
                slot.func_75218_e();
            }
        }
        return payment.func_190916_E() != original;
    }

    private static void fill(ContainerMerchant menu, InventoryMerchant inventory, int slot, ItemStack cost) {
        if (cost.func_190926_b()) {
            return;
        }
        ItemStack payment = ItemStack.field_190927_a;
        int available = 0;
        int maximum = Math.min(cost.func_77976_d(), inventory.func_70297_j_());
        for (int index = 3; index < 39 && available < maximum; ++index) {
            Slot source = menu.func_75139_a(index);
            ItemStack stack = source.func_75211_c();
            if (!ItemStack.func_179545_c((ItemStack)stack, (ItemStack)cost) || !NBTUtil.func_181123_a((NBTBase)cost.func_77978_p(), (NBTBase)stack.func_77978_p(), (boolean)false) || !payment.func_190926_b() && !ItemStack.func_77970_a((ItemStack)stack, (ItemStack)payment)) continue;
            if (payment.func_190926_b()) {
                payment = stack.func_77946_l();
            }
            int moved = Math.min(maximum - available, stack.func_190916_E());
            source.func_75209_a(moved);
            available += moved;
        }
        if (available > 0) {
            payment.func_190920_e(available);
            inventory.func_70299_a(slot, payment);
        }
    }
}

