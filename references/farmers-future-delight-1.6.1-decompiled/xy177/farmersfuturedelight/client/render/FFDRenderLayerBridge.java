/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.layers.LayerArmorBase
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.client.render;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.RenderLivingEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.client.FFDMoBendsCompat;

final class FFDRenderLayerBridge<T extends EntityLivingBase> {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Render Layer Bridge");
    private final IdentityHashMap<LayerRenderer<?>, LayerRenderer<T>> copies = new IdentityHashMap();
    private final Set<Class<?>> failed = Collections.newSetFromMap(new IdentityHashMap());
    private final List<LayerRenderer<?>> sources = new ArrayList();
    private final List<LayerRenderer<T>> attached = new ArrayList<LayerRenderer<T>>();

    FFDRenderLayerBridge() {
    }

    static boolean cancelOriginalRender(RenderLivingEvent.Pre<?> event) {
        if (!FFDMoBendsCompat.finishReplacedRender(event)) {
            return false;
        }
        event.setCanceled(true);
        return true;
    }

    static boolean supports(LayerRenderer<?> layer) {
        switch (layer.getClass().getName()) {
            case "com.github.alexthe666.iceandfire.client.render.entity.layer.LayerStoneEntity": 
            case "com.github.alexthe666.iceandfire.client.render.entity.layer.LayerStoneEntityCrack": 
            case "com.github.alexthe666.iceandfire.client.render.entity.layer.LayerChainedEntity": 
            case "sillyarmorrender.client.LayerCosmic": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerStone": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerFrost": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerMindControl": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerSummonAnimation": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerDisintegrateAnimation": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerOak": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerIron": 
            case "electroblob.wizardry.client.renderer.entity.layers.LayerDiamond": {
                return true;
            }
        }
        return false;
    }

    boolean synchronize(RenderLivingBase<T> renderer, List<LayerRenderer<?>> original, List<LayerRenderer<T>> destination) {
        int count = 0;
        boolean changed = false;
        for (LayerRenderer<?> layer : original) {
            if (!FFDRenderLayerBridge.supports(layer)) continue;
            if (count >= this.sources.size() || this.sources.get(count) != layer) {
                changed = true;
            }
            ++count;
        }
        if (!changed && count == this.sources.size()) {
            return true;
        }
        ArrayList nextSources = new ArrayList();
        ArrayList<LayerRenderer<T>> nextLayers = new ArrayList<LayerRenderer<T>>();
        for (LayerRenderer<?> layer : original) {
            if (!FFDRenderLayerBridge.supports(layer)) continue;
            LayerRenderer<T> copy = this.copies.get(layer);
            if (copy == null) {
                if (this.failed.contains(layer.getClass())) {
                    return false;
                }
                try {
                    copy = this.bind(layer, renderer, destination);
                    this.copies.put(layer, copy);
                }
                catch (LinkageError | ReflectiveOperationException exception) {
                    this.failed.add(layer.getClass());
                    LOGGER.warn("Could not bind render layer {} to modern renderer; retaining original renderer", (Object)layer.getClass().getName(), (Object)exception);
                    return false;
                }
            }
            nextSources.add(layer);
            nextLayers.add(copy);
        }
        destination.removeAll(this.attached);
        destination.addAll(nextLayers);
        this.sources.clear();
        this.sources.addAll(nextSources);
        this.attached.clear();
        this.attached.addAll(nextLayers);
        return true;
    }

    private LayerRenderer<T> bind(LayerRenderer<?> layer, RenderLivingBase<T> renderer, List<LayerRenderer<T>> destination) throws ReflectiveOperationException {
        if ("sillyarmorrender.client.LayerCosmic".equals(layer.getClass().getName())) {
            LayerArmorBase armor = null;
            for (LayerRenderer<T> candidate : destination) {
                if (!(candidate instanceof LayerArmorBase)) continue;
                armor = (LayerArmorBase)candidate;
                break;
            }
            return (LayerRenderer)layer.getClass().getConstructor(RenderLivingBase.class, LayerArmorBase.class).newInstance(renderer, armor);
        }
        Class parameter = layer.getClass().getName().endsWith(".LayerChainedEntity") ? Render.class : RenderLivingBase.class;
        return (LayerRenderer)layer.getClass().getConstructor(parameter).newInstance(renderer);
    }
}

