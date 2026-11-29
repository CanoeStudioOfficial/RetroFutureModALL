/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

final class FFDArchaeologyTransformer {
    private static final String DESERT_WELLS = "net/minecraft/world/gen/feature/WorldGenDesertWells";
    private static final String DESERT_PYRAMID = "net/minecraft/world/gen/structure/ComponentScatteredFeaturePieces$DesertPyramid";
    private static final String ARGUMENTS = "(Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/util/math/BlockPos;)Z";
    private static final String PIECE_ARGUMENTS = "(Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)Z";
    private static final String HOOKS = "xy177/farmersfuturedelight/common/worldgen/FFDArchaeology";
    private static final String PLACE_PYRAMID = "ffd$placeBasePyramid";

    private FFDArchaeologyTransformer() {
    }

    static boolean handles(String name) {
        return "net.minecraft.world.biome.BiomeDesert".equals(name) || DESERT_PYRAMID.replace('/', '.').equals(name);
    }

    static byte[] transform(byte[] bytes) {
        boolean changed;
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        boolean bl = changed = DESERT_PYRAMID.equals(node.name) ? FFDArchaeologyTransformer.patchPyramid(node) : FFDArchaeologyTransformer.patchWells(node);
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(0);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static boolean patchPyramid(ClassNode node) {
        if (node.methods.stream().anyMatch(method -> PLACE_PYRAMID.equals(method.name))) {
            return false;
        }
        for (MethodNode method2 : node.methods) {
            if (!"addComponentParts".equals(method2.name) && !"func_74875_a".equals(method2.name) || !PIECE_ARGUMENTS.equals(method2.desc)) continue;
            MethodNode wrapper = new MethodNode(1, method2.name, method2.desc, null, null);
            method2.name = PLACE_PYRAMID;
            method2.access = 4098;
            for (int argument = 0; argument < 4; ++argument) {
                wrapper.instructions.add((AbstractInsnNode)new VarInsnNode(25, argument));
            }
            wrapper.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.name, PLACE_PYRAMID, method2.desc, false));
            wrapper.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
            wrapper.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
            wrapper.instructions.add((AbstractInsnNode)new VarInsnNode(25, 3));
            wrapper.instructions.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "addPyramidExcavation", "(ZLnet/minecraft/world/gen/structure/ComponentScatteredFeaturePieces$DesertPyramid;Lnet/minecraft/world/World;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)Z", false));
            wrapper.instructions.add((AbstractInsnNode)new InsnNode(172));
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
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                MethodInsnNode call;
                if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !DESERT_WELLS.equals(call.owner) || !ARGUMENTS.equals(call.desc) || !"generate".equals(call.name) && !"func_180709_b".equals(call.name)) continue;
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "generateDesertWell", "(Lnet/minecraft/world/gen/feature/WorldGenDesertWells;" + ARGUMENTS.substring(1), false));
                changed = true;
            }
        }
        return changed;
    }
}

