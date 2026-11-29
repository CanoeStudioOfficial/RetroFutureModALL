/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockAnvil
 *  net.minecraft.block.BlockCarpet
 *  net.minecraft.block.BlockColored
 *  net.minecraft.block.BlockDirt
 *  net.minecraft.block.BlockDirt$DirtType
 *  net.minecraft.block.BlockNewLog
 *  net.minecraft.block.BlockPlanks
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.BlockRedSandstone
 *  net.minecraft.block.BlockSandStone
 *  net.minecraft.block.BlockSkull
 *  net.minecraft.block.BlockStainedGlass
 *  net.minecraft.block.BlockStoneBrick
 *  net.minecraft.block.BlockStoneBrick$EnumType
 *  net.minecraft.block.BlockStoneSlab
 *  net.minecraft.block.BlockStoneSlab$EnumType
 *  net.minecraft.block.BlockTorch
 *  net.minecraft.block.BlockTrapDoor
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.IItemHandlerModifiable
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.common.base.Optional;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockRedSandstone;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import xy177.farmersfuturedelight.common.block.BlockFutureSlab;
import xy177.farmersfuturedelight.common.block.BlockFutureWall;
import xy177.farmersfuturedelight.common.block.BlockOverworldButton;
import xy177.farmersfuturedelight.common.block.BlockOverworldPressurePlate;
import xy177.farmersfuturedelight.common.block.BlockOverworldTrapDoor;
import xy177.farmersfuturedelight.common.block.BlockSculkSensor;
import xy177.farmersfuturedelight.common.block.BlockWoodStandingSign;
import xy177.farmersfuturedelight.common.block.BlockWoodWallSign;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDStoneDecor;

final class FFDStructureBlockStates {
    private FFDStructureBlockStates() {
    }

