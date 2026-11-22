package com.canoestudio.retrofuturemccore.internal.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Injects shared movement and client pose hooks without changing Minecraft sources. */
public final class RetroPlayerTransformer implements IClassTransformer {

    private static final String PLAYER = "net/minecraft/entity/player/EntityPlayer";
    private static final String MODEL_BIPED = "net/minecraft/client/model/ModelBiped";
    private static final String RENDER_LIVING = "net/minecraft/client/renderer/entity/RenderLivingBase";
    private static final String API = "com/canoestudio/retrofuturemccore/api/entity/RetroPlayerMovement";
    private static final String CLIENT_API = "com/canoestudio/retrofuturemccore/api/entity/RetroPlayerClientHooks";
    private static final String SOUND_EVENT = "net/minecraft/util/SoundEvent";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        String target = transformedName == null ? name : transformedName;
        if (MODEL_BIPED.equals(target) || MODEL_BIPED.equals(name)) {
            return transformModelBiped(basicClass);
        }
        if (RENDER_LIVING.equals(target) || RENDER_LIVING.equals(name)) {
            return transformRenderLiving(basicClass);
        }
        if (!PLAYER.equals(target) && !PLAYER.equals(name)) {
            return basicClass;
        }

        ClassNode node = new ClassNode();
        new ClassReader(basicClass).accept(node, 0);
        boolean changed = false;
        for (MethodNode method : node.methods) {
            if ("(FFF)V".equals(method.desc) && isNamed(method, "travel", "func_191986_a", "a")) {
                changed |= injectTravel(method);
            } else if ("()V".equals(method.desc)
                    && isNamed(method, "onLivingUpdate", "func_70636_d", "B")) {
                changed |= injectLivingUpdate(method);
            } else if ("()F".equals(method.desc)
                    && isNamed(method, "getEyeHeight", "func_70047_e", "e")) {
                changed |= injectEyeHeight(method);
            } else if (("()L" + SOUND_EVENT + ";").equals(method.desc)
                    && isNamed(method, "getSwimSound", "func_184184_Z", "Z")) {
                changed |= injectSwimSound(method);
            } else if (("()L" + SOUND_EVENT + ";").equals(method.desc)
                    && isNamed(method, "getSplashSound", "func_184181_aa", "aa")) {
                changed |= injectSplashSound(method);
            }
        }
        return changed ? write(node) : basicClass;
    }

    private static byte[] transformModelBiped(byte[] basicClass) {
        ClassNode node = new ClassNode();
        new ClassReader(basicClass).accept(node, 0);
        for (MethodNode method : node.methods) {
            if (!isModelRotationDescriptor(method.desc)
                    || !isNamed(method, "setRotationAngles", "func_78087_a", "a")
                    || alreadyHooked(method, CLIENT_API, "applySwimmingModelPose")) {
                continue;
            }
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction.getOpcode() != Opcodes.RETURN) {
                    continue;
                }
                InsnList hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 1));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 2));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 3));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 4));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 5));
                hook.add(new VarInsnNode(Opcodes.FLOAD, 6));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 7));
                hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_API,
                    "applySwimmingModelPose",
                    "(Lnet/minecraft/client/model/ModelBiped;FFFFFFLnet/minecraft/entity/Entity;)V",
                    false));
                method.instructions.insertBefore(instruction, hook);
            }
            return write(node);
        }
        return basicClass;
    }

    private static byte[] transformRenderLiving(byte[] basicClass) {
        ClassNode node = new ClassNode();
        new ClassReader(basicClass).accept(node, 0);
        for (MethodNode method : node.methods) {
            if (!isLivingRotationDescriptor(method.desc)
                    || !isNamed(method, "applyRotations", "func_77043_a", "a")
                    || alreadyHooked(method, CLIENT_API, "applySwimmingRotation")) {
                continue;
            }
            InsnList hook = new InsnList();
            hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
            hook.add(new VarInsnNode(Opcodes.FLOAD, 2));
            hook.add(new VarInsnNode(Opcodes.FLOAD, 3));
            hook.add(new VarInsnNode(Opcodes.FLOAD, 4));
            hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, CLIENT_API,
                "applySwimmingRotation", "(Lnet/minecraft/entity/Entity;FFF)V", false));
            method.instructions.add(hook);
            return write(node);
        }
        return basicClass;
    }

    private static boolean isModelRotationDescriptor(String descriptor) {
        Type[] arguments = Type.getArgumentTypes(descriptor);
        if (arguments.length != 7 || Type.getReturnType(descriptor).getSort() != Type.VOID
                || arguments[6].getSort() != Type.OBJECT) {
            return false;
        }
        for (int index = 0; index < 6; index++) {
            if (arguments[index].getSort() != Type.FLOAT) {
                return false;
            }
        }
        return true;
    }

    private static boolean isLivingRotationDescriptor(String descriptor) {
        Type[] arguments = Type.getArgumentTypes(descriptor);
        return arguments.length == 4 && arguments[0].getSort() == Type.OBJECT
            && arguments[1].getSort() == Type.FLOAT && arguments[2].getSort() == Type.FLOAT
            && arguments[3].getSort() == Type.FLOAT
            && Type.getReturnType(descriptor).getSort() == Type.VOID;
    }

    private static byte[] write(ClassNode node) {
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static boolean isNamed(MethodNode method, String... names) {
        for (String name : names) {
            if (name.equals(method.name)) {
                return true;
            }
        }
        return false;
    }

    private static boolean alreadyHooked(MethodNode method, String owner, String hook) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode
                    && owner.equals(((MethodInsnNode) instruction).owner)
                    && hook.equals(((MethodInsnNode) instruction).name)) {
                return true;
            }
        }
        return false;
    }

    private static boolean injectTravel(MethodNode method) {
        if (alreadyHooked(method, API, "handleSwimmingTravel")) {
            return false;
        }
        LabelNode continueLabel = new LabelNode();
        InsnList hook = new InsnList();
        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
        hook.add(new VarInsnNode(Opcodes.FLOAD, 1));
        hook.add(new VarInsnNode(Opcodes.FLOAD, 2));
        hook.add(new VarInsnNode(Opcodes.FLOAD, 3));
        hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, API, "handleSwimmingTravel",
            "(Lnet/minecraft/entity/player/EntityPlayer;FFF)Z", false));
        hook.add(new JumpInsnNode(Opcodes.IFEQ, continueLabel));
        hook.add(new InsnNode(Opcodes.RETURN));
        hook.add(continueLabel);
        method.instructions.insert(hook);
        return true;
    }

    private static boolean injectLivingUpdate(MethodNode method) {
        if (alreadyHooked(method, API, "updateSwimmingState")) {
            return false;
        }
        InsnList hook = new InsnList();
        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
        hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, API, "updateSwimmingState",
            "(Lnet/minecraft/entity/player/EntityPlayer;)V", false));
        method.instructions.insert(hook);
        return true;
    }

    private static boolean injectEyeHeight(MethodNode method) {
        if (alreadyHooked(method, API, "getEyeHeight")) {
            return false;
        }
        boolean changed = false;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.FRETURN) {
                continue;
            }
            InsnList hook = new InsnList();
            hook.add(new VarInsnNode(Opcodes.FSTORE, 1));
            hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
            hook.add(new VarInsnNode(Opcodes.FLOAD, 1));
            hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, API, "getEyeHeight",
                "(Lnet/minecraft/entity/player/EntityPlayer;F)F", false));
            method.instructions.insertBefore(instruction, hook);
            changed = true;
        }
        return changed;
    }

    private static boolean injectSwimSound(MethodNode method) {
        if (alreadyHooked(method, API, "getSwimSound")) {
            return false;
        }
        boolean changed = false;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.ARETURN) {
                continue;
            }
            method.instructions.insertBefore(instruction, new MethodInsnNode(Opcodes.INVOKESTATIC,
                API, "getSwimSound", "(L" + SOUND_EVENT + ";)L" + SOUND_EVENT + ";", false));
            changed = true;
        }
        return changed;
    }

    private static boolean injectSplashSound(MethodNode method) {
        if (alreadyHooked(method, API, "getSplashSound")) {
            return false;
        }
        boolean changed = false;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.ARETURN) {
                continue;
            }
            InsnList hook = new InsnList();
            hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
            hook.add(new MethodInsnNode(Opcodes.INVOKESTATIC, API, "getSplashSound",
                "(L" + SOUND_EVENT + ";Lnet/minecraft/entity/player/EntityPlayer;)L"
                    + SOUND_EVENT + ";", false));
            method.instructions.insertBefore(instruction, hook);
            changed = true;
        }
        return changed;
    }
}
