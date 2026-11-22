package com.canoestudio.retrofuturemccore.internal.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Injects the original Farmer's Future Delight waterlogging entry points. */
public final class RetroWaterloggedTransformer implements IClassTransformer {
    private static final String BLOCK = "net/minecraft/block/Block";
    private static final String BLOCK_FENCE = "net/minecraft/block/BlockFence";
    private static final String BLOCK_STATE_CONTAINER = "net/minecraft/block/state/BlockStateContainer";
    private static final String STATE_MAPPER = "net/minecraft/client/renderer/block/statemap/StateMapperBase";
    private static final String ITEM_BLOCK = "net/minecraft/item/ItemBlock";
    private static final String LIQUID = "net/minecraft/block/BlockLiquid";
    private static final String DYNAMIC_LIQUID = "net/minecraft/block/BlockDynamicLiquid";
    private static final String WORLD = "net/minecraft/world/World";
    private static final String DISPATCHER = "net/minecraft/client/renderer/BlockRendererDispatcher";
    private static final String HOOKS = Type.getInternalName(RetroWaterloggedHooks.class);
    private static final String CLIENT_HOOKS = "com/canoestudio/retrofuturemccore/client/RetroWaterloggedClientHooks";
    private static final String STATE = "Lnet/minecraft/block/state/IBlockState;";
    private static final String POS = "Lnet/minecraft/util/math/BlockPos;";
    private static final String WORLD_DESC = "Lnet/minecraft/world/World;";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        String target = transformedName == null ? name : transformedName;
        target = target == null ? null : target.replace('.', '/');
        if (BLOCK_STATE_CONTAINER.equals(target)) {
            return transformBlockStateContainer(basicClass);
        }
        if (BLOCK.equals(target)) {
            return transformBlock(basicClass);
        }
        if (BLOCK_FENCE.equals(target)) {
            return transformBlockFence(basicClass);
        }
        if (STATE_MAPPER.equals(target)) {
            return transformStateMapper(basicClass);
        }
        if (ITEM_BLOCK.equals(target)) {
            return transformItemBlock(basicClass);
        }
        if (LIQUID.equals(target)) {
            return transformLiquid(basicClass);
        }
        if (DYNAMIC_LIQUID.equals(target)) {
            return transformDynamicLiquid(basicClass);
        }
        if (WORLD.equals(target)) {
            return transformWorld(basicClass);
        }
        if (DISPATCHER.equals(target)) {
            return transformDispatcher(basicClass);
        }
        return basicClass;
    }

    private static byte[] transformBlockStateContainer(byte[] bytes) {
        ClassNode node = read(bytes);
        MethodNode constructor = find(node, "<init>",
                "(Lnet/minecraft/block/Block;[Lnet/minecraft/block/properties/IProperty;"
                        + "Lcom/google/common/collect/ImmutableMap;)V");
        if (constructor == null || alreadyHooked(constructor, HOOKS, "appendUniversalWaterloggedProperty")) {
            return bytes;
        }
        InsnList hook = new InsnList();
        hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
        hook.add(new VarInsnNode(Opcodes.ALOAD, 2));
        hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS,
                "appendUniversalWaterloggedProperty",
                "(Lnet/minecraft/block/Block;[Lnet/minecraft/block/properties/IProperty;)"
                        + "[Lnet/minecraft/block/properties/IProperty;", false));
        hook.add(new VarInsnNode(Opcodes.ASTORE, 2));
        constructor.instructions.insert(hook);
        return write(node);
    }

    private static byte[] transformBlock(byte[] bytes) {
        ClassNode node = read(bytes);
        boolean changed = false;
        MethodNode metadata = find(node, "getMetaFromState",
                "(Lnet/minecraft/block/state/IBlockState;)I");
        if (metadata != null && !alreadyHooked(metadata, HOOKS,
                "hasOnlyUniversalWaterloggedProperty")) {
            LabelNode original = new LabelNode();
            metadata.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    call(HOOKS, "hasOnlyUniversalWaterloggedProperty",
                            "(Lnet/minecraft/block/state/IBlockState;)Z"),
                    new JumpInsnNode(Opcodes.IFEQ, original),
                    new InsnNode(Opcodes.ICONST_0),
                    new InsnNode(Opcodes.IRETURN), original));
            changed = true;
        }
        MethodNode replaceable = find(node, "isReplaceable",
                "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
        if (replaceable != null && !alreadyHooked(replaceable, HOOKS,
                "blockReplacementMaterial")) {
            for (AbstractInsnNode instruction : replaceable.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("net/minecraft/block/state/IBlockState".equals(call.owner)
                        && ("getMaterial".equals(call.name)
                        || "func_185904_a".equals(call.name))
                        && "()Lnet/minecraft/block/material/Material;".equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = HOOKS;
                    call.name = "blockReplacementMaterial";
                    call.desc = "(Lnet/minecraft/block/state/IBlockState;)"
                            + "Lnet/minecraft/block/material/Material;";
                    call.itf = false;
                    changed = true;
                }
            }
        }
        MethodNode added = find(node, "onBlockAdded",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;)V");
        if (added != null && !alreadyHooked(added, HOOKS,
                "onUniversalWaterloggedBlockAdded")) {
            for (AbstractInsnNode instruction : added.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.RETURN) {
                    added.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            call(HOOKS, "onUniversalWaterloggedBlockAdded",
                                    "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;)V")));
                    changed = true;
                }
            }
        }
        MethodNode tick = find(node, "updateTick",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        if (tick != null && !alreadyHooked(tick, HOOKS,
                "updateUniversalWaterloggedTick")) {
            for (AbstractInsnNode instruction : tick.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.RETURN) {
                    tick.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 3),
                            call(HOOKS, "updateUniversalWaterloggedTick",
                                    "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                            + "Lnet/minecraft/block/state/IBlockState;)V")));
                    changed = true;
                }
            }
        }
        MethodNode stateId = find(node, "getStateId", "(Lnet/minecraft/block/state/IBlockState;)I");
        if (stateId != null && !alreadyHooked(stateId, HOOKS, "encodeUniversalWaterloggedStateId")) {
            for (AbstractInsnNode instruction : stateId.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    stateId.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            call(HOOKS, "encodeUniversalWaterloggedStateId",
                                    "(ILnet/minecraft/block/state/IBlockState;)I")));
                    changed = true;
                }
            }
        }
        MethodNode stateById = find(node, "getStateById", "(I)Lnet/minecraft/block/state/IBlockState;");
        if (stateById != null && !alreadyHooked(stateById, HOOKS, "decodeUniversalWaterloggedStateId")) {
            for (AbstractInsnNode instruction : stateById.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.ARETURN) {
                    stateById.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ILOAD, 0),
                            call(HOOKS, "decodeUniversalWaterloggedStateId",
                                    "(Lnet/minecraft/block/state/IBlockState;I)"
                                            + "Lnet/minecraft/block/state/IBlockState;")));
                    changed = true;
                }
            }
        }
        MethodNode render = find(node, "canRenderInLayer",
                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockRenderLayer;)Z");
        if (render != null && !alreadyHooked(render, CLIENT_HOOKS, "canRenderWaterloggedLayer")) {
            for (AbstractInsnNode instruction : render.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    render.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 1), new VarInsnNode(Opcodes.ALOAD, 2),
                            call(CLIENT_HOOKS, "canRenderWaterloggedLayer",
                                    "(ZLnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/util/BlockRenderLayer;)Z")));
                    changed = true;
                }
            }
        }
        MethodNode removed = find(node, "removedByPlayer",
                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;"
                        + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/player/EntityPlayer;Z)Z");
        if (removed != null && !alreadyHooked(removed, HOOKS, "removeWaterloggedBlockByPlayer")) {
            LabelNode original = new LabelNode();
            removed.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 2), new VarInsnNode(Opcodes.ALOAD, 3),
                    call(HOOKS, "isWaterlogged", "(Lnet/minecraft/world/IBlockAccess;"
                            + "Lnet/minecraft/util/math/BlockPos;)Z"),
                    new JumpInsnNode(Opcodes.IFEQ, original),
                    new VarInsnNode(Opcodes.ALOAD, 2), new VarInsnNode(Opcodes.ALOAD, 3),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    call(HOOKS, "removeWaterloggedBlockByPlayer",
                            "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/block/state/IBlockState;)Z"),
                    new InsnNode(Opcodes.IRETURN), original));
            changed = true;
        }
        MethodNode exploded = find(node, "onBlockExploded",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/world/Explosion;)V");
        if (exploded != null && !alreadyHooked(exploded, HOOKS, "setBlockToAirAfterExplosion")) {
            for (AbstractInsnNode instruction : exploded.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (WORLD.equals(call.owner) && ("setBlockToAir".equals(call.name)
                        || "func_175698_g".equals(call.name))
                        && "(Lnet/minecraft/util/math/BlockPos;)Z".equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = HOOKS;
                    call.name = "setBlockToAirAfterExplosion";
                    call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z";
                    changed = true;
                }
            }
        }
        MethodNode extended = find(node, "getExtendedState",
                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;"
                        + "Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;");
        if (extended != null && !alreadyHooked(extended, CLIENT_HOOKS, "extendedWaterloggedRenderState")) {
            for (AbstractInsnNode instruction : extended.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.ARETURN) {
                    extended.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 2), new VarInsnNode(Opcodes.ALOAD, 3),
                            call(CLIENT_HOOKS, "extendedWaterloggedRenderState",
                                    "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;)"
                                            + "Lnet/minecraft/block/state/IBlockState;")));
                    changed = true;
                }
            }
        }
        changed |= transformMaterialCallbacks(node);
        return changed ? write(node) : bytes;
    }

    private static byte[] transformBlockFence(byte[] bytes) {
        ClassNode node = read(bytes);
        MethodNode connect = find(node, "canConnectTo",
                "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/util/EnumFacing;)Z");
        if (connect == null || alreadyHooked(connect, HOOKS, "blockReplacementMaterial")) {
            return bytes;
        }
        boolean changed = false;
        for (AbstractInsnNode instruction : connect.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) {
                continue;
            }
            MethodInsnNode call = (MethodInsnNode) instruction;
            if ("net/minecraft/block/state/IBlockState".equals(call.owner)
                    && ("getMaterial".equals(call.name)
                    || "func_185904_a".equals(call.name))
                    && "()Lnet/minecraft/block/material/Material;".equals(call.desc)) {
                call.setOpcode(Opcodes.INVOKESTATIC);
                call.owner = HOOKS;
                call.name = "blockReplacementMaterial";
                call.desc = "(Lnet/minecraft/block/state/IBlockState;)"
                        + "Lnet/minecraft/block/material/Material;";
                call.itf = false;
                changed = true;
            }
        }
        return changed ? write(node) : bytes;
    }

    private static boolean transformMaterialCallbacks(ClassNode node) {
        boolean changed = false;
        MethodNode entity = find(node, "isEntityInsideMaterial",
                "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/Entity;"
                        + "DLnet/minecraft/block/material/Material;Z)Ljava/lang/Boolean;");
        if (entity != null && !alreadyHooked(entity, HOOKS, "isEntityInsideWaterloggedMaterial")) {
            for (AbstractInsnNode instruction : entity.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.ARETURN) {
                    entity.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 3), new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2), new VarInsnNode(Opcodes.ALOAD, 7),
                            call(HOOKS, "isEntityInsideWaterloggedMaterial",
                                    "(Ljava/lang/Boolean;Lnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;"
                                            + "Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;")));
                    changed = true;
                }
            }
        }
        MethodNode aabb = find(node, "isAABBInsideMaterial",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;");
        if (aabb != null && !alreadyHooked(aabb, HOOKS, "isAABBInsideFluidloggedMaterial")) {
            for (AbstractInsnNode instruction : aabb.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.ARETURN) {
                    aabb.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 1), new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 4),
                            call(HOOKS, "isAABBInsideFluidloggedMaterial",
                                    "(Ljava/lang/Boolean;Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;"
                                            + "Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;")));
                    changed = true;
                }
            }
        }
        return changed;
    }

    private static byte[] transformStateMapper(byte[] bytes) {
        ClassNode node = read(bytes);
        MethodNode method = find(node, "getPropertyString", "(Ljava/util/Map;)Ljava/lang/String;");
        if (method == null || alreadyHooked(method, HOOKS, "withoutUniversalWaterloggedProperty")) {
            return bytes;
        }
        method.instructions.insert(list(new VarInsnNode(Opcodes.ALOAD, 1),
                call(HOOKS, "withoutUniversalWaterloggedProperty",
                        "(Ljava/util/Map;)Ljava/util/Map;"), new VarInsnNode(Opcodes.ASTORE, 1)));
        return write(node);
    }

    private static byte[] transformItemBlock(byte[] bytes) {
        ClassNode node = read(bytes);
        MethodNode method = find(node, "onItemUse",
                "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;"
                        + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;"
                        + "Lnet/minecraft/util/EnumFacing;FFF)Lnet/minecraft/util/EnumActionResult;");
        if (method == null || alreadyHooked(method, HOOKS, "waterlogPlacedBlockState")) {
            return bytes;
        }
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (BLOCK.equals(call.owner) && ("getStateForPlacement".equals(call.name)
                        || "func_180642_a".equals(call.name))) {
                    method.instructions.insert(instruction, list(new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 3), call(HOOKS,
                                    "waterlogPlacedBlockState",
                                    "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;)"
                                            + "Lnet/minecraft/block/state/IBlockState;")));
                    patched++;
                }
            }
        }
        return patched == 0 ? bytes : write(node);
    }

    private static byte[] transformLiquid(byte[] bytes) {
        ClassNode node = read(bytes);
        MethodNode depth = find(node, "getDepth", "(Lnet/minecraft/block/state/IBlockState;)I");
        if (depth == null || alreadyHooked(depth, HOOKS, "liquidDepth")) {
            return bytes;
        }
        LabelNode vanilla = new LabelNode();
        depth.instructions.insert(list(
                new VarInsnNode(Opcodes.ALOAD, 1),
                call(HOOKS, "isWaterloggedStateForLiquid",
                        "(Lnet/minecraft/block/state/IBlockState;)Z"),
                new JumpInsnNode(Opcodes.IFEQ, vanilla),
                new VarInsnNode(Opcodes.ALOAD, 0),
                call(HOOKS, "waterloggedLiquidDepth",
                        "(Lnet/minecraft/block/Block;)I"),
                new InsnNode(Opcodes.IRETURN), vanilla));
        for (AbstractInsnNode instruction : depth.instructions.toArray()) {
            if (instruction.getOpcode() == Opcodes.IRETURN) {
                depth.instructions.insertBefore(instruction, list(
                        new VarInsnNode(Opcodes.ALOAD, 0), new VarInsnNode(Opcodes.ALOAD, 1),
                        call(HOOKS, "liquidDepth",
                                "(ILnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;)I")));
            }
        }
        MethodNode side = find(node, "shouldSideBeRendered",
                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;"
                        + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z");
        if (side != null && !alreadyHooked(side, CLIENT_HOOKS, "fluidSideVisible")) {
            for (AbstractInsnNode instruction : side.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    side.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 3),
                            new VarInsnNode(Opcodes.ALOAD, 4),
                            call(CLIENT_HOOKS, "fluidSideVisible",
                                    "(ZLnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;"
                                            + "Lnet/minecraft/util/EnumFacing;)Z")));
                }
            }
        }
        return write(node);
    }

    private static byte[] transformDynamicLiquid(byte[] bytes) {
        ClassNode node = read(bytes);
        boolean changed = false;
        MethodNode blocked = find(node, "isBlocked",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;)Z");
        if (blocked != null && !alreadyHooked(blocked, HOOKS, "blocksFlowingWater")) {
            for (AbstractInsnNode instruction : blocked.instructions.toArray()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    blocked.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0), new VarInsnNode(Opcodes.ALOAD, 3),
                            new VarInsnNode(Opcodes.ALOAD, 1), new VarInsnNode(Opcodes.ALOAD, 2),
                            call(HOOKS, "blocksFlowingWater",
                                    "(Lnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z"),
                            new InsnNode(Opcodes.IOR)));
                    changed = true;
                }
            }
        }
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (isPropertyValueCall(call)) {
                    method.instructions.set(instruction, new MethodInsnNode(
                            Opcodes.INVOKESTATIC, HOOKS, "getLiquidLevelValue",
                            "(Lnet/minecraft/block/state/IBlockState;"
                                    + "Lnet/minecraft/block/properties/IProperty;)"
                                    + "Ljava/lang/Comparable;", false));
                    changed = true;
                }
            }
        }
        MethodNode adjacent = find(node, "checkAdjacentBlock",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;I)I");
        if (adjacent != null && !alreadyHooked(adjacent, HOOKS, "waterloggedLiquidDepth")) {
            for (AbstractInsnNode instruction : adjacent.instructions.toArray()) {
                if (isDepthCall(instruction)) {
                    adjacent.instructions.insert(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            call(HOOKS, "waterloggedLiquidDepth",
                                    "(ILnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;)I")));
                    changed = true;
                }
            }
        }
        MethodNode tick = find(node, "updateTick",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        if (tick != null && !alreadyHooked(tick, HOOKS, "waterloggedDepthAbove")) {
            for (AbstractInsnNode instruction : tick.instructions.toArray()) {
                if (isDepthCall(instruction)) {
                    tick.instructions.insert(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            call(HOOKS, "waterloggedDepthAbove",
                                    "(ILnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;)I")));
                    changed = true;
                }
            }
        }
        String adjacentDescriptor = "(Lnet/minecraft/world/World;"
                + "Lnet/minecraft/util/math/BlockPos;ILnet/minecraft/util/math/BlockPos;)I";
        MethodNode shapedAdjacent = find(node, "ffd$checkWaterloggedAdjacent", adjacentDescriptor);
        if (shapedAdjacent == null && adjacent != null) {
            shapedAdjacent = new MethodNode(Opcodes.ACC_PUBLIC,
                    "ffd$checkWaterloggedAdjacent", adjacentDescriptor, null, null);
            LabelNode open = new LabelNode();
            shapedAdjacent.instructions.add(list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 4),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    call(HOOKS, "isWaterloggedFlowOccluded",
                            "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                                    + "Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/util/math/BlockPos;)Z"),
                    new JumpInsnNode(Opcodes.IFEQ, open),
                    new VarInsnNode(Opcodes.ILOAD, 3),
                    new InsnNode(Opcodes.IRETURN),
                    open,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null),
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new VarInsnNode(Opcodes.ILOAD, 3),
                    new MethodInsnNode(Opcodes.INVOKEVIRTUAL, node.name,
                            adjacent.name, adjacent.desc, false),
                    new InsnNode(Opcodes.IRETURN)));
            node.methods.add(shapedAdjacent);
            changed = true;
        }
        if (shapedAdjacent != null && adjacent != null && tick != null) {
            for (AbstractInsnNode instruction : tick.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (adjacent.name.equals(call.name) && adjacent.desc.equals(call.desc)) {
                    tick.instructions.insertBefore(call, new VarInsnNode(Opcodes.ALOAD, 2));
                    call.name = shapedAdjacent.name;
                    call.desc = adjacentDescriptor;
                    changed = true;
                }
            }
        }
        return changed ? write(node) : bytes;
    }

    private static byte[] transformWorld(byte[] bytes) {
        ClassNode node = read(bytes);
        boolean changed = false;
        MethodNode neighborChanged = find(node, "neighborChanged",
                "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/Block;"
                        + "Lnet/minecraft/util/math/BlockPos;)V");
        if (neighborChanged != null
                && !alreadyHooked(neighborChanged, HOOKS,
                        "handleUniversalWaterloggedNeighborChanged")) {
            neighborChanged.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    call(HOOKS, "handleUniversalWaterloggedNeighborChanged",
                            "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V")));
            changed = true;
        }
        MethodNode materialAcceleration = find(node, "handleMaterialAcceleration",
                "(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;"
                        + "Lnet/minecraft/entity/Entity;)Z");
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("net/minecraft/world/chunk/Chunk".equals(call.owner)
                        && ("setBlockState".equals(call.name) || "func_177436_a".equals(call.name))
                        && "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)"
                                .concat("Lnet/minecraft/block/state/IBlockState;").equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = HOOKS;
                    call.name = "applyChunkState";
                    call.desc = "(Lnet/minecraft/world/chunk/Chunk;"
                            + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)"
                            + "Lnet/minecraft/block/state/IBlockState;";
                    changed = true;
                } else if (BLOCK.equals(call.owner)
                        && ("modifyAcceleration".equals(call.name)
                        || "func_176197_a".equals(call.name))
                        && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                .concat("Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;)"
                                        + "Lnet/minecraft/util/math/Vec3d;").equals(call.desc)
                        && method == materialAcceleration) {
                    method.instructions.insertBefore(call, new VarInsnNode(Opcodes.ALOAD, 2));
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = HOOKS;
                    call.name = "modifyWaterloggedAcceleration";
                    call.desc = "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;"
                            + "Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/block/material/Material;)"
                            + "Lnet/minecraft/util/math/Vec3d;";
                    changed = true;
                }
            }
        }
        return changed ? write(node) : bytes;
    }

    private static byte[] transformDispatcher(byte[] bytes) {
        ClassNode node = read(bytes);
        MethodNode render = find(node, "renderBlock",
                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/client/renderer/BufferBuilder;)Z");
        if (render == null) {
            return bytes;
        }
        boolean changed = false;
        if (!alreadyHooked(render, CLIENT_HOOKS, "isWaterloggedSpecialRender")) {
            LabelNode normal = new LabelNode();
            render.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 3),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    call(CLIENT_HOOKS, "isWaterloggedSpecialRender",
                            "(Lnet/minecraft/block/state/IBlockState;"
                                    + "Lnet/minecraft/world/IBlockAccess;"
                                    + "Lnet/minecraft/util/math/BlockPos;)Z"),
                    new JumpInsnNode(Opcodes.IFEQ, normal),
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new VarInsnNode(Opcodes.ALOAD, 3),
                    new VarInsnNode(Opcodes.ALOAD, 4),
                    call(CLIENT_HOOKS, "renderWaterloggedSpecial",
                            "(Lnet/minecraft/client/renderer/BlockRendererDispatcher;"
                                    + "Lnet/minecraft/block/state/IBlockState;"
                                    + "Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/world/IBlockAccess;"
                                    + "Lnet/minecraft/client/renderer/BufferBuilder;)Z"),
                    new InsnNode(Opcodes.IRETURN), normal,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            changed = true;
        }
        if (alreadyHooked(render, CLIENT_HOOKS, "extendedWaterloggedRenderState")) {
            return changed ? write(node) : bytes;
        }
        for (AbstractInsnNode instruction : render.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode
                    && "getExtendedState".equals(((MethodInsnNode) instruction).name)) {
                render.instructions.insert(instruction, list(new VarInsnNode(Opcodes.ALOAD, 3),
                        new VarInsnNode(Opcodes.ALOAD, 2), call(CLIENT_HOOKS,
                                "extendedWaterloggedRenderState",
                                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;"
                                        + "Lnet/minecraft/util/math/BlockPos;)"
                                        + "Lnet/minecraft/block/state/IBlockState;")));
                return write(node);
            }
        }
        return changed ? write(node) : bytes;
    }

    private static ClassNode read(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        return node;
    }

    private static byte[] write(ClassNode node) {
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static MethodInsnNode call(String owner, String name, String desc) {
        return new MethodInsnNode(Opcodes.INVOKESTATIC, owner, name, desc, false);
    }

    private static InsnList list(AbstractInsnNode... instructions) {
        InsnList result = new InsnList();
        for (AbstractInsnNode instruction : instructions) {
            result.add(instruction);
        }
        return result;
    }

    private static MethodNode find(ClassNode node, String name, String descriptor) {
        for (MethodNode method : node.methods) {
            if ((name.equals(method.name) || method.name.equals(obfuscatedName(name)))
                    && descriptor.equals(method.desc)) {
                return method;
            }
        }
        return null;
    }

    private static String obfuscatedName(String name) {
        if ("getMetaFromState".equals(name)) return "func_176201_c";
        if ("isReplaceable".equals(name)) return "func_176200_f";
        if ("getStateId".equals(name)) return "func_176210_f";
        if ("getStateById".equals(name)) return "func_176220_d";
        if ("canConnectTo".equals(name)) return "func_176524_e";
        if ("getDepth".equals(name)) return "func_189542_i";
        if ("isBlocked".equals(name)) return "func_176372_g";
        if ("checkAdjacentBlock".equals(name)) return "func_176371_a";
        if ("updateTick".equals(name)) return "func_180650_b";
        if ("onBlockAdded".equals(name)) return "func_176213_c";
        if ("neighborChanged".equals(name)) return "func_190524_a";
        if ("handleMaterialAcceleration".equals(name)) return "func_72918_a";
        if ("getPropertyString".equals(name)) return "func_178131_a";
        if ("onItemUse".equals(name)) return "func_180614_a";
        if ("renderBlock".equals(name)) return "func_175018_a";
        return name;
    }

    private static boolean alreadyHooked(MethodNode method, String owner, String name) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode && owner.equals(((MethodInsnNode) instruction).owner)
                    && name.equals(((MethodInsnNode) instruction).name)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isPropertyValueCall(AbstractInsnNode instruction) {
        if (!(instruction instanceof MethodInsnNode)) {
            return false;
        }
        MethodInsnNode call = (MethodInsnNode) instruction;
        return ("getValue".equals(call.name) || "func_177229_b".equals(call.name))
                && "(Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;"
                        .equals(call.desc);
    }

    private static boolean isDepthCall(AbstractInsnNode instruction) {
        if (!(instruction instanceof MethodInsnNode)) {
            return false;
        }
        MethodInsnNode call = (MethodInsnNode) instruction;
        return ("getDepth".equals(call.name) || "func_189542_i".equals(call.name))
                && "(Lnet/minecraft/block/state/IBlockState;)I".equals(call.desc);
    }
}
