/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemSkull
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntitySkull
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.world.NoteBlockEvent$Play
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package xy177.farmersfuturedelight.core;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSkull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.NoteBlockEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDNoteBlockHooks {
    private FFDNoteBlockHooks() {
    }

    public static Material topMaterial(IBlockState state) {
        return FFDNoteBlockHooks.isHead(state.func_177230_c()) ? Material.field_151579_a : state.func_185904_a();
    }

    public static boolean placeHead(EntityPlayer player, EnumHand hand, EnumFacing face) {
        if (face != EnumFacing.UP) {
            return false;
        }
        Item item = player.func_184586_b(hand).func_77973_b();
        return item instanceof ItemSkull || item == FFDItems.PIGLIN_HEAD;
    }

    public static int playHead(IBlockState state, World world, BlockPos pos, int instrument, int note) {
        BlockPos headPos = pos.func_177984_a();
        Block block = world.func_180495_p(headPos).func_177230_c();
        if (!FFDNoteBlockHooks.isHead(block)) {
            return -1;
        }
        NoteBlockEvent.Play event = new NoteBlockEvent.Play(world, pos, state, note, instrument);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return 0;
        }
        SoundEvent sound = FFDNoteBlockHooks.headSound(block, world.func_175625_s(headPos));
        if (sound == null) {
            return 0;
        }
        world.func_184133_a(null, pos, sound, SoundCategory.RECORDS, 3.0f, 1.0f);
        return 1;
    }

    private static boolean isHead(Block block) {
        return block == Blocks.field_150465_bP || block == FFDBlocks.PIGLIN_HEAD;
    }

    private static SoundEvent headSound(Block block, TileEntity tile) {
        if (block == FFDBlocks.PIGLIN_HEAD) {
            return FFDSounds.NOTE_IMITATE_PIGLIN;
        }
        if (!(tile instanceof TileEntitySkull)) {
            return null;
        }
        switch (((TileEntitySkull)tile).func_145904_a()) {
            case 0: {
                return FFDSounds.NOTE_IMITATE_SKELETON;
            }
            case 1: {
                return FFDSounds.NOTE_IMITATE_WITHER_SKELETON;
            }
            case 2: {
                return FFDSounds.NOTE_IMITATE_ZOMBIE;
            }
            case 3: {
                String sound = tile.getTileData().func_74779_i("note_block_sound");
                return sound.isEmpty() ? null : (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation(sound));
            }
            case 4: {
                return FFDSounds.NOTE_IMITATE_CREEPER;
            }
            case 5: {
                return FFDSounds.NOTE_IMITATE_DRAGON;
            }
        }
        return null;
    }

    public static SoundEvent instrument(SoundEvent original, World world, BlockPos pos, int instrument) {
        Block base = world.func_180495_p(pos.func_177977_b()).func_177230_c();
        if (base == Blocks.field_150339_S && instrument == 0) {
            return FFDSounds.NOTE_IRON_XYLOPHONE;
        }
        if (base == Blocks.field_150425_aM && instrument == 2) {
            return FFDSounds.NOTE_COW_BELL;
        }
        if (base == FFDBlocks.PUMPKIN && instrument == 0) {
            return FFDSounds.NOTE_DIDGERIDOO;
        }
        if (base == Blocks.field_150475_bE && instrument == 0) {
            return FFDSounds.NOTE_BIT;
        }
        if (base == Blocks.field_150407_cf && instrument == 0) {
            return FFDSounds.NOTE_BANJO;
        }
        if (base == Blocks.field_150426_aN && instrument == 3) {
            return FFDSounds.NOTE_PLING;
        }
        return original;
    }
}

