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
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDSoulFireTransformer
implements IClassTransformer {
    private static final String HOOK = "xy177/farmersfuturedelight/core/FFDSoulFireHooks";

    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null || !"net.minecraft.block.BlockFire".equals(transformedName) && !"net.minecraft.block.BlockSkull".equals(transformedName) && !"net.minecraft.world.World".equals(transformedName) && !"net.minecraft.entity.Entity".equals(transformedName)) {
            return bytes;
        }
        ClassReader reader = new ClassReader(bytes);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        boolean changed = false;
        boolean mapped = node.methods.stream().anyMatch(method -> method.name.startsWith("func_"));
        for (MethodNode method2 : node.methods) {
            if ("net.minecraft.block.BlockFire".equals(transformedName)) {
                boolean tick;
                if ("isCollidable".equals(method2.name) || "func_149703_v".equals(method2.name)) {
                    method2.instructions.clear();
                    method2.tryCatchBlocks.clear();
                    if (method2.localVariables != null) {
                        method2.localVariables.clear();
                    }
                    method2.instructions.add((AbstractInsnNode)new InsnNode(4));
                    method2.instructions.add((AbstractInsnNode)new InsnNode(172));
                    changed = true;
                    continue;
                }
                boolean placement = "canPlaceBlockAt".equals(method2.name) || "func_176196_c".equals(method2.name);
                int added = "onBlockAdded".equals(method2.name) || "func_176213_c".equals(method2.name) ? 1 : 0;
                int neighbor = "neighborChanged".equals(method2.name) || "func_189540_a".equals(method2.name) ? 1 : 0;
                boolean bl = tick = "updateTick".equals(method2.name) || "func_180650_b".equals(method2.name);
                if (!placement && added == 0 && neighbor == 0 && !tick) continue;
                int world = neighbor != 0 ? 2 : 1;
                int position = neighbor != 0 ? 3 : 2;
                LabelNode original = new LabelNode();
                InsnList entry = new InsnList();
                entry.add((AbstractInsnNode)new VarInsnNode(25, world));
                entry.add((AbstractInsnNode)new VarInsnNode(25, position));
                entry.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, placement ? "canPlaceFire" : "convertFire", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false));
                entry.add((AbstractInsnNode)new JumpInsnNode(153, original));
                if (placement) {
                    entry.add((AbstractInsnNode)new InsnNode(4));
                }
                entry.add((AbstractInsnNode)new InsnNode(placement ? 172 : 177));
                entry.add((AbstractInsnNode)original);
                entry.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
                method2.instructions.insert(entry);
                changed = true;
                continue;
            }
            if ("net.minecraft.block.BlockSkull".equals(transformedName)) {
                for (AbstractInsnNode instruction : method2.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!"net/minecraft/block/state/pattern/BlockStateMatcher".equals(call.owner) || !"forBlock".equals(call.name) && !"func_177638_a".equals(call.name)) continue;
                    method2.instructions.insert((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, HOOK, "witherBase", "(Lcom/google/common/base/Predicate;)Lcom/google/common/base/Predicate;", false));
                    changed = true;
                }
                continue;
            }
            if ("net.minecraft.world.World".equals(transformedName) && ("setBlockState".equals(method2.name) || "func_180501_a".equals(method2.name)) && "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z".equals(method2.desc)) {
                InsnList entry = new InsnList();
                entry.add((AbstractInsnNode)new VarInsnNode(25, 0));
                entry.add((AbstractInsnNode)new VarInsnNode(25, 1));
                entry.add((AbstractInsnNode)new VarInsnNode(25, 2));
                entry.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "placementState", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false));
                entry.add((AbstractInsnNode)new VarInsnNode(58, 2));
                method2.instructions.insert(entry);
                changed = true;
                continue;
            }
            if ("net.minecraft.world.World".equals(transformedName) && ("extinguishFire".equals(method2.name) || "func_175719_a".equals(method2.name))) {
                LabelNode original = new LabelNode();
                InsnList entry = new InsnList();
                for (int local = 0; local <= 3; ++local) {
                    entry.add((AbstractInsnNode)new VarInsnNode(25, local));
                }
                entry.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "extinguishFire", "(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z", false));
                entry.add((AbstractInsnNode)new JumpInsnNode(153, original));
                entry.add((AbstractInsnNode)new InsnNode(4));
                entry.add((AbstractInsnNode)new InsnNode(172));
                entry.add((AbstractInsnNode)original);
                entry.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
                method2.instructions.insert(entry);
                changed = true;
                continue;
            }
            if (!"net.minecraft.entity.Entity".equals(transformedName)) continue;
            for (AbstractInsnNode instruction : method2.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"dealFireDamage".equals(call.name) && !"func_70081_e".equals(call.name) || !"(I)V".equals(call.desc)) continue;
                InsnList damage = new InsnList();
                damage.add((AbstractInsnNode)new VarInsnNode(25, 0));
                damage.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "fireDamage", "(ILnet/minecraft/entity/Entity;)I", false));
                method2.instructions.insertBefore((AbstractInsnNode)call, damage);
                changed = true;
            }
        }
        if ("net.minecraft.block.BlockFire".equals(transformedName)) {
            FFDSoulFireTransformer.addShapeMethod(node, mapped ? "func_185496_a" : "getBoundingBox", "fireBounds", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/AxisAlignedBB;", 3);
            FFDSoulFireTransformer.addShapeMethod(node, mapped ? "func_180636_a" : "collisionRayTrace", "fireRayTrace", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/RayTraceResult;", 5);
            changed = true;
        }
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(reader, 1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static void addShapeMethod(ClassNode node, String name, String hook, String descriptor, int arguments) {
        if (node.methods.stream().anyMatch(method -> method.name.equals(name) && method.desc.equals(descriptor))) {
            return;
        }
        MethodNode method2 = new MethodNode(1, name, descriptor, null, null);
        for (int argument = 1; argument <= arguments; ++argument) {
            method2.instructions.add((AbstractInsnNode)new VarInsnNode(25, argument));
        }
        method2.instructions.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, hook, descriptor, false));
        method2.instructions.add((AbstractInsnNode)new InsnNode(176));
        node.methods.add(method2);
    }
}

