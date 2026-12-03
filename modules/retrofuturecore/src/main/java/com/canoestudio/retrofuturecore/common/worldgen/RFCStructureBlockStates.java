package com.canoestudio.retrofuturecore.common.worldgen;

import com.canoestudio.retrofuturecore.api.village.VillageContentSupport;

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
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockRedSandstone;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCStoneDecor;

final class RFCStructureBlockStates {
    private RFCStructureBlockStates() {
    }

    static IBlockState parse(String encoded) {
        int opening = encoded.indexOf('[');
        ResourceLocation input = new ResourceLocation(
                opening < 0 ? encoded : encoded.substring(0, opening));
        Map<String, String> assignments = assignments(encoded, opening);
        IBlockState legacy = "minecraft".equals(input.getNamespace())
                ? legacyState(input, assignments) : null;
        ResourceLocation id;
        if (legacy == null && "minecraft".equals(input.getNamespace())
                && "jigsaw".equals(input.getPath())) {
            id = RFCBlocks.JIGSAW.getRegistryName();
        } else {
            id = legacy == null ? materialId(input)
                    : legacy.getBlock().getRegistryName();
        }
        String slabType = assignments.remove("type");
        if (slabType != null && id.getPath().endsWith("_slab")) {
            if ("double".equals(slabType)) {
                id = materialId(new ResourceLocation(id.getNamespace(),
                        id.getPath().substring(0,
                                id.getPath().length() - 5)
                                + "_double_slab"));
            } else {
                assignments.put("half", slabType);
            }
        }
        Block local = RFCItems.localBlock(id);
        boolean registered = Block.REGISTRY.containsKey(id);
        Block source = registered ? Block.REGISTRY.getObject(id) : local;
        if (source == null) throw new IllegalArgumentException("Unknown final block " + id);
        IBlockState result = legacy != null ? legacy
                : registered ? source.getDefaultState()
                : RFCItems.effectiveBlockState(source);
        if (result == null && "jigsaw".equals(id.getPath())) {
            result = source.getDefaultState();
        }
        if (result == null) result = fallback(source);
        if (result == null) throw new IllegalArgumentException("No structure material for " + id);
        if (opening >= 0 && !encoded.endsWith("]")) {
            throw new IllegalArgumentException(
                    "Invalid final state " + encoded);
        }
        for (Map.Entry<String, String> entry : assignments.entrySet()) {
            String key = entry.getKey();
            String inputValue = entry.getValue();
            IProperty<?> original = property(source.getDefaultState(), key);
            if (original == null && source instanceof BlockTrapDoor
                    && "powered".equals(key)
                    && ("false".equals(inputValue) || "true".equals(inputValue))) continue;
            if (original == null && "waterlogged".equals(key)) continue;
            if (original == null && "power".equals(key)
                    && "0".equals(inputValue)) continue;
            if (original == null && fallbackOnlyProperty(key)) continue;
            if (original == null) throw new IllegalArgumentException(
                    "Unknown property " + key + "=" + inputValue
                            + " in " + encoded
                            + " for " + source.getClass().getName()
                            + " (" + source.getRegistryName() + ") "
                            + source.getBlockState().getProperties());
            String value = propertyValue(source.getDefaultState(), key, inputValue);
            withProperty(source.getDefaultState(), original, value);
            if (source != result.getBlock() && "axis".equals(key)
                    && source.getRegistryName().getPath().endsWith("_wood")
                    && (result.getBlock() == Blocks.LOG || result.getBlock() == Blocks.LOG2)) continue;
            IProperty<?> target = property(result, key);
            if (target != null && !(source != result.getBlock() && "variant".equals(key)
                    && "default".equals(inputValue))) {
                value = propertyValue(result, key, inputValue);
                if (target.parseValue(value).isPresent()) result = withProperty(result, target, value);
                else if (registered) throw new IllegalArgumentException(
                        "Invalid property " + key + "=" + inputValue);
            }
        }
        return result;
    }

