package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCArmorTrimTransformer
        implements IClassTransformer {
    private static final String MODEL =
            "net/minecraft/client/model/ModelBase";
    private static final String RENDER =
            "(Lnet/minecraft/entity/Entity;FFFFFF)V";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/client/render/ArmorTrimRenderer";

    @Override
    public byte[] transform(String name, String transformedName,
                            byte[] bytes) {
        String target = transformedName == null ? name : transformedName;
        if (bytes == null || !"net.minecraft.client.renderer.entity.layers.LayerArmorBase"
                .equals(target)) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        for (MethodNode method : node.methods) {
            if (!"(Lnet/minecraft/entity/EntityLivingBase;FFFFFFFLnet/minecraft/inventory/EntityEquipmentSlot;)V"
                    .equals(method.desc)) {
                continue;
            }
            AbstractInsnNode lastRender = null;
            for (AbstractInsnNode instruction
                    : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (HOOK.equals(call.owner)) {
                    return bytes;
                }
                if (MODEL.equals(call.owner) && RENDER.equals(call.desc)
                        && ("render".equals(call.name)
                        || "func_78088_a".equals(call.name))) {
                    lastRender = call;
                }
            }
            if (lastRender == null) {
                continue;
            }
            VarInsnNode[] args = new VarInsnNode[8];
            AbstractInsnNode previous = lastRender;
            for (int i = args.length - 1; i >= 0; i--) {
                do {
                    previous = previous.getPrevious();
                } while (previous != null && previous.getOpcode() < 0);
                if (!(previous instanceof VarInsnNode)
                        || previous.getOpcode() != (i < 2 ? 25 : 23)) {
                    break;
                }
                args[i] = (VarInsnNode) previous;
            }
            if (args[0] == null) {
                continue;
            }
            InsnList overlay = new InsnList();
            overlay.add(new VarInsnNode(25, 9));
            for (VarInsnNode arg : args) {
                overlay.add(new VarInsnNode(arg.getOpcode(), arg.var));
            }
            overlay.add(new MethodInsnNode(184, HOOK, "render",
                    "(Lnet/minecraft/inventory/EntityEquipmentSlot;"
                            + "Lnet/minecraft/client/model/ModelBase;"
                            + RENDER.substring(1), false));
            method.instructions.insert(lastRender, overlay);
            ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            node.accept(writer);
            return writer.toByteArray();
        }
        LogManager.getLogger("RetroFuture").warn(
                "No compatible humanoid armor layer for armor trim rendering");
        return bytes;
    }
}