    static IBlockState parse(String encoded) {
        IBlockState result;
        boolean registered;
        Block source;
        Block local;
        int opening = encoded.indexOf(91);
        ResourceLocation input = new ResourceLocation(opening < 0 ? encoded : encoded.substring(0, opening));
        LinkedHashMap<String, String> assignments = new LinkedHashMap<String, String>();
        if (opening >= 0) {
            if (!encoded.endsWith("]")) {
                throw new IllegalArgumentException("Invalid final state " + encoded);
            }
            String contents = encoded.substring(opening + 1, encoded.length() - 1);
            if (!contents.isEmpty()) {
                for (String assignment : contents.split(",", -1)) {
                    String[] pair = assignment.split("=", -1);
                    if (pair.length == 2 && assignments.put(pair[0], pair[1]) == null) continue;
                    throw new IllegalArgumentException(encoded);
                }
            }
        }
        IBlockState legacy = "minecraft".equals(input.func_110624_b()) ? FFDStructureBlockStates.legacyState(input, assignments) : null;
        ResourceLocation id = legacy == null ? FFDStructureBlockStates.materialId(input) : legacy.func_177230_c().getRegistryName();
        Block block = local = legacy == null ? FFDItems.localBlock(id) : null;
        if (local instanceof BlockFutureSlab.Half && assignments.containsKey("type")) {
            String half = (String)assignments.remove("type");
            if ("double".equals(half)) {
                String path = id.func_110623_a();
                id = new ResourceLocation(id.func_110624_b(), path.substring(0, path.length() - 5) + "_double_slab");
                local = FFDItems.localBlock(id);
            } else {
                assignments.put("half", half);
            }
        }
        Block block2 = source = (registered = Block.field_149771_c.func_148741_d((Object)id)) ? (Block)Block.field_149771_c.func_82594_a((Object)id) : local;
        if (source == null) {
            throw new IllegalArgumentException("Unknown final block " + id);
        }
        IBlockState iBlockState = legacy != null ? legacy : (result = registered ? source.func_176223_P() : FFDItems.effectiveBlockState(source));
        if (result == null) {
            result = FFDStructureBlockStates.fallback(source, assignments);
        }
        if (result == null) {
            throw new IllegalArgumentException("No structure material for " + id);
        }
        for (Map.Entry assignment : assignments.entrySet()) {
            String key = (String)assignment.getKey();
            String inputValue = (String)assignment.getValue();
            IProperty<?> original = FFDStructureBlockStates.property(source.func_176223_P(), key);
            if (original == null && (source instanceof BlockTrapDoor && "powered".equals(key) && FFDStructureBlockStates.isBoolean(inputValue) || source instanceof BlockSculkSensor && "power".equals(key) && "0".equals(inputValue) || "waterlogged".equals(key) && "false".equals(inputValue))) continue;
            if (original == null) {
                throw new IllegalArgumentException("Unknown property " + assignment + " for " + input);
            }
            String value = FFDStructureBlockStates.propertyValue(source.func_176223_P(), key, inputValue);
            FFDStructureBlockStates.withProperty(source.func_176223_P(), original, value);
            if (source != result.func_177230_c() && "axis".equals(key) && source.getRegistryName().func_110623_a().endsWith("_wood") && (result.func_177230_c() == Blocks.field_150364_r || result.func_177230_c() == Blocks.field_150363_s)) continue;
            IProperty<?> target = FFDStructureBlockStates.property(result, key);
            if (target == null && source == FFDBlocks.SEA_PICKLE) {
                if ("pickles".equals(key)) {
                    target = FFDStructureBlockStates.property(result, "amount");
                } else if ("waterlogged".equals(key)) {
                    target = FFDStructureBlockStates.property(result, "in_water");
                }
            }
            if (target == null || source != result.func_177230_c() && "variant".equals(key) && "default".equals(inputValue)) continue;
            value = FFDStructureBlockStates.propertyValue(result, key, inputValue);
            if (target.func_185929_b(value).isPresent()) {
                result = FFDStructureBlockStates.withProperty(result, target, value);
                continue;
            }
            if (!registered) continue;
            throw new IllegalArgumentException("Invalid property " + assignment);
        }
        return result;
    }