    private static boolean fallbackOnlyProperty(String key) {
        switch (key) {
            case "has_book":
            case "lit":
            case "candles":
            case "hanging":
            case "signal_fire":
            case "powered":
            case "facing":
            case "delay":
            case "locked":
            case "rotation":
            case "attachment":
                return true;
            default:
                return false;
        }
    }

    private static Map<String, String> assignments(String encoded,
                                                   int opening) {
        Map<String, String> assignments = new LinkedHashMap<>();
        if (opening < 0) return assignments;
        if (!encoded.endsWith("]")) {
            throw new IllegalArgumentException(
                    "Invalid final state " + encoded);
        }
        String contents = encoded.substring(opening + 1,
                encoded.length() - 1);
        if (contents.isEmpty()) return assignments;
        for (String assignment : contents.split(",", -1)) {
            String[] pair = assignment.split("=", -1);
            if (pair.length != 2 || assignments.put(pair[0], pair[1]) != null) {
                throw new IllegalArgumentException(encoded);
            }
        }
        return assignments;
    }

    private static IBlockState legacyState(ResourceLocation id,
                                           Map<String, String> properties) {
        String path = id.getPath();
        switch (path) {
            case "coarse_dirt":
                return Blocks.DIRT.getDefaultState().withProperty(
                        BlockDirt.VARIANT, BlockDirt.DirtType.COARSE_DIRT);
            case "stone_bricks":
                return Blocks.STONEBRICK.getDefaultState();
            case "cracked_stone_bricks":
                return Blocks.STONEBRICK.getDefaultState().withProperty(
                        BlockStoneBrick.VARIANT,
                        BlockStoneBrick.EnumType.CRACKED);
            case "bricks":
                return Blocks.BRICK_BLOCK.getDefaultState();
            case "smooth_stone_slab":
            case "brick_slab": {
                String half = properties.remove("type");
                if (half != null && !"double".equals(half)) {
                    properties.put("half", half);
                }
                Block block = "double".equals(half)
                        ? Blocks.DOUBLE_STONE_SLAB
                        : Blocks.STONE_SLAB;
                return block.getDefaultState().withProperty(
                        BlockStoneSlab.VARIANT,
                        "brick_slab".equals(path)
                                ? BlockStoneSlab.EnumType.BRICK
                                : BlockStoneSlab.EnumType.STONE);
            }
            case "damaged_anvil":
                return Blocks.ANVIL.getDefaultState().withProperty(
                        BlockAnvil.DAMAGE, 2);
            case "terracotta":
                return Blocks.HARDENED_CLAY.getDefaultState();
            case "grass_block":
                return Blocks.GRASS.getDefaultState();
            case "cave_air":
                return Blocks.AIR.getDefaultState();
            case "furnace": {
                boolean lit = takeBoolean(properties, "lit");
                return (lit ? Blocks.LIT_FURNACE : Blocks.FURNACE)
                        .getDefaultState();
            }
            case "redstone_lamp": {
                boolean lit = takeBoolean(properties, "lit");
                return (lit ? Blocks.LIT_REDSTONE_LAMP
                        : Blocks.REDSTONE_LAMP).getDefaultState();
            }
            case "redstone_torch":
            case "redstone_wall_torch": {
                boolean lit = !properties.containsKey("lit")
                        || takeBoolean(properties, "lit");
                return (lit ? Blocks.REDSTONE_TORCH
                        : Blocks.UNLIT_REDSTONE_TORCH).getDefaultState();
            }
            case "repeater": {
                boolean powered = takeBoolean(properties, "powered");
                return (powered ? Blocks.POWERED_REPEATER
                        : Blocks.UNPOWERED_REPEATER).getDefaultState();
            }
            case "comparator": {
                boolean powered = takeBoolean(properties, "powered");
                return (powered ? Blocks.POWERED_COMPARATOR
                        : Blocks.UNPOWERED_COMPARATOR).getDefaultState();
            }
            case "lever": {
                String face = properties.remove("face");
                if ("floor".equals(face) || "ceiling".equals(face)) {
                    net.minecraft.util.EnumFacing facing =
                            net.minecraft.util.EnumFacing.byName(
                                    properties.get("facing"));
                    if (facing == null
                            || !facing.getAxis().isHorizontal()) {
                        throw new IllegalArgumentException(
                                "Invalid lever facing");
                    }
                    properties.put("facing", ("floor".equals(face)
                            ? "up_" : "down_")
                            + facing.getAxis().getName());
                }
                return Blocks.LEVER.getDefaultState();
            }
            case "snow":
                return properties.containsKey("layers")
                        ? Blocks.SNOW_LAYER.getDefaultState() : null;
            case "note_block":
                properties.remove("instrument");
                properties.remove("note");
                properties.remove("powered");
                return Blocks.NOTEBLOCK.getDefaultState();
            case "skeleton_skull":
                properties.remove("rotation");
                properties.remove("powered");
                return Blocks.SKULL.getDefaultState().withProperty(
                        BlockSkull.FACING, net.minecraft.util.EnumFacing.UP);
            case "dark_oak_log":
                return Blocks.LOG2.getDefaultState().withProperty(
                        BlockNewLog.VARIANT, BlockPlanks.EnumType.DARK_OAK);
            case "dark_oak_planks":
                return Blocks.PLANKS.getDefaultState().withProperty(
                        BlockPlanks.VARIANT, BlockPlanks.EnumType.DARK_OAK);
            case "chest":
                if ("single".equals(properties.get("type"))) {
                    properties.remove("type");
                }
                return Blocks.CHEST.getDefaultState();
            default:
                break;
        }
        EnumDyeColor color = dyeColor(path, "_wool");
        if (color != null) {
            return Blocks.WOOL.getDefaultState().withProperty(
                    BlockColored.COLOR, color);
        }
        color = dyeColor(path, "_carpet");
        if (color != null) {
            return Blocks.CARPET.getDefaultState().withProperty(
                    BlockCarpet.COLOR, color);
        }
        color = dyeColor(path, "_terracotta");
        if (color != null) {
            return Blocks.STAINED_HARDENED_CLAY.getDefaultState()
                    .withProperty(BlockColored.COLOR, color);
        }
        color = dyeColor(path, "_stained_glass");
        return color == null ? null
                : Blocks.STAINED_GLASS.getDefaultState()
                .withProperty(BlockStainedGlass.COLOR, color);
    }

