/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDLegacyOakMigration {
    private FFDLegacyOakMigration() {
    }

    @SubscribeEvent
    public static void load(ChunkDataEvent.Load event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        Chunk chunk = event.getChunk();
        NBTTagList sections = event.getData().func_74775_l("Level").func_150295_c("Sections", 10);
        int buttonId = Block.func_149682_b((Block)FFDBlocks.OVERWORLD_BUTTONS[0]);
        int plateId = Block.func_149682_b((Block)FFDBlocks.OVERWORLD_PRESSURE_PLATES[0]);
        int doorId = Block.func_149682_b((Block)FFDBlocks.OVERWORLD_TRAPDOORS[0]);
        ResourceLocation carrierName = new ResourceLocation("farmers_future_delight", "waterlogged_state/farmers_future_delight/oak_trapdoor");
        int carrierId = ForgeRegistries.BLOCKS.containsKey(carrierName) ? Block.func_149682_b((Block)((Block)ForgeRegistries.BLOCKS.getValue(carrierName))) : -1;
        for (int sectionIndex = 0; sectionIndex < sections.func_74745_c(); ++sectionIndex) {
            NBTTagCompound section = sections.func_150305_b(sectionIndex);
            byte[] ids = section.func_74770_j("Blocks");
            byte[] high = section.func_74770_j("Add");
            byte sectionY = section.func_74771_c("Y");
            ExtendedBlockStorage storage = null;
            for (ExtendedBlockStorage candidate : chunk.func_76587_i()) {
                if (candidate == null || candidate.func_76662_d() != sectionY * 16) continue;
                storage = candidate;
                break;
            }
            if (storage == null) continue;
            for (int index = 0; index < Math.min(4096, ids.length); ++index) {
                Block target;
                int blockId = ids[index] & 0xFF;
                if (high.length > index / 2) {
                    blockId |= (high[index / 2] >> (index & 1) * 4 & 0xF) << 8;
                }
                if (blockId != buttonId && blockId != plateId && blockId != doorId && blockId != carrierId) continue;
                int localX = index & 0xF;
                int localY = index >> 8;
                int localZ = index >> 4 & 0xF;
                IBlockState previous = storage.func_177485_a(localX, localY, localZ);
                Object object = previous.func_177230_c() == FFDBlocks.OVERWORLD_BUTTONS[0] ? Blocks.field_150471_bO : (previous.func_177230_c() == FFDBlocks.OVERWORLD_PRESSURE_PLATES[0] ? Blocks.field_150452_aw : (target = previous.func_177230_c() == FFDBlocks.OVERWORLD_TRAPDOORS[0] ? Blocks.field_150415_aT : null));
                if (target == null) continue;
                IBlockState replacement = target.func_176203_a(previous.func_177230_c().func_176201_c(previous));
                if (previous.func_177227_a().contains(WaterloggedBlockApi.UNIVERSAL_WATERLOGGED) && ((Boolean)previous.func_177229_b((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED)).booleanValue() && replacement.func_177227_a().contains(WaterloggedBlockApi.UNIVERSAL_WATERLOGGED)) {
                    replacement = replacement.func_177226_a((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(true));
                }
                storage.func_177484_a(localX, localY, localZ, replacement);
                chunk.func_76630_e();
            }
        }
    }
}

