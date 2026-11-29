/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Enchantments
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraft.world.storage.loot.LootTable
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.command;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Enchantments;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.FFDBlockLootTables;
import xy177.farmersfuturedelight.common.command.FFDCommandCoordinates;
import xy177.farmersfuturedelight.common.command.FFDCommandEntities;
import xy177.farmersfuturedelight.common.command.FFDCommandPredicates;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;

public final class CommandLoot
extends FFDServerCommand {
    public String func_71517_b() {
        return "loot";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.loot.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 2) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        Target target = CommandLoot.parseTarget(server, sender, args);
        List<ItemStack> loot = CommandLoot.generateLoot(server, sender, args, target.sourceIndex);
        int delivered = CommandLoot.deliver(server, sender, target, loot);
        FFDCommandPredicates.recordResult(sender, delivered);
        CommandLoot.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.loot.success", (Object[])new Object[]{delivered});
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length == 1) {
            return CommandLoot.func_71530_a((String[])args, (String[])new String[]{"give", "insert", "replace", "spawn"});
        }
        if (args.length == 2 && "replace".equals(args[0])) {
            return CommandLoot.func_71530_a((String[])args, (String[])new String[]{"block", "entity"});
        }
        if (args.length == 6 && "replace".equals(args[0]) && "block".equals(args[1])) {
            ArrayList<String> slots = new ArrayList<String>();
            for (int slot = 0; slot < 54; ++slot) {
                slots.add("container." + slot);
            }
            return CommandLoot.func_175762_a((String[])args, slots);
        }
        if (args.length == 4 && "replace".equals(args[0]) && "entity".equals(args[1])) {
            return CommandLoot.func_71530_a((String[])args, (String[])new String[]{"weapon.mainhand", "weapon.offhand", "armor.head", "armor.chest", "armor.legs", "armor.feet", "container.0"});
        }
        int sourceIndex = CommandLoot.getSourceIndex(args);
        if (sourceIndex >= 0 && args.length == sourceIndex + 1) {
            return CommandLoot.func_71530_a((String[])args, (String[])new String[]{"fish", "kill", "loot", "mine"});
        }
        if (sourceIndex >= 0 && args.length == sourceIndex + 2 && ("fish".equals(args[sourceIndex]) || "loot".equals(args[sourceIndex]))) {
            ArrayList<String> tables = new ArrayList<String>();
            for (ResourceLocation table : LootTableList.func_186374_a()) {
                tables.add(table.toString());
            }
            return CommandLoot.func_175762_a((String[])args, tables);
        }
        return Collections.emptyList();
    }

    private static int getSourceIndex(String[] args) {
        if (args.length >= 5 && "spawn".equals(args[0])) {
            return 4;
        }
        if (args.length >= 2 && "give".equals(args[0])) {
            return 2;
        }
        if (args.length >= 5 && "insert".equals(args[0])) {
            return 4;
        }
        if (args.length >= 6 && "replace".equals(args[0]) && "block".equals(args[1])) {
            return args.length > 6 && CommandLoot.isInteger(args[6]) ? 7 : 6;
        }
        if (args.length >= 4 && "replace".equals(args[0]) && "entity".equals(args[1])) {
            return args.length > 4 && CommandLoot.isInteger(args[4]) ? 5 : 4;
        }
        return -1;
    }

    private static Target parseTarget(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        String type = args[0];
        if ("spawn".equals(type)) {
            CommandLoot.require(args, 5);
            Target target = new Target(TargetType.SPAWN, 4);
            target.position = CommandLoot.parsePosition(sender, args, 1);
            return target;
        }
        if ("give".equals(type)) {
            CommandLoot.require(args, 3);
            Target target = new Target(TargetType.GIVE, 2);
            target.players = FFDCommandEntities.getPlayers(server, sender, args[1]);
            return target;
        }
        if ("insert".equals(type)) {
            CommandLoot.require(args, 5);
            Target target = new Target(TargetType.INSERT, 4);
            target.blockPos = FFDCommandCoordinates.parseBlockPosition(sender, args, 1);
            return target;
        }
        if ("replace".equals(type) && args.length > 1 && "block".equals(args[1])) {
            CommandLoot.require(args, 7);
            Target target = new Target(TargetType.REPLACE_BLOCK, 6);
            target.blockPos = FFDCommandCoordinates.parseBlockPosition(sender, args, 2);
            target.slot = CommandLoot.parseContainerSlot(args[5]);
            target.sourceIndex = CommandLoot.parseOptionalCount(args, 6, target);
            return target;
        }
        if ("replace".equals(type) && args.length > 1 && "entity".equals(args[1])) {
            CommandLoot.require(args, 5);
            Target target = new Target(TargetType.REPLACE_ENTITY, 4);
            target.entities = FFDCommandEntities.getEntities(server, sender, args[2]);
            target.slotName = args[3];
            target.sourceIndex = CommandLoot.parseOptionalCount(args, 4, target);
            return target;
        }
        throw new WrongUsageException("commands.farmers_future_delight.loot.usage", new Object[0]);
    }

    private static int parseOptionalCount(String[] args, int sourceIndex, Target target) throws CommandException {
        if (sourceIndex < args.length && CommandLoot.isInteger(args[sourceIndex])) {
            target.count = CommandLoot.func_180528_a((String)args[sourceIndex], (int)0);
            return sourceIndex + 1;
        }
        return sourceIndex;
    }

    private static List<ItemStack> generateLoot(MinecraftServer server, ICommandSender sender, String[] args, int index) throws CommandException {
        if (index >= args.length) {
            throw new WrongUsageException("commands.farmers_future_delight.loot.usage", new Object[0]);
        }
        String source = args[index];
        if ("loot".equals(source)) {
            CommandLoot.requireExact(args, index, 2, 2);
            return CommandLoot.generateTable(server, sender, CommandLoot.parseTableId(args[index + 1]));
        }
        if ("fish".equals(source)) {
            CommandLoot.requireExact(args, index, 5, 6);
            ResourceLocation tableId = CommandLoot.parseTableId(args[index + 1]);
            BlockPos pos = FFDCommandCoordinates.parseBlockPosition(sender, args, index + 2);
            Vec3d origin = new Vec3d((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5);
            ItemStack tool = args.length == index + 6 ? CommandLoot.parseTool(sender, args[index + 5]) : ItemStack.field_190927_a;
            WorldServer world = CommandLoot.getWorld(server, sender);
            if (!world.func_175667_e(pos)) {
                throw new CommandException("commands.farmers_future_delight.loot.unloaded_block", new Object[0]);
            }
            List<ItemStack> loot = FFDBlockLootTables.generateTableLoot(world, tableId, tool, null, origin);
            if (loot == null) {
                throw new CommandException("commands.farmers_future_delight.loot.invalid_table", new Object[]{tableId});
            }
            return loot;
        }
        if ("kill".equals(source)) {
            CommandLoot.requireExact(args, index, 2, 2);
            Entity target = FFDCommandEntities.getEntity(server, sender, args[index + 1]);
            ResourceLocation tableId = CommandLoot.getEntityLootTable(target);
            if (tableId == null) {
                throw new CommandException("commands.farmers_future_delight.loot.no_entity_table", new Object[]{target.func_145748_c_()});
            }
            return CommandLoot.generateTable(server, sender, tableId, target, DamageSource.field_76376_m);
        }
        if ("mine".equals(source)) {
            CommandLoot.requireExact(args, index, 4, 5);
            BlockPos pos = FFDCommandCoordinates.parseBlockPosition(sender, args, index + 1);
            ItemStack tool = args.length > index + 4 ? CommandLoot.parseTool(sender, args[index + 4]) : ItemStack.field_190927_a;
            return CommandLoot.generateBlockDrops(server, sender, pos, tool);
        }
        throw new WrongUsageException("commands.farmers_future_delight.loot.usage", new Object[0]);
    }

    private static List<ItemStack> generateTable(MinecraftServer server, ICommandSender sender, ResourceLocation tableId) throws CommandException {
        return CommandLoot.generateTable(server, sender, tableId, sender.func_174793_f(), null);
    }

    private static List<ItemStack> generateTable(MinecraftServer server, ICommandSender sender, ResourceLocation tableId, @Nullable Entity lootedEntity, @Nullable DamageSource damageSource) throws CommandException {
        EntityPlayer player;
        LootTable table;
        WorldServer world = CommandLoot.getWorld(server, sender);
        FFDBlockLootTables.registerTable(tableId);
        try {
            table = world.func_184146_ak().func_186521_a(tableId);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.loot.invalid_table", new Object[]{tableId});
        }
        if (table == LootTable.field_186464_a) {
            throw new CommandException("commands.farmers_future_delight.loot.invalid_table", new Object[]{tableId});
        }
        LootContext.Builder contextBuilder = new LootContext.Builder(world);
        EntityPlayer entityPlayer = player = sender.func_174793_f() instanceof EntityPlayer ? (EntityPlayer)sender.func_174793_f() : null;
        if (player != null) {
            contextBuilder.func_186472_a((Entity)player).func_186470_a(player).func_186469_a(player.func_184817_da());
        }
        if (lootedEntity != null) {
            contextBuilder.func_186472_a(lootedEntity);
        }
        if (damageSource != null) {
            contextBuilder.func_186473_a(damageSource);
        }
        return table.func_186462_a(world.field_73012_v, contextBuilder.func_186471_a());
    }

    private static List<ItemStack> generateBlockDrops(MinecraftServer server, ICommandSender sender, BlockPos pos, ItemStack tool) throws CommandException {
        Vec3d origin;
        WorldServer world = CommandLoot.getWorld(server, sender);
        if (!world.func_175667_e(pos)) {
            throw new CommandException("commands.farmers_future_delight.loot.unloaded_block", new Object[0]);
        }
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        EntityPlayer player = sender.func_174793_f() instanceof EntityPlayer ? (EntityPlayer)sender.func_174793_f() : null;
        List<ItemStack> lootTableDrops = FFDBlockLootTables.generateLoot(world, state, tool, player, origin = new Vec3d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p()));
        if (lootTableDrops != null) {
            return lootTableDrops;
        }
        if (player != null && EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185306_r, (ItemStack)tool) > 0 && block.canSilkHarvest((World)world, pos, state, player)) {
            ItemStack silkTouchDrop = CommandLoot.getSilkTouchDrop(block, state);
            return silkTouchDrop.func_190926_b() ? Collections.emptyList() : Collections.singletonList(silkTouchDrop);
        }
        int fortune = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185308_t, (ItemStack)tool);
        return block.getDrops((IBlockAccess)world, pos, state, fortune);
    }

    private static ItemStack getSilkTouchDrop(Block block, IBlockState state) {
        try {
            Method method = ObfuscationReflectionHelper.findMethod(Block.class, (String)"func_180643_i", ItemStack.class, (Class[])new Class[]{IBlockState.class});
            Object result = method.invoke((Object)block, state);
            return result instanceof ItemStack ? (ItemStack)result : ItemStack.field_190927_a;
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            return ItemStack.field_190927_a;
        }
    }

    private static int deliver(MinecraftServer server, ICommandSender sender, Target target, List<ItemStack> loot) throws CommandException {
        if (target.type == TargetType.SPAWN) {
            WorldServer world = CommandLoot.getWorld(server, sender);
            int delivered = 0;
            for (ItemStack stack : loot) {
                EntityItem item = new EntityItem((World)world, ((Target)target).position.field_72450_a, ((Target)target).position.field_72448_b, ((Target)target).position.field_72449_c, stack.func_77946_l());
                item.func_174869_p();
                if (!world.func_72838_d((Entity)item)) continue;
                ++delivered;
            }
            return delivered;
        }
        if (target.type == TargetType.GIVE) {
            int delivered = 0;
            for (ItemStack stack : loot) {
                for (EntityPlayerMP player : target.players) {
                    if (!player.field_71071_by.func_70441_a(stack.func_77946_l())) continue;
                    ++delivered;
                }
            }
            return delivered;
        }
        if (target.type == TargetType.INSERT || target.type == TargetType.REPLACE_BLOCK) {
            int slot;
            IInventory inventory = CommandLoot.getInventory(server, sender, target.blockPos);
            if (target.type == TargetType.INSERT) {
                int delivered = 0;
                for (ItemStack stack : loot) {
                    if (!CommandLoot.insert(inventory, stack.func_77946_l())) continue;
                    ++delivered;
                }
                inventory.func_70296_d();
                return delivered;
            }
            int count = target.count == null ? loot.size() : target.count.intValue();
            CommandLoot.checkSlot(target.slot, inventory.func_70302_i_());
            int delivered = 0;
            for (int offset = 0; offset < count && (slot = target.slot + offset) < inventory.func_70302_i_(); ++offset) {
                ItemStack stack;
                ItemStack itemStack = stack = offset < loot.size() ? loot.get(offset).func_77946_l() : ItemStack.field_190927_a;
                if (!stack.func_190926_b() && !inventory.func_94041_b(slot, stack)) continue;
                inventory.func_70299_a(slot, stack);
                ++delivered;
            }
            inventory.func_70296_d();
            return delivered;
        }
        int count = target.count == null ? loot.size() : target.count.intValue();
        int delivered = 0;
        for (Entity entity : target.entities) {
            for (int offset = 0; offset < count; ++offset) {
                ItemStack stack;
                ItemStack itemStack = stack = offset < loot.size() ? loot.get(offset).func_77946_l() : ItemStack.field_190927_a;
                if (!CommandLoot.replaceEntitySlot(entity, target.slotName, offset, stack)) continue;
                ++delivered;
            }
            if (!(entity instanceof EntityPlayerMP)) continue;
            ((EntityPlayerMP)entity).field_71069_bz.func_75142_b();
        }
        return delivered;
    }

    private static boolean replaceEntitySlot(Entity entity, String slotName, int offset, ItemStack stack) throws CommandException {
        int slotId = CommandLoot.parseEntitySlotId(slotName) + offset;
        return entity.func_174820_d(slotId, stack);
    }

    private static int parseEntitySlotId(String slotName) throws CommandException {
        if ("weapon.mainhand".equals(slotName)) {
            return 98;
        }
        if ("weapon.offhand".equals(slotName)) {
            return 99;
        }
        if (slotName.startsWith("armor.")) {
            String armorSlot = slotName.substring("armor.".length());
            for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                if (slot.func_188453_a() != EntityEquipmentSlot.Type.ARMOR || !slot.func_188450_d().equals(armorSlot)) continue;
                return 100 + slot.func_188454_b();
            }
        }
        if (slotName.startsWith("container.")) {
            return CommandLoot.parseContainerSlot(slotName);
        }
        throw new CommandException("commands.farmers_future_delight.loot.invalid_slot", new Object[]{slotName});
    }

    private static IInventory getInventory(MinecraftServer server, ICommandSender sender, BlockPos pos) throws CommandException {
        WorldServer world = CommandLoot.getWorld(server, sender);
        if (!world.func_175667_e(pos)) {
            throw new CommandException("commands.farmers_future_delight.loot.unloaded_block", new Object[0]);
        }
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof IInventory)) {
            throw new CommandException("commands.farmers_future_delight.loot.not_container", new Object[]{pos});
        }
        return (IInventory)tile;
    }

    private static boolean insert(IInventory inventory, ItemStack stack) {
        boolean changed = false;
        for (int slot = 0; slot < inventory.func_70302_i_() && !stack.func_190926_b(); ++slot) {
            if (!inventory.func_94041_b(slot, stack)) continue;
            ItemStack existing = inventory.func_70301_a(slot);
            if (existing.func_190926_b()) {
                int count = Math.min(stack.func_190916_E(), Math.min(stack.func_77976_d(), inventory.func_70297_j_()));
                ItemStack placed = stack.func_77946_l();
                placed.func_190920_e(count);
                inventory.func_70299_a(slot, placed);
                stack.func_190918_g(count);
                changed = true;
                continue;
            }
            if (!ItemStack.func_179545_c((ItemStack)existing, (ItemStack)stack) || !ItemStack.func_77970_a((ItemStack)existing, (ItemStack)stack)) continue;
            int max = Math.min(existing.func_77976_d(), inventory.func_70297_j_());
            int count = Math.min(stack.func_190916_E(), Math.max(0, max - existing.func_190916_E()));
            if (count <= 0) continue;
            existing.func_190917_f(count);
            stack.func_190918_g(count);
            changed = true;
        }
        return changed;
    }

    private static int parseContainerSlot(String slotName) throws CommandException {
        if (!slotName.startsWith("container.")) {
            throw new CommandException("commands.farmers_future_delight.loot.invalid_slot", new Object[]{slotName});
        }
        try {
            return Integer.parseInt(slotName.substring("container.".length()));
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.loot.invalid_slot", new Object[]{slotName});
        }
    }

    private static void checkSlot(int slot, int size) throws CommandException {
        if (slot < 0 || slot >= size) {
            throw new CommandException("commands.farmers_future_delight.loot.invalid_slot", new Object[]{"container." + slot});
        }
    }

    private static ItemStack parseTool(ICommandSender sender, String value) throws CommandException {
        Entity entity = sender.func_174793_f();
        if (("mainhand".equals(value) || "offhand".equals(value)) && entity instanceof EntityLivingBase) {
            return ((EntityLivingBase)entity).func_184586_b("mainhand".equals(value) ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND).func_77946_l();
        }
        return new ItemStack(CommandLoot.func_147179_f((ICommandSender)sender, (String)value));
    }

    private static Vec3d parsePosition(ICommandSender sender, String[] args, int start) throws CommandException {
        return FFDCommandCoordinates.parse(sender, args, start, false);
    }

    private static ResourceLocation parseTableId(String value) throws CommandException {
        try {
            return new ResourceLocation(value);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.loot.invalid_table", new Object[]{value});
        }
    }

    private static ResourceLocation getEntityLootTable(Entity entity) {
        if (!(entity instanceof EntityLiving)) {
            return null;
        }
        for (Class<?> current = entity.getClass(); current != null && EntityLiving.class.isAssignableFrom(current); current = current.getSuperclass()) {
            try {
                Method method = current.getDeclaredMethod("getLootTable", new Class[0]);
                method.setAccessible(true);
                Object value = method.invoke((Object)entity, new Object[0]);
                return value instanceof ResourceLocation ? (ResourceLocation)value : null;
            }
            catch (NoSuchMethodException exception) {
                continue;
            }
            catch (ReflectiveOperationException | RuntimeException exception) {
                return null;
            }
        }
        return null;
    }

    private static WorldServer getWorld(MinecraftServer server, ICommandSender sender) {
        return server.func_71218_a(sender.func_130014_f_().field_73011_w.getDimension());
    }

    private static void require(String[] args, int length) throws WrongUsageException {
        if (args.length < length) {
            throw new WrongUsageException("commands.farmers_future_delight.loot.usage", new Object[0]);
        }
    }

    private static void requireExact(String[] args, int start, int minLength, int maxLength) throws WrongUsageException {
        if (args.length < start + minLength || args.length > start + maxLength) {
            throw new WrongUsageException("commands.farmers_future_delight.loot.usage", new Object[0]);
        }
    }

    private static boolean isInteger(String value) {
        try {
            Integer.parseInt(value);
            return true;
        }
        catch (NumberFormatException exception) {
            return false;
        }
    }

    private static final class Target {
        private final TargetType type;
        private int sourceIndex;
        private BlockPos blockPos;
        private Vec3d position;
        private List<EntityPlayerMP> players;
        private List<Entity> entities;
        private int slot;
        private String slotName;
        private Integer count;

        private Target(TargetType type, int sourceIndex) {
            this.type = type;
            this.sourceIndex = sourceIndex;
        }
    }

    private static enum TargetType {
        SPAWN,
        GIVE,
        INSERT,
        REPLACE_BLOCK,
        REPLACE_ENTITY;

    }
}