    private static boolean takeBoolean(Map<String, String> properties,
                                       String key) {
        String value = properties.remove(key);
        return "true".equals(value);
    }

    private static EnumDyeColor dyeColor(String path, String suffix) {
        if (!path.endsWith(suffix)) return null;
        String name = path.substring(0,
                path.length() - suffix.length());
        return "light_gray".equals(name) ? EnumDyeColor.SILVER
                : BlockColored.COLOR.parseValue(name).orNull();
    }

    static IProperty<?> property(IBlockState state, String name) {
        IProperty<?> property = state.getBlock().getBlockState().getProperty(name);
        if (property == null && "signal_fire".equals(name)) property = state.getBlock().getBlockState().getProperty("signal");
        if (property == null && "variant".equals(name)
                && (state.getBlock() instanceof BlockSandStone || state.getBlock() instanceof BlockRedSandstone)) {
            property = state.getBlock().getBlockState().getProperty("type");
        }
        return property;
    }

    private static String propertyValue(IBlockState state, String property, String value) {
        IProperty<?> targetProperty = state.getBlock().getBlockState()
                .getProperty(property);
        if (targetProperty instanceof PropertyBool
                && ("north".equals(property) || "east".equals(property)
                || "south".equals(property) || "west".equals(property))) {
            if ("none".equals(value) || "false".equals(value)) {
                return "false";
            }
            if ("low".equals(value) || "tall".equals(value)
                    || "side".equals(value) || "true".equals(value)) {
                return "true";
            }
        }
        if ("variant".equals(property)
                && (state.getBlock() instanceof BlockSandStone || state.getBlock() instanceof BlockRedSandstone)) {
            String material = state.getBlock() instanceof BlockRedSandstone ? "red_sandstone" : "sandstone";
            if ("smooth".equals(value) || "chiseled".equals(value)) return value + "_" + material;
            if ("default".equals(value)) return material;
        }
        return value;
    }

