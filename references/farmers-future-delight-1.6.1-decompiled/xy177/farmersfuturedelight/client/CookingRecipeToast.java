/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.toasts.GuiToast
 *  net.minecraft.client.gui.toasts.IToast
 *  net.minecraft.client.gui.toasts.IToast$Visibility
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.toasts.GuiToast;
import net.minecraft.client.gui.toasts.IToast;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;

public final class CookingRecipeToast
implements IToast {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/toast/recipe.png");
    private final List<ItemStack> stations = new ArrayList<ItemStack>();
    private final List<ItemStack> outputs = new ArrayList<ItemStack>();
    private long lastChanged;
    private boolean changed;

    public static void receive(NBTTagCompound data) {
        GuiToast manager = Minecraft.func_71410_x().func_193033_an();
        CookingRecipeToast toast = (CookingRecipeToast)manager.func_192990_a(CookingRecipeToast.class, field_193655_b);
        NBTTagList entries = data.func_150295_c("Recipes", 10);
        for (int index = 0; index < entries.func_74745_c(); ++index) {
            NBTTagCompound entry = entries.func_150305_b(index);
            ItemStack output = new ItemStack(entry.func_74775_l("Output"));
            if (output.func_190926_b()) continue;
            if (toast == null) {
                toast = new CookingRecipeToast();
                manager.func_192988_a((IToast)toast);
            }
            toast.stations.add(new ItemStack(entry.func_74775_l("Station")));
            toast.outputs.add(output);
            toast.changed = true;
        }
    }

    public IToast.Visibility func_193653_a(GuiToast manager, long elapsed) {
        if (this.changed) {
            this.lastChanged = elapsed;
            this.changed = false;
        }
        if (this.outputs.isEmpty()) {
            return IToast.Visibility.HIDE;
        }
        Minecraft minecraft = manager.func_192989_b();
        minecraft.func_110434_K().func_110577_a(BACKGROUND);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Gui.func_146110_a((int)0, (int)0, (float)0.0f, (float)0.0f, (int)160, (int)32, (float)160.0f, (float)32.0f);
        minecraft.field_71466_p.func_78276_b(I18n.func_135052_a((String)"gui.farmers_future_delight.recipe_toast.title", (Object[])new Object[0]), 30, 7, -11534256);
        minecraft.field_71466_p.func_78276_b(I18n.func_135052_a((String)"gui.farmers_future_delight.recipe_toast.description", (Object[])new Object[0]), 30, 18, -16777216);
        int index = (int)((double)elapsed / Math.max(1.0, 5000.0 / (double)this.outputs.size()) % (double)this.outputs.size());
        RenderHelper.func_74520_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a((float)0.6f, (float)0.6f, (float)1.0f);
        minecraft.func_175599_af().func_180450_b(this.stations.get(index), 3, 3);
        GlStateManager.func_179121_F();
        minecraft.func_175599_af().func_180450_b(this.outputs.get(index), 8, 8);
        return elapsed - this.lastChanged >= 5000L ? IToast.Visibility.HIDE : IToast.Visibility.SHOW;
    }
}

