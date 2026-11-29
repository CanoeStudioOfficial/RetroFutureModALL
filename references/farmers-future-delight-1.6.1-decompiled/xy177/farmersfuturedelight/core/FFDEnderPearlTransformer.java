/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

final class FFDEnderPearlTransformer {
    private static final String PEARL = "net/minecraft/entity/item/EntityEnderPearl";
    private static final String PLAYER = "net/minecraft/entity/player/EntityPlayerMP";
    private static final String LIVING = "Lnet/minecraft/entity/EntityLivingBase;";
    private static final String NBT = "Lnet/minecraft/nbt/NBTTagCompound;";
    private static final String HIT = "Lnet/minecraft/util/math/RayTraceResult;";
    private static final String HOOK = "xy177/farmersfuturedelight/common/entity/FFDEnderPearls";

    private FFDEnderPearlTransformer() {
    }

    static boolean handles(String name) {
        return "net.minecraft.entity.item.EntityEnderPearl".equals(name) || "net.minecraft.entity.player.EntityPlayerMP".equals(name);
    }

    static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        if (PEARL.equals(node.name)) {
            FFDEnderPearlTransformer.patchPearl(node);
        } else if (PLAYER.equals(node.name)) {
            FFDEnderPearlTransformer.patchPlayer(node);
        } else {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static void patchPearl(ClassNode node) {
        MethodNode update = FFDEnderPearlTransformer.method(node, "onUpdate", "func_70071_h_", "()V");
        boolean dev = "onUpdate".equals(update.name);
        MethodNode impact = FFDEnderPearlTransformer.method(node, "onImpact", "func_70184_a", "(Lnet/minecraft/util/math/RayTraceResult;)V");
        MethodNode travel = FFDEnderPearlTransformer.method(node, "changeDimension", "changeDimension", "(ILnet/minecraftforge/common/util/ITeleporter;)Lnet/minecraft/entity/Entity;");
        FFDEnderPearlTransformer.resolveThrower(update);
        FFDEnderPearlTransformer.resolveThrower(impact);
        FFDEnderPearlTransformer.beforeReturns(update, "afterTick", "(Lnet/minecraft/entity/item/EntityEnderPearl;)V", false);
        FFDEnderPearlTransformer.patchImpact(impact);
        for (AbstractInsnNode insn : travel.instructions.toArray()) {
            if (!(insn instanceof FieldInsnNode) || insn.getOpcode() != 180) continue;
            FieldInsnNode field = (FieldInsnNode)insn;
            if (!"I".equals(field.desc) || !"dimension".equals(field.name) && !"field_71093_bK".equals(field.name)) continue;
            travel.instructions.insertBefore(insn, (AbstractInsnNode)new VarInsnNode(21, 1));
            travel.instructions.set(insn, (AbstractInsnNode)FFDEnderPearlTransformer.hook("throwerDimension", "(Lnet/minecraft/entity/EntityLivingBase;I)I"));
            break;
        }
        FFDEnderPearlTransformer.addReleaseOverride(node, dev ? "setDead" : "func_70106_y");
        FFDEnderPearlTransformer.addReleaseOverride(node, "onRemovedFromWorld");
        FFDEnderPearlTransformer.addChunkSaveOverride(node, dev ? "writeToNBTOptional" : "func_70039_c");
    }

    private static void resolveThrower(MethodNode method) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (!(insn instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)insn;
            if (!"getThrower".equals(call.name) && !"func_85052_h".equals(call.name) || !"()Lnet/minecraft/entity/EntityLivingBase;".equals(call.desc)) continue;
            InsnList replacement = new InsnList();
            replacement.add((AbstractInsnNode)new VarInsnNode(25, 0));
            replacement.add((AbstractInsnNode)FFDEnderPearlTransformer.hook("resolveThrower", "(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/entity/item/EntityEnderPearl;)Lnet/minecraft/entity/EntityLivingBase;"));
            method.instructions.insert((AbstractInsnNode)call, replacement);
            return;
        }
    }

