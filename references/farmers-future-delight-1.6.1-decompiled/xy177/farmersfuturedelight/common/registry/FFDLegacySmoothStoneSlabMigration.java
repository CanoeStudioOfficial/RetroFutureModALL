/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockAir
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.NibbleArray
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.RegistryEvent$MissingMappings
 *  net.minecraftforge.event.RegistryEvent$MissingMappings$Mapping
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDLegacySmoothStoneSlabMigration {
    private static final String OLD_ITEM_ID = "farmers_future_delight:smooth_stone_slab";
    private static final ResourceLocation HALF = new ResourceLocation("farmers_future_delight:smooth_stone_slab");
    private static final ResourceLocation DOUBLE = new ResourceLocation("farmers_future_delight", "smooth_stone_double_slab");

    private FFDLegacySmoothStoneSlabMigration() {
    }

    @SubscribeEvent
    public static void retireBlocks(RegistryEvent.MissingMappings<Block> event) {
        for (RegistryEvent.MissingMappings.Mapping mapping : event.getAllMappings()) {
            if (!HALF.equals((Object)mapping.key) && !DOUBLE.equals((Object)mapping.key)) continue;
            mapping.ignore();
        }
    }

    @SubscribeEvent
    public static void retireItems(RegistryEvent.MissingMappings<Item> event) {
        for (RegistryEvent.MissingMappings.Mapping mapping : event.getAllMappings()) {
            if (!HALF.equals((Object)mapping.key)) continue;
            mapping.ignore();
        }
    }

    public static String normalizeItemId(String id) {
        return OLD_ITEM_ID.equals(id) ? "minecraft:stone_slab" : id;
    }

    @SubscribeEvent
    public static void loadChunk(ChunkDataEvent.Load event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        int halfId = FFDLegacySmoothStoneSlabMigration.legacyPlaceholderId(HALF);
        int doubleId = FFDLegacySmoothStoneSlabMigration.legacyPlaceholderId(DOUBLE);
        if (halfId < 0 && doubleId < 0) {
            return;
        }
        Chunk chunk = event.getChunk();
        NBTTagList sections = event.getData().func_74775_l("Level").func_150295_c("Sections", 10);
        ExtendedBlockStorage[] storages = chunk.func_76587_i();
        block0: for (int index = 0; index < sections.func_74745_c(); ++index) {
            NBTTagCompound section = sections.func_150305_b(index);
            int sectionY = section.func_74771_c("Y") * 16;
            for (ExtendedBlockStorage storage : storages) {
                if (storage == null || storage.func_76662_d() != sectionY) continue;
                if (!FFDLegacySmoothStoneSlabMigration.migrateSection(section, storage, halfId, doubleId)) continue block0;
                chunk.func_76630_e();
                continue block0;
            }
        }
    }

    private static int legacyPlaceholderId(ResourceLocation name) {
        Block placeholder = (Block)ForgeRegistries.BLOCKS.getValue(name);
        return placeholder instanceof BlockAir && name.equals((Object)placeholder.getRegistryName()) ? Block.func_149682_b((Block)placeholder) : -1;
    }

    private static boolean migrateSection(NBTTagCompound section, ExtendedBlockStorage storage, int halfId, int doubleId) {
        byte[] blocks = section.func_74770_j("Blocks");
        if (blocks.length != 4096) {
            return false;
        }
        NibbleArray meta = new NibbleArray(section.func_74770_j("Data"));
        NibbleArray add = section.func_150297_b("Add", 7) ? new NibbleArray(section.func_74770_j("Add")) : null;
        boolean migrated = false;
        for (int index = 0; index < blocks.length; ++index) {
            IBlockState state;
            int id = blocks[index] & 0xFF;
            if (add != null) {
                id |= add.func_177480_a(index) << 8;
            }
            if (id == halfId) {
                IBlockState wetState;
                int oldMeta = meta.func_177480_a(index);
                state = Blocks.field_150333_U.func_176203_a(oldMeta & 8);
                if ((oldMeta & 1) != 0 && (wetState = WaterloggedBlockApi.withWaterlogged(state, true)) != null) {
                    state = wetState;
                }
            } else {
                if (id != doubleId) continue;
                state = Blocks.field_150334_T.func_176203_a(0);
            }
            storage.func_177484_a(index & 0xF, index >> 8, index >> 4 & 0xF, state);
            migrated = true;
        }
        return migrated;
    }
}