    private static ResourceLocation materialId(ResourceLocation id) {
        if (Block.REGISTRY.containsKey(id)) return id;
        if (!"minecraft".equals(id.getNamespace())) {
            for (Block candidate : ForgeRegistries.BLOCKS
                    .getValuesCollection()) {
                ResourceLocation name = candidate.getRegistryName();
                if (name != null && id.getPath().equals(name.getPath())) {
                    return name;
                }
            }
            ResourceLocation fallback = fallbackMaterialId(id.getPath());
            return fallback == null ? id : fallback;
        }
        switch (id.getPath()) {
            case "oak_trapdoor": return new ResourceLocation("minecraft:trapdoor");
            case "oak_door": return new ResourceLocation("minecraft:wooden_door");
            case "oak_fence": return new ResourceLocation("minecraft:fence");
            case "magma_block": return new ResourceLocation("minecraft:magma");
            case "lantern":
                Block lantern = VillageContentSupport.block("lantern");
                return lantern == null ? new ResourceLocation("minecraft:torch")
                        : lantern.getRegistryName();
            default:
                ResourceLocation wild = new ResourceLocation(
                        "retrofuturethewildupdate", id.getPath());
                if (Block.REGISTRY.containsKey(wild)) {
                    return wild;
                }
                ResourceLocation local = new ResourceLocation(
                        com.canoestudio.retrofuturecore.api.netherupdate
                                .NetherUpdateContentSupport.MODID, id.getPath());
                Block localBlock = RFCItems.localBlock(local);
                if (localBlock != null && localBlock != Blocks.AIR
                        || Block.REGISTRY.containsKey(local)) {
                    return local;
                }
                local = com.canoestudio.retrofuturecore.api.lushcave
                        .LushCavesContentSupport.id(id.getPath());
                localBlock = RFCItems.localBlock(local);
                if (localBlock != null && localBlock != Blocks.AIR
                        || Block.REGISTRY.containsKey(local)) {
                    return local;
                }
                local = new ResourceLocation(RetroFutureCore.MODID, id.getPath());
                localBlock = RFCItems.localBlock(local);
                if (localBlock != null && localBlock != Blocks.AIR
                        || Block.REGISTRY.containsKey(local)) {
                    return local;
                }
                Block village = VillageContentSupport.block(id.getPath());
                if (village != null && village != Blocks.AIR
                        && village.getRegistryName() != null) {
                    return village.getRegistryName();
                }
                Block aquatic = com.canoestudio.retrofuturecore.api.aquatic
                        .AquaticContentBridge.block(id.getPath());
                if (aquatic != null && aquatic != Blocks.AIR
                        && aquatic.getRegistryName() != null) {
                    return aquatic.getRegistryName();
                }
                for (Block candidate : ForgeRegistries.BLOCKS
                        .getValuesCollection()) {
                    ResourceLocation name = candidate.getRegistryName();
                    if (name != null && id.getPath().equals(name.getPath())) {
                        return name;
                    }
                }
                ResourceLocation fallback = fallbackMaterialId(id.getPath());
                return fallback == null ? id : fallback;
        }
    }

