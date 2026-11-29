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
 *  org.objectweb.asm.tree.LdcInsnNode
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
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

final class FFDBraveryClientTransformer {
    private static final String MC = "net/minecraft/client/Minecraft";
    private static final String MENU = "net/minecraft/client/gui/GuiMainMenu";
    private static final String WORLDS = "net/minecraft/client/gui/GuiListWorldSelectionEntry";
    private static final String CONTAINER = "net/minecraft/client/gui/inventory/GuiContainer";
    private static final String CREATIVE = "net/minecraft/client/gui/inventory/GuiContainerCreative";
    private static final String BOOK = "net/minecraft/client/gui/recipebook/GuiRecipeBook";
    private static final String BIPED = "net/minecraft/client/model/ModelBiped";
    private static final String BUILTIN_ITEM = "net/minecraft/client/renderer/tileentity/TileEntityItemStackRenderer";
    private static final String SHIELD = "net/minecraft/client/model/ModelShield";
    private static final String RENDER_ITEM = "net/minecraft/client/renderer/RenderItem";
    private static final String BAKED_MODEL = "Lnet/minecraft/client/renderer/block/model/IBakedModel;";
    private static final String STACK = "Lnet/minecraft/item/ItemStack;";
    private static final String RECIPE = "Lnet/minecraft/item/crafting/IRecipe;";
    private static final String TEXT = "Lnet/minecraft/client/gui/GuiTextField;";
    private static final String SLOT = "Lnet/minecraft/inventory/Slot;";
    private static final String CLICK = "Lnet/minecraft/inventory/ClickType;";
    private static final String HOOKS = "xy177/farmersfuturedelight/client/FFDBraveryClient";
    private static final Set<String> CLASSES = new HashSet<String>(Arrays.asList("net/minecraft/client/Minecraft", "net/minecraft/client/gui/GuiMainMenu", "net/minecraft/client/gui/GuiListWorldSelectionEntry", "net/minecraft/client/gui/inventory/GuiContainer", "net/minecraft/client/gui/inventory/GuiContainerCreative", "net/minecraft/client/gui/recipebook/GuiRecipeBook", "net/minecraft/client/model/ModelBiped", "net/minecraft/client/renderer/tileentity/TileEntityItemStackRenderer", "net/minecraft/client/renderer/RenderItem"));

    private FFDBraveryClientTransformer() {
    }

    static boolean handles(String name) {
        return name != null && CLASSES.contains(name.replace('.', '/'));
    }

