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
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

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
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class FFDHorseSoundTransformer {
    private FFDHorseSoundTransformer() {
    }

    public static byte[] transformArmor(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        for (MethodNode method : node.methods) {
            if (!"onInventoryChanged".equals(method.name) && !"func_76316_a".equals(method.name) || !"(Lnet/minecraft/inventory/IInventory;)V".equals(method.desc)) continue;
            String getter = "func_76316_a".equals(method.name) ? "func_184783_dl" : "getHorseArmorType";
            int previousArmor = -1;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                AbstractInsnNode store = instruction.getNext();
                if (!getter.equals(call.name) || !(store instanceof VarInsnNode) || store.getOpcode() != 58) continue;
                previousArmor = ((VarInsnNode)store).var;
                break;
            }
            if (previousArmor < 0) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction.getOpcode() != 177) continue;
                InsnList notify = new InsnList();
                notify.add((AbstractInsnNode)new VarInsnNode(25, 0));
                notify.add((AbstractInsnNode)new VarInsnNode(25, previousArmor));
                notify.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "armorChanged", "(Lnet/minecraft/entity/passive/EntityHorse;Lnet/minecraft/entity/passive/HorseArmorType;)V", false));
                method.instructions.insertBefore(instruction, notify);
            }
        }
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    public static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        boolean mapped = false;
        String descriptor = "(Lnet/minecraft/util/SoundEvent;FF)V";
        for (MethodNode method : node.methods) {
            if (("playSound".equals(method.name) || "func_184185_a".equals(method.name)) && descriptor.equals(method.desc)) {
                return bytes;
            }
            if ("func_70636_d".equals(method.name)) {
                mapped = true;
            }
            if (("getAmbientSound".equals(method.name) || "func_184639_G".equals(method.name)) && "()Lnet/minecraft/util/SoundEvent;".equals(method.desc)) {
                LabelNode original = new LabelNode();
                InsnList guard = new InsnList();
                guard.add((AbstractInsnNode)new VarInsnNode(25, 0));
                guard.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "skipSpawnAmbientAnimation", "(Lnet/minecraft/entity/passive/AbstractHorse;)Z", false));
                guard.add((AbstractInsnNode)new JumpInsnNode(153, original));
                guard.add((AbstractInsnNode)new InsnNode(1));
                guard.add((AbstractInsnNode)new InsnNode(176));
                guard.add((AbstractInsnNode)original);
                guard.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
                method.instructions.insert(guard);
            }
            for (LabelNode instruction : method.instructions.toArray()) {
                FieldInsnNode field;
                if (instruction instanceof FieldInsnNode && (field = (FieldInsnNode)instruction).getOpcode() == 178 && "net/minecraft/init/SoundEvents".equals(field.owner) && ("ENTITY_HORSE_EAT".equals(field.name) || "field_187711_cp".equals(field.name))) {
                    InsnList adapt = new InsnList();
                    adapt.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    adapt.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "adapt", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/entity/passive/AbstractHorse;)Lnet/minecraft/util/SoundEvent;", false));
                    method.instructions.insert((AbstractInsnNode)instruction, adapt);
                }
                if (!"getAngrySound".equals(method.name) && !"func_184785_dv".equals(method.name) || instruction.getOpcode() != 176) continue;
                InsnList adapt = new InsnList();
                adapt.add((AbstractInsnNode)new VarInsnNode(25, 0));
                adapt.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "angry", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/entity/passive/AbstractHorse;)Lnet/minecraft/util/SoundEvent;", false));
                method.instructions.insertBefore((AbstractInsnNode)instruction, adapt);
            }
        }
        String name = mapped ? "func_184185_a" : "playSound";
        MethodNode sound = new MethodNode(1, name, descriptor, null, null);
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        sound.instructions.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "adapt", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/entity/passive/AbstractHorse;)Lnet/minecraft/util/SoundEvent;", false));
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(23, 2));
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        sound.instructions.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "volume", "(FLnet/minecraft/util/SoundEvent;Lnet/minecraft/entity/passive/AbstractHorse;)F", false));
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(23, 3));
        sound.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.superName, name, descriptor, false));
        sound.instructions.add((AbstractInsnNode)new InsnNode(177));
        node.methods.add(sound);
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}

