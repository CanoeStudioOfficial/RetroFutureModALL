/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.FrameNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.IntInsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDAlfheimCompatTransformer
implements IClassTransformer {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Height Core");
    private static final String HOOKS = "xy177/farmersfuturedelight/core/FFDHeightHooks";
    private static final String WORLD_MIXIN = "dev.redstudio.alfheim.mixin.WorldMixin";
    private static final String CHUNK_MIXIN = "dev.redstudio.alfheim.mixin.ChunkMixin";
    private static final String CHUNK_CACHE_MIXIN = "dev.redstudio.alfheim.mixin.ChunkCacheMixin";
    private static final String STORAGE = "net/minecraft/world/chunk/storage/ExtendedBlockStorage";

    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        String className = transformedName == null ? name : transformedName;
        byte[] transformedClass = basicClass;
        if (className != null && className.startsWith("dev.redstudio.alfheim.mixin.")) {
            transformedClass = FFDAlfheimCompatTransformer.stripWrongSideMembers(basicClass);
        }
        try {
            if (WORLD_MIXIN.equals(className)) {
                return FFDAlfheimCompatTransformer.transformWorldMixin(transformedClass);
            }
            if (CHUNK_MIXIN.equals(className)) {
                return FFDAlfheimCompatTransformer.transformChunkMixin(transformedClass);
            }
            if (CHUNK_CACHE_MIXIN.equals(className)) {
                return FFDAlfheimCompatTransformer.transformChunkCacheMixin(transformedClass);
            }
        }
        catch (RuntimeException exception) {
            LOGGER.warn("Skipping optional height compatibility for {}", (Object)className, (Object)exception);
        }
        return transformedClass;
    }

    private static byte[] transformWorldMixin(byte[] basicClass) {
        ClassNode node = FFDAlfheimCompatTransformer.read(basicClass);
        FFDAlfheimCompatTransformer.require("dev/redstudio/alfheim/mixin/WorldMixin".equals(node.name), "Unexpected Alfheim WorldMixin class");
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethod(node, "func_180500_c", "func_180500_c", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)Z"), FFDAlfheimCompatTransformer.loadMixinSelfAsWorld(), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/World"), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(182, "net/minecraft/world/World", "ffd$checkLightFor", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)Z", false), new InsnNode(172)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethod(node, "func_175721_c", "func_175721_c", "(Lnet/minecraft/util/math/BlockPos;Z)I"), FFDAlfheimCompatTransformer.loadMixinSelfAsWorld(), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/World"), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getWorldLight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)I", false), new InsnNode(172)}));
        MethodNode neighborLight = FFDAlfheimCompatTransformer.findMethodOptional(node, "func_175705_a", "func_175705_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I");
        if (neighborLight != null) {
            FFDAlfheimCompatTransformer.prependExtendedWorldBranch(neighborLight, FFDAlfheimCompatTransformer.loadMixinSelfAsWorld(), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/World"), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getWorldLightFromNeighborsFor", "(Lnet/minecraft/world/World;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        }
        LOGGER.info("Patched Alfheim 1.6 WorldMixin for signed extended-height lighting");
        return FFDAlfheimCompatTransformer.write(node);
    }

    private static byte[] transformChunkMixin(byte[] basicClass) {
        ClassNode node = FFDAlfheimCompatTransformer.read(basicClass);
        FFDAlfheimCompatTransformer.require("dev/redstudio/alfheim/mixin/ChunkMixin".equals(node.name), "Unexpected Alfheim ChunkMixin class");
        InsnList world = FFDAlfheimCompatTransformer.loadAlfheimChunkWorld(node.name);
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "onGetLightSubtracted"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new InsnNode(177)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "onLoad"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new InsnNode(177)}));
        MethodNode setLightRedirect = FFDAlfheimCompatTransformer.findMethodByName(node, "setLightForRedirectGenerateSkylightMap");
        FFDAlfheimCompatTransformer.setMixinAnnotationInt(setLightRedirect, "Lorg/spongepowered/asm/mixin/injection/Redirect;", "require", 0);
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(setLightRedirect, FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new InsnNode(177)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethod(node, "func_76615_h", "func_76615_h", "(III)V"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/chunk/Chunk"), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "relightBlock", "(Lnet/minecraft/world/chunk/Chunk;III)V", false), new InsnNode(177)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethod(node, "func_177413_a", "func_177413_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/chunk/Chunk"), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getLightFor", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethod(node, "func_150809_p", "func_150809_p", "()V"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/chunk/Chunk"), new MethodInsnNode(182, "net/minecraft/world/chunk/Chunk", "ffd$checkLight", "()V", false), new InsnNode(177)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethod(node, "func_150803_c", "func_150803_c", "(Z)V"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/chunk/Chunk"), new VarInsnNode(21, 1), new MethodInsnNode(182, "net/minecraft/world/chunk/Chunk", "ffd$recheckGaps", "(Z)V", false), new InsnNode(177)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "setBlockStateCreateSectionVanilla"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new TypeInsnNode(187, STORAGE), new InsnNode(89), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(183, STORAGE, "<init>", "(IZ)V", false), new InsnNode(176)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "preventGenerateSkylightMap"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 1), new InsnNode(172)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "doPropagateSkylight"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "field_76639_c", "[Z"), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new IntInsnNode(16, 16), new InsnNode(104), new InsnNode(96), new InsnNode(4), new InsnNode(84), new VarInsnNode(25, 0), new InsnNode(4), new FieldInsnNode(181, node.name, "field_76650_s", "Z"), new InsnNode(177)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "fakeGetLightFor"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, HOOKS, "getLightFor", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        FFDAlfheimCompatTransformer.prependExtendedWorldBranch(FFDAlfheimCompatTransformer.findMethodByName(node, "alfheim$getCachedLightFor"), FFDAlfheimCompatTransformer.copy(world), FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/chunk/Chunk"), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getLightFor", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(145), new InsnNode(172)}));
        LOGGER.info("Patched Alfheim 1.6 ChunkMixin for FFD's 24-section light storage");
        return FFDAlfheimCompatTransformer.write(node);
    }

    private static byte[] transformChunkCacheMixin(byte[] basicClass) {
        ClassNode node = FFDAlfheimCompatTransformer.read(basicClass);
        FFDAlfheimCompatTransformer.require("dev/redstudio/alfheim/mixin/ChunkCacheMixin".equals(node.name), "Unexpected Alfheim ChunkCacheMixin class");
        MethodNode lightForExt = FFDAlfheimCompatTransformer.findMethodOptional(node, "func_175629_a", "func_175629_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I");
        if (lightForExt != null) {
            InsnList condition = FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/ChunkCache"), new MethodInsnNode(182, "net/minecraft/world/ChunkCache", "ffd$isExtended", "()Z", false)});
            FFDAlfheimCompatTransformer.prependConditionBranch(lightForExt, condition, FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/ChunkCache"), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(182, "net/minecraft/world/ChunkCache", "ffd$getLightForExt", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        }
        LOGGER.info("Patched Alfheim 1.6 ChunkCacheMixin for extended-height light access");
        return FFDAlfheimCompatTransformer.write(node);
    }

    private static InsnList loadMixinSelfAsWorld() {
        return FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/World")});
    }

    private static InsnList loadAlfheimChunkWorld(String owner) {
        return FFDAlfheimCompatTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, "field_76637_e", "Lnet/minecraft/world/World;")});
    }

    private static void prependExtendedWorldBranch(MethodNode method, InsnList worldLoad, InsnList extendedBody) {
        worldLoad.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "isExtended", "(Lnet/minecraft/world/World;)Z", false));
        FFDAlfheimCompatTransformer.prependConditionBranch(method, worldLoad, extendedBody);
    }

    private static void prependConditionBranch(MethodNode method, InsnList condition, InsnList trueBody) {
        LabelNode original = new LabelNode();
        InsnList prefix = new InsnList();
        prefix.add(condition);
        prefix.add((AbstractInsnNode)new JumpInsnNode(153, original));
        prefix.add(trueBody);
        prefix.add((AbstractInsnNode)original);
        prefix.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        AbstractInsnNode first = method.instructions.getFirst();
        if (first == null) {
            method.instructions.add(prefix);
        } else {
            method.instructions.insertBefore(first, prefix);
        }
    }

    private static InsnList copy(InsnList source) {
        IdentityHashMap<LabelNode, LabelNode> labels = new IdentityHashMap<LabelNode, LabelNode>();
        for (AbstractInsnNode instruction = source.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof LabelNode)) continue;
            labels.put((LabelNode)instruction, new LabelNode());
        }
        InsnList result = new InsnList();
        for (AbstractInsnNode instruction = source.getFirst(); instruction != null; instruction = instruction.getNext()) {
            result.add(instruction.clone(labels));
        }
        return result;
    }

    private static void setMixinAnnotationInt(MethodNode method, String desc, String key, int value) {
        AnnotationNode annotation = FFDAlfheimCompatTransformer.findAnnotation(method.visibleAnnotations, desc);
        if (annotation == null) {
            annotation = FFDAlfheimCompatTransformer.findAnnotation(method.invisibleAnnotations, desc);
        }
        FFDAlfheimCompatTransformer.require(annotation != null, "Missing annotation " + desc + " on " + method.name);
        if (annotation.values == null) {
            annotation.values = new ArrayList();
        }
        for (int index = 0; index < annotation.values.size(); index += 2) {
            if (!key.equals(annotation.values.get(index))) continue;
            annotation.values.set(index + 1, value);
            return;
        }
        annotation.values.add(key);
        annotation.values.add(value);
    }

    private static AnnotationNode findAnnotation(List<AnnotationNode> annotations, String desc) {
        if (annotations == null) {
            return null;
        }
        for (AnnotationNode annotation : annotations) {
            if (!desc.equals(annotation.desc)) continue;
            return annotation;
        }
        return null;
    }

    private static byte[] stripWrongSideMembers(byte[] basicClass) {
        int index;
        String currentSide = FFDAlfheimCompatTransformer.currentSide();
        if (currentSide == null) {
            return basicClass;
        }
        ClassNode node = FFDAlfheimCompatTransformer.read(basicClass);
        boolean changed = false;
        for (index = node.fields.size() - 1; index >= 0; --index) {
            FieldNode field = (FieldNode)node.fields.get(index);
            if (!FFDAlfheimCompatTransformer.hasWrongSide(field.visibleAnnotations, currentSide) && !FFDAlfheimCompatTransformer.hasWrongSide(field.invisibleAnnotations, currentSide)) continue;
            node.fields.remove(index);
            changed = true;
        }
        for (index = node.methods.size() - 1; index >= 0; --index) {
            MethodNode method = (MethodNode)node.methods.get(index);
            if (!FFDAlfheimCompatTransformer.hasWrongSide(method.visibleAnnotations, currentSide) && !FFDAlfheimCompatTransformer.hasWrongSide(method.invisibleAnnotations, currentSide)) continue;
            node.methods.remove(index);
            changed = true;
        }
        return changed ? FFDAlfheimCompatTransformer.write(node) : basicClass;
    }

    private static boolean hasWrongSide(List<AnnotationNode> annotations, String currentSide) {
        AnnotationNode sideOnly = FFDAlfheimCompatTransformer.findAnnotation(annotations, "Lnet/minecraftforge/fml/relauncher/SideOnly;");
        if (sideOnly == null || sideOnly.values == null) {
            return false;
        }
        for (int index = 0; index < sideOnly.values.size(); index += 2) {
            Object value;
            if (!"value".equals(sideOnly.values.get(index)) || !((value = sideOnly.values.get(index + 1)) instanceof String[])) continue;
            String[] enumValue = (String[])value;
            return enumValue.length == 2 && !currentSide.equals(enumValue[1]);
        }
        return false;
    }

    private static String currentSide() {
        try {
            Class<?> handler = Class.forName("net.minecraftforge.fml.relauncher.FMLLaunchHandler", false, FFDAlfheimCompatTransformer.class.getClassLoader());
            Object side = handler.getMethod("side", new Class[0]).invoke(null, new Object[0]);
            return String.valueOf(side);
        }
        catch (LinkageError | ReflectiveOperationException exception) {
            return null;
        }
    }

    private static ClassNode read(byte[] bytes) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        return node;
    }

    private static byte[] write(ClassNode node) {
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static MethodNode findMethod(ClassNode node, String mcpName, String srgName, String desc) {
        MethodNode method = FFDAlfheimCompatTransformer.findMethodOptional(node, mcpName, srgName, desc);
        if (method != null) {
            return method;
        }
        throw new IllegalStateException("Missing method " + node.name + "." + mcpName + desc);
    }

    private static MethodNode findMethodByName(ClassNode node, String name) {
        MethodNode result = null;
        for (MethodNode method : node.methods) {
            if (!name.equals(method.name)) continue;
            FFDAlfheimCompatTransformer.require(result == null, "Multiple methods named " + name + " in " + node.name);
            result = method;
        }
        FFDAlfheimCompatTransformer.require(result != null, "Missing method " + node.name + "." + name);
        return result;
    }

    private static MethodNode findMethodOptional(ClassNode node, String mcpName, String srgName, String desc) {
        for (MethodNode method : node.methods) {
            if (!desc.equals(method.desc) || !mcpName.equals(method.name) && !srgName.equals(method.name)) continue;
            return method;
        }
        return null;
    }

    private static InsnList list(AbstractInsnNode ... nodes) {
        InsnList list = new InsnList();
        for (AbstractInsnNode node : nodes) {
            list.add(node);
        }
        return list;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }
}

