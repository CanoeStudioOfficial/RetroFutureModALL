/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  net.minecraftforge.fml.relauncher.FMLLaunchHandler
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
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDCreativeInventoryTransformer
implements IClassTransformer {
    private static final String HOOK = "xy177/farmersfuturedelight/client/FFDCreativeInventory";
    private static final String TAB = "net/minecraft/creativetab/CreativeTabs";
    private static final String LIST = "net/minecraft/util/NonNullList";

    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        String target = transformedName == null ? name : transformedName;
        boolean tabs = "net.minecraft.creativetab.CreativeTabs".equals(target);
        boolean item = "net.minecraft.item.Item".equals(target);
        boolean banner = "net.minecraft.item.ItemBanner".equals(target);
        boolean dedicated = "xy177.farmersfuturedelight.common.FFDCreativeTab".equals(target);
        boolean gui = "net.minecraft.client.gui.inventory.GuiContainerCreative".equals(target);
        if (!(tabs || item || banner || dedicated || gui)) {
            return bytes;
        }
        if (!FMLLaunchHandler.side().isClient()) {
            return bytes;
        }
        ClassReader reader = new ClassReader(bytes);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        boolean changed = false;
        for (MethodNode method : node.methods) {
            if (banner && ("getSubItems".equals(method.name) || "func_150895_a".equals(method.name)) && "(Lnet/minecraft/creativetab/CreativeTabs;Lnet/minecraft/util/NonNullList;)V".equals(method.desc)) {
                InsnList hook = new InsnList();
                hook.add((AbstractInsnNode)new VarInsnNode(25, 1));
                hook.add((AbstractInsnNode)new VarInsnNode(25, 2));
                hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "addOminousBanner", "(Lnet/minecraft/creativetab/CreativeTabs;Lnet/minecraft/util/NonNullList;)V", false));
                method.instructions.insert(hook);
                changed = true;
            }
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                InsnList hook;
                if (item && instruction.getOpcode() == 176 && "getCreativeTabs".equals(method.name) && "()[Lnet/minecraft/creativetab/CreativeTabs;".equals(method.desc)) {
                    method.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDDeferredCreativeTab", "registeredItemTabs", "([Lnet/minecraft/creativetab/CreativeTabs;)[Lnet/minecraft/creativetab/CreativeTabs;", false));
                    changed = true;
                }
                if (gui && instruction instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (TAB.equals(call.owner) && "getTabPage".equals(call.name) && "()I".equals(call.desc)) {
                        call.setOpcode(184);
                        call.owner = HOOK;
                        call.name = "pageOf";
                        call.desc = "(Lnet/minecraft/creativetab/CreativeTabs;)I";
                        changed = true;
                    }
                    if ("net/minecraft/item/Item".equals(call.owner) && ("getCreativeTab".equals(call.name) || "func_77640_w".equals(call.name)) && ("renderToolTip".equals(method.name) || "func_146285_a".equals(method.name))) {
                        InsnList hook2 = new InsnList();
                        hook2.add((AbstractInsnNode)new VarInsnNode(25, 1));
                        hook2.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "displayTab", "(Lnet/minecraft/creativetab/CreativeTabs;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/creativetab/CreativeTabs;", false));
                        method.instructions.insert(instruction, hook2);
                        changed = true;
                    }
                    if ("java/util/Arrays".equals(call.owner) && "copyOfRange".equals(call.name) && "([Ljava/lang/Object;II)[Ljava/lang/Object;".equals(call.desc)) {
                        call.owner = HOOK;
                        call.name = "pageTabs";
                        changed = true;
                    }
                }
                if ((tabs || dedicated) && instruction.getOpcode() == 177 && ("displayAllRelevantItems".equals(method.name) || "func_78018_a".equals(method.name)) && "(Lnet/minecraft/util/NonNullList;)V".equals(method.desc)) {
                    hook = new InsnList();
                    hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    hook.add((AbstractInsnNode)new VarInsnNode(25, 1));
                    hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "afterDisplay", "(Lnet/minecraft/creativetab/CreativeTabs;Lnet/minecraft/util/NonNullList;)V", false));
                    method.instructions.insertBefore(instruction, hook);
                    changed = true;
                }
                if (tabs && instruction.getOpcode() == 176 && ("getTranslatedTabLabel".equals(method.name) || "func_78024_c".equals(method.name))) {
                    hook = new InsnList();
                    hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "tabLabel", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;)Ljava/lang/String;", false));
                    method.instructions.insertBefore(instruction, hook);
                    changed = true;
                }
                if (tabs && instruction.getOpcode() == 176 && ("getIconItemStack".equals(method.name) || "func_151244_d".equals(method.name))) {
                    hook = new InsnList();
                    hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "tabIcon", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/creativetab/CreativeTabs;)Lnet/minecraft/item/ItemStack;", false));
                    method.instructions.insertBefore(instruction, hook);
                    changed = true;
                }
                if (!tabs || instruction.getOpcode() != 172 || !"getTabPage".equals(method.name)) continue;
                hook = new InsnList();
                hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "tabPage", "(ILnet/minecraft/creativetab/CreativeTabs;)I", false));
                method.instructions.insertBefore(instruction, hook);
                changed = true;
            }
        }
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(reader, 1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}

