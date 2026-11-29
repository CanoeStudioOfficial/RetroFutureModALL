/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.inventory.EntityEquipmentSlot
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import xy177.farmersfuturedelight.client.model.ModelModernBaby;
import xy177.farmersfuturedelight.client.model.ModelPiglin;

public final class ModelPiglinBabyArmor
extends ModelModernBaby {
    private final ModelPiglin parent;
    private final EntityEquipmentSlot slot;

    public ModelPiglinBabyArmor(ModelPiglin parent, EntityEquipmentSlot slot) {
        super("zombie_pigman_armor_" + slot.func_188450_d());
        this.parent = parent;
        this.slot = slot;
    }

    @Override
    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        ModelBiped.func_178685_a((ModelRenderer)this.parent.field_78116_c, (ModelRenderer)this.field_78116_c);
        ModelBiped.func_178685_a((ModelRenderer)this.parent.field_78115_e, (ModelRenderer)this.field_78115_e);
        ModelBiped.func_178685_a((ModelRenderer)this.parent.field_178723_h, (ModelRenderer)this.field_178723_h);
        ModelBiped.func_178685_a((ModelRenderer)this.parent.field_178724_i, (ModelRenderer)this.field_178724_i);
        ModelBiped.func_178685_a((ModelRenderer)this.parent.field_178721_j, (ModelRenderer)this.field_178721_j);
        ModelBiped.func_178685_a((ModelRenderer)this.parent.field_178722_k, (ModelRenderer)this.field_178722_k);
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

