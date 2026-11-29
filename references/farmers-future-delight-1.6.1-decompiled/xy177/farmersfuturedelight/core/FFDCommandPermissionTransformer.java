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
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.MethodNode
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
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

public final class FFDCommandPermissionTransformer
implements IClassTransformer {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Command Permission Core");
    private static final String TARGET_CLASS = "net.minecraft.command.CommandReload";

    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        String className;
        if (basicClass == null) {
            return null;
        }
        String string = className = transformedName == null ? name : transformedName;
        if (!TARGET_CLASS.equals(className)) {
            return basicClass;
        }
        ClassReader reader = new ClassReader(basicClass);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        boolean patched = false;
        for (MethodNode method : node.methods) {
            if (!"()I".equals(method.desc) || !"getRequiredPermissionLevel".equals(method.name) && !"func_82362_a".equals(method.name)) continue;
            InsnList instructions = new InsnList();
            instructions.add((AbstractInsnNode)new InsnNode(5));
            instructions.add((AbstractInsnNode)new InsnNode(172));
            method.instructions.clear();
            method.instructions.add(instructions);
            method.tryCatchBlocks.clear();
            method.localVariables = null;
            method.maxStack = 0;
            method.maxLocals = 0;
            patched = true;
        }
        if (!patched) {
            LOGGER.warn("Could not find CommandReload permission method in {}", (Object)className);
            return basicClass;
        }
        ClassWriter writer = new ClassWriter(reader, 1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}

