package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCBlockRayTraceTransformer implements IClassTransformer {
    private static final String BLOCK = "net.minecraft.block.Block";
    private static final String BOUNDS =
            "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;"
                    + "Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/AxisAlignedBB;)"
                    + "Lnet/minecraft/util/math/RayTraceResult;";
    private static final String COLLISION =
            "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;"
                    + "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;"
                    + "Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/RayTraceResult;";

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null || !(BLOCK.equals(name) || BLOCK.equals(transformedName))) {
            return bytes;
        }
        ClassReader reader = new ClassReader(bytes);
        ClassNode node = new ClassNode();
        reader.accept(node, 0);
        boolean changed = false;
        for (MethodNode method : node.methods) {
            if (COLLISION.equals(method.desc)) {
                method.instructions.clear();
                method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
                method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
                method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 2));
                method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 3));
                method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 4));
                method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 5));
                method.instructions.add(new org.objectweb.asm.tree.MethodInsnNode(
                        Opcodes.INVOKESTATIC,
                        "com/canoestudio/retrofuturecore/core/RFCBlockRayTraceHooks",
                        "collisionRayTrace",
                        "(Lnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;"
                                + "Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;"
                                + "Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;)"
                                + "Lnet/minecraft/util/math/RayTraceResult;",
                        false));
                method.instructions.add(new InsnNode(Opcodes.ARETURN));
                changed = true;
                continue;
            }
            if (!BOUNDS.equals(method.desc)
                    || !("rayTrace".equals(method.name) || "func_185503_a".equals(method.name))) {
                continue;
            }
            LabelNode valid = new LabelNode();
            InsnList instructions = new InsnList();
            instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
            instructions.add(new JumpInsnNode(Opcodes.IFNONNULL, valid));
            instructions.add(new InsnNode(Opcodes.ACONST_NULL));
            instructions.add(new InsnNode(Opcodes.ARETURN));
            instructions.add(new VarInsnNode(Opcodes.ALOAD, 2));
            instructions.add(new JumpInsnNode(Opcodes.IFNONNULL, valid));
            instructions.add(new InsnNode(Opcodes.ACONST_NULL));
            instructions.add(new InsnNode(Opcodes.ARETURN));
            instructions.add(new VarInsnNode(Opcodes.ALOAD, 4));
            instructions.add(new JumpInsnNode(Opcodes.IFNONNULL, valid));
            instructions.add(new InsnNode(Opcodes.ACONST_NULL));
            instructions.add(new InsnNode(Opcodes.ARETURN));
            instructions.add(valid);
            method.instructions.insert(instructions);
            changed = true;
        }
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(reader,
                ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }
}
