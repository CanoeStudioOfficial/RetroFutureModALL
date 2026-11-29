package com.canoestudio.retrofuturethewildupdate.tile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.WildNetwork;
import com.canoestudio.retrofuturethewildupdate.WildSculkEvents;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkCatalystBlock;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildSculkSpread;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class WildSculkCatalystTileEntity
        extends TileEntity implements ITickable {
    private static final int MAX_CURSORS = 32;
    private final List<WildSculkSpread.Cursor> cursors = new ArrayList<>();

    @Override
    public void onLoad() {
        WildSculkEvents.track(world, this);
    }

    @Override
    public void invalidate() {
        WildSculkEvents.untrack(world, this);
        super.invalidate();
    }

    @Override
    public void onChunkUnload() {
        WildSculkEvents.untrack(world, this);
    }

    @Override
    public boolean shouldRefresh(World world, BlockPos pos,
                                 IBlockState oldState,
                                 IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }

    public void bloom(BlockPos source, int reward) {
        IBlockState state = world.getBlockState(pos);
        if (state.getBlock() != WildBlocks.SCULK_CATALYST) {
            return;
        }
        while (reward > 0 && cursors.size() < MAX_CURSORS) {
            int charge = Math.min(reward, WildSculkSpread.MAX_CHARGE);
            cursors.add(new WildSculkSpread.Cursor(source, charge));
            reward -= charge;
        }
        world.setBlockState(pos, state.withProperty(
                WildSculkCatalystBlock.BLOOM, true), 3);
        world.scheduleUpdate(pos, state.getBlock(),
                WildSculkCatalystBlock.BLOOM_TICKS);
        WildNetwork.sendSculkParticles(world, pos,
                WildNetwork.SCULK_BLOOM);
        world.playSound(null, pos, WildSounds.SCULK_BLOOM,
                SoundCategory.BLOCKS, 2.0F,
                0.6F + world.rand.nextFloat() * 0.4F);
        markDirty();
    }

    @Override
    public void update() {
        if (world == null || world.isRemote || cursors.isEmpty()) {
            return;
        }
        Map<BlockPos, WildSculkSpread.Cursor> mergeable = new HashMap<>();
        Map<BlockPos, Integer> charges = new HashMap<>();
        List<WildSculkSpread.Cursor> remaining =
                new ArrayList<>(cursors.size());
        for (WildSculkSpread.Cursor cursor : cursors) {
            cursor.update(world, pos);
            if (cursor.charge <= 0) {
                WildNetwork.sendSculkParticles(world, cursor.pos, 0);
                continue;
            }
            charges.merge(cursor.pos, cursor.charge, Integer::sum);
            WildSculkSpread.Cursor other =
                    mergeable.putIfAbsent(cursor.pos, cursor);
            if (other != null
                    && other.charge + cursor.charge
                    <= WildSculkSpread.MAX_CHARGE) {
                other.absorb(cursor);
                continue;
            }
            remaining.add(cursor);
            if (other != null && cursor.charge < other.charge) {
                mergeable.put(cursor.pos, cursor);
            }
        }
        cursors.clear();
        cursors.addAll(remaining);
        charges.forEach((position, charge) -> {
            WildSculkSpread.Cursor cursor = mergeable.get(position);
            if (cursor != null && cursor.faces >= 0
                    && world.isBlockLoaded(position)) {
                int count = (int) (Math.log1p(charge) / 2.3D) + 1;
                WildNetwork.sendSculkParticles(world, position,
                        count << 6 | cursor.faces);
            }
        });
        markDirty();
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        NBTTagList saved = new NBTTagList();
        for (WildSculkSpread.Cursor cursor : cursors) {
            saved.appendTag(cursor.write());
        }
        compound.setTag("Cursors", saved);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        cursors.clear();
        NBTTagList saved = compound.getTagList("Cursors", 10);
        for (int index = 0;
             index < Math.min(saved.tagCount(), MAX_CURSORS); index++) {
            WildSculkSpread.Cursor cursor = WildSculkSpread.Cursor.read(
                    saved.getCompoundTagAt(index));
            if (cursor != null) {
                cursors.add(cursor);
            }
        }
    }
}
