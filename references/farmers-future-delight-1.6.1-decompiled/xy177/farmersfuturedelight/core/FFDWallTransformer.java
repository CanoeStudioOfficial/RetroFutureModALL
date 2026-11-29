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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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

public final class FFDWallTransformer
implements IClassTransformer {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Wall Core");
    private static final String HOOK = "xy177/farmersfuturedelight/common/block/FFDLegacyWall";
    private static final String MODEL_HOOK = "xy177/farmersfuturedelight/client/model/LegacyWallModels";
    private static final String STATE = "Lnet/minecraft/block/state/IBlockState;";
    private static final String ACCESS = "Lnet/minecraft/world/IBlockAccess;";
    private static final String WORLD = "Lnet/minecraft/world/World;";
    private static final String POS = "Lnet/minecraft/util/math/BlockPos;";
    private static final String FACING = "Lnet/minecraft/util/EnumFacing;";
    private static final String BOX = "Lnet/minecraft/util/math/AxisAlignedBB;";
    private static final String MODEL = "Lnet/minecraft/client/renderer/block/model/IBakedModel;";
    private static final String VEC = "Lnet/minecraft/util/math/Vec3d;";
    private static final String TRACE = "Lnet/minecraft/util/math/RayTraceResult;";

    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        String target = transformedName == null ? name : transformedName;
        boolean wall = "net.minecraft.block.BlockWall".equals(target);
        boolean pane = "net.minecraft.block.BlockPane".equals(target);
        boolean dispatcher = "net.minecraft.client.renderer.BlockRendererDispatcher".equals(target);
        boolean renderGlobal = "net.minecraft.client.renderer.RenderGlobal".equals(target);
        if (!(wall || pane || dispatcher || renderGlobal)) {
            return bytes;
        }
        ClassReader reader = new ClassReader(bytes);
        ClassNode node = new ClassNode();
        reader.accept((ClassVisitor)node, 0);
        if (dispatcher) {
            FFDWallTransformer.patchRenderer(node);
        } else if (renderGlobal) {
            FFDWallTransformer.patchRenderUpdates(node);
        } else {
            FFDWallTransformer.patchConnections(node, wall ? "canWallConnectTo" : "canPaneConnectTo");
            if (wall) {
                FFDWallTransformer.patchWallShape(node);
            }
        }
        ClassWriter writer = new ClassWriter(reader, 1);
        node.accept((ClassVisitor)writer);
        LOGGER.info("Patched {} for scoped wall connections", (Object)target);
        return writer.toByteArray();
    }

    private static void patchRenderUpdates(ClassNode node) {
        MethodNode notify = FFDWallTransformer.find(node, "notifyBlockUpdate", "func_184376_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/block/state/IBlockState;I)V");
        InsnList hook = FFDWallTransformer.load(0, 1, 2);
        hook.add((AbstractInsnNode)new MethodInsnNode(184, MODEL_HOOK, "refreshStackedWalls", "(Lnet/minecraft/client/renderer/RenderGlobal;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V", false));
        notify.instructions.insert(hook);
    }

    private static void patchConnections(ClassNode node, String methodName) {
        MethodNode method = FFDWallTransformer.find(node, methodName, methodName, "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z");
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != 172) continue;
            InsnList hook = FFDWallTransformer.load(0, 1, 2, 3);
            hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "connects", "(ZLnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z", false));
            method.instructions.insertBefore(instruction, hook);
        }
    }

    private static void patchWallShape(ClassNode node) {
        String bounds = "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/AxisAlignedBB;";
        MethodNode outline = FFDWallTransformer.find(node, "getBoundingBox", "func_185496_a", bounds);
        MethodNode collision = FFDWallTransformer.find(node, "getCollisionBoundingBox", "func_180646_a", bounds);
        FFDWallTransformer.addBoundsHook(outline, false);
        FFDWallTransformer.addBoundsHook(collision, true);
        MethodNode boxes = FFDWallTransformer.find(node, "addCollisionBoxToList", "func_185477_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;Lnet/minecraft/entity/Entity;Z)V");
        InsnList hook = FFDWallTransformer.load(1, 2, 3, 4, 5);
        hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "addCollisionBoxes", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;)Z", false));
        LabelNode original = new LabelNode();
        hook.add((AbstractInsnNode)new JumpInsnNode(153, original));
        hook.add((AbstractInsnNode)new InsnNode(177));
        hook.add((AbstractInsnNode)original);
        hook.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        boxes.instructions.insert(hook);
        String traceName = "getBoundingBox".equals(outline.name) ? "collisionRayTrace" : "func_180636_a";
        String traceDesc = "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/RayTraceResult;";
        MethodNode rayTrace = new MethodNode(1, traceName, traceDesc, null, null);
        LabelNode superclass = new LabelNode();
        rayTrace.instructions.add(FFDWallTransformer.load(0));
        rayTrace.instructions.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "isLegacyWall", "(Lnet/minecraft/block/Block;)Z", false));
        rayTrace.instructions.add((AbstractInsnNode)new JumpInsnNode(153, superclass));
        rayTrace.instructions.add(FFDWallTransformer.load(1, 2, 3, 4, 5));
        rayTrace.instructions.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "rayTrace", traceDesc, false));
        rayTrace.instructions.add((AbstractInsnNode)new InsnNode(176));
        rayTrace.instructions.add((AbstractInsnNode)superclass);
        rayTrace.instructions.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        rayTrace.instructions.add(FFDWallTransformer.load(0, 1, 2, 3, 4, 5));
        rayTrace.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.superName, traceName, traceDesc, false));
        rayTrace.instructions.add((AbstractInsnNode)new InsnNode(176));
        node.methods.add(rayTrace);
    }

    private static void addBoundsHook(MethodNode method, boolean collision) {
        InsnList hook = FFDWallTransformer.load(0);
        hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "isLegacyWall", "(Lnet/minecraft/block/Block;)Z", false));
        LabelNode original = new LabelNode();
        hook.add((AbstractInsnNode)new JumpInsnNode(153, original));
        hook.add(FFDWallTransformer.load(1, 2, 3));
        hook.add((AbstractInsnNode)new InsnNode(collision ? 4 : 3));
        hook.add((AbstractInsnNode)new MethodInsnNode(184, HOOK, "bounds", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/AxisAlignedBB;", false));
        hook.add((AbstractInsnNode)new InsnNode(176));
        hook.add((AbstractInsnNode)original);
        hook.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        method.instructions.insert(hook);
    }

    private static void patchRenderer(ClassNode node) {
        MethodNode render = FFDWallTransformer.find(node, "renderBlock", "func_175018_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/client/renderer/BufferBuilder;)Z");
        for (AbstractInsnNode instruction : render.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!node.name.equals(call.owner) || !"(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/client/renderer/block/model/IBakedModel;".equals(call.desc) || !"getModelForState".equals(call.name) && !"func_184389_a".equals(call.name)) continue;
            InsnList hook = FFDWallTransformer.load(1, 3, 2);
            hook.add((AbstractInsnNode)new MethodInsnNode(184, MODEL_HOOK, "select", "(Lnet/minecraft/client/renderer/block/model/IBakedModel;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/client/renderer/block/model/IBakedModel;", false));
            render.instructions.insert((AbstractInsnNode)call, hook);
            return;
        }
        throw new IllegalStateException("Missing world block model selection in " + node.name);
    }

    private static MethodNode find(ClassNode node, String mcp, String srg, String descriptor) {
        for (MethodNode method : node.methods) {
            if (!mcp.equals(method.name) && !srg.equals(method.name) || !descriptor.equals(method.desc)) continue;
            return method;
        }
        throw new IllegalStateException("Missing " + mcp + " in " + node.name);
    }

    private static InsnList load(int ... variables) {
        InsnList instructions = new InsnList();
        for (int variable : variables) {
            instructions.add((AbstractInsnNode)new VarInsnNode(25, variable));
        }
        return instructions;
    }
}

