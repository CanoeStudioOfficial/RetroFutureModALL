package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCLightmapTransformer implements IClassTransformer {
    private static final String TARGET =
            "net.minecraft.client.renderer.EntityRenderer";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/core/RFCLightmapHooks";

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null || !TARGET.equals(transformedName)) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        ClassReader reader = new ClassReader(bytes);
        reader.accept(node, 0);
        boolean changed = false;
        for (MethodNode method : node.methods) {
            if (!("updateLightmap".equals(method.name)
                    || "func_78472_g".equals(method.name))
                    || !"(F)V".equals(method.desc)) {
                continue;
            }
            AbstractInsnNode colors = null;
            for (AbstractInsnNode instruction = method.instructions.getFirst();
                    instruction != null; instruction = instruction.getNext()) {
                if (instruction.getOpcode() == Opcodes.GETFIELD
                        && "[I".equals(((FieldInsnNode) instruction).desc)) {
                    colors = instruction;
                    break;
                }
            }
            if (colors == null) {
                continue;
            }
            for (AbstractInsnNode instruction = colors;
                    instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!"(II)Lnet/minecraft/client/renderer/BufferBuilder;"
                        .equals(call.desc)) {
                    continue;
                }
                InsnList hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new FieldInsnNode(Opcodes.GETFIELD, node.name,
                        ((FieldInsnNode) colors).name, "[I"));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 1));
                hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK,
                        "apply", "([IF)V", false));
                method.instructions.insertBefore(call, hook);
                changed = true;
                break;
            }
        }
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(reader,
                ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }
}
