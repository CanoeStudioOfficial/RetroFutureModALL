package mezz.jei.api;

import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.util.ResourceLocation;

public interface IGuiHelper {

    IDrawableStatic createDrawable(ResourceLocation resourceLocation, int u, int v, int width, int height);

    <V> IDrawable createDrawableIngredient(V ingredient);

    IDrawableStatic createBlankDrawable(int width, int height);

    IDrawableStatic getSlotDrawable();
}
