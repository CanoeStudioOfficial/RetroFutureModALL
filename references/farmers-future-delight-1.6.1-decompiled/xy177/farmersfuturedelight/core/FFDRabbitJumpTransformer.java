/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.IntInsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDRabbitJumpTransformer
implements IClassTransformer {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Rabbit Jump Core");
    private static final String TARGET_CLASS = "net.minecraft.entity.passive.EntityRabbit";
    private static final String HOOK_CLASS = "xy177/farmersfuturedelight/core/FFDRabbitJumpTransformer";

    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        if (!TARGET_CLASS.equals(transformedName == null ? name : transformedName)) {
            return basicClass;
        }
        ClassReader reader = new ClassReader(basicClass);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        int patched = 0;
        for (MethodNode method : node.methods) {
            boolean receivesJump;
            boolean startsJump = "()V".equals(method.desc) && ("startJumping".equals(method.name) || "func_184770_cZ".equals(method.name));
            boolean bl = receivesJump = "(B)V".equals(method.desc) && ("handleStatusUpdate".equals(method.name) || "func_70103_a".equals(method.name));
            if (!startsJump && !receivesJump) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                AbstractInsnNode value;
                if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 181) continue;
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (!node.name.equals(field.owner) || !"I".equals(field.desc) || !"jumpDuration".equals(field.name) && !"field_175535_bn".equals(field.name) || !((value = instruction.getPrevious()) instanceof IntInsnNode) || value.getOpcode() != 16 || ((IntInsnNode)value).operand != 10) continue;
                InsnList replacement = new InsnList();
                replacement.add((AbstractInsnNode)new VarInsnNode(25, 0));
                replacement.add((AbstractInsnNode)new IntInsnNode(16, 10));
                replacement.add((AbstractInsnNode)new MethodInsnNode(184, HOOK_CLASS, "jumpDuration", "(Ljava/lang/Object;I)I", false));
                method.instructions.insertBefore(value, replacement);
                method.instructions.remove(value);
                ++patched;
            }
        }
        if (patched == 0) {
            LOGGER.warn("Could not find vanilla rabbit jump duration assignments");
            return basicClass;
        }
        ClassWriter writer = new ClassWriter(reader, 1);
        node.accept((ClassVisitor)writer);
        LOGGER.info("Updated {} rabbit jump duration assignments", (Object)patched);
        return writer.toByteArray();
    }

    public static int jumpDuration(Object rabbit, int original) {
        return TARGET_CLASS.equals(rabbit.getClass().getName()) ? 15 : original;
    }
}

