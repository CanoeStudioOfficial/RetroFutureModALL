/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

public abstract class FFDDeferredCreativeTab
extends CreativeTabs {
    private static final Field TAB_INDEX = ObfuscationReflectionHelper.findField(CreativeTabs.class, (String)"field_78033_n");

    protected FFDDeferredCreativeTab(String label) {
        super(label);
        field_78032_a = Arrays.copyOf(field_78032_a, field_78032_a.length - 1);
        FFDDeferredCreativeTab.setIndex(this, -1);
    }

    public final void setRegistered(boolean registered) {
        ArrayList<CreativeTabs> tabs = new ArrayList<CreativeTabs>(Arrays.asList(field_78032_a));
        boolean present = tabs.contains((Object)this);
        if (present == registered) {
            return;
        }
        if (registered) {
            tabs.add(this);
        } else {
            tabs.remove((Object)this);
        }
        for (int index = 0; index < tabs.size(); ++index) {
            CreativeTabs tab = (CreativeTabs)tabs.get(index);
            if (tab == null || tab.func_78021_a() == index) continue;
            FFDDeferredCreativeTab.setIndex(tab, index);
        }
        if (!registered) {
            FFDDeferredCreativeTab.setIndex(this, -1);
        }
        field_78032_a = tabs.toArray(new CreativeTabs[0]);
    }

    public static CreativeTabs[] registeredItemTabs(CreativeTabs[] tabs) {
        CreativeTabs[] result = tabs;
        for (int index = 0; index < tabs.length; ++index) {
            int tabIndex;
            CreativeTabs tab = tabs[index];
            if (!(tab instanceof FFDDeferredCreativeTab) || (tabIndex = tab.func_78021_a()) >= 0 && tabIndex < field_78032_a.length && field_78032_a[tabIndex] == tab) continue;
            if (result == tabs) {
                result = (CreativeTabs[])tabs.clone();
            }
            result[index] = CreativeTabs.field_78027_g;
        }
        return result;
    }

    private static void setIndex(CreativeTabs tab, int index) {
        try {
            TAB_INDEX.setInt(tab, index);
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Unable to update creative tab registration", exception);
        }
    }
}