    private static void patchImpact(MethodNode method) {
        LabelNode vanilla = new LabelNode();
        InsnList beginning = new InsnList();
        beginning.add((AbstractInsnNode)new VarInsnNode(25, 0));
        beginning.add((AbstractInsnNode)new VarInsnNode(25, 1));
        beginning.add((AbstractInsnNode)FFDEnderPearlTransformer.hook("crossDimensionImpact", "(Lnet/minecraft/entity/item/EntityEnderPearl;Lnet/minecraft/util/math/RayTraceResult;)Z"));
        beginning.add((AbstractInsnNode)new JumpInsnNode(153, vanilla));
        beginning.add((AbstractInsnNode)new InsnNode(177));
        beginning.add((AbstractInsnNode)vanilla);
        beginning.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        method.instructions.insert(beginning);
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (!(insn instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)insn;
            if (!"setPositionAndUpdate".equals(call.name) && !"func_70634_a".equals(call.name) || !"(DDD)V".equals(call.desc)) continue;
            InsnList sound = new InsnList();
            sound.add((AbstractInsnNode)new VarInsnNode(25, 2));
            sound.add((AbstractInsnNode)FFDEnderPearlTransformer.hook("playTeleportSound", "(Lnet/minecraft/entity/EntityLivingBase;)V"));
            method.instructions.insert((AbstractInsnNode)call, sound);
            return;
        }
    }

    private static void addReleaseOverride(ClassNode node, String name) {
        MethodNode method = new MethodNode(1, name, "()V", null, null);
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.superName, name, "()V", false));
        method.instructions.add((AbstractInsnNode)new InsnNode(177));
        FFDEnderPearlTransformer.beforeReturns(method, "release", "(Lnet/minecraft/entity/item/EntityEnderPearl;)V", false);
        node.methods.add(method);
    }

    private static void addChunkSaveOverride(ClassNode node, String name) {
        String descriptor = "(Lnet/minecraft/nbt/NBTTagCompound;)Z";
        MethodNode method = new MethodNode(1, name, descriptor, null, null);
        LabelNode vanilla = new LabelNode();
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)FFDEnderPearlTransformer.hook("saveWithOwner", "(Lnet/minecraft/entity/item/EntityEnderPearl;)Z"));
        method.instructions.add((AbstractInsnNode)new JumpInsnNode(153, vanilla));
        method.instructions.add((AbstractInsnNode)new InsnNode(3));
        method.instructions.add((AbstractInsnNode)new InsnNode(172));
        method.instructions.add((AbstractInsnNode)vanilla);
        method.instructions.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.superName, name, descriptor, false));
        method.instructions.add((AbstractInsnNode)new InsnNode(172));
        node.methods.add(method);
    }

    private static void patchPlayer(ClassNode node) {
        MethodNode save = FFDEnderPearlTransformer.method(node, "writeEntityToNBT", "func_70014_b", "(Lnet/minecraft/nbt/NBTTagCompound;)V");
        FFDEnderPearlTransformer.beforeReturns(save, "writePlayer", "(Lnet/minecraft/entity/player/EntityPlayerMP;Lnet/minecraft/nbt/NBTTagCompound;)V", true);
    }

    private static void beforeReturns(MethodNode method, String name, String descriptor, boolean secondArgument) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (insn.getOpcode() != 177) continue;
            InsnList instructions = new InsnList();
            instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
            if (secondArgument) {
                instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
            }
            instructions.add((AbstractInsnNode)FFDEnderPearlTransformer.hook(name, descriptor));
            method.instructions.insertBefore(insn, instructions);
        }
    }

    private static MethodNode method(ClassNode node, String name, String srg, String descriptor) {
        for (MethodNode method : node.methods) {
            if (!method.desc.equals(descriptor) || !name.equals(method.name) && !srg.equals(method.name)) continue;
            return method;
        }
        throw new IllegalStateException("Missing method " + node.name + "." + name + descriptor);
    }

    private static MethodInsnNode hook(String name, String descriptor) {
        return new MethodInsnNode(184, HOOK, name, descriptor, false);
    }
}

