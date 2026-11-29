/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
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

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDToroQuestSpawnTransformer
implements IClassTransformer {
    private static final String TARGET = "net.torocraft.toroquest.EventHandlers";
    private static final String JOIN_EVENT = "(Lnet/minecraftforge/event/entity/EntityJoinWorldEvent;)";
    private static final String HOOKS = "xy177/farmersfuturedelight/common/raid/FFDRaidCaptains";
    private static volatile boolean active;

    public static boolean isActive() {
        return active;
    }

    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || !TARGET.equals(transformedName == null ? name : transformedName)) {
            return basicClass;
        }
        ClassReader reader = new ClassReader(basicClass);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        for (MethodNode method : node.methods) {
            if (!"onEntitySpawn".equals(method.name) || !"(Lnet/minecraftforge/event/entity/EntityJoinWorldEvent;)V".equals(method.desc) || !FFDToroQuestSpawnTransformer.checksVillageSpawnDistance(method)) continue;
            LabelNode originalStart = new LabelNode();
            InsnList guard = new InsnList();
            guard.add((AbstractInsnNode)new VarInsnNode(25, 1));
            guard.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "isToroQuestRaidOrPatrol", "(Lnet/minecraftforge/event/entity/EntityJoinWorldEvent;)Z", false));
            guard.add((AbstractInsnNode)new JumpInsnNode(153, originalStart));
            guard.add((AbstractInsnNode)new InsnNode(177));
            guard.add((AbstractInsnNode)originalStart);
            guard.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
            method.instructions.insert(guard);
            ClassWriter writer = new ClassWriter(reader, 1);
            node.accept((ClassVisitor)writer);
            byte[] patched = writer.toByteArray();
            active = true;
            return patched;
        }
        return basicClass;
    }

    private static boolean checksVillageSpawnDistance(MethodNode method) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != 178) continue;
            FieldInsnNode field = (FieldInsnNode)instruction;
            if (!"net/torocraft/toroquest/config/ToroQuestConfiguration".equals(field.owner) || !"disableMobSpawningNearVillage".equals(field.name) || !"I".equals(field.desc)) continue;
            return true;
        }
        return false;
    }
}

