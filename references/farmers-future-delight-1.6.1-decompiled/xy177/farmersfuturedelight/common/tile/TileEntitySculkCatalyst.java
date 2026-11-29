/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ITickable
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockSculkCatalyst;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDSculkEvents;
import xy177.farmersfuturedelight.common.vibration.SculkSpread;

public final class TileEntitySculkCatalyst
extends TileEntity
implements ITickable {
    private static final int MAX_CURSORS = 32;
    private final List<SculkSpread.Cursor> cursors = new ArrayList<SculkSpread.Cursor>();

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public void onLoad() {
        FFDSculkEvents.track(this.field_145850_b, this);
    }

    public void func_145843_s() {
        FFDSculkEvents.untrack(this.field_145850_b, this);
        super.func_145843_s();
    }

    public void onChunkUnload() {
        FFDSculkEvents.untrack(this.field_145850_b, this);
    }

    public void bloom(BlockPos source, int reward) {
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() != FFDBlocks.SCULK_CATALYST) {
            return;
        }
        while (reward > 0 && this.cursors.size() < 32) {
            int charge = Math.min(reward, 1000);
            this.cursors.add(new SculkSpread.Cursor(source, charge));
            reward -= charge;
        }
        this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockSculkCatalyst.BLOOM, (Comparable)Boolean.valueOf(true)), 3);
        this.field_145850_b.func_175684_a(this.field_174879_c, state.func_177230_c(), 8);
        FFDNetwork.sendSculkParticles(this.field_145850_b, this.field_174879_c, -1);
        this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.SCULK_BLOOM, SoundCategory.BLOCKS, 2.0f, 0.6f + this.field_145850_b.field_73012_v.nextFloat() * 0.4f);
        this.func_70296_d();
    }

    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K || this.cursors.isEmpty()) {
            return;
        }
        HashMap<BlockPos, SculkSpread.Cursor> mergeable = new HashMap<BlockPos, SculkSpread.Cursor>();
        HashMap<BlockPos, Integer> charges = new HashMap<BlockPos, Integer>();
        ArrayList<SculkSpread.Cursor> remaining = new ArrayList<SculkSpread.Cursor>(this.cursors.size());
        for (SculkSpread.Cursor cursor : this.cursors) {
            cursor.update(this.field_145850_b, this.field_174879_c);
            if (cursor.charge <= 0) {
                FFDNetwork.sendSculkParticles(this.field_145850_b, cursor.pos, 0);
                continue;
            }
            charges.merge(cursor.pos, cursor.charge, Integer::sum);
            SculkSpread.Cursor other = mergeable.putIfAbsent(cursor.pos, cursor);
            if (other != null && other.charge + cursor.charge <= 1000) {
                other.absorb(cursor);
                continue;
            }
            remaining.add(cursor);
            if (other == null || cursor.charge >= other.charge) continue;
            mergeable.put(cursor.pos, cursor);
        }
        this.cursors.clear();
        this.cursors.addAll(remaining);
        charges.forEach((position, charge) -> {
            int faces = ((SculkSpread.Cursor)mergeable.get((Object)position)).faces;
            if (faces >= 0 && this.field_145850_b.func_175668_a(position, false)) {
                int count = (int)(Math.log1p(charge.intValue()) / (double)2.3f) + 1;
                FFDNetwork.sendSculkParticles(this.field_145850_b, position, count << 6 | faces);
            }
        });
        this.func_70296_d();
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        NBTTagList saved = new NBTTagList();
        for (SculkSpread.Cursor cursor : this.cursors) {
            saved.func_74742_a((NBTBase)cursor.write());
        }
        tag.func_74782_a("Cursors", (NBTBase)saved);
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.cursors.clear();
        NBTTagList saved = tag.func_150295_c("Cursors", 10);
        for (int index = 0; index < Math.min(saved.func_74745_c(), 32); ++index) {
            SculkSpread.Cursor cursor = SculkSpread.Cursor.read(saved.func_150305_b(index));
            if (cursor == null) continue;
            this.cursors.add(cursor);
        }
    }
}

