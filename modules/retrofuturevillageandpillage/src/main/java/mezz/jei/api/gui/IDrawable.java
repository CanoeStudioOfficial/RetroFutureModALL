package mezz.jei.api.gui;

import net.minecraft.client.Minecraft;

public interface IDrawable {

    int getWidth();

    int getHeight();

    void draw(Minecraft minecraft, int xOffset, int yOffset);
}
