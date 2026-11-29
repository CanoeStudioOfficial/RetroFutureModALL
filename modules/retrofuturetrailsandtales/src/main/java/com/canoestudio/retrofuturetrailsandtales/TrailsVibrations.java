package com.canoestudio.retrofuturetrailsandtales;

import java.lang.reflect.Method;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class TrailsVibrations {
    private static final Method EMIT_BLOCK;
    private static final Method EMIT_POSITION;
    private static final Method EVENT_VALUE_OF;

    static {
        Method emitBlock = null;
        Method emitPosition = null;
        Method valueOf = null;
        try {
            Class<?> vibrations = Class.forName(
                    "com.canoestudio.retrofuturethewildupdate.common"
                            + ".vibration.WildVibrations");
            Class<?> event = Class.forName(
                    "com.canoestudio.retrofuturethewildupdate.common"
                            + ".vibration.WildVibrations$Event");
            emitBlock = vibrations.getMethod("emit", World.class, event,
                    BlockPos.class, Entity.class, IBlockState.class);
            emitPosition = vibrations.getMethod("emit", World.class, event,
                    Vec3d.class, Entity.class, IBlockState.class);
            valueOf = event.getMethod("valueOf", String.class);
        } catch (ReflectiveOperationException | LinkageError ignored) {
            emitBlock = null;
            emitPosition = null;
            valueOf = null;
        }
        EMIT_BLOCK = emitBlock;
        EMIT_POSITION = emitPosition;
        EVENT_VALUE_OF = valueOf;
    }

    public enum Event {
        EAT,
        ENTITY_ACTION,
        BLOCK_CHANGE,
        BLOCK_DESTROY
    }

    private TrailsVibrations() {
    }

    public static void emit(World world, Event event, BlockPos pos, Entity source,
                            Object state) {
        invoke(EMIT_BLOCK, world, event, pos, source, state);
    }

    public static void emit(World world, Event event, Vec3d pos, Entity source,
                            Object state) {
        invoke(EMIT_POSITION, world, event, pos, source, state);
    }

    private static void invoke(Method method, World world, Event event,
                               Object position, Entity source, Object state) {
        if (method == null || EVENT_VALUE_OF == null || world == null
                || world.isRemote || position == null) {
            return;
        }
        try {
            Object modEvent = EVENT_VALUE_OF.invoke(null, event.name());
            method.invoke(null, world, modEvent, position, source,
                    state instanceof IBlockState ? state : null);
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
    }
}
