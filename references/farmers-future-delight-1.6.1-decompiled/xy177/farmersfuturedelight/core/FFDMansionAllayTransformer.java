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
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.FrameNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import java.util.Arrays;
import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDMansionAllayTransformer
implements IClassTransformer {
    private static final String TARGET_CLASS = "net.minecraft.world.gen.structure.WoodlandMansionPieces$MansionTemplate";
    private static final String TEMPLATE_CLASS = "net.minecraft.world.gen.structure.StructureComponentTemplate";
    private static final String TARGET_METHOD_DESCRIPTOR = "(Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)V";
    private static final String HOOK_OWNER = "xy177/farmersfuturedelight/common/worldgen/FFDMansionAllayHooks";
    private static final String HOOK_NAME = "onDataMarker";
    private static final String HOOK_DESCRIPTOR = "(Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/World;Ljava/util/Random;)V";
    private static final String PLACE_DESCRIPTOR = "(Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)Z";
    private static final String PLACE_HOOK = "onTemplatePlaced";
    private static final String TEMPLATE_TYPE = "Lnet/minecraft/world/gen/structure/template/Template;";
    private static final String POSITION_TYPE = "Lnet/minecraft/util/math/BlockPos;";
    private static final String SETTINGS_TYPE = "Lnet/minecraft/world/gen/structure/template/PlacementSettings;";
    private static final String PLACE_HOOK_DESCRIPTOR = "(Lnet/minecraft/world/gen/structure/StructureComponentTemplate;Lnet/minecraft/world/World;Lnet/minecraft/world/gen/structure/StructureBoundingBox;Lnet/minecraft/world/gen/structure/template/Template;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/gen/structure/template/PlacementSettings;)V";

    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        boolean patched;
        if (basicClass == null || !TARGET_CLASS.equals(transformedName) && !TEMPLATE_CLASS.equals(transformedName)) {
            return basicClass;
        }
        ClassNode node = new ClassNode();
        new ClassReader(basicClass).accept((ClassVisitor)node, 8);
        boolean bl = patched = TEMPLATE_CLASS.equals(transformedName) ? FFDMansionAllayTransformer.patchPlacement(node) : FFDMansionAllayTransformer.patchMarker(node);
        if (!patched) {
            return basicClass;
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static boolean patchMarker(ClassNode node) {
        for (MethodNode method : node.methods) {
            if (!TARGET_METHOD_DESCRIPTOR.equals(method.desc)) continue;
            if (FFDMansionAllayTransformer.hasHook(method, HOOK_NAME)) {
                return false;
            }
            InsnList hook = new InsnList();
            hook.add((AbstractInsnNode)new VarInsnNode(25, 1));
            hook.add((AbstractInsnNode)new VarInsnNode(25, 2));
            hook.add((AbstractInsnNode)new VarInsnNode(25, 3));
            hook.add((AbstractInsnNode)new VarInsnNode(25, 4));
            hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK_OWNER, HOOK_NAME, HOOK_DESCRIPTOR, false));
            method.instructions.insert(hook);
            return true;
        }
        return false;
    }

    private static boolean patchPlacement(ClassNode node) {
        FieldNode template = FFDMansionAllayTransformer.fieldOfType(node, TEMPLATE_TYPE);
        FieldNode position = FFDMansionAllayTransformer.fieldOfType(node, POSITION_TYPE);
        FieldNode settings = FFDMansionAllayTransformer.fieldOfType(node, SETTINGS_TYPE);
        if (template == null || position == null || settings == null) {
            return false;
        }
        for (MethodNode method : node.methods) {
            if (!PLACE_DESCRIPTOR.equals(method.desc) || FFDMansionAllayTransformer.hasHook(method, PLACE_HOOK)) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction.getOpcode() != 172 || instruction.getPrevious() == null || instruction.getPrevious().getOpcode() != 4) continue;
                InsnList hook = new InsnList();
                hook.add((AbstractInsnNode)new VarInsnNode(25, 0));
                hook.add((AbstractInsnNode)new VarInsnNode(25, 1));
                hook.add((AbstractInsnNode)new VarInsnNode(25, 3));
                FFDMansionAllayTransformer.loadField(hook, node, template);
                FFDMansionAllayTransformer.loadField(hook, node, position);
                FFDMansionAllayTransformer.loadField(hook, node, settings);
                hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK_OWNER, PLACE_HOOK, PLACE_HOOK_DESCRIPTOR, false));
                for (AbstractInsnNode cursor = instruction.getPrevious().getPrevious(); cursor != null && cursor.getOpcode() < 0; cursor = cursor.getPrevious()) {
                    if (!(cursor instanceof FrameNode)) continue;
                    ((FrameNode)cursor).local = Arrays.asList(node.name, "net/minecraft/world/World", "java/util/Random", "net/minecraft/world/gen/structure/StructureBoundingBox");
                }
                method.instructions.insertBefore(instruction.getPrevious(), hook);
                return true;
            }
        }
        return false;
    }

    private static FieldNode fieldOfType(ClassNode node, String type) {
        for (FieldNode field : node.fields) {
            if (!type.equals(field.desc) || (field.access & 8) != 0) continue;
            return field;
        }
        return null;
    }

    private static void loadField(InsnList instructions, ClassNode node, FieldNode field) {
        instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        instructions.add((AbstractInsnNode)new FieldInsnNode(180, node.name, field.name, field.desc));
    }

    private static boolean hasHook(MethodNode method, String hook) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!HOOK_OWNER.equals(call.owner) || !hook.equals(call.name)) continue;
            return true;
        }
        return false;
    }
}

