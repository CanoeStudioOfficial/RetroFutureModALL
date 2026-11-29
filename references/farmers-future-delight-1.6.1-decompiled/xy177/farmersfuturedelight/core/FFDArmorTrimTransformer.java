/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  org.apache.logging.log4j.LogManager
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDArmorTrimTransformer
implements IClassTransformer {
    private static final String MODEL = "net/minecraft/client/model/ModelBase";
    private static final String SLOT = "Lnet/minecraft/inventory/EntityEquipmentSlot;";
    private static final String RENDER = "(Lnet/minecraft/entity/Entity;FFFFFF)V";
    private static final String HOOK = "xy177/farmersfuturedelight/client/render/ArmorTrimRenderer";

    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null || !"net.minecraft.client.renderer.entity.layers.LayerArmorBase".equals(transformedName == null ? name : transformedName)) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        for (MethodNode method : node.methods) {
            if (!"(Lnet/minecraft/entity/EntityLivingBase;FFFFFFFLnet/minecraft/inventory/EntityEquipmentSlot;)V".equals(method.desc)) continue;
            AbstractInsnNode lastRender = null;
            for (AbstractInsnNode abstractInsnNode : method.instructions.toArray()) {
                if (!(abstractInsnNode instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)abstractInsnNode;
                if (HOOK.equals(call.owner)) {
                    return bytes;
                }
                if (!MODEL.equals(call.owner) || !RENDER.equals(call.desc) || !"render".equals(call.name) && !"func_78088_a".equals(call.name)) continue;
                lastRender = call;
            }
            if (lastRender == null) continue;
            VarInsnNode[] args = new VarInsnNode[8];
            AbstractInsnNode previous = lastRender;
            for (int i = args.length - 1; i >= 0; --i) {
                while ((previous = previous.getPrevious()) != null && previous.getOpcode() < 0) {
                }
                if (!(previous instanceof VarInsnNode) || previous.getOpcode() != (i < 2 ? 25 : 23)) break;
                args[i] = (VarInsnNode)previous;
            }
            if (args[0] == null) continue;
            InsnList overlay = new InsnList();
            overlay.add((AbstractInsnNode)new VarInsnNode(25, 9));
            for (VarInsnNode arg : args) {
                overlay.add((AbstractInsnNode)new VarInsnNode(arg.getOpcode(), arg.var));
            }
            overlay.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "render", "(Lnet/minecraft/inventory/EntityEquipmentSlot;Lnet/minecraft/client/model/ModelBase;" + RENDER.substring(1), false));
            method.instructions.insert(lastRender, overlay);
            ClassWriter classWriter = new ClassWriter(1);
            node.accept((ClassVisitor)classWriter);
            return classWriter.toByteArray();
        }
        LogManager.getLogger((String)"FFD").warn("No compatible humanoid armor layer for armor trim rendering");
        return bytes;
    }
}