    private static ResourceLocation fallbackMaterialId(String path) {
        switch (path) {
            case "lectern":
                return new ResourceLocation("minecraft:bookshelf");
            case "campfire":
            case "soul_campfire":
                return new ResourceLocation("minecraft:log");
            case "candle":
            case "white_candle":
                return new ResourceLocation("minecraft:torch");
            case "blue_ice":
                return new ResourceLocation("minecraft:packed_ice");
            case "polished_basalt":
            case "smooth_basalt":
                return new ResourceLocation("minecraft:stone");
            case "target":
                return new ResourceLocation("minecraft:hay_block");
            case "soul_lantern":
                return new ResourceLocation("minecraft:glowstone");
            case "soul_fire":
                return new ResourceLocation("minecraft:fire");
            case "reinforced_deepslate":
            case "deepslate":
                return new ResourceLocation("minecraft:stonebrick");
            case "cobbled_deepslate":
                return new ResourceLocation("minecraft:cobblestone");
            case "polished_deepslate":
            case "chiseled_deepslate":
            case "deepslate_bricks":
            case "cracked_deepslate_bricks":
            case "deepslate_tiles":
            case "cracked_deepslate_tiles":
                return new ResourceLocation("minecraft:stonebrick");
            default:
                break;
        }
        if (path.endsWith("_double_slab")) {
            return new ResourceLocation("minecraft:double_stone_slab");
        }
        if (path.endsWith("_slab")) {
            return new ResourceLocation("minecraft:stone_slab");
        }
        if (path.endsWith("_stairs")) {
            return new ResourceLocation("minecraft:stone_brick_stairs");
        }
        if (path.endsWith("_wall")) {
            return new ResourceLocation("minecraft:cobblestone_wall");
        }
        return null;
    }

    static NBTTagCompound tileData(World world, IBlockState state, NBTTagCompound data) {
        if (data == null) return null;
        TileEntity tile = state.getBlock().createTileEntity(world, state);
        if (tile == null) return null;
        NBTTagCompound result = data.copy();
        result.setString("id", tile.writeToNBT(new NBTTagCompound()).getString("id"));
        tile.readFromNBT(result);
        if (data.hasKey("Items", 9)) {
            NBTTagList items = data.getTagList("Items", 10);
            IItemHandler handler = tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
            for (int index = 0; index < items.tagCount(); index++) {
                NBTTagCompound entry = items.getCompoundTagAt(index);
                int slot = entry.getByte("Slot") & 255;
                ItemStack stack = new ItemStack(entry);
                if (tile instanceof IInventory && slot < ((IInventory) tile).getSizeInventory()) {
                    ((IInventory) tile).setInventorySlotContents(slot, stack);
                } else if (handler instanceof IItemHandlerModifiable && slot < handler.getSlots()) {
                    ((IItemHandlerModifiable) handler).setStackInSlot(slot, stack);
                }
            }
        }
        return tile.writeToNBT(result);
    }

    static Set<IProperty<?>> matchedProperties(String encoded, IBlockState state) {
        Set<IProperty<?>> properties = new HashSet<>();
        int opening = encoded.indexOf('[');
        ResourceLocation id = new ResourceLocation(opening < 0 ? encoded : encoded.substring(0, opening));
        if (!id.equals(state.getBlock().getRegistryName())) {
            for (String name : new String[] {"variant", "type", "color"}) {
                IProperty<?> property = property(state, name);
                if (property != null) properties.add(property);
            }
        }
        if (opening >= 0) {
            for (String assignment : encoded.substring(opening + 1, encoded.length() - 1).split(",")) {
                if (assignment.isEmpty()) continue;
                IProperty<?> property = property(state, assignment.split("=", 2)[0]);
                if (property != null) properties.add(property);
            }
        }
        return properties;
    }

    private static <Value extends Comparable<Value>> IBlockState withProperty(
            IBlockState state, IProperty<Value> property, String value) {
        com.google.common.base.Optional<Value> parsed = property.parseValue(value);
        if (!parsed.isPresent()) throw new IllegalArgumentException("Invalid property " + property.getName() + "=" + value);
        return state.withProperty(property, parsed.get());
    }