    static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        block11 : switch (node.name) {
            case "net/minecraft/client/Minecraft": {
                MethodNode limit = FFDBraveryClientTransformer.method(node, "getLimitFramerate", "func_90020_K", "()I");
                for (AbstractInsnNode insn : limit.instructions.toArray()) {
                    if (insn.getOpcode() != 172) continue;
                    limit.instructions.insertBefore(insn, (AbstractInsnNode)FFDBraveryClientTransformer.call("limitFramerate", "(I)I"));
                }
                break;
            }
            case "net/minecraft/client/gui/GuiMainMenu": {
                FFDBraveryClientTransformer.patchSplash(FFDBraveryClientTransformer.method(node, "drawScreen", "func_73863_a", "(IIF)V"));
                break;
            }
            case "net/minecraft/client/gui/GuiListWorldSelectionEntry": {
                FFDBraveryClientTransformer.patchRecovery(node);
                break;
            }
            case "net/minecraft/client/gui/inventory/GuiContainer": {
                MethodNode screen = FFDBraveryClientTransformer.method(node, "drawScreen", "func_73863_a", "(IIF)V");
                for (AbstractInsnNode insn : screen.instructions.toArray()) {
                    if (!(insn instanceof LdcInsnNode) || !Integer.valueOf(-2130706433).equals(((LdcInsnNode)insn).cst)) continue;
                    ((LdcInsnNode)insn).cst = 1222633179;
                }
                break;
            }
            case "net/minecraft/client/gui/inventory/GuiContainerCreative": {
                MethodNode click = FFDBraveryClientTransformer.method(node, "handleMouseClick", "func_184098_a", "(Lnet/minecraft/inventory/Slot;IILnet/minecraft/inventory/ClickType;)V");
                InsnList throttle = new InsnList();
                throttle.add((AbstractInsnNode)new VarInsnNode(25, 1));
                throttle.add((AbstractInsnNode)new VarInsnNode(21, 2));
                throttle.add((AbstractInsnNode)new VarInsnNode(21, 3));
                throttle.add((AbstractInsnNode)new VarInsnNode(25, 4));
                throttle.add((AbstractInsnNode)FFDBraveryClientTransformer.call("throttleCreativeDrop", "(Lnet/minecraft/inventory/Slot;IILnet/minecraft/inventory/ClickType;)Z"));
                FFDBraveryClientTransformer.guard(click, throttle, false);
                break;
            }
            case "net/minecraft/client/gui/recipebook/GuiRecipeBook": {
                FFDBraveryClientTransformer.patchRecipeBook(node);
                break;
            }
            case "net/minecraft/client/renderer/RenderItem": {
                MethodNode guiItem = FFDBraveryClientTransformer.method(node, "renderItemModelIntoGUI", "func_191962_a", "(Lnet/minecraft/item/ItemStack;IILnet/minecraft/client/renderer/block/model/IBakedModel;)V");
                for (AbstractInsnNode insn : guiItem.instructions.toArray()) {
                    if (!(insn instanceof MethodInsnNode)) continue;
                    MethodInsnNode renderCall = (MethodInsnNode)insn;
                    if (!RENDER_ITEM.equals(renderCall.owner) || !"renderItem".equals(renderCall.name) && !"func_180454_a".equals(renderCall.name) || !"(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/IBakedModel;)V".equals(renderCall.desc)) continue;
                    guiItem.instructions.set((AbstractInsnNode)renderCall, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/client/BundleClientEvents", "renderBundleGuiModel", "(Lnet/minecraft/client/renderer/RenderItem;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/IBakedModel;)V", false));
                }
                break;
            }
            case "net/minecraft/client/model/ModelBiped": {
                MethodNode pose = FFDBraveryClientTransformer.method(node, "setRotationAngles", "func_78087_a", "(FFFFFFLnet/minecraft/entity/Entity;)V");
                for (AbstractInsnNode insn : pose.instructions.toArray()) {
                    if (insn.getOpcode() != 177) continue;
                    InsnList shield = new InsnList();
                    shield.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    shield.add((AbstractInsnNode)new VarInsnNode(25, 7));
                    shield.add((AbstractInsnNode)FFDBraveryClientTransformer.call("poseShield", "(Lnet/minecraft/client/model/ModelBiped;Lnet/minecraft/entity/Entity;)V"));
                    pose.instructions.insertBefore(insn, shield);
                }
                break;
            }
            case "net/minecraft/client/renderer/tileentity/TileEntityItemStackRenderer": {
                MethodNode render = FFDBraveryClientTransformer.method(node, "renderByItem", "func_192838_a", "(Lnet/minecraft/item/ItemStack;F)V");
                for (AbstractInsnNode insn : render.instructions.toArray()) {
                    if (!(insn instanceof MethodInsnNode) || !SHIELD.equals(((MethodInsnNode)insn).owner) || !"()V".equals(((MethodInsnNode)insn).desc)) continue;
                    render.instructions.insertBefore(insn, (AbstractInsnNode)new VarInsnNode(25, 1));
                    render.instructions.set(insn, (AbstractInsnNode)FFDBraveryClientTransformer.call("renderShield", "(Lnet/minecraft/client/model/ModelShield;Lnet/minecraft/item/ItemStack;)V"));
                    break block11;
                }
                break;
            }
            default: {
                return bytes;
            }
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static void patchSplash(MethodNode draw) {
        FieldInsnNode lastRead = null;
        for (AbstractInsnNode insn : draw.instructions.toArray()) {
            if (!(insn instanceof FieldInsnNode) || insn.getOpcode() != 180) continue;
            FieldInsnNode field = (FieldInsnNode)insn;
            if (!"splashText".equals(field.name) && !"field_73975_c".equals(field.name)) continue;
            lastRead = field;
        }
        if (lastRead != null) {
            draw.instructions.insert(lastRead, (AbstractInsnNode)FFDBraveryClientTransformer.call("splash", "(Ljava/lang/String;)Ljava/lang/String;"));
        }
    }

    private static void patchRecovery(ClassNode node) {
        MethodNode join = FFDBraveryClientTransformer.method(node, "joinWorld", "func_186774_a", "()V");
        String summary = "Lnet/minecraft/world/storage/WorldSummary;";
        String screen = "Lnet/minecraft/client/gui/GuiWorldSelection;";
        InsnList recovery = new InsnList();
        recovery.add((AbstractInsnNode)new VarInsnNode(25, 0));
        recovery.add((AbstractInsnNode)new VarInsnNode(25, 0));
        recovery.add((AbstractInsnNode)FFDBraveryClientTransformer.field(node, "worldSummary", "field_186786_g", summary));
        recovery.add((AbstractInsnNode)new VarInsnNode(25, 0));
        recovery.add((AbstractInsnNode)FFDBraveryClientTransformer.field(node, "worldSelScreen", "field_186785_f", screen));
        recovery.add((AbstractInsnNode)FFDBraveryClientTransformer.call("openRecovery", "(Lnet/minecraft/client/gui/GuiListWorldSelectionEntry;" + summary + screen + ")Z"));
        FFDBraveryClientTransformer.guard(join, recovery, false);
    }

    private static void patchRecipeBook(ClassNode node) {
        for (Object method : node.methods) {
            for (AbstractInsnNode insn : ((MethodNode)method).instructions.toArray()) {
                if (!(insn instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)insn;
                if (!"()Lnet/minecraft/item/crafting/IRecipe;".equals(call.desc) || !"net/minecraft/client/gui/recipebook/RecipeBookPage".equals(call.owner)) continue;
                InsnList remember = new InsnList();
                remember.add((AbstractInsnNode)new InsnNode(89));
                remember.add((AbstractInsnNode)new VarInsnNode(25, 0));
                remember.add((AbstractInsnNode)new InsnNode(95));
                remember.add((AbstractInsnNode)FFDBraveryClientTransformer.call("rememberRecipe", "(Lnet/minecraft/client/gui/recipebook/GuiRecipeBook;Lnet/minecraft/item/crafting/IRecipe;)V"));
                ((MethodNode)method).instructions.insert(insn, remember);
            }
        }
        MethodNode key = null;
        for (MethodNode method : node.methods) {
            if (!"(CI)Z".equals(method.desc)) continue;
            key = method;
            break;
        }
        if (key == null) {
            throw new IllegalStateException("Missing recipe book keyboard handler");
        }
        InsnList repeat = new InsnList();
        repeat.add((AbstractInsnNode)new VarInsnNode(25, 0));
        repeat.add((AbstractInsnNode)new VarInsnNode(25, 0));
        repeat.add((AbstractInsnNode)FFDBraveryClientTransformer.field(node, "searchBar", "field_193962_q", TEXT));
        repeat.add((AbstractInsnNode)new VarInsnNode(21, 2));
        repeat.add((AbstractInsnNode)FFDBraveryClientTransformer.call("repeatRecipe", "(Lnet/minecraft/client/gui/recipebook/GuiRecipeBook;Lnet/minecraft/client/gui/GuiTextField;I)Z"));
        FFDBraveryClientTransformer.guard(key, repeat, true);
    }

    private static void guard(MethodNode method, InsnList check, boolean returnBoolean) {
        LabelNode proceed = new LabelNode();
        check.add((AbstractInsnNode)new JumpInsnNode(153, proceed));
        if (returnBoolean) {
            check.add((AbstractInsnNode)new InsnNode(4));
        }
        check.add((AbstractInsnNode)new InsnNode(returnBoolean ? 172 : 177));
        check.add((AbstractInsnNode)proceed);
        check.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        method.instructions.insert(check);
    }

    private static FieldInsnNode field(ClassNode node, String name, String srg, String descriptor) {
        return node.fields.stream().filter(field -> descriptor.equals(field.desc) && (name.equals(field.name) || srg.equals(field.name))).findFirst().map(field -> new FieldInsnNode(180, node.name, field.name, field.desc)).orElseThrow(() -> new IllegalStateException("Missing field " + node.name + "." + name));
    }

    private static MethodNode method(ClassNode node, String name, String srg, String descriptor) {
        for (MethodNode method : node.methods) {
            if (!method.desc.equals(descriptor) || !name.equals(method.name) && !srg.equals(method.name)) continue;
            return method;
        }
        throw new IllegalStateException("Missing method " + node.name + "." + name + descriptor);
    }

    private static MethodInsnNode call(String name, String descriptor) {
        return new MethodInsnNode(184, HOOKS, name, descriptor, false);
    }
}

