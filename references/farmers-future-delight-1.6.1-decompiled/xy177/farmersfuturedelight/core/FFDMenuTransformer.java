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
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;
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

public final class FFDMenuTransformer
implements IClassTransformer {
    private static final String HOOK = "xy177/farmersfuturedelight/client/FFDModernMenus";

    public byte[] transform(String name, String transformedName, byte[] bytes) {
        boolean menuClass;
        if (bytes == null) {
            return null;
        }
        String target = transformedName == null ? name : transformedName;
        boolean bl = menuClass = target.startsWith("net.minecraft.client.gui.") && !target.contains(".inventory.");
        if (!(menuClass || target.equals("net.minecraft.client.gui.GuiMainMenu") || target.equals("net.minecraft.client.gui.GuiSlot") || target.equals("net.minecraft.client.gui.GuiCreateWorld") || target.equals("net.minecraft.client.Minecraft") || target.equals("net.minecraft.client.network.NetHandlerPlayClient"))) {
            return bytes;
        }
        if (!FMLLaunchHandler.side().isClient()) {
            return bytes;
        }
        ClassNode node = new ClassNode();
        ClassReader reader = new ClassReader(bytes);
        reader.accept((ClassVisitor)node, 0);
        boolean changed = false;
        for (MethodNode method : node.methods) {
            if (target.endsWith("GuiSlot") && (method.name.equals("drawScreen") || method.name.equals("func_148128_a"))) {
                int overlays = 0;
                int fades = 0;
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (call.name.equals("overlayBackground") || call.name.equals("func_148136_c")) {
                        ++overlays;
                    }
                    if (overlays < 2 || fades >= 2 || !call.owner.equals("net/minecraft/client/renderer/Tessellator") || !call.name.equals("draw") && !call.name.equals("func_78381_a")) continue;
                    call.setOpcode(184);
                    call.owner = HOOK;
                    call.name = "listFade";
                    call.desc = "(Lnet/minecraft/client/renderer/Tessellator;)V";
                    call.itf = false;
                    ++fades;
                    changed = true;
                }
            }
            if (target.endsWith("GuiCreateWorld") && (method.name.equals("recreateFromExistingWorld") || method.name.equals("func_146318_a"))) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (instruction.getOpcode() != 177) continue;
                    InsnList copy = new InsnList();
                    copy.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    copy.add((AbstractInsnNode)new VarInsnNode(25, 1));
                    copy.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDWorldCreation", "recreate", "(Lnet/minecraft/client/gui/GuiCreateWorld;Lnet/minecraft/world/storage/WorldInfo;)V", false));
                    method.instructions.insertBefore(instruction, copy);
                    changed = true;
                }
            }
            if (target.equals("net.minecraft.client.network.NetHandlerPlayClient") && (method.name.equals("handleRespawn") || method.name.equals("func_147280_a"))) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!call.owner.equals("net/minecraft/network/PacketThreadUtil") || !call.name.equals("checkThreadAndEnqueue") && !call.name.equals("func_180031_a")) continue;
                    InsnList track = new InsnList();
                    track.add((AbstractInsnNode)new VarInsnNode(25, 1));
                    track.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDMenuTransitions", "changeDimension", "(Lnet/minecraft/network/play/server/SPacketRespawn;)V", false));
                    method.instructions.insert((AbstractInsnNode)call, track);
                    changed = true;
                }
            }
            if (target.endsWith("GuiWinGame") && (method.name.equals("drawScreen") || method.name.equals("func_73863_a"))) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!call.owner.equals("net/minecraft/client/renderer/texture/TextureManager") || !call.name.equals("bindTexture") && !call.name.equals("func_110577_a")) continue;
                    method.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDMenuTransitions", "vignette", "(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/util/ResourceLocation;", false));
                    changed = true;
                }
            }
            if (menuClass && !target.endsWith("GuiCreateWorld") && !target.endsWith("GuiWinGame") && (method.name.equals("drawScreen") || method.name.equals("func_73863_a"))) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!call.name.equals("drawCenteredString") && !call.name.equals("func_73732_a") || !call.desc.equals("(Lnet/minecraft/client/gui/FontRenderer;Ljava/lang/String;III)V") || call.getOpcode() != 182) continue;
                    call.setOpcode(184);
                    call.owner = HOOK;
                    call.name = "drawTitle";
                    call.desc = "(Lnet/minecraft/client/gui/GuiScreen;Lnet/minecraft/client/gui/FontRenderer;Ljava/lang/String;III)V";
                    call.itf = false;
                    changed = true;
                }
            }
            if (target.equals("net.minecraft.client.gui.GuiCreateWorld")) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!call.name.equals("launchIntegratedServer") && !call.name.equals("func_71371_a") || !call.desc.equals("(Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/world/WorldSettings;)V")) continue;
                    method.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 0));
                    call.setOpcode(184);
                    call.owner = "xy177/farmersfuturedelight/client/FFDWorldCreation";
                    call.name = "launch";
                    call.desc = "(Lnet/minecraft/client/Minecraft;Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/world/WorldSettings;Lnet/minecraft/client/gui/GuiCreateWorld;)V";
                    call.itf = false;
                    changed = true;
                }
            }
            if (target.equals("net.minecraft.client.Minecraft") && (method.name.equals("launchIntegratedServer") || method.name.equals("func_71371_a"))) {
                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (!(instruction instanceof MethodInsnNode)) continue;
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (!call.owner.equals("net/minecraft/world/storage/WorldInfo") || !call.name.equals("<init>") || !call.desc.equals("(Lnet/minecraft/world/WorldSettings;Ljava/lang/String;)V")) continue;
                    InsnList hookInfo = new InsnList();
                    hookInfo.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDWorldCreation", "prepare", "(Lnet/minecraft/world/storage/WorldInfo;)Lnet/minecraft/world/storage/WorldInfo;", false));
                    method.instructions.insert((AbstractInsnNode)call, hookInfo);
                    changed = true;
                }
            }
            String hook = null;
            String descriptor = null;
            String hookOwner = HOOK;
            if (target.endsWith("GuiCreateWorld") && (method.name.equals("drawScreen") || method.name.equals("func_73863_a")) && method.desc.equals("(IIF)V")) {
                hook = "draw";
                hookOwner = "xy177/farmersfuturedelight/client/FFDWorldCreation";
                descriptor = "(Lnet/minecraft/client/gui/GuiCreateWorld;IIF)Z";
            } else if (target.endsWith("GuiWinGame") && (method.name.equals("drawWinGameScreen") || method.name.equals("func_146575_b"))) {
                hook = "credits";
                hookOwner = "xy177/farmersfuturedelight/client/FFDMenuTransitions";
                descriptor = "(Lnet/minecraft/client/gui/GuiWinGame;)Z";
            }
            if (target.endsWith("GuiScreen") && (method.name.equals("drawWorldBackground") || method.name.equals("func_146270_b") || method.name.equals("drawBackground") || method.name.equals("func_146278_c")) && method.desc.equals("(I)V")) {
                hook = "background";
                descriptor = "(Lnet/minecraft/client/gui/GuiScreen;)Z";
            } else if (target.endsWith("GuiMainMenu") && (method.name.equals("renderSkybox") || method.name.equals("func_73971_c"))) {
                hook = "titleBackground";
                descriptor = "(Lnet/minecraft/client/gui/GuiScreen;)Z";
            } else if (target.endsWith("GuiSlot") && method.name.equals("drawContainerBackground")) {
                hook = "listBackground";
                descriptor = "(Lnet/minecraft/client/gui/GuiSlot;)Z";
            } else if (target.endsWith("GuiSlot") && (method.name.equals("overlayBackground") || method.name.equals("func_148136_c"))) {
                hook = "listOverlay";
                descriptor = "(Lnet/minecraft/client/gui/GuiSlot;IIII)Z";
            }
            if (hook == null) continue;
            InsnList entry = new InsnList();
            entry.add((AbstractInsnNode)new VarInsnNode(25, 0));
            if (hook.equals("draw")) {
                entry.add((AbstractInsnNode)new VarInsnNode(21, 1));
                entry.add((AbstractInsnNode)new VarInsnNode(21, 2));
                entry.add((AbstractInsnNode)new VarInsnNode(23, 3));
            }
            if (hook.equals("listOverlay")) {
                for (int i = 1; i <= 4; ++i) {
                    entry.add((AbstractInsnNode)new VarInsnNode(21, i));
                }
            }
            entry.add((AbstractInsnNode)new MethodInsnNode(184, hookOwner, hook, descriptor, false));
            LabelNode original = new LabelNode();
            entry.add((AbstractInsnNode)new JumpInsnNode(153, original));
            entry.add((AbstractInsnNode)new InsnNode(177));
            entry.add((AbstractInsnNode)original);
            entry.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
            method.instructions.insert(entry);
            changed = true;
        }
        if (!changed) {
            return bytes;
        }
        ClassWriter writer = new ClassWriter(reader, 1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}

