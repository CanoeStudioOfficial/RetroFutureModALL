/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FrameNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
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
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import xy177.farmersfuturedelight.core.FFDHorseSoundTransformer;

public final class FFDAgeLockTransformer {
    private static final String HOOKS = "xy177/farmersfuturedelight/common/entity/FFDAgeLock";

    private FFDAgeLockTransformer() {
    }

    public static byte[] transformHorseFeeding(byte[] bytes) {
        return FFDHorseSoundTransformer.transform(FFDAgeLockTransformer.transformFeeding(bytes, "handleEating", "func_190678_b"));
    }

    public static byte[] transformAnimalFeeding(byte[] bytes) {
        return FFDAgeLockTransformer.transformFeeding(bytes, "processInteract", "func_184645_a");
    }

    private static byte[] transformFeeding(byte[] bytes, String readable, String mapped) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        for (MethodNode method : node.methods) {
            if (!readable.equals(method.name) && !mapped.equals(method.name)) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"isChild".equals(call.name) && !"func_70631_g_".equals(call.name) || !"()Z".equals(call.desc)) continue;
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "canGrow", "(Lnet/minecraft/entity/EntityAgeable;)Z", false));
            }
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    public static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        for (MethodNode method : node.methods) {
            if (("onLivingUpdate".equals(method.name) || "func_70636_d".equals(method.name)) && "()V".equals(method.desc)) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!"setGrowingAge".equals(call.name) && !"func_70873_a".equals(call.name) || !"(I)V".equals(call.desc)) continue;
                    method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "advanceAge", "(Lnet/minecraft/entity/EntityAgeable;I)V", false));
                }
            }
            if (!"ageUp".equals(method.name) && !"func_175501_a".equals(method.name) || !"(IZ)V".equals(method.desc)) continue;
            InsnList guard = new InsnList();
            LabelNode proceed = new LabelNode();
            guard.add((AbstractInsnNode)new VarInsnNode(25, 0));
            guard.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "isLocked", "(Lnet/minecraft/entity/EntityLivingBase;)Z", false));
            guard.add((AbstractInsnNode)new JumpInsnNode(153, proceed));
            guard.add((AbstractInsnNode)new InsnNode(177));
            guard.add((AbstractInsnNode)proceed);
            guard.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
            method.instructions.insert(guard);
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}

