package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCArchaeologyTransformer
        implements IClassTransformer {
    private static final String DESERT_WELLS =
            "net/minecraft/world/gen/feature/WorldGenDesertWells";
    private static final String DESERT_PYRAMID =
            "net/minecraft/world/gen/structure/"
                    + "ComponentScatteredFeaturePieces$DesertPyramid";
    private static final String ARGUMENTS =
            "(Lnet/minecraft/world/World;Ljava/util/Random;"
                    + "Lnet/minecraft/util/math/BlockPos;)Z";
    private static final String PIECE_ARGUMENTS =
            "(Lnet/minecraft/world/World;Ljava/util/Random;"
                    + "Lnet/minecraft/world/gen/structure/"
                    + "StructureBoundingBox;)Z";
    private static final String HOOKS =
            "com/canoestudio/retrofuturecore/common/worldgen/"
                    + "RFCTrailsArchaeology";
    private static final String PLACE_PYRAMID = "rfc$placeBasePyramid";

    @Override
    public byte[] transform(String name, String transformedName,
                            byte[] bytes) {
        String target =
                transformedName == null ? name : transformedName;
        if (bytes == null
                || !"net.minecraft.world.biome.BiomeDesert".equals(target)
                && !DESERT_PYRAMID.replace('/', '.').equals(target)) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        boolean changed = DESERT_PYRAMID.equals(node.name)
                ? patchPyramid(node) : patchWells(node);
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(0);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static boolean patchPyramid(ClassNode node) {
        for (MethodNode existing : node.methods) {
            if (PLACE_PYRAMID.equals(existing.name)) {
                return false;
            }
        }
        for (MethodNode method : node.methods) {
            if (!("addComponentParts".equals(method.name)
                    || "func_74875_a".equals(method.name))
                    || !PIECE_ARGUMENTS.equals(method.desc)) {
                continue;
            }
            MethodNode wrapper =
                    new MethodNode(1, method.name, method.desc, null, null);
            method.name = PLACE_PYRAMID;
            method.access = 4098;
            for (int argument = 0; argument < 4; argument++) {
                wrapper.instructions.add(new VarInsnNode(25, argument));
            }
            wrapper.instructions.add(new MethodInsnNode(183, node.name,
                    PLACE_PYRAMID, method.desc, false));
            wrapper.instructions.add(new VarInsnNode(25, 0));
            wrapper.instructions.add(new VarInsnNode(25, 1));
            wrapper.instructions.add(new VarInsnNode(25, 3));
            wrapper.instructions.add(new MethodInsnNode(184, HOOKS,
                    "addPyramidExcavation",
                    "(ZLnet/minecraft/world/gen/structure/"
                            + "ComponentScatteredFeaturePieces$DesertPyramid;"
                            + "Lnet/minecraft/world/World;"
                            + "Lnet/minecraft/world/gen/structure/"
                            + "StructureBoundingBox;)Z", false));
            wrapper.instructions.add(new InsnNode(172));
            wrapper.maxStack = 4;
            wrapper.maxLocals = 4;
            node.methods.add(wrapper);
            return true;
        }
        return false;
    }

    private static boolean patchWells(ClassNode node) {
        boolean changed = false;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction
                    : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (call.getOpcode() != 182
                        || !DESERT_WELLS.equals(call.owner)
                        || !ARGUMENTS.equals(call.desc)
                        || !"generate".equals(call.name)
                        && !"func_180709_b".equals(call.name)) {
                    continue;
                }
                method.instructions.set(call, new MethodInsnNode(184,
                        HOOKS, "generateDesertWell",
                        "(Lnet/minecraft/world/gen/feature/"
                                + "WorldGenDesertWells;"
                                + ARGUMENTS.substring(1), false));
                changed = true;
            }
        }
        return changed;
    }
}
