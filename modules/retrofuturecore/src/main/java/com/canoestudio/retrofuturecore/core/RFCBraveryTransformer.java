package com.canoestudio.retrofuturecore.core;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCBraveryTransformer implements IClassTransformer {
    private static final String RULES =
            "com/canoestudio/retrofuturecore/common/RFCBraveryRules";
    private static final Set<String> PROJECTILES = new HashSet<>(Arrays.asList(
            "net/minecraft/entity/projectile/EntityArrow",
            "net/minecraft/entity/projectile/EntityThrowable",
            "net/minecraft/entity/projectile/EntityFireball",
            "net/minecraft/entity/projectile/EntityFishHook"));
    private static final String ENTITY = "Lnet/minecraft/entity/Entity;";
    private static final String STACK = "Lnet/minecraft/item/ItemStack;";

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null) return null;
        String target = transformedName == null ? name : transformedName;
        String key = target.replace('.', '/');
        boolean entity = "net/minecraft/entity/Entity".equals(target);
        boolean wolf = "net/minecraft/entity/passive/EntityWolf".equals(target);
        boolean slime = "net/minecraft/block/BlockSlime".equals(target);
        boolean item = "net/minecraft/item/Item".equals(target);
        boolean stack = "net/minecraft/item/ItemStack".equals(target);
        boolean spawner = "net/minecraft/block/BlockMobSpawner".equals(target);
        if (!entity && !wolf && !slime && !item && !stack && !spawner
                && !PROJECTILES.contains(key)) {
            return bytes;
        }
        ClassNode node = new ClassNode(Opcodes.ASM5);
        new ClassReader(bytes).accept(node, 0);
        if (wolf) {
            patchWolf(node);
        } else if (entity) {
            injectReturn(method(node, "getPortalCooldown", "func_82147_ab", "()I"),
                    Opcodes.IRETURN, "portalCooldown", "(I" + ENTITY + ")I", 0);
            injectReturn(method(node, "getMaxInPortalTime", "func_82145_z", "()I"),
                    Opcodes.IRETURN, "portalEntryDelay", "(I" + ENTITY + ")I", 0);
        } else if (slime) {
            patchSlime(node);
        } else if (item) {
            String rarity = "Lnet/minecraftforge/common/IRarity;";
            injectReturn(method(node, "getForgeRarity", "getForgeRarity",
                            "(" + STACK + ")" + rarity),
                    Opcodes.ARETURN, "forgeRarity",
                    "(" + rarity + STACK + ")" + rarity, 1);
        } else if (stack) {
            injectReturn(method(node, "getRarity", "func_77953_t",
                            "()Lnet/minecraft/item/EnumRarity;"),
                    Opcodes.ARETURN, "rarity",
                    "(Lnet/minecraft/item/EnumRarity;" + STACK + ")"
                            + "Lnet/minecraft/item/EnumRarity;", 0);
        } else if (spawner) {
            addSpawnerSound(node);
        } else {
            MethodNode update = method(node, "onUpdate", "func_70071_h_", "()V");
            update.instructions.insert(list(new VarInsnNode(Opcodes.ALOAD, 0),
                    hook("beforeProjectileTick", "(" + ENTITY + ")V")));
            injectReturn(update, Opcodes.RETURN, "afterProjectileTick",
                    "(" + ENTITY + ")V", 0);
        }
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static void patchWolf(ClassNode node) {
        int patched = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!"()Z".equals(call.desc)
                        || !("isWolfsFavoriteMeat".equals(call.name)
                        || "func_77845_h".equals(call.name))) {
                    continue;
                }
                method.instructions.set(call,
                        hook("wolfFood", "(Lnet/minecraft/item/ItemFood;)Z"));
                patched++;
            }
        }
        if (patched == 0) {
            throw new IllegalStateException("Missing wolf food checks");
        }
    }

    private static void patchSlime(ClassNode node) {
        MethodNode fall = method(node, "onFallenUpon", "func_180658_a",
                "(Lnet/minecraft/world/World;" + ENTITY
                        + "F)V");
        for (AbstractInsnNode instruction : fall.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode) instruction;
            if (call.getOpcode() != Opcodes.INVOKESPECIAL
                    || !fall.desc.equals(call.desc)) {
                continue;
            }
            fall.instructions.insertBefore(call, list(
                    new InsnNode(Opcodes.POP),
                    new InsnNode(Opcodes.POP2),
                    new InsnNode(Opcodes.POP2)));
            fall.instructions.remove(call);
            return;
        }
        throw new IllegalStateException("Missing slime fall handler");
    }

    private static void addSpawnerSound(ClassNode node) {
        String soundType = "Lnet/minecraft/block/SoundType;";
        MethodNode sound = new MethodNode(Opcodes.ASM5, Opcodes.ACC_PUBLIC,
                "getSoundType", "(" + "Lnet/minecraft/block/state/IBlockState;"
                        + "Lnet/minecraft/world/World;"
                        + "Lnet/minecraft/util/math/BlockPos;" + ENTITY + ")"
                        + soundType, null, null);
        sound.instructions.add(new FieldInsnNode(Opcodes.GETSTATIC,
                "com/canoestudio/retrofuturecore/common/registry/RFCSounds",
                "SPAWNER", soundType));
        sound.instructions.add(new InsnNode(Opcodes.ARETURN));
        node.methods.add(sound);
    }

    private static void injectReturn(MethodNode method, int opcode, String name,
                                     String descriptor, int... locals) {
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != opcode) continue;
            InsnList instructions = new InsnList();
            for (int local : locals) {
                instructions.add(new VarInsnNode(Opcodes.ALOAD, local));
            }
            instructions.add(hook(name, descriptor));
            method.instructions.insertBefore(instruction, instructions);
            patched++;
        }
        if (patched == 0) {
            throw new IllegalStateException("Missing return in " + method.name);
        }
    }

    private static MethodNode method(ClassNode node, String name, String srg,
                                     String descriptor) {
        for (MethodNode method : node.methods) {
            if (descriptor.equals(method.desc)
                    && (name.equals(method.name) || srg.equals(method.name))) {
                return method;
            }
        }
        throw new IllegalStateException("Missing " + node.name + "." + name
                + descriptor);
    }

    private static MethodInsnNode hook(String name, String descriptor) {
        return new MethodInsnNode(Opcodes.INVOKESTATIC, RULES, name,
                descriptor, false);
    }

    private static InsnList list(AbstractInsnNode... nodes) {
        InsnList list = new InsnList();
        for (AbstractInsnNode node : nodes) list.add(node);
        return list;
    }
}