    private static IBlockState legacyState(ResourceLocation id, Map<String, String> properties) {
        String path;
        switch (path = id.func_110623_a()) {
            case "coarse_dirt": {
                return Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.COARSE_DIRT);
            }
            case "stone_bricks": {
                return Blocks.field_150417_aV.func_176223_P();
            }
            case "cracked_stone_bricks": {
                return Blocks.field_150417_aV.func_176223_P().func_177226_a((IProperty)BlockStoneBrick.field_176249_a, (Comparable)BlockStoneBrick.EnumType.CRACKED);
            }
            case "bricks": {
                return Blocks.field_150336_V.func_176223_P();
            }
            case "smooth_stone_slab": 
            case "brick_slab": {
                String type = properties.remove("type");
                if (type != null && !"double".equals(type)) {
                    properties.put("half", type);
                }
                return ("double".equals(type) ? Blocks.field_150334_T : Blocks.field_150333_U).func_176223_P().func_177226_a((IProperty)BlockStoneSlab.field_176556_M, (Comparable)("brick_slab".equals(path) ? BlockStoneSlab.EnumType.BRICK : BlockStoneSlab.EnumType.STONE));
            }
            case "damaged_anvil": {
                return Blocks.field_150467_bQ.func_176223_P().func_177226_a((IProperty)BlockAnvil.field_176505_b, (Comparable)Integer.valueOf(2));
            }
            case "terracotta": {
                return Blocks.field_150405_ch.func_176223_P();
            }
            case "furnace": {
                return (FFDStructureBlockStates.takeBoolean(properties, "lit") ? Blocks.field_150470_am : Blocks.field_150460_al).func_176223_P();
            }
            case "redstone_lamp": {
                return (FFDStructureBlockStates.takeBoolean(properties, "lit") ? Blocks.field_150374_bv : Blocks.field_150379_bu).func_176223_P();
            }
            case "redstone_torch": 
            case "redstone_wall_torch": {
                boolean lit = !properties.containsKey("lit") || FFDStructureBlockStates.takeBoolean(properties, "lit");
                IBlockState torch = (lit ? Blocks.field_150429_aA : Blocks.field_150437_az).func_176223_P();
                return torch.func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.UP);
            }
            case "repeater": {
                return (FFDStructureBlockStates.takeBoolean(properties, "powered") ? Blocks.field_150416_aS : Blocks.field_150413_aR).func_176223_P();
            }
            case "comparator": {
                return Blocks.field_150441_bU.func_176223_P();
            }
            case "lever": {
                String face = properties.remove("face");
                if ("floor".equals(face) || "ceiling".equals(face)) {
                    EnumFacing facing = EnumFacing.func_176739_a((String)properties.get("facing"));
                    if (facing == null || !facing.func_176740_k().func_176722_c()) {
                        throw new IllegalArgumentException("Invalid lever facing");
                    }
                    properties.put("facing", ("floor".equals(face) ? "up_" : "down_") + facing.func_176740_k().func_176610_l());
                } else if (face != null && !"wall".equals(face)) {
                    throw new IllegalArgumentException("Invalid lever face " + face);
                }
                return Blocks.field_150442_at.func_176223_P();
            }
            case "chest": {
                if ("single".equals(properties.get("type"))) {
                    properties.remove("type");
                }
                return null;
            }
            case "note_block": {
                properties.remove("instrument");
                properties.remove("note");
                properties.remove("powered");
                return Blocks.field_150323_B.func_176223_P();
            }
            case "skeleton_skull": {
                properties.remove("rotation");
                properties.remove("powered");
                return Blocks.field_150465_bP.func_176223_P().func_177226_a((IProperty)BlockSkull.field_176418_a, (Comparable)EnumFacing.UP);
            }
            case "snow": {
                return properties.containsKey("layers") ? Blocks.field_150431_aC.func_176223_P() : null;
            }
            case "dark_oak_log": {
                return Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)BlockPlanks.EnumType.DARK_OAK);
            }
            case "dark_oak_planks": {
                return Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.DARK_OAK);
            }
        }
        EnumDyeColor color = FFDStructureBlockStates.dyeColor(path, "_wool");
        if (color != null) {
            return Blocks.field_150325_L.func_176223_P().func_177226_a((IProperty)BlockColored.field_176581_a, (Comparable)color);
        }
        color = FFDStructureBlockStates.dyeColor(path, "_carpet");
        if (color != null) {
            return Blocks.field_150404_cg.func_176223_P().func_177226_a((IProperty)BlockCarpet.field_176330_a, (Comparable)color);
        }
        color = FFDStructureBlockStates.dyeColor(path, "_terracotta");
        if (color != null) {
            return Blocks.field_150406_ce.func_176223_P().func_177226_a((IProperty)BlockColored.field_176581_a, (Comparable)color);
        }
        color = FFDStructureBlockStates.dyeColor(path, "_stained_glass");
        return color == null ? null : Blocks.field_150399_cn.func_176223_P().func_177226_a((IProperty)BlockStainedGlass.field_176547_a, (Comparable)color);
    }

    private static EnumDyeColor dyeColor(String path, String suffix) {
        if (!path.endsWith(suffix)) {
            return null;
        }
        String name = path.substring(0, path.length() - suffix.length());
        return "light_gray".equals(name) ? EnumDyeColor.SILVER : (EnumDyeColor)BlockColored.field_176581_a.func_185929_b(name).orNull();
    }

    private static boolean isBoolean(String value) {
        return "false".equals(value) || "true".equals(value);
    }

    private static boolean takeBoolean(Map<String, String> properties, String key) {
        String value = properties.remove(key);
        if (value != null && !FFDStructureBlockStates.isBoolean(value)) {
            throw new IllegalArgumentException("Invalid property " + key + "=" + value);
        }
        return "true".equals(value);
    }

    static IProperty<?> property(IBlockState state, String name) {
        IProperty property = state.func_177230_c().func_176194_O().func_185920_a(name);
        if (property == null && "signal_fire".equals(name)) {
            property = state.func_177230_c().func_176194_O().func_185920_a("signal");
        }
        if (property == null && "variant".equals(name) && (state.func_177230_c() instanceof BlockSandStone || state.func_177230_c() instanceof BlockRedSandstone)) {
            property = state.func_177230_c().func_176194_O().func_185920_a("type");
        }
        return property;
    }

    private static String propertyValue(IBlockState state, String property, String value) {
        if (state.func_177230_c() instanceof BlockFutureWall && ("north".equals(property) || "east".equals(property) || "south".equals(property) || "west".equals(property))) {
            if ("none".equals(value)) {
                return "false";
            }
            if ("low".equals(value) || "tall".equals(value)) {
                return "true";
            }
        }
        if ("variant".equals(property) && (state.func_177230_c() instanceof BlockSandStone || state.func_177230_c() instanceof BlockRedSandstone)) {
            String material;
            String string = material = state.func_177230_c() instanceof BlockRedSandstone ? "red_sandstone" : "sandstone";
            if ("smooth".equals(value) || "chiseled".equals(value)) {
                return value + "_" + material;
            }
            if ("default".equals(value)) {
                return material;
            }
        }
        return value;
    }

    private static ResourceLocation materialId(ResourceLocation id) {
        if (!"minecraft".equals(id.func_110624_b()) || Block.field_149771_c.func_148741_d((Object)id)) {
            return id;
        }
        switch (id.func_110623_a()) {
            case "cave_air": {
                return new ResourceLocation("minecraft:air");
            }
            case "grass_block": {
                return new ResourceLocation("minecraft:grass");
            }
            case "oak_trapdoor": {
                return new ResourceLocation("minecraft:trapdoor");
            }
            case "oak_door": {
                return new ResourceLocation("minecraft:wooden_door");
            }
            case "oak_fence": {
                return new ResourceLocation("minecraft:fence");
            }
            case "magma_block": {
                return new ResourceLocation("minecraft:magma");
            }
            case "piston_head": {
                return new ResourceLocation("minecraft:piston_extension");
            }
            case "light_gray_glazed_terracotta": {
                return new ResourceLocation("minecraft:silver_glazed_terracotta");
            }
        }
        ResourceLocation local = new ResourceLocation("farmers_future_delight", id.func_110623_a());
        return FFDItems.localBlock(local) == null ? id : local;
    }

    static NBTTagCompound tileData(World world, IBlockState state, NBTTagCompound data) {
        if (data == null) {
            return null;
        }
        TileEntity tile = state.func_177230_c().createTileEntity(world, state);
        if (tile == null) {
            return null;
        }
        NBTTagCompound result = data.func_74737_b();
        result.func_74778_a("id", tile.func_189515_b(new NBTTagCompound()).func_74779_i("id"));
        FFDStructureBlockStates.normalizeItems(result);
        tile.func_145839_a(result);
        if (result.func_150297_b("Items", 9)) {
            NBTTagList items = result.func_150295_c("Items", 10);
            IItemHandler handler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
            for (int index = 0; index < items.func_74745_c(); ++index) {
                NBTTagCompound entry = items.func_150305_b(index);
                int slot = entry.func_74771_c("Slot") & 0xFF;
                ItemStack stack = new ItemStack(entry);
                if (tile instanceof IInventory && slot < ((IInventory)tile).func_70302_i_()) {
                    ((IInventory)tile).func_70299_a(slot, stack);
                    continue;
                }
                if (!(handler instanceof IItemHandlerModifiable) || slot >= handler.getSlots()) continue;
                ((IItemHandlerModifiable)handler).setStackInSlot(slot, stack);
            }
        }
        return tile.func_189515_b(result);
    }

    static NBTTagCompound templateTileData(World world, IBlockState state, NBTTagCompound palette, NBTTagCompound data, boolean replaced) {
        String name = FFDStructureBlockStates.paletteName(palette);
        NBTTagCompound properties = FFDStructureBlockStates.paletteProperties(palette);
        if ("minecraft:note_block".equals(name)) {
            NBTTagCompound result = data == null ? new NBTTagCompound() : data.func_74737_b();
            result.func_74774_a("note", (byte)(properties.func_150297_b("note", 8) ? Integer.parseInt(properties.func_74779_i("note")) : 0));
            result.func_74757_a("powered", "true".equals(properties.func_74779_i("powered")));
            return FFDStructureBlockStates.tileData(world, state, result);
        }
        if ("minecraft:skeleton_skull".equals(name)) {
            NBTTagCompound result = data == null ? new NBTTagCompound() : data.func_74737_b();
            result.func_74774_a("SkullType", (byte)0);
            result.func_74774_a("Rot", (byte)(properties.func_150297_b("rotation", 8) ? Integer.parseInt(properties.func_74779_i("rotation")) : 0));
            return FFDStructureBlockStates.tileData(world, state, result);
        }
        if (data != null && "minecraft:furnace".equals(name) && properties.func_150297_b("lit", 8)) {
            NBTTagCompound result = data.func_74737_b();
            result.func_74777_a("BurnTime", data.func_74765_d("lit_time_remaining"));
            result.func_74777_a("CookTime", data.func_74765_d("cooking_time_spent"));
            result.func_74777_a("CookTimeTotal", data.func_74765_d("cooking_total_time"));
            return FFDStructureBlockStates.tileData(world, state, result);
        }
        return replaced ? FFDStructureBlockStates.tileData(world, state, data) : data;
    }

    static String paletteName(NBTTagCompound palette) {
        return palette.func_150297_b("Name", 8) ? palette.func_74779_i("Name") : palette.func_74779_i("id");
    }

    static NBTTagCompound paletteProperties(NBTTagCompound palette) {
        return palette.func_150297_b("Properties", 10) ? palette.func_74775_l("Properties") : palette.func_74775_l("properties");
    }

    private static void normalizeItems(NBTTagCompound data) {
        NBTTagList items = data.func_150295_c("Items", 10);
        for (int index = 0; index < items.func_74745_c(); ++index) {
            ResourceLocation local;
            ResourceLocation item;
            NBTTagCompound entry = items.func_150305_b(index);
            if (!entry.func_150297_b("Count", 1) && entry.func_150297_b("count", 3)) {
                entry.func_74774_a("Count", (byte)Math.min(127, Math.max(0, entry.func_74762_e("count"))));
            }
            if (!"minecraft".equals((item = new ResourceLocation(entry.func_74779_i("id"))).func_110624_b()) || Item.field_150901_e.func_148741_d((Object)item) || !Item.field_150901_e.func_148741_d((Object)(local = new ResourceLocation("farmers_future_delight", item.func_110623_a())))) continue;
            entry.func_74778_a("id", local.toString());
        }
    }

    static Set<IProperty<?>> matchedProperties(String encoded, IBlockState state) {
        HashSet properties = new HashSet();
        int opening = encoded.indexOf(91);
        ResourceLocation id = new ResourceLocation(opening < 0 ? encoded : encoded.substring(0, opening));
        if (!id.equals((Object)state.func_177230_c().getRegistryName())) {
            for (String name : new String[]{"variant", "type", "color", "damage"}) {
                IProperty<?> property = FFDStructureBlockStates.property(state, name);
                if (property == null) continue;
                properties.add(property);
            }
        }
        if (opening >= 0) {
            for (String assignment : encoded.substring(opening + 1, encoded.length() - 1).split(",")) {
                String name;
                IProperty<?> property;
                if (assignment.isEmpty() || (property = FFDStructureBlockStates.property(state, "type".equals(name = assignment.split("=", 2)[0]) && state.func_177230_c() instanceof BlockStoneSlab ? "half" : name)) == null) continue;
                properties.add(property);
            }
        }
        return properties;
    }

    private static <Value extends Comparable<Value>> IBlockState withProperty(IBlockState state, IProperty<Value> property, String value) {
        Optional parsed = property.func_185929_b(value);
        if (!parsed.isPresent()) {
            throw new IllegalArgumentException("Invalid property " + property.func_177701_a() + "=" + value);
        }
        return state.func_177226_a(property, (Comparable)parsed.get());
    }

    /*
     * WARNING - void declaration
     */
    private static IBlockState fallback(Block block, Map<String, String> properties) {
        void var2_4;
        if (block == FFDStoneDecor.SMOOTH_STONE) {
            return Blocks.field_150334_T.func_176203_a(8);
        }
        if (block == FFDStoneDecor.SMOOTH_SANDSTONE) {
            return Blocks.field_150322_A.func_176203_a(2);
        }
        if (block == FFDStoneDecor.SMOOTH_RED_SANDSTONE) {
            return Blocks.field_180395_cM.func_176203_a(2);
        }
        if (block == FFDStoneDecor.SMOOTH_QUARTZ) {
            return Blocks.field_150371_ca.func_176223_P();
        }
        for (FFDStoneDecor.Entry entry : FFDStoneDecor.entries()) {
            boolean bl;
            if (block != entry.stairs && block != entry.slab && block != entry.doubleSlab) continue;
            Block material = entry.material;
            if (material == FFDStoneDecor.SMOOTH_SANDSTONE) {
                material = Blocks.field_150322_A;
            }
            if (material == FFDStoneDecor.SMOOTH_RED_SANDSTONE) {
                material = Blocks.field_180395_cM;
            }
            if (material == FFDStoneDecor.SMOOTH_QUARTZ) {
                material = Blocks.field_150371_ca;
            }
            if (block == entry.stairs) {
                return (material == Blocks.field_150322_A ? Blocks.field_150372_bz : (material == Blocks.field_180395_cM ? Blocks.field_180396_cN : (material == Blocks.field_150371_ca ? Blocks.field_150370_cb : (material == Blocks.field_189879_dh ? Blocks.field_150387_bl : (material == Blocks.field_150341_Y ? Blocks.field_150446_ar : Blocks.field_150390_bg))))).func_176223_P();
            }
            boolean bl2 = bl = block == entry.doubleSlab;
            if (material == Blocks.field_180395_cM) {
                return (bl ? Blocks.field_180388_cO : Blocks.field_180389_cP).func_176223_P();
            }
            int metadata = material == Blocks.field_150322_A ? 1 : (material == Blocks.field_150371_ca ? 7 : (material == Blocks.field_189879_dh ? 6 : (material == Blocks.field_150341_Y ? 3 : (material == Blocks.field_150417_aV || material == Blocks.field_185772_cY ? 5 : 0))));
            return (bl ? Blocks.field_150334_T : Blocks.field_150333_U).func_176203_a(metadata);
        }
        if (FFDStoneDecor.contains(block)) {
            return Blocks.field_150463_bK.func_176223_P();
        }
        if (block == FFDBlocks.BARREL) {
            return Blocks.field_150486_ae.func_176223_P();
        }
        if (block == FFDBlocks.SMOKER || block == FFDBlocks.BLAST_FURNACE) {
            return Blocks.field_150460_al.func_176223_P();
        }
        if (block == FFDBlocks.LANTERN) {
            return Blocks.field_150426_aN.func_176223_P();
        }
        if (block == FFDBlocks.CAMPFIRE) {
            return Blocks.field_150364_r.func_176223_P();
        }
        if (block == FFDBlocks.BELL) {
            return Blocks.field_150340_R.func_176223_P();
        }
        if (block == FFDBlocks.COMPOSTER) {
            return Blocks.field_150383_bp.func_176223_P();
        }
        if (block == FFDBlocks.LECTERN) {
            return Blocks.field_150342_X.func_176223_P();
        }
        if (block == FFDBlocks.GRINDSTONE) {
            return Blocks.field_150467_bQ.func_176223_P();
        }
        if (block == FFDBlocks.STONECUTTER || block == FFDBlocks.CARTOGRAPHY_TABLE || block == FFDBlocks.FLETCHING_TABLE || block == FFDBlocks.SMITHING_TABLE || block == FFDBlocks.LOOM) {
            return Blocks.field_150462_ai.func_176223_P();
        }
        if (block == FFDBlocks.BLUE_ICE) {
            return Blocks.field_150403_cj.func_176223_P();
        }
        if (block == FFDBlocks.PUMPKIN) {
            return Blocks.field_150423_aK.func_176223_P();
        }
        if (block == FFDBlocks.SEA_PICKLE) {
            return ("false".equals(properties.get("waterlogged")) ? Blocks.field_150350_a : Blocks.field_150355_j).func_176223_P();
        }
        if (block == FFDBlocks.SEAGRASS || block == FFDBlocks.TALL_SEAGRASS || block == FFDBlocks.KELP || block == FFDBlocks.KELP_PLANT || block == FFDBlocks.KELP_YOUNG) {
            return Blocks.field_150355_j.func_176223_P();
        }
        if (block == FFDBlocks.CORNFLOWER || block == FFDBlocks.LILY_OF_THE_VALLEY || block == FFDBlocks.WITHER_ROSE) {
            return Blocks.field_150328_O.func_176223_P();
        }
        boolean bl = false;
        while (var2_4 < FFDBlocks.WOODS.length) {
            if (block == FFDBlocks.WOODS[var2_4] || block == FFDBlocks.STRIPPED_LOGS[var2_4] || block == FFDBlocks.STRIPPED_WOODS[var2_4]) {
                int metadata;
                int n = metadata = var2_4 < 4 ? var2_4 : var2_4 - 4;
                if (block != FFDBlocks.STRIPPED_LOGS[var2_4]) {
                    metadata |= 0xC;
                }
                return (var2_4 < 4 ? Blocks.field_150364_r : Blocks.field_150363_s).func_176203_a(metadata);
            }
            ++var2_4;
        }
        for (BlockOverworldTrapDoor blockOverworldTrapDoor : FFDBlocks.OVERWORLD_TRAPDOORS) {
            if (block != blockOverworldTrapDoor) continue;
            return Blocks.field_150415_aT.func_176223_P();
        }
        for (BlockOverworldButton blockOverworldButton : FFDBlocks.OVERWORLD_BUTTONS) {
            if (block != blockOverworldButton) continue;
            return Blocks.field_150471_bO.func_176223_P();
        }
        for (BlockOverworldPressurePlate blockOverworldPressurePlate : FFDBlocks.OVERWORLD_PRESSURE_PLATES) {
            if (block != blockOverworldPressurePlate) continue;
            return Blocks.field_150452_aw.func_176223_P();
        }
        for (BlockWoodStandingSign blockWoodStandingSign : FFDBlocks.WOOD_STANDING_SIGNS) {
            if (block != blockWoodStandingSign) continue;
            return Blocks.field_150472_an.func_176223_P();
        }
        for (BlockWoodWallSign blockWoodWallSign : FFDBlocks.WOOD_WALL_SIGNS) {
            if (block != blockWoodWallSign) continue;
            return Blocks.field_150444_as.func_176223_P();
        }
        return null;
    }
}

