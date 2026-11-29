/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelVillager
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderVillager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelVillager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderVillager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIVillagerShowTrades;

@SideOnly(value=Side.CLIENT)
@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class LayerVillagerHeldItem
implements LayerRenderer<EntityVillager> {
    private static final Set<RenderVillager> INSTALLED = Collections.newSetFromMap(new WeakHashMap());
    private final RenderLivingBase<EntityVillager> renderer;

    public LayerVillagerHeldItem(RenderLivingBase<EntityVillager> renderer) {
        this.renderer = renderer;
    }

    @SubscribeEvent
    public static void install(RenderLivingEvent.Pre<?> event) {
        if (event.getEntity().getClass() != EntityVillager.class || !(event.getRenderer() instanceof RenderVillager) || !(event.getRenderer().func_177087_b() instanceof ModelVillager)) {
            return;
        }
        RenderVillager renderer = (RenderVillager)event.getRenderer();
        if (INSTALLED.add(renderer)) {
            renderer.func_177094_a((LayerRenderer)new LayerVillagerHeldItem((RenderLivingBase<EntityVillager>)renderer));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void doRenderLayer(EntityVillager villager, float limbSwing, float limbAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
        if (villager.func_82150_aj()) {
            return;
        }
        ItemStack stack = villager.func_184614_ca();
        if (stack.func_190926_b()) {
            stack = EntityAIVillagerShowTrades.getDisplayedItem(villager);
        }
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        try {
            ((ModelVillager)this.renderer.func_177087_b()).field_78190_c.func_78794_c(scale);
            GlStateManager.func_179114_b((float)42.971832f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179152_a((float)1.07f, (float)1.07f, (float)1.07f);
            GlStateManager.func_179109_b((float)0.0f, (float)0.13f, (float)-0.34f);
            GlStateManager.func_179114_b((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)villager, stack, ItemCameraTransforms.TransformType.GROUND);
        }
        finally {
            GlStateManager.func_179121_F();
        }
    }

    public boolean func_177142_b() {
        return false;
    }
}

