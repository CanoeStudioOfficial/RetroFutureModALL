/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.inventory.EntityEquipmentSlot
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import xy177.farmersfuturedelight.client.model.ModelModernBaby;

public final class ModelModernBabyArmor
extends ModelModernBaby {
    private final ModelModernBaby parent;
    private final EntityEquipmentSlot slot;

    public ModelModernBabyArmor(String kind, EntityEquipmentSlot slot, ModelModernBaby parent) {
        super(kind + "_armor_" + slot.func_188450_d());
        this.parent = parent;
        this.slot = slot;
    }

    @Override
    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.copyPose(this.parent);
        this.field_78116_c.field_78806_j = this.slot == EntityEquipmentSlot.HEAD;
        this.field_78115_e.field_78806_j = this.slot == EntityEquipmentSlot.CHEST;
        this.field_178723_h.field_78806_j = this.slot == EntityEquipmentSlot.CHEST;
        this.field_178724_i.field_78806_j = this.slot == EntityEquipmentSlot.CHEST;
        this.field_178722_k.field_78806_j = this.field_178721_j.field_78806_j = this.slot == EntityEquipmentSlot.LEGS || this.slot == EntityEquipmentSlot.FEET;
        this.part((String)"inner_body").field_78806_j = this.slot == EntityEquipmentSlot.LEGS;
        this.part((String)"waist").field_78806_j = this.slot == EntityEquipmentSlot.LEGS;
        this.renderPrepared(scale);
    }
}

