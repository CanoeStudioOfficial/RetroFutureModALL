/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDSuspiciousStewIngredients {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Suspicious Stew");
    private static List<Rule> rules;

    private FFDSuspiciousStewIngredients() {
    }

    public static synchronized List<Rule> getRules() {
        if (rules != null) {
            return rules;
        }
        ArrayList<Rule> parsed = new ArrayList<Rule>();
        String[] entries = FFDConfig.suspiciousStewIngredients;
        if (entries != null) {
            for (String entry : entries) {
                try {
                    String[] fields = entry.split(";", -1);
                    if (fields.length != 4) {
                        throw new IllegalArgumentException("Expected four fields");
                    }
                    ResourceLocation id = new ResourceLocation(fields[0].trim());
                    Item item = (Item)ForgeRegistries.ITEMS.getValue(id);
                    if ("farmers_future_delight".equals(id.func_110624_b())) {
                        if ("cornflower".equals(id.func_110623_a())) {
                            item = FFDItems.effectiveItem(FFDItems.CORNFLOWER);
                        } else if ("lily_of_the_valley".equals(id.func_110623_a())) {
                            item = FFDItems.effectiveItem(FFDItems.LILY_OF_THE_VALLEY);
                        } else if ("wither_rose".equals(id.func_110623_a())) {
                            item = FFDItems.effectiveItem(FFDItems.WITHER_ROSE);
                        } else if ("golden_dandelion".equals(id.func_110623_a())) {
                            item = FFDItems.effectiveItem(FFDItems.GOLDEN_DANDELION);
                        }
                    }
                    int metadata = "*".equals(fields[1].trim()) ? Short.MAX_VALUE : Integer.parseInt(fields[1].trim());
                    Potion potion = (Potion)ForgeRegistries.POTIONS.getValue(new ResourceLocation(fields[2].trim()));
                    int duration = Integer.parseInt(fields[3].trim());
                    if (item == null || item == Items.field_190931_a || potion == null || metadata < 0 || metadata > Short.MAX_VALUE || duration <= 0) {
                        throw new IllegalArgumentException("Unknown item/effect or invalid metadata/duration");
                    }
                    for (Rule rule : parsed) {
                        if (rule.item != item || rule.metadata != metadata) continue;
                        throw new IllegalArgumentException("Duplicate ingredient and metadata");
                    }
                    parsed.add(new Rule(item, metadata, potion, duration));
                }
                catch (RuntimeException exception) {
                    LOGGER.warn("Ignoring suspicious stew ingredient rule {}: {}", (Object)entry, (Object)exception.getMessage());
                }
            }
        }
        rules = Collections.unmodifiableList(parsed);
        return rules;
    }

    public static Rule find(ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        Rule wildcard = null;
        for (Rule rule : FFDSuspiciousStewIngredients.getRules()) {
            if (rule.item != stack.func_77973_b()) continue;
            if (rule.metadata == stack.func_77960_j()) {
                return rule;
            }
            if (rule.metadata != Short.MAX_VALUE) continue;
            wildcard = rule;
        }
        return wildcard;
    }

    public static PotionEffect getEffect(ItemStack stack) {
        Rule rule = FFDSuspiciousStewIngredients.find(stack);
        return rule == null ? null : rule.createEffect();
    }

    public static final class Rule {
        private final Item item;
        private final int metadata;
        private final Potion potion;
        private final int duration;

        private Rule(Item item, int metadata, Potion potion, int duration) {
            this.item = item;
            this.metadata = metadata;
            this.potion = potion;
            this.duration = duration;
        }

        public PotionEffect createEffect() {
            return new PotionEffect(this.potion, this.duration);
        }

        public String getRecipeName() {
            if (this.item == Item.func_150898_a((Block)Blocks.field_150327_N) && this.metadata == 0) {
                return "dandelion";
            }
            if (this.item == Item.func_150898_a((Block)Blocks.field_150328_O) && this.metadata >= 0 && this.metadata <= 8) {
                return (new String[]{"poppy", "blue_orchid", "allium", "azure_bluet", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy"})[this.metadata];
            }
            if (this.item == FFDItems.effectiveItem(FFDItems.CORNFLOWER) && this.metadata == 0) {
                return "cornflower";
            }
            if (this.item == FFDItems.effectiveItem(FFDItems.LILY_OF_THE_VALLEY) && this.metadata == 0) {
                return "lily_of_the_valley";
            }
            if (this.item == FFDItems.effectiveItem(FFDItems.WITHER_ROSE) && this.metadata == 0) {
                return "wither_rose";
            }
            ResourceLocation id = this.item.getRegistryName();
            return "custom/" + id.func_110624_b() + "/" + id.func_110623_a() + "/" + this.metadata;
        }

        public Ingredient ingredient() {
            return new Ingredient(new ItemStack[]{new ItemStack(this.item, 1, this.metadata)}){

                public boolean apply(ItemStack stack) {
                    return stack != null && FFDSuspiciousStewIngredients.find(stack) == this;
                }

                public boolean isSimple() {
                    return false;
                }
            };
        }
    }
}

