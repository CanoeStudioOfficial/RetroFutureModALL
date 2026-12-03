package com.canoestudio.retrofuturecore.core;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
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
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public final class RFCNoteBlockHooks {
    private RFCNoteBlockHooks() {
    }

    public static Material topMaterial(IBlockState state) {
        return isHead(state.getBlock()) ? Material.AIR : state.getMaterial();
    }

    public static boolean placeHead(EntityPlayer player, EnumHand hand, EnumFacing face) {
        if (face != EnumFacing.UP) return false;
        net.minecraft.item.Item item = player.getHeldItem(hand).getItem();
        return item instanceof ItemSkull || isPiglinHead(item.getRegistryName());
    }

    public static int playHead(IBlockState state, World world, BlockPos pos,
                               int instrument, int note) {
        BlockPos headPos = pos.up();
        Block block = world.getBlockState(headPos).getBlock();
        if (!isHead(block)) return -1;
        NoteBlockEvent.Play event =
                new NoteBlockEvent.Play(world, pos, state, note, instrument);
        if (MinecraftForge.EVENT_BUS.post(event)) return 0;
        SoundEvent sound = headSound(block, world.getTileEntity(headPos));
        if (sound == null) return 0;
        world.playSound(null, pos, sound, SoundCategory.RECORDS, 3.0F, 1.0F);
        return 1;
    }

    private static boolean isHead(Block block) {
        return block == Blocks.SKULL || isPiglinHead(block.getRegistryName());
    }

    private static SoundEvent headSound(Block block, TileEntity tile) {
        if (isPiglinHead(block.getRegistryName())) return RFCSounds.NOTE_IMITATE_PIGLIN;
        if (!(tile instanceof TileEntitySkull)) return null;
        switch (((TileEntitySkull) tile).getSkullType()) {
            case 0: return RFCSounds.NOTE_IMITATE_SKELETON;
            case 1: return RFCSounds.NOTE_IMITATE_WITHER_SKELETON;
            case 2: return RFCSounds.NOTE_IMITATE_ZOMBIE;
            case 3:
                String sound = tile.getTileData().getString("note_block_sound");
                return sound.isEmpty() ? null
                        : SoundEvent.REGISTRY.getObject(new ResourceLocation(sound));
            case 4: return RFCSounds.NOTE_IMITATE_CREEPER;
            case 5: return RFCSounds.NOTE_IMITATE_DRAGON;
            default: return null;
        }
    }

    private static boolean isPiglinHead(ResourceLocation id) {
        return id != null && "piglin_head".equals(id.getPath());
    }

    public static SoundEvent instrument(SoundEvent original, World world, BlockPos pos, int instrument) {
        Block base = world.getBlockState(pos.down()).getBlock();
        if (base == Blocks.IRON_BLOCK && instrument == 0) {
            return RFCSounds.NOTE_IRON_XYLOPHONE;
        }
        if (base == Blocks.SOUL_SAND && instrument == 2) {
            return RFCSounds.NOTE_COW_BELL;
        }
        if (base == RFCBlocks.PUMPKIN && instrument == 0) {
            return RFCSounds.NOTE_DIDGERIDOO;
        }
        if (base == Blocks.EMERALD_BLOCK && instrument == 0) {
            return RFCSounds.NOTE_BIT;
        }
        if (base == Blocks.HAY_BLOCK && instrument == 0) {
            return RFCSounds.NOTE_BANJO;
        }
        if (base == Blocks.GLOWSTONE && instrument == 3) {
            return RFCSounds.NOTE_PLING;
        }
        return original;
    }
}
