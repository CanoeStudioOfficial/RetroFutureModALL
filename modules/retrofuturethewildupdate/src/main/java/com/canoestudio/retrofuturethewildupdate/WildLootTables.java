package com.canoestudio.retrofuturethewildupdate;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildLootTables {
    public static final ResourceLocation FROG = table("frog");
    public static final ResourceLocation TADPOLE = table("tadpole");
    public static final ResourceLocation WARDEN = table("warden");
    public static final ResourceLocation FROGLIGHTS = table("magma_cube_frog");
    public static final ResourceLocation ANCIENT_CITY =
            new ResourceLocation(Tags.MOD_ID, "chests/ancient_city");
    public static final ResourceLocation ANCIENT_CITY_ICE_BOX =
            new ResourceLocation(Tags.MOD_ID, "chests/ancient_city_ice_box");

    private WildLootTables() {
    }

    public static void register() {
        for (ResourceLocation table : new ResourceLocation[] {
                FROG, TADPOLE, WARDEN, FROGLIGHTS,
                ANCIENT_CITY, ANCIENT_CITY_ICE_BOX
        }) {
            if (!LootTableList.getAll().contains(table)) {
                LootTableList.register(table);
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onFrogKill(LivingDropsEvent event) {
        if (!(event.getEntityLiving() instanceof EntityMagmaCube)
                || ((EntityMagmaCube) event.getEntityLiving())
                .getSlimeSize() != 1
                || !(event.getSource().getTrueSource()
                instanceof EntityFrog)
                || event.getEntityLiving().world.isRemote
                || !event.getEntityLiving().world.getGameRules()
                .getBoolean("doMobLoot")) {
            return;
        }
        EntityFrog frog = (EntityFrog)
                event.getSource().getTrueSource();
        net.minecraft.block.Block block;
        switch (frog.getVariant()) {
            case COLD:
                block = WildBlocks.VERDANT_FROGLIGHT;
                break;
            case WARM:
                block = WildBlocks.PEARLESCENT_FROGLIGHT;
                break;
            default:
                block = WildBlocks.OCHRE_FROGLIGHT;
                break;
        }
        EntityItem drop = new EntityItem(
                event.getEntityLiving().world,
                event.getEntityLiving().posX,
                event.getEntityLiving().posY,
                event.getEntityLiving().posZ,
                new ItemStack(Item.getItemFromBlock(block)));
        drop.setDefaultPickupDelay();
        event.getDrops().add(drop);
    }

    private static ResourceLocation table(String name) {
        return new ResourceLocation(Tags.MOD_ID, "entities/" + name);
    }
}
