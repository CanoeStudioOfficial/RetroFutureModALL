package com.canoestudio.retrofuturecore.client;

import java.lang.reflect.Method;

import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class RFCBundleClientBridge {
    private static final String BUNDLE_CLIENT =
            "com.canoestudio.retrofuturebundlesofbravery.BundleClientEvents";
    private static Method renderer;
    private static boolean resolved;

    private RFCBundleClientBridge() {
    }

    public static void renderBundleGuiModel(RenderItem itemRenderer,
                                            ItemStack stack,
                                            IBakedModel model) {
        if (isBundle(stack)) {
            Method method = renderer();
            if (method != null) {
                try {
                    method.invoke(null, itemRenderer, stack, model);
                    return;
                } catch (ReflectiveOperationException ignored) {
                }
            }
        }
        itemRenderer.renderItem(stack, model);
    }

    private static boolean isBundle(ItemStack stack) {
        if (stack.isEmpty() || stack.getItem().getRegistryName() == null) {
            return false;
        }
        ResourceLocation id = stack.getItem().getRegistryName();
        return "retrofuturebundlesofbravery".equals(id.getNamespace())
                && "bundle".equals(id.getPath());
    }

    private static Method renderer() {
        if (!resolved) {
            resolved = true;
            try {
                Class<?> type = Class.forName(BUNDLE_CLIENT);
                renderer = type.getMethod("renderBundleGuiModel",
                        RenderItem.class, ItemStack.class,
                        IBakedModel.class);
            } catch (ReflectiveOperationException ignored) {
                renderer = null;
            }
        }
        return renderer;
    }
}
