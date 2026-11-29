/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.Advancement
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockHorizontal
 *  net.minecraft.block.BlockJukebox
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemRecord
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.CraftingManager
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntityLockableLoot
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.living.BabyEntitySpawnEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingEntityUseItemEvent$Finish
 *  net.minecraftforge.event.entity.player.ItemFishedEvent
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$EntityInteract
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.event.world.BlockEvent$EntityPlaceEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$ItemCraftedEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$ItemPickupEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedOutEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.advancements.Advancement;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemRecord;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntityLockableLoot;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityAllay;
import xy177.farmersfuturedelight.common.entity.EntityFrog;
import xy177.farmersfuturedelight.common.entity.EntityGoat;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.RecipeDecoratedPot;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherStructures;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDAdvancementEvents {
    private static final double WORLD_TOP = 319.0;
    private static final double WORLD_BOTTOM = -59.0;
    private static final double REQUIRED_FALL = 379.0;
    private static final Map<UUID, FallState> FALLS = new HashMap<UUID, FallState>();
    private static final Map<UUID, Integer> VILLAGER_TRADES = new HashMap<UUID, Integer>();

    private FFDAdvancementEvents() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onJukeboxUse(PlayerInteractEvent.RightClickBlock event) {
        if (event.getWorld().field_72995_K || event.isCanceled() || !(event.getEntityPlayer() instanceof EntityPlayerMP) || !(event.getItemStack().func_77973_b() instanceof ItemRecord)) {
            return;
        }
        BlockPos pos = event.getPos();
        if (event.getWorld().func_180495_p(pos).func_177230_c() == Blocks.field_150421_aI && !((Boolean)event.getWorld().func_180495_p(pos).func_177229_b((IProperty)BlockJukebox.field_176432_a)).booleanValue() && FFDVerticalBiomeManager.isBiome(event.getWorld(), pos, FFDVerticalBiome.MEADOW)) {
            FFDAdvancements.PLAY_JUKEBOX_IN_MEADOWS.trigger((EntityPlayerMP)event.getEntityPlayer());
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onItemConsumed(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.getEntityLiving();
        String path = FFDAdvancementEvents.itemPath(event.getItem());
        if ("sweetberries".equals(path) || "sweetberry".equals(path)) {
            FFDAdvancements.CONSUME_SWEET_BERRIES.trigger(player);
        } else if ("glowberries".equals(path) || "glowberry".equals(path)) {
            FFDAdvancements.CONSUME_GLOW_BERRIES.trigger(player);
        } else if ("honeybottle".equals(path) || "honeybottles".equals(path)) {
            FFDAdvancements.CONSUME_HONEY_BOTTLE.trigger(player);
        } else if ("driedkelp".equals(path)) {
            FFDAdvancements.CONSUME_DRIED_KELP.trigger(player);
        }
    }

    @SubscribeEvent
    public static void onBabySpawn(BabyEntitySpawnEvent event) {
        if (!(event.getCausedByPlayer() instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.getCausedByPlayer();
        String childPath = FFDAdvancementEvents.entityPath((Entity)event.getChild());
        if ("bee".equals(childPath)) {
            FFDAdvancements.BRED_BEE.trigger(player);
        } else if ("cat".equals(childPath)) {
            FFDAdvancements.BRED_CAT.trigger(player);
        } else if ("fox".equals(childPath)) {
            FFDAdvancements.BRED_FOX.trigger(player);
        } else if ("panda".equals(childPath)) {
            FFDAdvancements.BRED_PANDA.trigger(player);
        } else if ("turtle".equals(childPath)) {
            FFDAdvancements.BRED_TURTLE.trigger(player);
        } else if ("goat".equals(childPath)) {
            FFDAdvancements.BRED_GOAT.trigger(player);
        } else if ("axolotl".equals(childPath)) {
            FFDAdvancements.BRED_AXOLOTL.trigger(player);
        } else if ("hoglin".equals(childPath)) {
            FFDAdvancements.BRED_HOGLIN.trigger(player);
        } else if ("strider".equals(childPath)) {
            FFDAdvancements.BRED_STRIDER.trigger(player);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onLivingDeath(LivingDeathEvent event) {
        Entity source = event.getSource().func_76346_g();
        if (!(source instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)source;
        String path = FFDAdvancementEvents.entityPath((Entity)event.getEntityLiving());
        if ("phantom".equals(path)) {
            FFDAdvancements.KILL_PHANTOM.trigger(player);
        } else if ("pillager".equals(path)) {
            FFDAdvancements.KILL_PILLAGER.trigger(player);
        } else if ("ravager".equals(path)) {
            FFDAdvancements.KILL_RAVAGER.trigger(player);
        } else if ("piglin".equals(path)) {
            FFDAdvancements.KILL_PIGLIN.trigger(player);
        } else if ("hoglin".equals(path)) {
            FFDAdvancements.KILL_HOGLIN.trigger(player);
        } else if ("zoglin".equals(path)) {
            FFDAdvancements.KILL_ZOGLIN.trigger(player);
        }
    }

    @SubscribeEvent
    public static void onItemFished(ItemFishedEvent event) {
        if (!(event.getEntityPlayer() instanceof EntityPlayerMP)) {
            return;
        }
        for (ItemStack drop : event.getDrops()) {
            if (drop.func_190926_b() || drop.func_77973_b() != Items.field_151115_aP) continue;
            FFDAdvancements.FISHY_BUSINESS.trigger((EntityPlayerMP)event.getEntityPlayer());
            return;
        }
    }

    @SubscribeEvent
    public static void onItemPickup(PlayerEvent.ItemPickupEvent event) {
        UUID id;
        if (!(event.player instanceof EntityPlayerMP) || !(event.player.field_70170_p instanceof WorldServer) || event.getStack().func_190926_b()) {
            return;
        }
        String thrower = event.getOriginalEntity().func_145800_j();
        if (thrower == null || thrower.length() != 36) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        if (!FFDAdvancements.ALLAY_DELIVER_ITEM_TO_PLAYER.hasListeners(player)) {
            return;
        }
        try {
            id = UUID.fromString(thrower);
        }
        catch (IllegalArgumentException ignored) {
            return;
        }
        if (((WorldServer)player.field_70170_p).func_175733_a(id) instanceof EntityAllay) {
            FFDAdvancements.ALLAY_DELIVER_ITEM_TO_PLAYER.trigger(player);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onFrogLeash(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof EntityFrog) || event.getItemStack().func_77973_b() != Items.field_151058_ca || !(event.getEntityPlayer() instanceof EntityPlayerMP)) {
            return;
        }
        EntityFrog frog = (EntityFrog)event.getTarget();
        EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
        if (frog.func_70089_S() && frog.func_184652_a((EntityPlayer)player)) {
            FFDAdvancements.LEASH_FROG_VARIANT.trigger(player, frog.getVariant().id);
        }
    }

    public static void containerLoot(TileEntityLockableLoot container, EntityPlayer player) {
        ResourceLocation table = container.func_184276_b();
        if (player instanceof EntityPlayerMP && !player.func_175149_v() && table != null && ("farmers_future_delight".equals(table.func_110624_b()) || "minecraft".equals(table.func_110624_b())) && table.func_110623_a().startsWith("chests/bastion_")) {
            FFDAdvancements.LOOT_BASTION.trigger((EntityPlayerMP)player);
        }
    }

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        IRecipe recipe;
        if (!(event.player instanceof EntityPlayerMP) || !(event.craftMatrix instanceof InventoryCrafting) || !event.crafting.func_190926_b() && event.crafting.func_77973_b() != FFDItems.DECORATED_POT) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        if (!FFDAdvancements.CRAFT_SHERD_POT.hasListeners(player)) {
            return;
        }
        InventoryCrafting grid = (InventoryCrafting)event.craftMatrix;
        int sherds = 0;
        for (int slot = 0; slot < grid.func_70302_i_(); ++slot) {
            ItemStack stack = grid.func_70301_a(slot);
            if (stack.func_190926_b()) continue;
            if (!FFDItems.isPotterySherd(stack.func_77973_b())) {
                return;
            }
            ++sherds;
        }
        if (sherds == 4 && (recipe = CraftingManager.func_192413_b((InventoryCrafting)grid, (World)player.field_70170_p)) != null && RecipeDecoratedPot.ID.equals((Object)recipe.getRegistryName())) {
            FFDAdvancements.CRAFT_SHERD_POT.trigger(player);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBlockPlaced(BlockEvent.EntityPlaceEvent event) {
        boolean bookshelf;
        if (!(event.getEntity() instanceof EntityPlayerMP)) {
            return;
        }
        IBlockState placed = event.getPlacedBlock();
        Block block = placed.func_177230_c();
        boolean bl = bookshelf = block == FFDBlocks.CHISELED_BOOKSHELF;
        if (!bookshelf && !FFDAdvancementEvents.isComparator(block)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.getEntity();
        if (!FFDAdvancements.READ_CHISELED_BOOKSHELF.hasListeners(player)) {
            return;
        }
        World world = event.getWorld();
        BlockPos pos = event.getPos();
        if (bookshelf) {
            for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
                IBlockState neighbor = world.func_180495_p(pos.func_177972_a(direction));
                if (!FFDAdvancementEvents.isComparator(neighbor.func_177230_c()) || neighbor.func_177229_b((IProperty)BlockHorizontal.field_185512_D) != direction.func_176734_d()) continue;
                FFDAdvancements.READ_CHISELED_BOOKSHELF.trigger(player, "chiseled_bookshelf");
                return;
            }
        } else if (world.func_180495_p(pos.func_177972_a((EnumFacing)placed.func_177229_b((IProperty)BlockHorizontal.field_185512_D))).func_177230_c() == FFDBlocks.CHISELED_BOOKSHELF) {
            FFDAdvancements.READ_CHISELED_BOOKSHELF.trigger(player, "comparator");
        }
    }

    private static boolean isComparator(Block block) {
        return block == Blocks.field_150441_bU || block == Blocks.field_150455_bV;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.field_70170_p.field_72995_K || !(event.player instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        FFDAdvancementEvents.checkGoatBoat(player);
        FFDAdvancementEvents.checkWorldHeightFall(player);
        FFDAdvancementEvents.checkWorldHeightTrade(player);
        FFDVerticalBiome vertical = FFDVerticalBiomeManager.getBiome(player.field_70170_p, player.func_180425_c());
        FFDAdvancements.triggerVerticalBiome(player, vertical);
        if (player.field_70173_aa % 20 == 0) {
            FFDAdvancementEvents.checkInventoryAdvancements(player);
            FFDAdvancementEvents.checkNetherAdvancements(player, vertical);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)event.player;
            FFDAdvancementEvents.rememberTradeCount(player);
            FFDAdvancementEvents.satisfyDisabledCompatibilityCriteria(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.player.func_110124_au();
        FALLS.remove(id);
        VILLAGER_TRADES.remove(id);
    }

    private static void checkNetherAdvancements(EntityPlayerMP player, FFDVerticalBiome biome) {
        if (player.field_70170_p.field_73011_w.getDimension() != -1 || !NetherGeneration.isModern(player.field_70170_p) && !NetherApiCompat.isWorld(player.field_70170_p)) {
            return;
        }
        if (biome == FFDVerticalBiome.NETHER_WASTES) {
            FFDAdvancements.VISIT_NETHER_WASTES.trigger(player);
        }
        if (biome == FFDVerticalBiome.SOUL_SAND_VALLEY) {
            FFDAdvancements.VISIT_SOUL_SAND_VALLEY.trigger(player);
        }
        if (biome == FFDVerticalBiome.CRIMSON_FOREST) {
            FFDAdvancements.VISIT_CRIMSON_FOREST.trigger(player);
        }
        if (biome == FFDVerticalBiome.WARPED_FOREST) {
            FFDAdvancements.VISIT_WARPED_FOREST.trigger(player);
        }
        if (biome == FFDVerticalBiome.BASALT_DELTAS) {
            FFDAdvancements.VISIT_BASALT_DELTAS.trigger(player);
        }
        if (FFDAdvancements.FIND_BASTION.hasListeners(player) && FFDNetherStructures.inside(player.field_70170_p, player.func_180425_c())) {
            FFDAdvancements.FIND_BASTION.trigger(player);
        }
    }

    private static void checkInventoryAdvancements(EntityPlayerMP player) {
        if (FFDAdvancements.OBTAIN_ANCIENT_DEBRIS.hasListeners(player) && FFDAdvancementEvents.hasInventoryItem((EntityPlayer)player, FFDItems.ANCIENT_DEBRIS)) {
            FFDAdvancements.OBTAIN_ANCIENT_DEBRIS.trigger(player);
        }
        if (FFDAdvancements.OBTAIN_CRYING_OBSIDIAN.hasListeners(player) && FFDAdvancementEvents.hasInventoryItem((EntityPlayer)player, FFDItems.CRYING_OBSIDIAN)) {
            FFDAdvancements.OBTAIN_CRYING_OBSIDIAN.trigger(player);
        }
        if (FFDAdvancements.NETHERITE_ARMOR.hasListeners(player) && FFDAdvancementEvents.hasNetheriteArmor((EntityPlayer)player)) {
            FFDAdvancements.NETHERITE_ARMOR.trigger(player);
        }
        if (FFDAdvancements.OBTAIN_NETHERITE_HOE.hasListeners(player) && FFDAdvancementEvents.hasInventoryItem((EntityPlayer)player, FFDItems.NETHERITE_HOE)) {
            FFDAdvancements.OBTAIN_NETHERITE_HOE.trigger(player);
        }
        if (FFDAdvancements.OBTAIN_BLACKSTONE.hasListeners(player) && FFDAdvancementEvents.hasInventoryItem((EntityPlayer)player, Item.func_150898_a((Block)FFDBlocks.BLACKSTONE))) {
            FFDAdvancements.OBTAIN_BLACKSTONE.trigger(player);
        }
    }

    private static boolean hasInventoryItem(EntityPlayer player, Item item) {
        ItemStack expected = FFDItems.effectiveStack(item);
        if (expected.func_190926_b()) {
            return false;
        }
        for (ItemStack stack : player.field_71071_by.field_70462_a) {
            if (stack.func_190926_b() || stack.func_77973_b() != expected.func_77973_b()) continue;
            return true;
        }
        for (ItemStack stack : player.field_71071_by.field_70460_b) {
            if (stack.func_190926_b() || stack.func_77973_b() != expected.func_77973_b()) continue;
            return true;
        }
        return !player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() == expected.func_77973_b();
    }

    private static boolean hasNetheriteArmor(EntityPlayer player) {
        Item[] required;
        for (Item requiredItem : required = new Item[]{FFDItems.NETHERITE_HELMET, FFDItems.NETHERITE_CHESTPLATE, FFDItems.NETHERITE_LEGGINGS, FFDItems.NETHERITE_BOOTS}) {
            if (FFDAdvancementEvents.hasInventoryItem(player, requiredItem)) continue;
            return false;
        }
        return true;
    }

    private static void checkGoatBoat(EntityPlayerMP player) {
        Entity vehicle = player.func_184187_bx();
        if (!(vehicle instanceof EntityBoat)) {
            return;
        }
        for (Entity passenger : vehicle.func_184188_bt()) {
            if (!(passenger instanceof EntityGoat)) continue;
            FFDAdvancements.RIDE_A_BOAT_WITH_A_GOAT.trigger(player);
            return;
        }
    }

    private static void checkWorldHeightFall(EntityPlayerMP player) {
        boolean landed;
        UUID id = player.func_110124_au();
        FallState fall = FALLS.get(id);
        if (player.field_70163_u >= 319.0) {
            if (fall == null || player.field_70163_u > fall.startY) {
                FALLS.put(id, new FallState(player.field_71093_bK, player.field_70163_u, player.field_70163_u));
            } else {
                fall.lastY = player.field_70163_u;
            }
            return;
        }
        if (fall == null) {
            return;
        }
        if (fall.dimension != player.field_71093_bK || player.field_70163_u > fall.lastY + 1.0) {
            FALLS.remove(id);
            return;
        }
        if (player.field_70163_u < fall.lastY) {
            fall.descending = true;
        }
        fall.lastY = player.field_70163_u;
        boolean bl = landed = player.field_70122_E || player.func_70090_H() || player.func_180799_ab() || player.func_184218_aH();
        if (!landed) {
            return;
        }
        FALLS.remove(id);
        if (fall.descending && player.func_70089_S() && player.field_70163_u <= -59.0 && fall.startY - player.field_70163_u >= 379.0) {
            FFDAdvancements.FALL_FROM_WORLD_HEIGHT.trigger(player);
        }
    }

    private static void checkWorldHeightTrade(EntityPlayerMP player) {
        int trades = player.func_147099_x().func_77444_a(StatList.field_188075_I);
        Integer previous = VILLAGER_TRADES.put(player.func_110124_au(), trades);
        if (previous != null && trades > previous && player.field_70163_u >= 319.0) {
            FFDAdvancements.TRADE_AT_WORLD_HEIGHT.trigger(player);
        }
    }

    private static void rememberTradeCount(EntityPlayerMP player) {
        VILLAGER_TRADES.put(player.func_110124_au(), player.func_147099_x().func_77444_a(StatList.field_188075_I));
    }

    private static void satisfyDisabledCompatibilityCriteria(EntityPlayerMP player) {
        if (FFDConfig.hoglinMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_HOGLIN.trigger(player);
            FFDAdvancementEvents.grantDisabledMobCriterion(player, "hoglin");
        }
        if (FFDConfig.striderMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_STRIDER.trigger(player);
        }
        if (FFDConfig.piglinMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancementEvents.grantDisabledMobCriterion(player, "piglin");
        }
        if (FFDConfig.zoglinMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancementEvents.grantDisabledMobCriterion(player, "zoglin");
        }
        if (FFDConfig.catMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_CAT.trigger(player);
            FFDAdvancements.completeCatCatalogue(player);
        }
        if (FFDConfig.sweetBerryMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.CONSUME_SWEET_BERRIES.trigger(player);
        }
        if (FFDConfig.glowBerryMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.CONSUME_GLOW_BERRIES.trigger(player);
        }
        if (FFDConfig.honeyMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.CONSUME_HONEY_BOTTLE.trigger(player);
            FFDAdvancements.BRED_BEE.trigger(player);
        }
        if (FFDConfig.kelpMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.CONSUME_DRIED_KELP.trigger(player);
        }
        if (FFDConfig.turtleMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_TURTLE.trigger(player);
        }
        if (FFDConfig.foxMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_FOX.trigger(player);
        }
        if (FFDConfig.pandaMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_PANDA.trigger(player);
        }
        if (FFDConfig.pillagerMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancementEvents.grantDisabledMobCriterion(player, "pillager");
        }
        if (FFDConfig.ravagerMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancementEvents.grantDisabledMobCriterion(player, "ravager");
        }
        if (FFDConfig.goatMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_GOAT.trigger(player);
        }
        if (FFDConfig.axolotlMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.BRED_AXOLOTL.trigger(player);
        }
        if (FFDConfig.phantomMode == FFDConfig.FeatureMode.DISABLED) {
            FFDAdvancements.KILL_PHANTOM.trigger(player);
        }
    }

    private static void grantDisabledMobCriterion(EntityPlayerMP player, String criterion) {
        Advancement advancement = player.func_184102_h().func_191949_aK().func_192778_a(new ResourceLocation("minecraft", "adventure/kill_all_mobs"));
        if (advancement != null) {
            player.func_192039_O().func_192750_a(advancement, criterion);
        }
    }

    private static String itemPath(ItemStack stack) {
        if (stack == null || stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return "";
        }
        return stack.func_77973_b().getRegistryName().func_110623_a().toLowerCase(Locale.ROOT).replace("_", "");
    }

    private static String entityPath(Entity entity) {
        if (entity == null) {
            return "";
        }
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        return id == null ? "" : id.func_110623_a().toLowerCase(Locale.ROOT);
    }

    private static final class FallState {
        private final int dimension;
        private final double startY;
        private double lastY;
        private boolean descending;

        private FallState(int dimension, double startY, double lastY) {
            this.dimension = dimension;
            this.startY = startY;
            this.lastY = lastY;
        }
    }
}

