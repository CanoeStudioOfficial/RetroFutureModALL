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
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

final class FFDBraveryTransformer {
    private static final String ENTITY = "net/minecraft/entity/Entity";
    private static final String WOLF = "net/minecraft/entity/passive/EntityWolf";
    private static final String SLIME = "net/minecraft/block/BlockSlime";
    private static final String ITEM = "net/minecraft/item/Item";
    private static final String SPAWNER = "net/minecraft/block/BlockMobSpawner";
    private static final String STACK = "net/minecraft/item/ItemStack";
    private static final String WORLD = "Lnet/minecraft/world/World;";
    private static final String RARITY = "Lnet/minecraft/item/EnumRarity;";
    private static final String RULES = "xy177/farmersfuturedelight/common/FFDBraveryRules";
    private static final Set<String> PROJECTILES = new HashSet<String>(Arrays.asList("net/minecraft/entity/projectile/EntityArrow", "net/minecraft/entity/projectile/EntityThrowable", "net/minecraft/entity/projectile/EntityFireball", "net/minecraft/entity/projectile/EntityFishHook"));

    private FFDBraveryTransformer() {
    }

    static boolean handles(String name) {
        if (name == null) {
            return false;
        }
        String key = name.replace('.', '/');
        return ENTITY.equals(key) || WOLF.equals(key) || SLIME.equals(key) || ITEM.equals(key) || STACK.equals(key) || SPAWNER.equals(key) || PROJECTILES.contains(key);
    }

    static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        String entity = "Lnet/minecraft/entity/Entity;";
        String stack = "Lnet/minecraft/item/ItemStack;";
        block8 : switch (node.name) {
            case "net/minecraft/entity/passive/EntityWolf": {
                FFDBraveryTransformer.patchWolf(node);
                break;
            }
            case "net/minecraft/entity/Entity": {
                FFDBraveryTransformer.injectReturn(FFDBraveryTransformer.method(node, "getPortalCooldown", "func_82147_ab", "()I"), 172, "portalCooldown", "(I" + entity + ")I", 0);
                FFDBraveryTransformer.injectReturn(FFDBraveryTransformer.method(node, "getMaxInPortalTime", "func_82145_z", "()I"), 172, "portalEntryDelay", "(I" + entity + ")I", 0);
                break;
            }
            case "net/minecraft/block/BlockSlime": {
                MethodNode fall = FFDBraveryTransformer.method(node, "onFallenUpon", "func_180658_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;" + entity + "F)V");
                for (AbstractInsnNode insn : fall.instructions.toArray()) {
                    MethodInsnNode call;
                    if (!(insn instanceof MethodInsnNode) || (call = (MethodInsnNode)insn).getOpcode() != 183 || !fall.desc.equals(call.desc)) continue;
                    InsnList skipDamage = new InsnList();
                    skipDamage.add((AbstractInsnNode)new InsnNode(87));
                    skipDamage.add((AbstractInsnNode)new InsnNode(88));
                    skipDamage.add((AbstractInsnNode)new InsnNode(88));
                    fall.instructions.insertBefore((AbstractInsnNode)call, skipDamage);
                    fall.instructions.remove((AbstractInsnNode)call);
                    break block8;
                }
                break;
            }
            case "net/minecraft/block/BlockMobSpawner": {
                FFDBraveryTransformer.addSpawnerSounds(node);
                break;
            }
            case "net/minecraft/item/Item": {
                String rarity = "Lnet/minecraftforge/common/IRarity;";
                FFDBraveryTransformer.injectReturn(FFDBraveryTransformer.method(node, "getForgeRarity", "getForgeRarity", "(" + stack + ")" + rarity), 176, "forgeRarity", "(" + rarity + stack + ")" + rarity, 1);
                break;
            }
            case "net/minecraft/item/ItemStack": {
                FFDBraveryTransformer.injectReturn(FFDBraveryTransformer.method(node, "getRarity", "func_77953_t", "()Lnet/minecraft/item/EnumRarity;"), 176, "rarity", "(Lnet/minecraft/item/EnumRarity;" + stack + ")" + RARITY, 0);
                break;
            }
            default: {
                if (!PROJECTILES.contains(node.name)) {
                    return bytes;
                }
                MethodNode update = FFDBraveryTransformer.method(node, "onUpdate", "func_70071_h_", "()V");
                InsnList before = new InsnList();
                before.add((AbstractInsnNode)new VarInsnNode(25, 0));
                before.add((AbstractInsnNode)FFDBraveryTransformer.hook("beforeProjectileTick", "(" + entity + ")V"));
                update.instructions.insert(before);
                FFDBraveryTransformer.injectReturn(update, 177, "afterProjectileTick", "(" + entity + ")V", 0);
            }
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static void addSpawnerSounds(ClassNode node) {
        String soundType = "Lnet/minecraft/block/SoundType;";
        MethodNode sound = new MethodNode(1, "getSoundType", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;)" + soundType, null, null);
        sound.instructions.add((AbstractInsnNode)new FieldInsnNode(178, "xy177/farmersfuturedelight/common/registry/FFDSounds", "SPAWNER", soundType));
        sound.instructions.add((AbstractInsnNode)new InsnNode(176));
        node.methods.add(sound);
    }

    private static void patchWolf(ClassNode node) {
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode insn : method.instructions.toArray()) {
                if (!(insn instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)insn;
                if (!"()Z".equals(call.desc) || !"isWolfsFavoriteMeat".equals(call.name) && !"func_77845_h".equals(call.name)) continue;
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)FFDBraveryTransformer.hook("wolfFood", "(Lnet/minecraft/item/ItemFood;)Z"));
            }
        }
    }

    private static void injectReturn(MethodNode method, int opcode, String name, String descriptor, int ... locals) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (insn.getOpcode() != opcode) continue;
            InsnList instructions = new InsnList();
            for (int local : locals) {
                instructions.add((AbstractInsnNode)new VarInsnNode(25, local));
            }
            instructions.add((AbstractInsnNode)FFDBraveryTransformer.hook(name, descriptor));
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
        return new MethodInsnNode(184, RULES, name, descriptor, false);
    }
}

