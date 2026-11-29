/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.monster.EntityEnderman
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.Item$ToolMaterial
 *  net.minecraft.item.ItemHoe
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.event.entity.living.LivingKnockBackEvent
 *  net.minecraftforge.event.entity.player.BonemealEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.Event$Result
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.ReflectionHelper
 */
package xy177.farmersfuturedelight.common;

import java.lang.reflect.Field;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDNetherUpdateGameplay {
    private static final Field HOE_MATERIAL = ReflectionHelper.findField(ItemHoe.class, (String)"toolMaterial", (String)"field_77843_a");

    private FFDNetherUpdateGameplay() {
    }

    public static boolean hoeTarget(IBlockState state) {
        Block block = state.func_177230_c();
        return state.func_185904_a() == Material.field_151584_j || block == Blocks.field_150407_cf || block == Blocks.field_150360_v || block == Blocks.field_189878_dg || FFDNetherUpdateGameplay.effective(block, FFDBlocks.WARPED_WART_BLOCK) || FFDNetherUpdateGameplay.effective(block, FFDBlocks.SHROOMLIGHT) || FFDNetherUpdateGameplay.effective(block, FFDBlocks.DRIED_KELP_BLOCK) || FFDNetherUpdateGameplay.effective(block, FFDBlocks.TARGET);
    }

    private static boolean effective(Block actual, Block local) {
        return actual == local || actual == FFDItems.effectiveBlock(local);
    }

    private static Item.ToolMaterial hoeMaterial(Item item) {
        try {
            return (Item.ToolMaterial)HOE_MATERIAL.get(item);
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
    }

    public static float destroySpeed(float original, ItemStack stack, IBlockState state) {
        return stack.func_77973_b() instanceof ItemHoe && FFDNetherUpdateGameplay.hoeTarget(state) ? FFDNetherUpdateGameplay.hoeMaterial(stack.func_77973_b()).func_77998_b() : original;
    }

    public static int enchantability(int original, Item item) {
        return item instanceof ItemHoe ? FFDNetherUpdateGameplay.hoeMaterial(item).func_77995_e() : original;
    }

    public static boolean canEnchant(boolean original, ItemStack stack, Enchantment enchantment) {
        if (stack.func_77973_b() instanceof ItemHoe && (enchantment == Enchantments.field_185305_q || enchantment == Enchantments.field_185308_t || enchantment == Enchantments.field_185306_r)) {
            return true;
        }
        return original || stack.func_77973_b() == Items.field_151111_aL && enchantment == Enchantments.field_190940_C;
    }

    public static boolean destroyed(boolean original, ItemStack stack, IBlockState state, EntityLivingBase user) {
        if (stack.func_77973_b() instanceof ItemHoe && FFDNetherUpdateGameplay.hoeTarget(state) && !user.field_70170_p.field_72995_K) {
            stack.func_77972_a(1, user);
        }
        return original;
    }

    public static void knockBack(EntityLivingBase entity, Entity attacker, float strength, double ratioX, double ratioZ) {
        LivingKnockBackEvent event = ForgeHooks.onLivingKnockBack((EntityLivingBase)entity, (Entity)attacker, (float)strength, (double)ratioX, (double)ratioZ);
        if (event.isCanceled()) {
            return;
        }
        double resistance = MathHelper.func_151237_a((double)entity.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111126_e(), (double)0.0, (double)1.0);
        double impulse = (double)event.getStrength() * (1.0 - resistance);
        double length = Math.sqrt(event.getRatioX() * event.getRatioX() + event.getRatioZ() * event.getRatioZ());
        if (impulse <= 0.0 || length < 1.0E-8) {
            return;
        }
        entity.field_70160_al = true;
        entity.field_70133_I = true;
        entity.field_70159_w = entity.field_70159_w / 2.0 - event.getRatioX() / length * impulse;
        entity.field_70179_y = entity.field_70179_y / 2.0 - event.getRatioZ() / length * impulse;
        if (entity.field_70122_E) {
            entity.field_70181_x = Math.min(0.4, entity.field_70181_x / 2.0 + impulse);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public static void bonemeal(BonemealEvent event) {
        if (event.getResult() != Event.Result.DEFAULT || event.getBlock().func_177230_c() != Blocks.field_150424_aL || event.getWorld().func_180495_p(event.getPos().func_177984_a()).func_185915_l()) {
            return;
        }
        Block crimson = FFDItems.effectiveBlock(FFDBlocks.CRIMSON_NYLIUM);
        Block warped = FFDItems.effectiveBlock(FFDBlocks.WARPED_NYLIUM);
        boolean nearCrimson = false;
        boolean nearWarped = false;
        for (BlockPos nearby : BlockPos.func_177980_a((BlockPos)event.getPos().func_177982_a(-1, -1, -1), (BlockPos)event.getPos().func_177982_a(1, 1, 1))) {
            if (!event.getWorld().func_175667_e(nearby)) continue;
            Block block = event.getWorld().func_180495_p(nearby).func_177230_c();
            nearCrimson |= crimson != null && block == crimson;
            nearWarped |= warped != null && block == warped;
        }
        if (!nearCrimson && !nearWarped) {
            return;
        }
        if (!event.getWorld().field_72995_K) {
            Block selected = nearCrimson && nearWarped ? (event.getWorld().field_73012_v.nextBoolean() ? warped : crimson) : (nearWarped ? warped : crimson);
            event.getWorld().func_180501_a(event.getPos(), selected.func_176223_P(), 3);
        }
        event.setResult(Event.Result.ALLOW);
    }

    public static void updateEndermanBlocks() {
        EntityEnderman.setCarriable((Block)Blocks.field_150424_aL, (boolean)false);
        for (Block local : new Block[]{FFDBlocks.CRIMSON_NYLIUM, FFDBlocks.WARPED_NYLIUM, FFDBlocks.CRIMSON_FUNGUS, FFDBlocks.WARPED_FUNGUS, FFDBlocks.CRIMSON_ROOTS, FFDBlocks.WARPED_ROOTS}) {
            Block block = FFDItems.effectiveBlock(local);
            if (block == null || block == Blocks.field_150350_a) continue;
            EntityEnderman.setCarriable((Block)block, (boolean)true);
        }
    }
}

