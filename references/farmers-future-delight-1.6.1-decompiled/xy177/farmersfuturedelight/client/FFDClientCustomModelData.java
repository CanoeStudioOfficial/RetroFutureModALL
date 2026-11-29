/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.IItemPropertyGetter
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDClientCustomModelData {
    private static final ResourceLocation PROPERTY = new ResourceLocation("custom_model_data");

    private FFDClientCustomModelData() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onModelRegistry(ModelRegistryEvent event) {
        for (Item item : ForgeRegistries.ITEMS.getValuesCollection()) {
            IItemPropertyGetter existing = item.func_185045_a(PROPERTY);
            if (existing == null) {
                item.func_185043_a(PROPERTY, FFDClientCustomModelData::getCustomModelData);
                continue;
            }
            item.func_185043_a(PROPERTY, (stack, world, entity) -> {
                if (FFDClientCustomModelData.hasCustomModelData(stack)) {
                    return FFDClientCustomModelData.getCustomModelData(stack, world, entity);
                }
                return existing.func_185085_a(stack, world, entity);
            });
        }
    }

    private static float getCustomModelData(ItemStack stack, World world, EntityLivingBase entity) {
        return stack.func_77942_o() ? (float)stack.func_77978_p().func_74762_e("CustomModelData") : 0.0f;
    }

    private static boolean hasCustomModelData(ItemStack stack) {
        if (!stack.func_77942_o()) {
            return false;
        }
        NBTTagCompound tag = stack.func_77978_p();
        return tag.func_150297_b("CustomModelData", 99);
    }
}

