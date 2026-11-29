package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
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

public final class RFCEnderPearlTransformer implements IClassTransformer {
    private static final String PEARL = "net/minecraft/entity/item/EntityEnderPearl";
    private static final String PLAYER = "net/minecraft/entity/player/EntityPlayerMP";
    private static final String LIVING = "Lnet/minecraft/entity/EntityLivingBase;";
    private static final String NBT = "Lnet/minecraft/nbt/NBTTagCompound;";
    private static final String HIT = "Lnet/minecraft/util/math/RayTraceResult;";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/common/entity/RFCEnderPearls";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        String target = transformedName == null ? name : transformedName;
        if (!PEARL.equals(target) && !PLAYER.equals(target)) {
            return basicClass;
        }
        ClassNode node = new ClassNode(Opcodes.ASM5);
        new ClassReader(basicClass).accept(node, 0);
        if (PEARL.equals(node.name)) {
            patchPearl(node);
        } else {
            MethodNode save = method(node, "writeEntityToNBT", "func_70014_b",
                    "(" + NBT + ")V");
            beforeReturns(save, "writePlayer", "(Lnet/minecraft/entity/player/EntityPlayerMP;"
                    + NBT + ")V", true);
        }
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static void patchPearl(ClassNode node) {
        MethodNode update = method(node, "onUpdate", "func_70071_h_", "()V");
        boolean developmentNames = "onUpdate".equals(update.name);
        MethodNode impact = method(node, "onImpact", "func_70184_a", "(" + HIT + ")V");
        MethodNode travel = method(node, "changeDimension", "changeDimension",
                "(ILnet/minecraftforge/common/util/ITeleporter;)Lnet/minecraft/entity/Entity;");
        resolveThrower(update);
        resolveThrower(impact);
        beforeReturns(update, "afterTick",
                "(Lnet/minecraft/entity/item/EntityEnderPearl;)V", false);
        patchImpact(impact);
        for (AbstractInsnNode instruction : travel.instructions.toArray()) {
            if (!(instruction instanceof FieldInsnNode)
                    || instruction.getOpcode() != Opcodes.GETFIELD) {
                continue;
            }
            FieldInsnNode field = (FieldInsnNode) instruction;
            if (!"I".equals(field.desc)
                    || !"dimension".equals(field.name)
                    && !"field_71093_bK".equals(field.name)) {
                continue;
            }
            travel.instructions.insertBefore(instruction, new VarInsnNode(Opcodes.ILOAD, 1));
            travel.instructions.set(instruction, hook("throwerDimension",
                    "(" + LIVING + "I)I"));
            break;
        }
        addReleaseOverride(node, developmentNames ? "setDead" : "func_70106_y");
        addReleaseOverride(node, "onRemovedFromWorld");
        addChunkSaveOverride(node,
                developmentNames ? "writeToNBTOptional" : "func_70039_c");
    }

    private static void resolveThrower(MethodNode method) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) {
                continue;
            }
            MethodInsnNode call = (MethodInsnNode) instruction;
            if ((!"getThrower".equals(call.name) && !"func_85052_h".equals(call.name))
                    || !"()Lnet/minecraft/entity/EntityLivingBase;".equals(call.desc)) {
                continue;
            }
            InsnList replacement = new InsnList();
            replacement.add(new VarInsnNode(Opcodes.ALOAD, 0));
            replacement.add(hook("resolveThrower", "(" + LIVING
                    + "Lnet/minecraft/entity/item/EntityEnderPearl;)" + LIVING));
            method.instructions.insert(call, replacement);
            return;
        }
        throw new IllegalStateException("Missing ender-pearl thrower lookup in " + method.name);
    }

    private static void patchImpact(MethodNode method) {
        LabelNode vanilla = new LabelNode();
        method.instructions.insert(new InsnList() {{
            add(new VarInsnNode(Opcodes.ALOAD, 0));
            add(new VarInsnNode(Opcodes.ALOAD, 1));
            add(hook("crossDimensionImpact",
                    "(Lnet/minecraft/entity/item/EntityEnderPearl;" + HIT + ")Z"));
            add(new JumpInsnNode(Opcodes.IFEQ, vanilla));
            add(new InsnNode(Opcodes.RETURN));
            add(vanilla);
            add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
        }});
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) {
                continue;
            }
            MethodInsnNode call = (MethodInsnNode) instruction;
            if ((!"setPositionAndUpdate".equals(call.name)
                    && !"func_70634_a".equals(call.name))
                    || !"(DDD)V".equals(call.desc)) {
                continue;
            }
            InsnList sound = new InsnList();
            sound.add(new VarInsnNode(Opcodes.ALOAD, 2));
            sound.add(hook("playTeleportSound", "(" + LIVING + ")V"));
            method.instructions.insert(call, sound);
            return;
        }
        throw new IllegalStateException("Missing ender-pearl impact position update");
    }

    private static void addReleaseOverride(ClassNode node, String name) {
        MethodNode method = new MethodNode(Opcodes.ASM5, Opcodes.ACC_PUBLIC,
                name, "()V", null, null);
        method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        method.instructions.add(new MethodInsnNode(Opcodes.INVOKESPECIAL,
                node.superName, name, "()V", false));
        method.instructions.add(new InsnNode(Opcodes.RETURN));
        beforeReturns(method, "release",
                "(Lnet/minecraft/entity/item/EntityEnderPearl;)V", false);
        node.methods.add(method);
    }

    private static void addChunkSaveOverride(ClassNode node, String name) {
        String descriptor = "(" + NBT + ")Z";
        MethodNode method = new MethodNode(Opcodes.ASM5, Opcodes.ACC_PUBLIC,
                name, descriptor, null, null);
        LabelNode vanilla = new LabelNode();
        method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        method.instructions.add(hook("saveWithOwner",
                "(Lnet/minecraft/entity/item/EntityEnderPearl;)Z"));
        method.instructions.add(new JumpInsnNode(Opcodes.IFEQ, vanilla));
        method.instructions.add(new InsnNode(Opcodes.ICONST_1));
        method.instructions.add(new InsnNode(Opcodes.IRETURN));
        method.instructions.add(vanilla);
        method.instructions.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
        method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        method.instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        method.instructions.add(new MethodInsnNode(Opcodes.INVOKESPECIAL,
                node.superName, name, descriptor, false));
        method.instructions.add(new InsnNode(Opcodes.IRETURN));
        node.methods.add(method);
    }

    private static void beforeReturns(MethodNode method, String name,
                                      String descriptor, boolean secondArgument) {
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.RETURN) {
                continue;
            }
            InsnList instructions = new InsnList();
            instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
            if (secondArgument) {
                instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
            }
            instructions.add(hook(name, descriptor));
            method.instructions.insertBefore(instruction, instructions);
            patched++;
        }
        if (patched == 0) {
            throw new IllegalStateException("Missing return in ender-pearl method "
                    + method.name);
        }
    }

    private static MethodNode method(ClassNode node, String name, String srgName,
                                     String descriptor) {
        for (MethodNode method : node.methods) {
            if (descriptor.equals(method.desc)
                    && (name.equals(method.name) || srgName.equals(method.name))) {
                return method;
            }
        }
        throw new IllegalStateException("Missing method " + node.name + "." + name
                + descriptor);
    }

    private static MethodInsnNode hook(String name, String descriptor) {
        return new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK, name, descriptor, false);
    }
}
