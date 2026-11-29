package com.canoestudio.retrofuturecore.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public final class RFCBundleRenderTransformer
        implements IClassTransformer {
    private static final String RENDER_ITEM =
            "net.minecraft.client.renderer.RenderItem";
    private static final String GUI_DESCRIPTOR =
            "(Lnet/minecraft/item/ItemStack;II"
                    + "Lnet/minecraft/client/renderer/block/model/"
                    + "IBakedModel;)V";
    private static final String RENDER_DESCRIPTOR =
            "(Lnet/minecraft/item/ItemStack;"
                    + "Lnet/minecraft/client/renderer/block/model/"
                    + "IBakedModel;)V";
    private static final String HOOK =
            "com/canoestudio/retrofuturecore/client/"
                    + "RFCBundleClientBridge";

    @Override
    public byte[] transform(String name, String transformedName,
                            byte[] bytes) {
        String target =
                transformedName == null ? name : transformedName;
        if (bytes == null || !RENDER_ITEM.equals(target)) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        boolean changed = false;
        for (MethodNode method : node.methods) {
            if (!GUI_DESCRIPTOR.equals(method.desc)) {
                continue;
            }
            for (AbstractInsnNode instruction
                    : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) {
                    continue;
                }
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!RENDER_ITEM.equals(call.owner)
                        || !RENDER_DESCRIPTOR.equals(call.desc)
                        || !"renderItem".equals(call.name)
                        && !"func_180454_a".equals(call.name)) {
                    continue;
                }
                method.instructions.set(call, new MethodInsnNode(184,
                        HOOK, "renderBundleGuiModel",
                        "(Lnet/minecraft/client/renderer/RenderItem;"
                                + RENDER_DESCRIPTOR.substring(1), false));
                changed = true;
            }
        }
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept(writer);
        return writer.toByteArray();
    }
}
