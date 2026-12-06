package com.canoestudio.retrofuturecore.tag;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public final class ItemTag extends Tag<Item> {

    ItemTag(ResourceLocation id) {
        super(TagRegistry.ITEM, id);
    }

    public boolean contains(ItemStack stack) {
        return stack != null && !stack.isEmpty() && contains(stack.getItem(), stack.getMetadata());
    }

    public List<ItemStack> stacks() {
        List<ItemStack> out = new ArrayList<ItemStack>();
        Contents<Item> c = contents();
        for (Item item : c.values) {
            if (c.whole.contains(item)) {
                out.add(new ItemStack(item, 1, OreDictionary.WILDCARD_VALUE));
            } else {
                BitSet bits = c.metas.get(item);
                for (int m = bits.nextSetBit(0); m >= 0; m = bits.nextSetBit(m + 1)) {
                    out.add(new ItemStack(item, 1, m));
                }
            }
        }
        return out;
    }

    @Override
    protected boolean add(TagEntry entry, Contents<Item> out) {
        ResourceLocation rl = Tags.location(entry.id);
        if (!ForgeRegistries.ITEMS.containsKey(rl)) {
            return false;
        }
        Item item = ForgeRegistries.ITEMS.getValue(rl);
        if (entry.properties != null) {
            throw new IllegalArgumentException("an item entry takes @metadata, not [properties]: " + entry);
        }
        if (entry.meta == TagEntry.ANY || entry.meta == OreDictionary.WILDCARD_VALUE) {
            out.addWhole(item);
        } else {
            out.addMeta(item, entry.meta);
        }
        return true;
    }
}
