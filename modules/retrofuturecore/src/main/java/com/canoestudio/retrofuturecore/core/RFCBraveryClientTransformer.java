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
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class RFCBraveryClientTransformer
        implements IClassTransformer {
    private static final String MINECRAFT = "net/minecraft/client/Minecraft";
    private static final String MAIN_MENU =
            "net/minecraft/client/gui/GuiMainMenu";
    private static final String WORLD_SELECTION =
            "net/minecraft/client/gui/GuiListWorldSelectionEntry";
    private static final String CONTAINER =
            "net/minecraft/client/gui/inventory/GuiContainer";
    private static final String CREATIVE =
            "net/minecraft/client/gui/inventory/GuiContainerCreative";
    private static final String RECIPE_BOOK =
            "net/minecraft/client/gui/recipebook/GuiRecipeBook";
    private static final String BIPED =
            "net/minecraft/client/model/ModelBiped";
    private static final String ITEM_STACK_RENDERER =
            "net/minecraft/client/renderer/tileentity/"
                    + "TileEntityItemStackRenderer";
    private static final String SHIELD =
            "net/minecraft/client/model/ModelShield";
    private static final String HOOKS =
            "com/canoestudio/retrofuturecore/client/RFCBraveryClient";
    private static final Set<String> CLASSES = new HashSet<>(Arrays.asList(
            MINECRAFT, MAIN_MENU, WORLD_SELECTION, CONTAINER, CREATIVE,
            RECIPE_BOOK, BIPED, ITEM_STACK_RENDERER));

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        String target = transformedName == null ? name : transformedName;
        String key = target == null ? null : target.replace('.', '/');
        if (bytes == null || !CLASSES.contains(key)) return bytes;

        ClassNode node = new ClassNode(Opcodes.ASM5);
        ClassReader reader = new ClassReader(bytes);
        reader.accept(node, 0);
        switch (key) {
            case MINECRAFT:
                patchFramerate(node);
                break;
            case MAIN_MENU:
                patchSplash(method(node, "drawScreen", "func_73863_a",
                        "(IIF)V"));
                break;
            case WORLD_SELECTION:
                patchRecovery(node);
                break;
            case CONTAINER:
                patchContainerColor(method(node, "drawScreen", "func_73863_a",
                        "(IIF)V"));
                break;
            case CREATIVE:
                patchCreativeThrottle(node);
                break;
            case RECIPE_BOOK:
                patchRecipeBook(node);
                break;
            case BIPED:
                patchShieldPose(node);
                break;
            case ITEM_STACK_RENDERER:
                patchShieldRenderer(node);
                break;
            default:
                return bytes;
        }
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private static void patchFramerate(ClassNode node) {
        MethodNode framerate = method(node, "getLimitFramerate",
                "func_90020_K", "()I");
        int patched = 0;
        for (AbstractInsnNode instruction : framerate.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.IRETURN) continue;
            framerate.instructions.insertBefore(instruction,
                    call("limitFramerate", "(I)I"));
            patched++;
        }
        if (patched == 0) {
            throw new IllegalStateException("Missing framerate return");
        }
    }

    private static void patchSplash(MethodNode draw) {
        FieldInsnNode lastRead = null;
        for (AbstractInsnNode instruction : draw.instructions.toArray()) {
            if (!(instruction instanceof FieldInsnNode)
                    || instruction.getOpcode() != Opcodes.GETFIELD) {
                continue;
            }
            FieldInsnNode field = (FieldInsnNode) instruction;
            if (!"splashText".equals(field.name)
                    && !"field_73975_c".equals(field.name)) {
                continue;
            }
            lastRead = field;
        }
        if (lastRead != null) {
            draw.instructions.insert(lastRead,
                    call("splash", "(Ljava/lang/String;)Ljava/lang/String;"));
        }
    }

    private static void patchContainerColor(MethodNode draw) {
        for (AbstractInsnNode instruction : draw.instructions.toArray()) {
            if (instruction instanceof LdcInsnNode
                    && Integer.valueOf(-2130706433)
                    .equals(((LdcInsnNode) instruction).cst)) {
                ((LdcInsnNode) instruction).cst = 1222633179;
            }
        }
    }

    private static void patchCreativeThrottle(ClassNode node) {
        MethodNode click = method(node, "handleMouseClick", "func_184098_a",
                "(Lnet/minecraft/inventory/Slot;II"
                        + "Lnet/minecraft/inventory/ClickType;)V");
        InsnList check = new InsnList();
        check.add(new VarInsnNode(Opcodes.ALOAD, 1));
        check.add(new VarInsnNode(Opcodes.ILOAD, 2));
        check.add(new VarInsnNode(Opcodes.ILOAD, 3));
        check.add(new VarInsnNode(Opcodes.ALOAD, 4));
        check.add(call("throttleCreativeDrop",
                "(Lnet/minecraft/inventory/Slot;II"
                        + "Lnet/minecraft/inventory/ClickType;)Z"));
        guard(click, check, false);
    }

    private static void patchRecipeBook(ClassNode node) {
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction
                    : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (!"()Lnet/minecraft/item/crafting/IRecipe;"
                        .equals(call.desc)
                        || !"net/minecraft/client/gui/recipebook/"
                        .concat("RecipeBookPage").equals(call.owner)) {
                    continue;
                }
                InsnList remember = new InsnList();
                remember.add(new InsnNode(Opcodes.DUP));
                remember.add(new VarInsnNode(Opcodes.ALOAD, 0));
                remember.add(new InsnNode(Opcodes.SWAP));
                remember.add(call("rememberRecipe",
                        "(Lnet/minecraft/client/gui/recipebook/GuiRecipeBook;"
                                + "Lnet/minecraft/item/crafting/IRecipe;)V"));
                method.instructions.insert(instruction, remember);
            }
        }
        MethodNode key = null;
        for (MethodNode method : node.methods) {
            if ("(CI)Z".equals(method.desc)) {
                key = method;
                break;
            }
        }
        if (key == null) {
            throw new IllegalStateException(
                    "Missing recipe book keyboard handler");
        }
        InsnList repeat = new InsnList();
        repeat.add(new VarInsnNode(Opcodes.ALOAD, 0));
        repeat.add(new VarInsnNode(Opcodes.ALOAD, 0));
        repeat.add(field(node, "searchBar", "field_193962_q",
                "Lnet/minecraft/client/gui/GuiTextField;"));
        repeat.add(new VarInsnNode(Opcodes.ILOAD, 2));
        repeat.add(call("repeatRecipe",
                "(Lnet/minecraft/client/gui/recipebook/GuiRecipeBook;"
                        + "Lnet/minecraft/client/gui/GuiTextField;I)Z"));
        guard(key, repeat, true);
    }

    private static void patchRecovery(ClassNode node) {
        MethodNode join = method(node, "joinWorld", "func_186774_a", "()V");
        String summary = "Lnet/minecraft/world/storage/WorldSummary;";
        String screen = "Lnet/minecraft/client/gui/GuiWorldSelection;";
        InsnList recovery = new InsnList();
        recovery.add(new VarInsnNode(Opcodes.ALOAD, 0));
        recovery.add(new VarInsnNode(Opcodes.ALOAD, 0));
        recovery.add(field(node, "worldSummary", "field_186786_g", summary));
        recovery.add(new VarInsnNode(Opcodes.ALOAD, 0));
        recovery.add(field(node, "worldSelScreen", "field_186785_f", screen));
        recovery.add(call("openRecovery",
                "(Lnet/minecraft/client/gui/GuiListWorldSelectionEntry;"
                        + summary + screen + ")Z"));
        guard(join, recovery, false);
    }

    private static void patchShieldPose(ClassNode node) {
        MethodNode pose = method(node, "setRotationAngles", "func_78087_a",
                "(FFFFFFLnet/minecraft/entity/Entity;)V");
        int patched = 0;
        for (AbstractInsnNode instruction : pose.instructions.toArray()) {
            if (instruction.getOpcode() != Opcodes.RETURN) continue;
            InsnList shield = new InsnList();
            shield.add(new VarInsnNode(Opcodes.ALOAD, 0));
            shield.add(new VarInsnNode(Opcodes.ALOAD, 7));
            shield.add(call("poseShield",
                    "(Lnet/minecraft/client/model/ModelBiped;"
                            + "Lnet/minecraft/entity/Entity;)V"));
            pose.instructions.insertBefore(instruction, shield);
            patched++;
        }
        if (patched == 0) {
            throw new IllegalStateException("Missing biped return");
        }
    }

    private static void patchShieldRenderer(ClassNode node) {
        MethodNode render = method(node, "renderByItem", "func_192838_a",
                "(Lnet/minecraft/item/ItemStack;F)V");
        for (AbstractInsnNode instruction : render.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode) instruction;
            if (!SHIELD.equals(call.owner) || !"()V".equals(call.desc)) {
                continue;
            }
            render.instructions.insertBefore(instruction,
                    new VarInsnNode(Opcodes.ALOAD, 1));
            render.instructions.set(instruction, call("renderShield",
                    "(Lnet/minecraft/client/model/ModelShield;"
                            + "Lnet/minecraft/item/ItemStack;)V"));
            return;
        }
        throw new IllegalStateException("Missing shield renderer call");
    }

    private static void guard(MethodNode method, InsnList check,
                              boolean returnBoolean) {
        LabelNode proceed = new LabelNode();
        check.add(new JumpInsnNode(Opcodes.IFEQ, proceed));
        if (returnBoolean) check.add(new InsnNode(Opcodes.ICONST_1));
        check.add(new InsnNode(returnBoolean
                ? Opcodes.IRETURN : Opcodes.RETURN));
        check.add(proceed);
        check.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
        method.instructions.insert(check);
    }

    private static FieldInsnNode field(ClassNode node, String name,
                                       String srg, String descriptor) {
        for (org.objectweb.asm.tree.FieldNode field : node.fields) {
            if (descriptor.equals(field.desc)
                    && (name.equals(field.name) || srg.equals(field.name))) {
                return new FieldInsnNode(Opcodes.GETFIELD, node.name,
                        field.name, field.desc);
            }
        }
        throw new IllegalStateException(
                "Missing field " + node.name + "." + name);
    }

    private static MethodNode method(ClassNode node, String name, String srg,
                                     String descriptor) {
        for (MethodNode method : node.methods) {
            if (descriptor.equals(method.desc)
                    && (name.equals(method.name) || srg.equals(method.name))) {
                return method;
            }
        }
        throw new IllegalStateException(
                "Missing method " + node.name + "." + name + descriptor);
    }

    private static MethodInsnNode call(String name, String descriptor) {
        return new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS,
                name, descriptor, false);
    }
}
