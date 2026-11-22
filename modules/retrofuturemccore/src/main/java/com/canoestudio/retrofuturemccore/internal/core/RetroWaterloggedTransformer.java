package com.canoestudio.retrofuturemccore.internal.core;

import net.minecraft.launchwrapper.IClassTransformer;
import com.canoestudio.retrofuturemccore.api.fluid.RetroFluidCompat;
import com.canoestudio.retrofuturemccore.client.RetroWaterloggedClientHooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

public final class RetroWaterloggedTransformer implements IClassTransformer {
    private static final Logger LOGGER = LogManager.getLogger("RetroFuture ASM");
    private static final String BLOCK = "net/minecraft/block/Block";
    private static final String BLOCK_FENCE = "net/minecraft/block/BlockFence";
    private static final String ITEM_BLOCK = "net/minecraft/item/ItemBlock";
    private static final String ITEM_SHEARS = "net/minecraft/item/ItemShears";
    private static final String BLOCK_FARMLAND = "net/minecraft/block/BlockFarmland";
    private static final String WORLD_SERVER = "net/minecraft/world/WorldServer";
    private static final String BLOCK_STATE_CONTAINER = "net/minecraft/block/state/BlockStateContainer";
    private static final String STATE_MAPPER_BASE = "net/minecraft/client/renderer/block/statemap/StateMapperBase";
    private static final String DYNAMIC_LIQUID = "net/minecraft/block/BlockDynamicLiquid";
    private static final String LIQUID = "net/minecraft/block/BlockLiquid";
    private static final String WORLD = "net/minecraft/world/World";
    private static final String BLOCK_RENDERER_DISPATCHER = "net/minecraft/client/renderer/BlockRendererDispatcher";
    private static final String FORGE_BLOCK_FLUID_BASE = "net/minecraftforge/fluids/BlockFluidBase";
    private static final String FORGE_BLOCK_FLUID_CLASSIC = "net/minecraftforge/fluids/BlockFluidClassic";
    private static final String FLUIDLOGGED_FLUID_STATE = "git/jbredwards/fluidlogged_api/api/util/FluidState";
    private static final String GAMEPLAY_HOOKS = Type.getInternalName(RetroWaterloggedHooks.class);
    private static final String HOOKS = GAMEPLAY_HOOKS;
    private static final String CLIENT_HOOKS = Type.getInternalName(RetroWaterloggedClientHooks.class);

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        String target = transformedName == null ? name : transformedName;
        if (target == null) {
            return basicClass;
        }
        target = target.replace('.', '/');
        if (BLOCK.equals(target)) return transformBlock(basicClass);
        if (BLOCK_FENCE.equals(target)) return transformBlockFence(basicClass);
        if (ITEM_BLOCK.equals(target)) return transformItemBlock(basicClass);
        if (ITEM_SHEARS.equals(target)) return transformItemShears(basicClass);
        if (BLOCK_STATE_CONTAINER.equals(target)) return transformBlockStateContainer(basicClass);
        if (STATE_MAPPER_BASE.equals(target)) return transformStateMapperBase(basicClass);
        if (DYNAMIC_LIQUID.equals(target)) return transformDynamicLiquid(basicClass);
        if (LIQUID.equals(target)) return transformLiquid(basicClass);
        if (FORGE_BLOCK_FLUID_BASE.equals(target)) return transformForgeBlockFluidBase(basicClass);
        if (FORGE_BLOCK_FLUID_CLASSIC.equals(target)) return transformForgeBlockFluidClassic(basicClass);
        if (FLUIDLOGGED_FLUID_STATE.equals(target)) return transformFluidloggedFluidState(basicClass);
        if (BLOCK_FARMLAND.equals(target)) return transformFarmland(basicClass);
        if (WORLD.equals(target)) return transformWorld(basicClass);
        if (WORLD_SERVER.equals(target)) return transformWorldServer(basicClass);
        if (BLOCK_RENDERER_DISPATCHER.equals(target)) return transformBlockRendererDispatcher(basicClass);
        return basicClass;
    }

    private static byte[] transformBlockFence(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode connect = findMethod(node, "canConnectTo", "func_176524_e",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/util/EnumFacing;)Z");
            int materials = 0;
            for (AbstractInsnNode instruction = connect.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("net/minecraft/block/state/IBlockState".equals(call.owner)
                        && ("getMaterial".equals(call.name) || "func_185904_a".equals(call.name))
                        && "()Lnet/minecraft/block/material/Material;".equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = GAMEPLAY_HOOKS;
                    call.name = "blockReplacementMaterial";
                    call.desc = "(Lnet/minecraft/block/state/IBlockState;)"
                            + "Lnet/minecraft/block/material/Material;";
                    call.itf = false;
                    materials++;
                }
            }
            require(materials == 1, "Expected one fence connection material, patched " + materials);
            LOGGER.info("Preserved fence connections across waterlogged states");
            return write(node);
        }

    private static byte[] transformBlock(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode metadata = findMethod(node, "getMetaFromState", "func_176201_c",
                    "(Lnet/minecraft/block/state/IBlockState;)I");
            LabelNode originalMetadata = new LabelNode();
            metadata.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "hasOnlyUniversalWaterloggedProperty",
                            "(Lnet/minecraft/block/state/IBlockState;)Z", false),
                    new JumpInsnNode(Opcodes.IFEQ, originalMetadata),
                    new InsnNode(Opcodes.ICONST_0),
                    new InsnNode(Opcodes.IRETURN),
                    originalMetadata,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            MethodNode replaceable = findMethod(node, "isReplaceable", "func_176200_f",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
            int replacementMaterials = 0;
            boolean externalFluidloggedBlock = RetroFluidCompat.isFluidloggedBlockPluginPresent();
            if (!externalFluidloggedBlock) {
                for (AbstractInsnNode instruction = replaceable.instructions.getFirst();
                        instruction != null; instruction = instruction.getNext()) {
                    if (!(instruction instanceof MethodInsnNode)) {
                        continue;
                    }
                    MethodInsnNode call = (MethodInsnNode) instruction;
                    if (("getMaterial".equals(call.name) || "func_185904_a".equals(call.name))
                            && "()Lnet/minecraft/block/material/Material;".equals(call.desc)) {
                        call.setOpcode(Opcodes.INVOKESTATIC);
                        call.owner = GAMEPLAY_HOOKS;
                        call.name = "blockReplacementMaterial";
                        call.desc = "(Lnet/minecraft/block/state/IBlockState;)"
                                + "Lnet/minecraft/block/material/Material;";
                        call.itf = false;
                        replacementMaterials++;
                    }
                }
            }
            if (externalFluidloggedBlock) {
                LOGGER.info("Preserved Fluidlogged API Block replacement hook");
            } else {
                require(replacementMaterials == 1,
                        "Expected one block replacement material, patched " + replacementMaterials);
            }
            MethodNode getStateId = findMethod(node, "getStateId", "func_176210_f",
                    "(Lnet/minecraft/block/state/IBlockState;)I");
            int stateIds = 0;
            for (AbstractInsnNode instruction = getStateId.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    getStateId.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "encodeUniversalWaterloggedStateId",
                                    "(ILnet/minecraft/block/state/IBlockState;)I", false)));
                    stateIds++;
                }
            }
            require(stateIds == 1, "Expected one Block state-id return, patched " + stateIds);
            MethodNode getStateById = findMethod(node, "getStateById", "func_176220_d",
                    "(I)Lnet/minecraft/block/state/IBlockState;");
            int decodedStateIds = 0;
            for (AbstractInsnNode instruction = getStateById.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.ARETURN) {
                    getStateById.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ILOAD, 0),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "decodeUniversalWaterloggedStateId",
                                    "(Lnet/minecraft/block/state/IBlockState;I)"
                                            + "Lnet/minecraft/block/state/IBlockState;", false)));
                    decodedStateIds++;
                }
            }
            require(decodedStateIds == 1,
                    "Expected one Block state-id decode return, patched " + decodedStateIds);
            LabelNode vanillaStateId = new LabelNode();
            getStateById.instructions.insert(list(
                    new InsnNode(Opcodes.ACONST_NULL),
                    new VarInsnNode(Opcodes.ILOAD, 0),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "decodeUniversalWaterloggedStateId",
                            "(Lnet/minecraft/block/state/IBlockState;I)"
                                    + "Lnet/minecraft/block/state/IBlockState;", false),
                    new InsnNode(Opcodes.DUP),
                    new JumpInsnNode(Opcodes.IFNULL, vanillaStateId),
                    new InsnNode(Opcodes.ARETURN),
                    vanillaStateId,
                    new FrameNode(Opcodes.F_SAME1, 0, null, 1,
                            new Object[] {"net/minecraft/block/state/IBlockState"}),
                    new InsnNode(Opcodes.POP)));
            MethodNode renderLayer = findMethod(node, "canRenderInLayer", "canRenderInLayer",
                    "(Lnet/minecraft/block/state/IBlockState;"
                            + "Lnet/minecraft/util/BlockRenderLayer;)Z");
            int renderLayers = 0;
            for (AbstractInsnNode instruction = renderLayer.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    renderLayer.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_HOOKS,
                                    "canRenderWaterloggedLayer",
                                    "(ZLnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/util/BlockRenderLayer;)Z", false)));
                    renderLayers++;
                }
            }
            require(renderLayers >= 1,
                    "Expected at least one Block render-layer return, patched " + renderLayers);
            MethodNode removedByPlayer = findMethod(node, "removedByPlayer", "removedByPlayer",
                    "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/entity/player/EntityPlayer;Z)Z");
            int removals = 0;
            int harvests = 0;
            for (AbstractInsnNode instruction = removedByPlayer.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (node.name.equals(call.owner)
                        && ("onBlockHarvested".equals(call.name)
                                || "func_176208_a".equals(call.name))
                        && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                .concat("Lnet/minecraft/block/state/IBlockState;"
                                        + "Lnet/minecraft/entity/player/EntityPlayer;)V")
                                .equals(call.desc)) {
                    LabelNode originalRemoval = new LabelNode();
                    removedByPlayer.instructions.insert(call, list(
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 3),
                            new MethodInsnNode(Opcodes.INVOKESTATIC,
                                    "com/canoestudio/retrofuturemccore/api/fluid/WaterloggedBlockApi",
                                    "isWaterlogged", "(Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;)Z", false),
                            new JumpInsnNode(Opcodes.IFEQ, originalRemoval),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 3),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "removeWaterloggedBlockByPlayer",
                                    "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                            + "Lnet/minecraft/block/state/IBlockState;)Z", false),
                            new InsnNode(Opcodes.IRETURN),
                            originalRemoval,
                            new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
                    harvests++;
                }
                if ("net/minecraft/world/World".equals(call.owner)
                        && ("setBlockState".equals(call.name) || "func_180501_a".equals(call.name))
                        && "(Lnet/minecraft/util/math/BlockPos;"
                                .concat("Lnet/minecraft/block/state/IBlockState;I)Z")
                                .equals(call.desc)) {
                    removals++;
                }
            }
            require(harvests == 1,
                    "Expected one Block harvest callback, patched " + harvests);
            if (!externalFluidloggedBlock) {
                require(removals == 1,
                        "Expected one Block removal state change, patched " + removals);
            }
            MethodNode exploded = findMethod(node, "onBlockExploded", "onBlockExploded",
                    "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/world/Explosion;)V");
            int explosions = 0;
            for (AbstractInsnNode instruction = exploded.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("net/minecraft/world/World".equals(call.owner)
                        && ("setBlockToAir".equals(call.name) || "func_175698_g".equals(call.name))
                        && "(Lnet/minecraft/util/math/BlockPos;)Z".equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = GAMEPLAY_HOOKS;
                    call.name = "setBlockToAirAfterExplosion";
                    call.desc = "(Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/util/math/BlockPos;)Z";
                    call.itf = false;
                    explosions++;
                }
            }
            require(explosions == 1,
                    "Expected one Block explosion state change, patched " + explosions);
            MethodNode method = findMethod(node, "getPlayerRelativeBlockHardness", "func_180647_a",
                    "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;"
                            + "Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F");
            int patched = 0;
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                 instruction = instruction.getNext()) {
                if (instruction.getOpcode() != Opcodes.FRETURN) {
                    continue;
                }
                method.instructions.insertBefore(instruction, list(
                        new VarInsnNode(Opcodes.ALOAD, 1),
                        new VarInsnNode(Opcodes.ALOAD, 2),
                        new VarInsnNode(Opcodes.ALOAD, 3),
                        new VarInsnNode(Opcodes.ALOAD, 4),
                        new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                "adjustInfestedBlockBreakProgress",
                                "(FLnet/minecraft/block/state/IBlockState;"
                                        + "Lnet/minecraft/entity/player/EntityPlayer;"
                                        + "Lnet/minecraft/world/World;"
                                        + "Lnet/minecraft/util/math/BlockPos;)F",
                                false)));
                patched++;
            }
            require(patched == 1, "Expected one Block break-progress return, patched " + patched);
            LOGGER.info("Patched universal waterlogged state ids, rendering, removal, and break progress");
            return write(node);
        }

        private static byte[] transformItemShears(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode method = findMethod(node, "onBlockStartBreak", "onBlockStartBreak",
                    "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/entity/player/EntityPlayer;)Z");
            int patched = 0;
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("net/minecraft/world/World".equals(call.owner)
                        && ("setBlockState".equals(call.name) || "func_180501_a".equals(call.name))
                        && "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z"
                                .equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = GAMEPLAY_HOOKS;
                    call.name = "setBlockStateAfterShearing";
                    call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/block/state/IBlockState;I)Z";
                    call.itf = false;
                    patched++;
                }
            }
            require(patched == 1, "Expected one shears removal hook, patched " + patched);
            return write(node);
        }

    private static byte[] transformItemBlock(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode method = findMethod(node, "onItemUse", "func_180614_a",
                    "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;"
                            + "Lnet/minecraft/util/EnumFacing;FFF)Lnet/minecraft/util/EnumActionResult;");
            String placementDescriptor = "(Lnet/minecraft/world/World;"
                    + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;"
                    + "FFFILnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/util/EnumHand;)"
                    + "Lnet/minecraft/block/state/IBlockState;";
            int patched = 0;
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                 instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!"net/minecraft/block/Block".equals(call.owner)
                        || !("getStateForPlacement".equals(call.name)
                        || "func_180642_a".equals(call.name))
                        || !placementDescriptor.equals(call.desc)) {
                    continue;
                }
                method.instructions.insert(instruction, list(
                        new VarInsnNode(Opcodes.ALOAD, 2),
                        new VarInsnNode(Opcodes.ALOAD, 3),
                        new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                "waterlogPlacedBlockState",
                                "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;"
                                        + "Lnet/minecraft/util/math/BlockPos;)"
                                        + "Lnet/minecraft/block/state/IBlockState;", false)));
                patched++;
            }
            require(patched == 1, "Expected one ItemBlock placement-state hook, patched " + patched);

            MethodNode placement = findMethod(node, "placeBlockAt", "placeBlockAt",
                    "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/EntityPlayer;"
                            + "Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/util/EnumFacing;FFF"
                            + "Lnet/minecraft/block/state/IBlockState;)Z");
            int stateLocal = placement.maxLocals++;
            int flagsLocal = placement.maxLocals++;
            int stateTagHooks = 0;
            for (AbstractInsnNode instruction = placement.instructions.getFirst(); instruction != null;
                 instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!"net/minecraft/world/World".equals(call.owner)
                        || !("setBlockState".equals(call.name) || "func_180501_a".equals(call.name))
                        || !"(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z"
                                .equals(call.desc)) {
                    continue;
                }
                placement.instructions.insertBefore(call, list(
                        new VarInsnNode(Opcodes.ISTORE, flagsLocal),
                        new VarInsnNode(Opcodes.ASTORE, stateLocal),
                        new VarInsnNode(Opcodes.ALOAD, 1),
                        new VarInsnNode(Opcodes.ALOAD, stateLocal),
                        new MethodInsnNode(Opcodes.INVOKESTATIC,
                                "com/canoestudio/retrofuturemccore/internal/item/RetroItemBlockStateTag",
                                "applyItemStateTag",
                                "(Lnet/minecraft/item/ItemStack;"
                                        + "Lnet/minecraft/block/state/IBlockState;)"
                                        + "Lnet/minecraft/block/state/IBlockState;",
                                false),
                        new VarInsnNode(Opcodes.ILOAD, flagsLocal)));
                stateTagHooks++;
            }
            require(stateTagHooks == 1,
                    "Expected one ItemBlock state-tag placement hook, patched " + stateTagHooks);
            LOGGER.info("Patched ItemBlock waterlogging and item-state placement hooks");
            return write(node);
        }

    private static byte[] transformItemShears(byte[] basicClass) {
        ClassNode node = read(basicClass);
        MethodNode method = findMethod(node, "onBlockStartBreak", "onBlockStartBreak",
                "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/entity/player/EntityPlayer;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode) instruction;
            if ("net/minecraft/world/World".equals(call.owner)
                    && ("setBlockState".equals(call.name) || "func_180501_a".equals(call.name))
                    && "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z"
                            .equals(call.desc)) {
                call.setOpcode(Opcodes.INVOKESTATIC);
                call.owner = GAMEPLAY_HOOKS;
                call.name = "setBlockStateAfterShearing";
                call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;I)Z";
                call.itf = false;
                patched++;
            }
        }
        require(patched == 1, "Expected one shears removal hook, patched " + patched);
        return write(node);
    }

    private static byte[] transformBlockStateContainer(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode constructor = findMethod(node, "<init>", "<init>",
                    "(Lnet/minecraft/block/Block;[Lnet/minecraft/block/properties/IProperty;"
                            + "Lcom/google/common/collect/ImmutableMap;)V");
            constructor.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "appendUniversalWaterloggedProperty",
                            "(Lnet/minecraft/block/Block;"
                                    + "[Lnet/minecraft/block/properties/IProperty;)"
                                    + "[Lnet/minecraft/block/properties/IProperty;", false),
                    new VarInsnNode(Opcodes.ASTORE, 2)));
            LOGGER.info("Patched compatible block state containers for universal waterlogging");
            return write(node);
        }

    private static byte[] transformStateMapperBase(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode method = findMethod(node, "getPropertyString", "func_178131_a",
                    "(Ljava/util/Map;)Ljava/lang/String;");
            method.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "withoutUniversalWaterloggedProperty",
                            "(Ljava/util/Map;)Ljava/util/Map;", false),
                    new VarInsnNode(Opcodes.ASTORE, 1)));
            LOGGER.info("Patched model-state lookup for universal waterlogging");
            return write(node);
        }

    private static byte[] transformDynamicLiquid(byte[] basicClass) {
        if (RetroFluidCompat.isFluidloggedBlockPluginPresent()) {
                LOGGER.info("Preserved Fluidlogged API BlockDynamicLiquid flow hook");
                return basicClass;
            }
            ClassNode node = read(basicClass);
            MethodNode method = findMethod(node, "isBlocked", "func_176372_g",
                    "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/block/state/IBlockState;)Z");
            int patched = 0;
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (instruction.getOpcode() != Opcodes.IRETURN) {
                    continue;
                }
                method.instructions.insertBefore(instruction, list(
                        new VarInsnNode(Opcodes.ALOAD, 0),
                        new VarInsnNode(Opcodes.ALOAD, 3),
                        new VarInsnNode(Opcodes.ALOAD, 1),
                        new VarInsnNode(Opcodes.ALOAD, 2),
                        new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                "blocksFlowingWater",
                                "(Lnet/minecraft/block/Block;"
                                        + "Lnet/minecraft/block/state/IBlockState;"
                                        + "Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z",
                                false),
                        new InsnNode(Opcodes.IOR)));
                patched++;
            }
            require(patched > 0, "Missing BlockDynamicLiquid isBlocked returns");
            int levelReads = 0;
            for (MethodNode candidate : node.methods) {
                for (AbstractInsnNode instruction = candidate.instructions.getFirst(); instruction != null;) {
                    AbstractInsnNode next = instruction.getNext();
                    if (instruction instanceof MethodInsnNode) {
                        MethodInsnNode call = (MethodInsnNode) instruction;
                        if (("getValue".equals(call.name) || "func_177229_b".equals(call.name))
                                && "(Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;"
                                        .equals(call.desc)) {
                            candidate.instructions.set(instruction, new MethodInsnNode(
                                    Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS, "getLiquidLevelValue",
                                    "(Lnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/block/properties/IProperty;)"
                                            + "Ljava/lang/Comparable;",
                                    false));
                            levelReads++;
                        }
                    }
                    instruction = next;
                }
            }
            require(levelReads > 0, "Missing BlockDynamicLiquid fluid-level reads");
            MethodNode adjacent = findMethod(node, "checkAdjacentBlock", "func_176371_a",
                    "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;I)I");
            int adjacentDepthReads = 0;
            for (AbstractInsnNode instruction = adjacent.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (("getDepth".equals(call.name) || "func_189542_i".equals(call.name))
                        && "(Lnet/minecraft/block/state/IBlockState;)I".equals(call.desc)) {
                    adjacent.instructions.insert(call, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "waterloggedLiquidDepth",
                                    "(ILnet/minecraft/block/Block;"
                                            + "Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;)I", false)));
                    adjacentDepthReads++;
                }
            }
            require(adjacentDepthReads == 1,
                    "Expected one adjacent liquid-depth sample, found " + adjacentDepthReads);
            String adjacentDescriptor = "(Lnet/minecraft/world/World;"
                    + "Lnet/minecraft/util/math/BlockPos;ILnet/minecraft/util/math/BlockPos;)I";
            MethodNode shapedAdjacent = new MethodNode(Opcodes.ACC_PUBLIC,
                    "retro$checkWaterloggedAdjacent", adjacentDescriptor, null, null);
            LabelNode open = new LabelNode();
            shapedAdjacent.instructions.add(list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 4),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "isWaterloggedFlowOccluded",
                            "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                                    + "Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/util/math/BlockPos;)Z", false),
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
            MethodNode tick = findMethod(node, "updateTick", "func_180650_b",
                    "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
            int neighborReads = 0;
            int aboveReads = 0;
            for (AbstractInsnNode instruction = tick.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (call.name.equals(adjacent.name) && call.desc.equals(adjacent.desc)) {
                    tick.instructions.insertBefore(call, new VarInsnNode(Opcodes.ALOAD, 2));
                    call.name = shapedAdjacent.name;
                    call.desc = adjacentDescriptor;
                    neighborReads++;
                } else if (("getDepth".equals(call.name) || "func_189542_i".equals(call.name))
                        && "(Lnet/minecraft/block/state/IBlockState;)I".equals(call.desc)) {
                    tick.instructions.insert(call, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "waterloggedDepthAbove",
                                    "(ILnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;)I", false)));
                    aboveReads++;
                }
            }
            require(neighborReads == 1 && aboveReads == 1,
                    "Expected liquid neighbor and above samples, found "
                            + neighborReads + "/" + aboveReads);
            LOGGER.info("Patched flowing-water interaction with waterloggable blocks at {} returns",
                    patched);
            LOGGER.info("Patched {} BlockDynamicLiquid fluid-level reads for universal waterlogging",
                    levelReads);
            return write(node);
        }

    private static byte[] transformLiquid(byte[] basicClass) {
            ClassNode node = read(basicClass);
            // Optional Nether-material hook retained for later RetroFuture integration.
            // MethodNode mixing = findMethod(node, "checkForMixing", "func_176365_e",
            //         "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
            //                 + "Lnet/minecraft/block/state/IBlockState;)Z");
            // LabelNode legacyMixing = new LabelNode();
            // mixing.instructions.insert(list(
            //         new VarInsnNode(Opcodes.ALOAD, 1),
            //         new VarInsnNode(Opcodes.ALOAD, 2),
            //         new VarInsnNode(Opcodes.ALOAD, 3),
            //         new MethodInsnNode(Opcodes.INVOKESTATIC,
            //                 "com/canoestudio/retrofuturemccore/internal/fluid/RetroNetherMaterials",
            //                 "basalt",
            //                 "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
            //                         + "Lnet/minecraft/block/state/IBlockState;)Z", false),
            //         new JumpInsnNode(Opcodes.IFEQ, legacyMixing),
            //         new InsnNode(Opcodes.ICONST_1),
            //         new InsnNode(Opcodes.IRETURN),
            //         legacyMixing,
            //         new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            MethodNode method = findMethod(node, "getDepth", "func_189542_i",
                    "(Lnet/minecraft/block/state/IBlockState;)I");
            LabelNode vanilla = new LabelNode();
            method.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "isWaterloggedStateForLiquid",
                            "(Lnet/minecraft/block/state/IBlockState;)Z", false),
                    new JumpInsnNode(Opcodes.IFEQ, vanilla),
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "waterloggedLiquidDepth", "(Lnet/minecraft/block/Block;)I", false),
                    new InsnNode(Opcodes.IRETURN),
                    vanilla,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            MethodNode side = findMethodOptional(node, "shouldSideBeRendered", "func_176225_a",
                    "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;"
                            + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z");
            if (side != null) {
                for (AbstractInsnNode instruction = side.instructions.getFirst();
                        instruction != null; instruction = instruction.getNext()) {
                    if (instruction.getOpcode() == Opcodes.IRETURN) {
                        side.instructions.insertBefore(instruction, list(
                                new VarInsnNode(Opcodes.ALOAD, 1),
                                new VarInsnNode(Opcodes.ALOAD, 2),
                                new VarInsnNode(Opcodes.ALOAD, 3),
                                new VarInsnNode(Opcodes.ALOAD, 4),
                                new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_HOOKS,
                                        "fluidSideVisible",
                                        "(ZLnet/minecraft/block/state/IBlockState;"
                                                + "Lnet/minecraft/world/IBlockAccess;"
                                                + "Lnet/minecraft/util/math/BlockPos;"
                                                + "Lnet/minecraft/util/EnumFacing;)Z", false)));
                    }
                }
            }
            LOGGER.info("Patched liquid depth and internal fluidlogged faces");
            return write(node);
        }

    private static byte[] transformForgeBlockFluidBase(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode displace = findMethod(node, "canDisplace", "canDisplace",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
            LabelNode regularDisplace = new LabelNode();
            displace.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS, "protectContainedHost",
                            "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z", false),
                    new JumpInsnNode(Opcodes.IFEQ, regularDisplace),
                    new InsnNode(Opcodes.ICONST_0),
                    new InsnNode(Opcodes.IRETURN),
                    regularDisplace,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            MethodNode effective = findMethod(node, "getEffectiveQuanta", "getEffectiveQuanta",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I");
            LabelNode normal = new LabelNode();
            effective.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "isContainedFluidSource",
                            "(Lnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;"
                                    + "Lnet/minecraft/util/math/BlockPos;)Z", false),
                    new JumpInsnNode(Opcodes.IFEQ, normal),
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new FieldInsnNode(Opcodes.GETFIELD, node.name, "quantaPerBlock", "I"),
                    new InsnNode(Opcodes.IRETURN),
                    normal,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            MethodNode vertical = findMethod(node, "hasVerticalFlow", "hasVerticalFlow",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
            int verticalReturns = 0;
            for (AbstractInsnNode instruction = vertical.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    vertical.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new FieldInsnNode(Opcodes.GETFIELD, node.name, "densityDir", "I"),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "hasContainedFluidAlongDensity",
                                    "(Lnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;I)Z", false),
                            new InsnNode(Opcodes.IOR)));
                    verticalReturns++;
                }
            }
            require(verticalReturns == 1,
                    "Expected one Forge vertical-fluid return, found " + verticalReturns);
            LOGGER.info("Patched Forge fluid quanta and vertical source lookup for fluidlogged blocks");
            return write(node);
        }

    private static byte[] transformForgeBlockFluidClassic(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode quanta = findMethod(node, "getQuantaValue", "getQuantaValue",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I");
            for (AbstractInsnNode instruction = quanta.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    quanta.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new FieldInsnNode(Opcodes.GETFIELD, node.name, "quantaPerBlock", "I"),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS, "containedFluidQuanta",
                                    "(ILnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;I)I", false)));
                }
            }
            MethodNode source = findMethod(node, "isSourceBlock", "isSourceBlock",
                    "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
            LabelNode normal = new LabelNode();
            source.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "isContainedFluidSource",
                            "(Lnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;"
                                    + "Lnet/minecraft/util/math/BlockPos;)Z", false),
                    new JumpInsnNode(Opcodes.IFEQ, normal),
                    new InsnNode(Opcodes.ICONST_1),
                    new InsnNode(Opcodes.IRETURN),
                    normal,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            LOGGER.info("Patched Forge classic-fluid source lookup for fluidlogged blocks");
            return write(node);
        }

    private static byte[] transformFluidloggedFluidState(byte[] basicClass) {
            ClassNode node = read(basicClass);
            String owner = "git/jbredwards/fluidlogged_api/api/util/FluidState";
            MethodNode ofState = findMethod(node, "of", "of",
                    "(Lnet/minecraft/block/state/IBlockState;)L" + owner + ";");
            ofState.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                            "fluidloggedApiFluidState",
                            "(Lnet/minecraft/block/state/IBlockState;)"
                                    + "Lnet/minecraft/block/state/IBlockState;", false),
                    new VarInsnNode(Opcodes.ASTORE, 0)));
            MethodNode predicate = findMethod(node, "lambda$buildFluidLevelLookup$0",
                    "lambda$buildFluidLevelLookup$0",
                    "(Lnet/minecraft/block/state/IBlockState;)Z");
            int patched = 0;
            for (AbstractInsnNode instruction = predicate.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (call.getOpcode() != Opcodes.INVOKEVIRTUAL || !owner.equals(call.owner)
                        || !"getLevel".equals(call.name) || !"()I".equals(call.desc)) {
                    continue;
                }
                LabelNode nonEmpty = new LabelNode();
                predicate.instructions.insertBefore(call, list(
                        new InsnNode(Opcodes.DUP),
                        new MethodInsnNode(Opcodes.INVOKEVIRTUAL, owner, "isEmpty", "()Z", false),
                        new JumpInsnNode(Opcodes.IFEQ, nonEmpty),
                        new InsnNode(Opcodes.POP),
                        new InsnNode(Opcodes.ICONST_0),
                        new InsnNode(Opcodes.IRETURN),
                        nonEmpty,
                        new FrameNode(Opcodes.F_SAME1, 0, null, 1, new Object[] {owner})));
                patched++;
            }
            require(patched == 1,
                    "Expected one Fluidlogged API fluid-level predicate call, patched " + patched);
            LOGGER.info("Patched Fluidlogged API mixed-state fluid lookup");
            return write(node);
        }

    private static byte[] transformFarmland(byte[] basicClass) {
        ClassNode node = read(basicClass);
        MethodNode added = findMethod(node, "onBlockAdded", "func_176213_c",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                        + "Lnet/minecraft/block/state/IBlockState;)V");
        int solidChecks = 0;
        for (MethodNode method : new MethodNode[] {added,
                findMethod(node, "neighborChanged", "func_189540_a",
                        "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;"
                                + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/Block;"
                                + "Lnet/minecraft/util/math/BlockPos;)V")}) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (call.getOpcode() != Opcodes.INVOKEVIRTUAL
                        || !"net/minecraft/block/material/Material".equals(call.owner)
                        || !("isSolid".equals(call.name) || "func_76220_a".equals(call.name))
                        || !"()Z".equals(call.desc)) {
                    continue;
                }
                InsnList arguments = new InsnList();
                arguments.add(new VarInsnNode(Opcodes.ALOAD, method == added ? 1 : 2));
                arguments.add(new VarInsnNode(Opcodes.ALOAD, method == added ? 2 : 3));
                method.instructions.insertBefore(call, arguments);
                method.instructions.set(call, new MethodInsnNode(Opcodes.INVOKESTATIC,
                        GAMEPLAY_HOOKS, "farmlandShouldTurnToDirt",
                        "(Lnet/minecraft/block/material/Material;Lnet/minecraft/world/World;"
                                + "Lnet/minecraft/util/math/BlockPos;)Z", false));
                solidChecks++;
            }
        }
        require(solidChecks == 2, "Expected two farmland solid checks, patched " + solidChecks);
        MethodNode hasCrops = findMethod(node, "hasCrops", "func_176529_d",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        LabelNode originalCropCheck = new LabelNode();
        hasCrops.instructions.insert(list(
                new VarInsnNode(Opcodes.ALOAD, 1),
                new VarInsnNode(Opcodes.ALOAD, 2),
                new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                        "farmlandHasMaintainingBlock",
                        "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false),
                new JumpInsnNode(Opcodes.IFEQ, originalCropCheck),
                new InsnNode(Opcodes.ICONST_1),
                new InsnNode(Opcodes.IRETURN),
                originalCropCheck));
        MethodNode method = findMethod(node, "hasWater", "func_176530_e",
                "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) {
                continue;
            }
            MethodInsnNode call = (MethodInsnNode) instruction;
            boolean blockLookup = call.getOpcode() == Opcodes.INVOKEVIRTUAL
                    && "net/minecraft/world/World".equals(call.owner)
                    && ("getBlockState".equals(call.name) || "func_180495_p".equals(call.name))
                    && "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;"
                            .equals(call.desc);
            boolean fluidloggedLookup = call.getOpcode() == Opcodes.INVOKESTATIC
                    && "git/jbredwards/fluidlogged_api/api/util/FluidloggedUtils".equals(call.owner)
                    && "getFluidOrReal".equals(call.name)
                    && "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)"
                            .concat("Lnet/minecraft/block/state/IBlockState;").equals(call.desc);
            boolean foamfixLookup = call.getOpcode() == Opcodes.INVOKESTATIC
                    && "pl/asie/foamfix/ghostbuster/GhostBusterSafeAccessors".equals(call.owner)
                    && "getBlockState".equals(call.name)
                    && "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)"
                            .concat("Lnet/minecraft/block/state/IBlockState;").equals(call.desc);
            if (blockLookup || fluidloggedLookup || foamfixLookup) {
                method.instructions.insertBefore(call, new InsnNode(Opcodes.DUP2));
                method.instructions.insert(call, new MethodInsnNode(Opcodes.INVOKESTATIC,
                        GAMEPLAY_HOOKS, "farmlandFluidState",
                        "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;"
                                + "Lnet/minecraft/block/state/IBlockState;)"
                                + "Lnet/minecraft/block/state/IBlockState;", false));
                patched++;
            }
        }
        require(patched == 1, "Expected one farmland fluid lookup, patched " + patched);
        LOGGER.info("Patched farmland maintenance and fluid lookup");
        return writeWithFrames(node);
    }

    private static byte[] transformWorldServer(byte[] basicClass) {
        ClassNode node = read(basicClass);
        int waterloggedTicks = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("net/minecraft/block/Block".equals(call.owner)
                        && ("updateTick".equals(call.name) || "func_180650_b".equals(call.name))
                        && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                .concat("Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V")
                                .equals(call.desc)) {
                    call.setOpcode(Opcodes.INVOKESTATIC);
                    call.owner = GAMEPLAY_HOOKS;
                    call.name = "updateBlockTickWithWaterlogging";
                    call.desc = "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V";
                    call.itf = false;
                    waterloggedTicks++;
                }
            }
        }
        require(waterloggedTicks == 2,
                "Expected two WorldServer waterlogged tick calls, patched " + waterloggedTicks);
        return write(node);
    }

        private static byte[] transformWorld(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode mayPlace = findMethod(node, "mayPlace", "func_190527_a",
                    "(Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos;Z"
                            + "Lnet/minecraft/util/EnumFacing;Lnet/minecraft/entity/Entity;)Z");
            int replacementChecks = 0;
            for (AbstractInsnNode instruction = mayPlace.instructions.getFirst(); instruction != null;
                    instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.IRETURN) {
                    mayPlace.instructions.insertBefore(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "canReplaceFluidloggedBlock",
                                    "(ZLnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z",
                                    false)));
                    replacementChecks++;
                }
            }
            require(replacementChecks > 0, "Expected World block replacement checks");
            MethodNode materialAcceleration = findMethod(node, "handleMaterialAcceleration", "func_72918_a",
                    "(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;"
                            + "Lnet/minecraft/entity/Entity;)Z");
            boolean externalFluidloggedLight = RetroFluidCompat.isFluidloggedAvailable();
            int insideMaterialPatched = 0;
            int accelerationPatched = 0;
            if (!externalFluidloggedLight) {
                for (AbstractInsnNode instruction = materialAcceleration.instructions.getFirst();
                        instruction != null;) {
                    AbstractInsnNode next = instruction.getNext();
                    if (instruction instanceof MethodInsnNode) {
                        MethodInsnNode call = (MethodInsnNode) instruction;
                        if ("net/minecraft/block/Block".equals(call.owner)
                                && "isEntityInsideMaterial".equals(call.name)
                                && ("(Lnet/minecraft/world/IBlockAccess;"
                                        + "Lnet/minecraft/util/math/BlockPos;"
                                        + "Lnet/minecraft/block/state/IBlockState;"
                                        + "Lnet/minecraft/entity/Entity;D"
                                        + "Lnet/minecraft/block/material/Material;Z)"
                                        + "Ljava/lang/Boolean;").equals(call.desc)) {
                            materialAcceleration.instructions.insert(instruction, list(
                                    new VarInsnNode(Opcodes.ALOAD, 16),
                                    new VarInsnNode(Opcodes.ALOAD, 0),
                                    new VarInsnNode(Opcodes.ALOAD, 12),
                                    new VarInsnNode(Opcodes.ALOAD, 2),
                                    new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                            "isEntityInsideWaterloggedMaterial",
                                            "(Ljava/lang/Boolean;"
                                                    + "Lnet/minecraft/block/state/IBlockState;"
                                                    + "Lnet/minecraft/world/World;"
                                                    + "Lnet/minecraft/util/math/BlockPos;"
                                                    + "Lnet/minecraft/block/material/Material;)"
                                                    + "Ljava/lang/Boolean;", false)));
                            insideMaterialPatched++;
                        } else if ("net/minecraft/block/Block".equals(call.owner)
                                && ("modifyAcceleration".equals(call.name)
                                        || "func_176197_a".equals(call.name))
                                && ("(Lnet/minecraft/world/World;"
                                        + "Lnet/minecraft/util/math/BlockPos;"
                                        + "Lnet/minecraft/entity/Entity;"
                                        + "Lnet/minecraft/util/math/Vec3d;)"
                                        + "Lnet/minecraft/util/math/Vec3d;").equals(call.desc)) {
                            materialAcceleration.instructions.insertBefore(instruction,
                                    new VarInsnNode(Opcodes.ALOAD, 2));
                            call.setOpcode(Opcodes.INVOKESTATIC);
                            call.owner = GAMEPLAY_HOOKS;
                            call.name = "modifyWaterloggedAcceleration";
                            call.desc = "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;"
                                    + "Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;"
                                    + "Lnet/minecraft/block/material/Material;)"
                                    + "Lnet/minecraft/util/math/Vec3d;";
                            call.itf = false;
                            accelerationPatched++;
                        }
                    }
                    instruction = next;
                }
            }
            if (externalFluidloggedLight) {
                LOGGER.info("Preserved Fluidlogged API material-collision hooks");
            } else {
                require(insideMaterialPatched == 1,
                        "Expected one World material-inside hook, patched " + insideMaterialPatched);
                require(accelerationPatched == 2,
                        "Expected two World material-acceleration hooks, patched " + accelerationPatched);
            }
            MethodNode materialInBox = findMethod(node, "isMaterialInBB", "func_72875_a",
                    "(Lnet/minecraft/util/math/AxisAlignedBB;"
                            + "Lnet/minecraft/block/material/Material;)Z");
            int materialInBoxPatched = 0;
            if (!externalFluidloggedLight) {
                for (AbstractInsnNode instruction = materialInBox.instructions.getFirst();
                        instruction != null; instruction = instruction.getNext()) {
                    if (!(instruction instanceof MethodInsnNode)) {
                        continue;
                    }
                    MethodInsnNode call = (MethodInsnNode) instruction;
                    if (!"net/minecraft/block/Block".equals(call.owner)
                            || !"isAABBInsideMaterial".equals(call.name)
                            || !("(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/util/math/AxisAlignedBB;"
                                    + "Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;")
                                    .equals(call.desc)) {
                        continue;
                    }
                    materialInBox.instructions.insert(instruction, list(
                            new VarInsnNode(Opcodes.ALOAD, 13),
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 9),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "isAABBInsideFluidloggedMaterial",
                                    "(Ljava/lang/Boolean;Lnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;"
                                            + "Lnet/minecraft/block/material/Material;)"
                                            + "Ljava/lang/Boolean;", false)));
                    materialInBoxPatched++;
                }
            }
            if (!externalFluidloggedLight) {
                require(materialInBoxPatched == 1,
                        "Expected one World material-box hook, patched " + materialInBoxPatched);
            }
            MethodNode neighborChanged = findMethod(node, "neighborChanged", "func_190524_a",
                    "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/Block;"
                            + "Lnet/minecraft/util/math/BlockPos;)V");
            int waterloggedNeighborChanges = 0;
            for (AbstractInsnNode instruction = neighborChanged.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (("neighborChanged".equals(call.name) || "func_189546_a".equals(call.name))
                        && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                .concat("Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos;)V")
                                .equals(call.desc)) {
                    neighborChanged.instructions.insert(call, list(
                            new VarInsnNode(Opcodes.ALOAD, 0),
                            new VarInsnNode(Opcodes.ALOAD, 1),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, GAMEPLAY_HOOKS,
                                    "handleUniversalWaterloggedNeighborChanged",
                                    "(Lnet/minecraft/world/World;"
                                            + "Lnet/minecraft/util/math/BlockPos;)V", false)));
                    waterloggedNeighborChanges++;
                }
            }
            require(waterloggedNeighborChanges == 1,
                    "Expected one World waterlogged-neighbor hook, patched "
                            + waterloggedNeighborChanges);
            return write(node);
        }

    private static byte[] transformBlockRendererDispatcher(byte[] basicClass) {
            ClassNode node = read(basicClass);
            MethodNode render = findMethod(node, "renderBlock", "func_175018_a",
                    "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;"
                            + "Lnet/minecraft/world/IBlockAccess;"
                            + "Lnet/minecraft/client/renderer/BufferBuilder;)Z");
            LabelNode normal = new LabelNode();
            render.instructions.insert(list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 3),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_HOOKS,
                            "isWaterloggedSpecialRender", "(Lnet/minecraft/block/state/IBlockState;"
                                    + "Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z",
                            false),
                    new JumpInsnNode(Opcodes.IFEQ, normal),
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new VarInsnNode(Opcodes.ALOAD, 3),
                    new VarInsnNode(Opcodes.ALOAD, 4),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_HOOKS,
                            "renderWaterloggedSpecial",
                            "(Lnet/minecraft/client/renderer/BlockRendererDispatcher;"
                                    + "Lnet/minecraft/block/state/IBlockState;"
                                    + "Lnet/minecraft/util/math/BlockPos;"
                                    + "Lnet/minecraft/world/IBlockAccess;"
                                    + "Lnet/minecraft/client/renderer/BufferBuilder;)Z", false),
                    new InsnNode(Opcodes.IRETURN),
                    normal,
                    new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
            int extended = 0;
            for (AbstractInsnNode instruction = render.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if ("getExtendedState".equals(call.name)
                        && "(Lnet/minecraft/block/state/IBlockState;"
                                .concat("Lnet/minecraft/world/IBlockAccess;"
                                        + "Lnet/minecraft/util/math/BlockPos;)"
                                        + "Lnet/minecraft/block/state/IBlockState;").equals(call.desc)) {
                    render.instructions.insert(call, list(
                            new VarInsnNode(Opcodes.ALOAD, 3),
                            new VarInsnNode(Opcodes.ALOAD, 2),
                            new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_HOOKS,
                                    "extendedWaterloggedRenderState",
                                    "(Lnet/minecraft/block/state/IBlockState;"
                                            + "Lnet/minecraft/world/IBlockAccess;"
                                            + "Lnet/minecraft/util/math/BlockPos;)"
                                            + "Lnet/minecraft/block/state/IBlockState;", false)));
                    extended++;
                }
            }
            require(extended == 1, "Expected one dispatcher extended-state call, found " + extended);
            return write(node);
        }

    private static ClassNode read(byte[] bytes) {
        ClassNode node = new ClassNode(Opcodes.ASM5);
        new ClassReader(bytes).accept(node, 0);
        return node;
    }

    private static byte[] write(ClassNode node) {
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static byte[] writeWithFrames(ClassNode node) {
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static MethodNode findMethod(ClassNode node, String mcpName, String srgName,
            String desc) {
        MethodNode method = findMethodOptional(node, mcpName, srgName, desc);
        if (method != null) {
            return method;
        }
        throw new IllegalStateException("Missing method " + node.name + "." + mcpName + desc);
    }

    private static MethodNode findMethodOptional(ClassNode node, String mcpName, String srgName,
            String desc) {
        for (MethodNode method : node.methods) {
            if (desc.equals(method.desc)
                    && (mcpName.equals(method.name) || srgName.equals(method.name))) {
                return method;
            }
        }
        return null;
    }

    private static void replace(MethodNode method, InsnList instructions) {
        method.instructions.clear();
        method.tryCatchBlocks.clear();
        method.localVariables = null;
        method.instructions.add(instructions);
    }

    private static InsnList list(AbstractInsnNode... nodes) {
        InsnList list = new InsnList();
        for (AbstractInsnNode node : nodes) {
            list.add(node);
        }
        return list;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }
}
