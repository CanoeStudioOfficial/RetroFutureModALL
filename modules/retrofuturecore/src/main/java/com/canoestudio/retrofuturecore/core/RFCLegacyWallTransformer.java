package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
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

public final class RFCLegacyWallTransformer implements IClassTransformer {
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/common/block/RFCLegacyWall";
    private static final String MODEL_HOOK =
            "com/canoestudio/retrofuturecore/client/model/RFCLegacyWallModels";
    private static final String STATE = "Lnet/minecraft/block/state/IBlockState;";
    private static final String WORLD = "Lnet/minecraft/world/World;";
    private static final String POS = "Lnet/minecraft/util/math/BlockPos;";

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null) return null;
        String target = transformedName == null ? name : transformedName;
        boolean wall = "net.minecraft.block.BlockWall".equals(target);
        boolean pane = "net.minecraft.block.BlockPane".equals(target);
        boolean dispatcher = "net.minecraft.client.renderer.BlockRendererDispatcher"
                .equals(target);
        boolean renderGlobal = "net.minecraft.client.renderer.RenderGlobal"
                .equals(target);
        if (!wall && !pane && !dispatcher && !renderGlobal) return bytes;
        ClassNode node = new ClassNode(Opcodes.ASM5);
        ClassReader reader = new ClassReader(bytes);
        reader.accept(node, 0);
        if (dispatcher) {
            patchRenderer(node);
        } else if (renderGlobal) {
            patchRenderUpdates(node);
        } else {
            patchConnections(node, wall ? "canWallConnectTo" : "canPaneConnectTo");
            if (wall) patchWallShape(node);
        }
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static void patchRenderUpdates(ClassNode node) {
        MethodNode notify = method(node, "notifyBlockUpdate", "func_184376_a",
                "(" + WORLD + POS + STATE + STATE + "I)V");
        notify.instructions.insert(list(new VarInsnNode(Opcodes.ALOAD, 0),
                new VarInsnNode(Opcodes.ALOAD, 1),
                new VarInsnNode(Opcodes.ALOAD, 2),
                new MethodInsnNode(Opcodes.INVOKESTATIC, MODEL_HOOK,
                        "refreshStackedWalls",
                        "(Lnet/minecraft/client/renderer/RenderGlobal;" + WORLD
                                + POS + ")V", false)));
    }

    private static void patchConnections(ClassNode node, String methodName) {
        MethodNode method = method(node, methodName, methodName,
                "(Lnet/minecraft/world/IBlockAccess;" + POS
                        + "Lnet/minecraft/util/EnumFacing;)Z");
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.IRETURN) continue;
            method.instructions.insertBefore(instruction, list(
                    new VarInsnNode(Opcodes.ALOAD, 0),
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new VarInsnNode(Opcodes.ALOAD, 3),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, "connects",
                            "(ZLnet/minecraft/block/Block;"
                                    + "Lnet/minecraft/world/IBlockAccess;" + POS
                                    + "Lnet/minecraft/util/EnumFacing;)Z", false)));
        }
    }

    private static void patchWallShape(ClassNode node) {
        String bounds = "(" + STATE + "Lnet/minecraft/world/IBlockAccess;" + POS
                + ")Lnet/minecraft/util/math/AxisAlignedBB;";
        addBoundsHook(method(node, "getBoundingBox", "func_185496_a", bounds), false);
        addBoundsHook(method(node, "getCollisionBoundingBox", "func_180646_a", bounds),
                true);
        MethodNode boxes = method(node, "addCollisionBoxToList", "func_185477_a",
                "(" + STATE + WORLD + POS
                        + "Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;"
                        + "Lnet/minecraft/entity/Entity;Z)V");
        LabelNode original = new LabelNode();
        boxes.instructions.insert(list(
                new VarInsnNode(Opcodes.ALOAD, 1),
                new VarInsnNode(Opcodes.ALOAD, 2),
                new VarInsnNode(Opcodes.ALOAD, 3),
                new VarInsnNode(Opcodes.ALOAD, 4),
                new VarInsnNode(Opcodes.ALOAD, 5),
                new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, "addCollisionBoxes",
                        "(" + STATE + WORLD + POS
                                + "Lnet/minecraft/util/math/AxisAlignedBB;"
                                + "Ljava/util/List;)Z", false),
                new JumpInsnNode(Opcodes.IFEQ, original),
                new InsnNode(Opcodes.RETURN),
                original,
                new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
        String traceName = "getBoundingBox".equals(
                method(node, "getBoundingBox", "func_185496_a", bounds).name)
                ? "collisionRayTrace" : "func_180636_a";
        String trace = "(" + STATE + WORLD + POS
                + "Lnet/minecraft/util/math/Vec3d;"
                + "Lnet/minecraft/util/math/Vec3d;)"
                + "Lnet/minecraft/util/math/RayTraceResult;";
        MethodNode rayTrace = new MethodNode(Opcodes.ASM5, Opcodes.ACC_PUBLIC,
                traceName, trace, null, null);
        LabelNode vanilla = new LabelNode();
        rayTrace.instructions.add(list(
                new VarInsnNode(Opcodes.ALOAD, 0),
                new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, "isLegacyWall",
                        "(Lnet/minecraft/block/Block;)Z", false),
                new JumpInsnNode(Opcodes.IFEQ, vanilla),
                new VarInsnNode(Opcodes.ALOAD, 1),
                new VarInsnNode(Opcodes.ALOAD, 2),
                new VarInsnNode(Opcodes.ALOAD, 3),
                new VarInsnNode(Opcodes.ALOAD, 4),
                new VarInsnNode(Opcodes.ALOAD, 5),
                new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, "rayTrace", trace,
                        false),
                new InsnNode(Opcodes.ARETURN),
                vanilla,
                new FrameNode(Opcodes.F_SAME, 0, null, 0, null),
                new VarInsnNode(Opcodes.ALOAD, 0),
                new VarInsnNode(Opcodes.ALOAD, 1),
                new VarInsnNode(Opcodes.ALOAD, 2),
                new VarInsnNode(Opcodes.ALOAD, 3),
                new VarInsnNode(Opcodes.ALOAD, 4),
                new VarInsnNode(Opcodes.ALOAD, 5),
                new MethodInsnNode(Opcodes.INVOKESPECIAL, node.superName,
                        traceName, trace, false),
                new InsnNode(Opcodes.ARETURN)));
        node.methods.add(rayTrace);
    }

    private static void addBoundsHook(MethodNode method, boolean collision) {
        LabelNode original = new LabelNode();
        method.instructions.insert(list(
                new VarInsnNode(Opcodes.ALOAD, 0),
                new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, "isLegacyWall",
                        "(Lnet/minecraft/block/Block;)Z", false),
                new JumpInsnNode(Opcodes.IFEQ, original),
                new VarInsnNode(Opcodes.ALOAD, 1),
                new VarInsnNode(Opcodes.ALOAD, 2),
                new VarInsnNode(Opcodes.ALOAD, 3),
                new InsnNode(collision ? Opcodes.ICONST_1 : Opcodes.ICONST_0),
                new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, "bounds",
                        "(" + STATE + "Lnet/minecraft/world/IBlockAccess;" + POS
                                + "Z)Lnet/minecraft/util/math/AxisAlignedBB;", false),
                new InsnNode(Opcodes.ARETURN),
                original,
                new FrameNode(Opcodes.F_SAME, 0, null, 0, null)));
    }

    private static void patchRenderer(ClassNode node) {
        MethodNode render = method(node, "renderBlock", "func_175018_a",
                "(" + STATE + POS + "Lnet/minecraft/world/IBlockAccess;"
                        + "Lnet/minecraft/client/renderer/BufferBuilder;)Z");
        for (AbstractInsnNode instruction : render.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode) instruction;
            if (!node.name.equals(call.owner)
                    || !("getModelForState".equals(call.name)
                    || "func_184389_a".equals(call.name))
                    || !("(" + STATE
                    + ")Lnet/minecraft/client/renderer/block/model/IBakedModel;")
                    .equals(call.desc)) {
                continue;
            }
            render.instructions.insert(call, list(
                    new VarInsnNode(Opcodes.ALOAD, 1),
                    new VarInsnNode(Opcodes.ALOAD, 3),
                    new VarInsnNode(Opcodes.ALOAD, 2),
                    new MethodInsnNode(Opcodes.INVOKESTATIC, MODEL_HOOK, "select",
                            "(Lnet/minecraft/client/renderer/block/model/IBakedModel;"
                                    + STATE + "Lnet/minecraft/world/IBlockAccess;"
                                    + POS + ")"
                                    + "Lnet/minecraft/client/renderer/block/model/IBakedModel;",
                            false)));
            return;
        }
        throw new IllegalStateException("Missing world wall model selection");
    }

    private static MethodNode method(ClassNode node, String name, String srg,
                                     String descriptor) {
        for (MethodNode method : node.methods) {
            if (descriptor.equals(method.desc)
                    && (name.equals(method.name) || srg.equals(method.name))) {
                return method;
            }
        }
        throw new IllegalStateException("Missing " + node.name + "." + name
                + descriptor);
    }

    private static InsnList list(AbstractInsnNode... nodes) {
        InsnList list = new InsnList();
        for (AbstractInsnNode node : nodes) list.add(node);
        return list;
    }
}
