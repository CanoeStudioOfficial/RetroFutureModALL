/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFenceGate
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockNetherFenceGate
extends BlockFenceGate {
    private final SoundEvent openSound;
    private final SoundEvent closeSound;

    public BlockNetherFenceGate(String name) {
        this(name, FFDSounds.NETHER_WOOD, FFDSounds.NETHER_WOOD_FENCE_GATE_OPEN, FFDSounds.NETHER_WOOD_FENCE_GATE_CLOSE);
    }

    public BlockNetherFenceGate(String name, SoundType sound, SoundEvent openSound, SoundEvent closeSound) {
        super(BlockPlanks.EnumType.OAK);
        this.openSound = openSound;
        this.closeSound = closeSound;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(2.0f);
        this.func_149752_b(3.0f);
        this.func_149672_a(sound);
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (((Boolean)state.func_177229_b((IProperty)field_176466_a)).booleanValue()) {
            state = state.func_177226_a((IProperty)field_176466_a, (Comparable)Boolean.valueOf(false));
        } else {
            EnumFacing playerFacing = EnumFacing.func_176733_a((double)player.field_70177_z);
            if (state.func_177229_b((IProperty)field_185512_D) == playerFacing.func_176734_d()) {
                state = state.func_177226_a((IProperty)field_185512_D, (Comparable)playerFacing);
            }
            state = state.func_177226_a((IProperty)field_176466_a, (Comparable)Boolean.valueOf(true));
        }
        world.func_180501_a(pos, state, 10);
        this.playGateSound(player, world, pos, (Boolean)state.func_177229_b((IProperty)field_176466_a));
        return true;
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block changedBlock, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        boolean powered = world.func_175640_z(pos);
        if ((Boolean)state.func_177229_b((IProperty)field_176465_b) != powered) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)field_176465_b, (Comparable)Boolean.valueOf(powered)).func_177226_a((IProperty)field_176466_a, (Comparable)Boolean.valueOf(powered)), 2);
            if ((Boolean)state.func_177229_b((IProperty)field_176466_a) != powered) {
                this.playGateSound(null, world, pos, powered);
            }
        }
    }

    private void playGateSound(EntityPlayer player, World world, BlockPos pos, boolean open) {
        world.func_184133_a(player, pos, open ? this.openSound : this.closeSound, SoundCategory.BLOCKS, 1.0f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
    }
}