    private static IBlockState fallback(Block block) {
        ResourceLocation name = block.getRegistryName();
        String path = name == null ? "" : name.getPath();
        if ("blue_ice".equals(path)) return Blocks.PACKED_ICE.getDefaultState();
        if ("campfire".equals(path)) return Blocks.LOG.getDefaultState();
        if ("candle".equals(path) || "white_candle".equals(path)
                || "soul_lantern".equals(path)) {
            return Blocks.GLOWSTONE.getDefaultState();
        }
        if ("soul_fire".equals(path)) return Blocks.FIRE.getDefaultState();
        if ("polished_basalt".equals(path)
                || "smooth_basalt".equals(path)) {
            return Blocks.STONE.getDefaultState();
        }
        if ("target".equals(path)) return Blocks.HAY_BLOCK.getDefaultState();
        if ("lectern".equals(path)) return Blocks.BOOKSHELF.getDefaultState();
        if ("reinforced_deepslate".equals(path)) {
            return Blocks.STONEBRICK.getStateFromMeta(3);
        }
        if (path.endsWith("_double_slab")) {
            return Blocks.DOUBLE_STONE_SLAB.getDefaultState();
        }
        if (path.endsWith("_slab")) {
            return Blocks.STONE_SLAB.getDefaultState();
        }
        if (path.endsWith("_stairs")) {
            return Blocks.STONE_BRICK_STAIRS.getDefaultState();
        }
        if (path.endsWith("_wall")) {
            return Blocks.COBBLESTONE_WALL.getDefaultState();
        }
        if (block == RFCBlocks.DEEPSLATE) return Blocks.STONEBRICK.getStateFromMeta(3);
        if (block == RFCBlocks.COBBLED_DEEPSLATE) return Blocks.COBBLESTONE.getDefaultState();
        if (block == RFCBlocks.POLISHED_DEEPSLATE
                || block == RFCBlocks.DEEPSLATE_BRICKS
                || block == RFCBlocks.CRACKED_DEEPSLATE_BRICKS
                || block == RFCBlocks.DEEPSLATE_TILES
                || block == RFCBlocks.CRACKED_DEEPSLATE_TILES
                || block == RFCBlocks.CHISELED_DEEPSLATE) {
            return Blocks.STONEBRICK.getDefaultState();
        }
        if (block == RFCBlocks.TUFF) return Blocks.STONE.getDefaultState();
        if (block == RFCBlocks.CALCITE) return Blocks.QUARTZ_BLOCK.getDefaultState();
        if (block == RFCStoneDecor.SMOOTH_STONE) return Blocks.DOUBLE_STONE_SLAB.getStateFromMeta(8);
        if (block == RFCStoneDecor.SMOOTH_SANDSTONE) return Blocks.SANDSTONE.getStateFromMeta(2);
        if (block == RFCStoneDecor.SMOOTH_RED_SANDSTONE) return Blocks.RED_SANDSTONE.getStateFromMeta(2);
        if (block == RFCStoneDecor.SMOOTH_QUARTZ) return Blocks.QUARTZ_BLOCK.getDefaultState();
        for (RFCStoneDecor.Entry entry : RFCStoneDecor.entries()) {
            if (block != entry.stairs && block != entry.slab && block != entry.doubleSlab) continue;
            Block material = entry.material;
            if (material == RFCStoneDecor.SMOOTH_SANDSTONE) material = Blocks.SANDSTONE;
            if (material == RFCStoneDecor.SMOOTH_RED_SANDSTONE) material = Blocks.RED_SANDSTONE;
            if (material == RFCStoneDecor.SMOOTH_QUARTZ) material = Blocks.QUARTZ_BLOCK;
            if (block == entry.stairs) {
                return (material == Blocks.SANDSTONE ? Blocks.SANDSTONE_STAIRS
                        : material == Blocks.RED_SANDSTONE ? Blocks.RED_SANDSTONE_STAIRS
                        : material == Blocks.QUARTZ_BLOCK ? Blocks.QUARTZ_STAIRS
                        : material == Blocks.RED_NETHER_BRICK ? Blocks.NETHER_BRICK_STAIRS
                        : material == Blocks.MOSSY_COBBLESTONE ? Blocks.STONE_STAIRS
                        : Blocks.STONE_BRICK_STAIRS).getDefaultState();
            }
            boolean doubled = block == entry.doubleSlab;
            if (material == Blocks.RED_SANDSTONE) return (doubled ? Blocks.DOUBLE_STONE_SLAB2 : Blocks.STONE_SLAB2).getDefaultState();
            int metadata = material == Blocks.SANDSTONE ? 1 : material == Blocks.QUARTZ_BLOCK ? 7
                    : material == Blocks.RED_NETHER_BRICK ? 6 : material == Blocks.MOSSY_COBBLESTONE ? 3
                    : material == Blocks.STONEBRICK || material == Blocks.END_BRICKS ? 5 : 0;
            return (doubled ? Blocks.DOUBLE_STONE_SLAB : Blocks.STONE_SLAB).getStateFromMeta(metadata);
        }
        if (RFCStoneDecor.contains(block)) return Blocks.COBBLESTONE_WALL.getDefaultState();
        if (block == VillageContentSupport.block("barrel")) return Blocks.CHEST.getDefaultState();
        if (block == VillageContentSupport.block("smoker")
                || block == VillageContentSupport.block("blast_furnace")) return Blocks.FURNACE.getDefaultState();
        if (block == VillageContentSupport.block("lantern")) return Blocks.GLOWSTONE.getDefaultState();
        if (block == VillageContentSupport.block("campfire")) return Blocks.LOG.getDefaultState();
        if (block == VillageContentSupport.block("bell")) return Blocks.GOLD_BLOCK.getDefaultState();
        if (block == VillageContentSupport.block("composter")) return Blocks.CAULDRON.getDefaultState();
        if (block == VillageContentSupport.block("lectern")) return Blocks.BOOKSHELF.getDefaultState();
        if (block == VillageContentSupport.block("grindstone")) return Blocks.ANVIL.getDefaultState();
        if (block == VillageContentSupport.block("stonecutter")
                || block == VillageContentSupport.block("cartography_table")
                || block == VillageContentSupport.block("fletching_table")
                || block == VillageContentSupport.block("smithing_table")
                || block == VillageContentSupport.block("loom"))
            return Blocks.CRAFTING_TABLE.getDefaultState();
        if (block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("blue_ice")) return Blocks.PACKED_ICE.getDefaultState();
        if (block == RFCBlocks.PUMPKIN) return Blocks.PUMPKIN.getDefaultState();
        if (block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("sea_pickle")
                || block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("seagrass")
                || block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("tall_seagrass")
                || block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("kelp")
                || block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("kelp_plant")
                || block == com.canoestudio.retrofuturecore.api.aquatic
                .AquaticContentBridge.block("kelp_young")) return Blocks.WATER.getDefaultState();
        if (block == RFCBlocks.CORNFLOWER || block == RFCBlocks.LILY_OF_THE_VALLEY
                || block == RFCBlocks.WITHER_ROSE) return Blocks.RED_FLOWER.getDefaultState();
        for (int index = 0; index < RFCBlocks.WOODS.length; index++) {
            if (block == RFCBlocks.WOODS[index] || block == RFCBlocks.STRIPPED_LOGS[index]
                    || block == RFCBlocks.STRIPPED_WOODS[index]) {
                int metadata = index < 4 ? index : index - 4;
                if (block != RFCBlocks.STRIPPED_LOGS[index]) metadata |= 12;
                return (index < 4 ? Blocks.LOG : Blocks.LOG2).getStateFromMeta(metadata);
            }
        }
        for (Block candidate : RFCBlocks.OVERWORLD_TRAPDOORS) {
            if (block == candidate) return Blocks.TRAPDOOR.getDefaultState();
        }
        for (Block candidate : RFCBlocks.OVERWORLD_BUTTONS) {
            if (block == candidate) return Blocks.WOODEN_BUTTON.getDefaultState();
        }
        for (Block candidate : RFCBlocks.OVERWORLD_PRESSURE_PLATES) {
            if (block == candidate) return Blocks.WOODEN_PRESSURE_PLATE.getDefaultState();
        }
        for (Block candidate : RFCBlocks.WOOD_STANDING_SIGNS) {
            if (block == candidate) return Blocks.STANDING_SIGN.getDefaultState();
        }
        for (Block candidate : RFCBlocks.WOOD_WALL_SIGNS) {
            if (block == candidate) return Blocks.WALL_SIGN.getDefaultState();
        }
        return null;
    }
}
