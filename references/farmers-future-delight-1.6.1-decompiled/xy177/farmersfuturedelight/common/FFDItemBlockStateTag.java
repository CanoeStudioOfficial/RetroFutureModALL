/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.event.world.BlockEvent$MultiPlaceEvent
 *  net.minecraftforge.event.world.BlockEvent$PlaceEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import com.google.common.base.Optional;
import java.util.ArrayList;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDItemBlockStateTag {
    private FFDItemBlockStateTag() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onBlockPlaced(BlockEvent.PlaceEvent event) {
        if (event.isCanceled() || event.getWorld().field_72995_K) {
            return;
        }
        EntityPlayer player = event.getPlayer();
        ItemStack stack = player.func_184586_b(event.getHand());
        if (stack.func_190926_b() || !stack.func_77942_o()) {
            return;
        }
        if (!stack.func_77978_p().func_150297_b("BlockStateTag", 10)) {
            return;
        }
        ArrayList<BlockPos> positions = new ArrayList<BlockPos>();
        if (event instanceof BlockEvent.MultiPlaceEvent) {
            for (BlockSnapshot snapshot : ((BlockEvent.MultiPlaceEvent)event).getReplacedBlockSnapshots()) {
                positions.add(snapshot.getPos());
            }
        } else {
            positions.add(event.getPos());
        }
        World world = event.getWorld();
        for (BlockPos pos : positions) {
            IBlockState state = world.func_180495_p(pos);
            IBlockState updated = FFDItemBlockStateTag.applyItemStateTag(stack, state);
            if (updated == state) continue;
            world.func_180501_a(pos, updated, 3);
        }
    }

    public static IBlockState applyItemStateTag(ItemStack stack, IBlockState state) {
        if (stack == null || stack.func_190926_b() || !stack.func_77942_o() || !stack.func_77978_p().func_150297_b("BlockStateTag", 10)) {
            return state;
        }
        return FFDItemBlockStateTag.applyStateTag(state, stack.func_77978_p().func_74775_l("BlockStateTag"));
    }

    private static IBlockState applyStateTag(IBlockState state, NBTTagCompound stateTag) {
        IBlockState updated = state;
        for (String key : stateTag.func_150296_c()) {
            IProperty<?> property;
            if (stateTag.func_150299_b(key) != 8 || (property = FFDItemBlockStateTag.findProperty(updated, key)) == null) continue;
            updated = FFDItemBlockStateTag.withPropertyValue(updated, property, ((NBTTagString)stateTag.func_74781_a(key)).func_150285_a_());
        }
        return updated;
    }

    private static IProperty<?> findProperty(IBlockState state, String name) {
        for (IProperty property : state.func_177227_a()) {
            if (!property.func_177701_a().equals(name)) continue;
            return property;
        }
        return null;
    }

    private static IBlockState withPropertyValue(IBlockState state, IProperty property, String value) {
        Optional parsed = property.func_185929_b(value);
        return parsed.isPresent() ? state.func_177226_a(property, (Comparable)parsed.get()) : state;
    }
}

