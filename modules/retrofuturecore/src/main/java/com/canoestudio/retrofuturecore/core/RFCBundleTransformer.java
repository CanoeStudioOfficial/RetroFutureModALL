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
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCBundleTransformer implements IClassTransformer {
    private static final String TARGET = "net.minecraft.inventory.Container";
    private static final String METHOD = "slotClick";
    private static final String SRG_METHOD = "func_75144_a";
    private static final String DESCRIPTOR =
            "(IILnet/minecraft/inventory/ClickType;Lnet/minecraft/entity/player/EntityPlayer;)"
                    + "Lnet/minecraft/item/ItemStack;";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/core/RFCBundleHooks";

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
            if (!(METHOD.equals(method.name) || SRG_METHOD.equals(method.name))
                    || !DESCRIPTOR.equals(method.desc)) {
                continue;
            }
            LabelNode original = new LabelNode();
            InsnList entry = new InsnList();
            entry.add(new VarInsnNode(Opcodes.ALOAD, 0));
            entry.add(new VarInsnNode(Opcodes.ILOAD, 1));
            entry.add(new VarInsnNode(Opcodes.ILOAD, 2));
            entry.add(new VarInsnNode(Opcodes.ALOAD, 3));
            entry.add(new VarInsnNode(Opcodes.ALOAD, 4));
            entry.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK,
                    "handleSlotClick",
                    "(Lnet/minecraft/inventory/Container;II"
                            + "Lnet/minecraft/inventory/ClickType;"
                            + "Lnet/minecraft/entity/player/EntityPlayer;)"
                            + "Lnet/minecraft/item/ItemStack;", false));
            entry.add(new InsnNode(Opcodes.DUP));
            entry.add(new JumpInsnNode(Opcodes.IFNULL, original));
            entry.add(new InsnNode(Opcodes.ARETURN));
            entry.add(original);
            entry.add(new InsnNode(Opcodes.POP));
            method.instructions.insert(entry);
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
