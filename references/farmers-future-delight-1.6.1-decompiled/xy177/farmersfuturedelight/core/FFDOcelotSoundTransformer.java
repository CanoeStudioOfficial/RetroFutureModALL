/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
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
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDOcelotSoundTransformer {
    private static final String HOOKS = "xy177/farmersfuturedelight/common/entity/FFDOcelotSounds";
    private static final String OCELOT = "Lnet/minecraft/entity/passive/EntityOcelot;";

    private FFDOcelotSoundTransformer() {
    }

    public static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        boolean mapped = false;
        boolean hasInterval = false;
        for (MethodNode method : node.methods) {
            boolean volume;
            if ("func_184639_G".equals(method.name)) {
                mapped = true;
            }
            if (("getTalkInterval".equals(method.name) || "func_70627_aG".equals(method.name)) && "()I".equals(method.desc)) {
                hasInterval = true;
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (instruction.getOpcode() != 172) continue;
                    InsnList hook = new InsnList();
                    hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "interval", "(ILnet/minecraft/entity/passive/EntityOcelot;)I", false));
                    method.instructions.insertBefore(instruction, hook);
                }
            }
            int type = "getAmbientSound".equals(method.name) || "func_184639_G".equals(method.name) ? 0 : ("getHurtSound".equals(method.name) || "func_184601_bQ".equals(method.name) ? 1 : ("getDeathSound".equals(method.name) || "func_184615_bR".equals(method.name) ? 2 : -1));
            boolean bl = volume = "getSoundVolume".equals(method.name) || "func_70599_aP".equals(method.name);
            if (type < 0 && !volume) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction.getOpcode() != (volume ? 174 : 176)) continue;
                InsnList hook = new InsnList();
                hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                if (volume) {
                    hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "volume", "(FLnet/minecraft/entity/passive/EntityOcelot;)F", false));
                } else {
                    hook.add((AbstractInsnNode)new InsnNode(3 + type));
                    hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "sound", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/entity/passive/EntityOcelot;I)Lnet/minecraft/util/SoundEvent;", false));
                }
                method.instructions.insertBefore(instruction, hook);
            }
        }
        String name = mapped ? "func_70627_aG" : "getTalkInterval";
        MethodNode interval = new MethodNode(1, name, "()I", null, null);
        interval.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        interval.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.superName, name, "()I", false));
        interval.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        interval.instructions.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "interval", "(ILnet/minecraft/entity/passive/EntityOcelot;)I", false));
        interval.instructions.add((AbstractInsnNode)new InsnNode(172));
        if (!hasInterval) {
            node.methods.add(interval);
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}

