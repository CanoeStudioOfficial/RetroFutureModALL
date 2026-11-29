/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBox
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.model.PositionTextureVertex
 *  net.minecraft.client.model.TexturedQuad
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.entity.Entity
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.ModelModernZombieVillager;

@SideOnly(value=Side.CLIENT)
public final class ModelModernZombieVillagerArmor
extends ModelModernZombieVillager {
    private final ModelRenderer waist;

    public ModelModernZombieVillagerArmor(boolean baby, EntityEquipmentSlot slot) {
        super(baby);
        this.field_78089_u = baby ? 64 : 32;
        this.waist = baby && slot == EntityEquipmentSlot.LEGS ? new ModelRenderer((ModelBase)this) : null;
        this.field_78116_c = new ModelRenderer((ModelBase)this, 0, 0);
        this.field_178720_f = new ModelRenderer((ModelBase)this, 32, 0);
        this.field_78115_e = new ModelRenderer((ModelBase)this, 16, 16);
        this.field_178723_h = new ModelRenderer((ModelBase)this, 40, 16);
        this.field_178724_i = new ModelRenderer((ModelBase)this, 40, 16);
        this.field_178721_j = new ModelRenderer((ModelBase)this, 0, 16);
        this.field_178722_k = new ModelRenderer((ModelBase)this, 0, 16);
        if (baby) {
            float inflationY = slot == EntityEquipmentSlot.LEGS ? 0.3f : 0.5f;
            this.field_78116_c.func_78793_a(0.0f, 15.0f, 0.0f);
            this.field_78115_e.func_78793_a(0.0f, 18.0f, 0.0f);
            this.field_178723_h.func_78793_a(-3.5f, 15.5f, 0.0f);
            this.field_178724_i.func_78793_a(3.5f, 15.5f, 0.0f);
            this.field_178721_j.func_78793_a(-1.5f, 20.0f, 0.5f);
            this.field_178722_k.func_78793_a(1.5f, 20.0f, 0.5f);
            if (slot == EntityEquipmentSlot.HEAD) {
                this.box(this.field_78116_c, 0, 0, -4.5f, -7.0f, -4.5f, 9.0f, 8.0f, 8.0f, -0.1f, inflationY, 0.3f, false);
            } else if (slot == EntityEquipmentSlot.CHEST) {
                this.box(this.field_78115_e, 0, 17, -3.0f, -3.0f, -1.5f, 6.0f, 5.0f, 3.0f, -0.1f, inflationY, 0.3f, false);
                this.box(this.field_178723_h, 30, 25, -1.0f, 0.0f, -1.53f, 2.0f, 5.0f, 3.0f, -0.1f, inflationY, 0.3f, false);
                this.box(this.field_178724_i, 30, 17, -1.0f, 0.0f, -1.53f, 2.0f, 5.0f, 3.0f, -0.1f, inflationY, 0.3f, false);
            } else if (slot == EntityEquipmentSlot.LEGS) {
                this.waist.func_78793_a(0.0f, 19.0f, 0.0f);
                this.box(this.waist, 0, 36, -3.0f, -1.2f, -1.49f, 5.9f, 2.0f, 2.9f, -0.2f, inflationY - 0.1f, 0.2f, false);
                this.box(this.field_178721_j, 18, 17, -1.0f, -0.2f, -2.0f, 3.0f, 4.0f, 3.0f, -0.2f, inflationY - 0.1f, 0.2f, false);
                this.box(this.field_178722_k, 18, 24, -2.0f, -0.2f, -2.0f, 3.0f, 4.0f, 3.0f, -0.2f, inflationY - 0.1f, 0.2f, false);
            } else if (slot == EntityEquipmentSlot.FEET) {
                this.box(this.field_178721_j, 0, 29, -1.0f, 2.9f, -2.0f, 3.0f, 1.0f, 3.0f, -0.1f, inflationY, 0.3f, true);
                this.box(this.field_178722_k, 0, 25, -2.0f, 2.9f, -2.0f, 3.0f, 1.0f, 3.0f, -0.1f, inflationY, 0.3f, false);
            }
        } else {
            float inflation = slot == EntityEquipmentSlot.LEGS ? 0.5f : 1.0f;
            this.field_78116_c.func_78790_a(-4.0f, -10.0f, -4.0f, 8, 8, 8, inflation);
            this.field_178720_f.func_78790_a(-4.0f, -8.0f, -4.0f, 8, 8, 8, inflation + 0.5f);
            this.field_78115_e.func_78790_a(-4.0f, 0.0f, -2.0f, 8, 12, 4, inflation + 0.1f);
            this.field_178723_h.func_78790_a(-3.0f, -2.0f, -2.0f, 4, 12, 4, inflation);
            this.field_178723_h.func_78793_a(-5.0f, 2.0f, 0.0f);
            this.field_178724_i.field_78809_i = true;
            this.field_178724_i.func_78790_a(-1.0f, -2.0f, -2.0f, 4, 12, 4, inflation);
            this.field_178724_i.func_78793_a(5.0f, 2.0f, 0.0f);
            this.field_178721_j.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, inflation + 0.1f);
            this.field_178721_j.func_78793_a(-2.0f, 12.0f, 0.0f);
            this.field_178722_k.field_78809_i = true;
            this.field_178722_k.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, inflation + 0.1f);
            this.field_178722_k.func_78793_a(2.0f, 12.0f, 0.0f);
        }
        this.rememberPivots();
    }

    @Override
    public void func_78088_a(Entity entity, float limbSwing, float limbAmount, float age, float yaw, float pitch, float scale) {
        super.func_78088_a(entity, limbSwing, limbAmount, age, yaw, pitch, scale);
        if (this.waist != null && this.field_78115_e.field_78806_j && !this.field_78115_e.field_78807_k) {
            this.waist.func_78785_a(scale);
        }
    }

    private void box(ModelRenderer parent, int textureX, int textureY, float minX, float minY, float minZ, float width, float height, float depth, float inflateX, float inflateY, float inflateZ, boolean mirror) {
        parent.field_78804_l.add(new FloatBox(parent, textureX, textureY, minX, minY, minZ, width, height, depth, inflateX, inflateY, inflateZ, mirror));
    }

    private static final class FloatBox
    extends ModelBox {
        private final TexturedQuad[] faces;

        private FloatBox(ModelRenderer parent, int textureX, int textureY, float minX, float minY, float minZ, float width, float height, float depth, float inflateX, float inflateY, float inflateZ, boolean mirror) {
            super(parent, textureX, textureY, minX, minY, minZ, (int)Math.ceil(width), (int)Math.ceil(height), (int)Math.ceil(depth), 0.0f, mirror);
            float maxX = minX + width + inflateX;
            float maxY = minY + height + inflateY;
            float maxZ = minZ + depth + inflateZ;
            minX -= inflateX;
            minY -= inflateY;
            minZ -= inflateZ;
            if (mirror) {
                float previous = maxX;
                maxX = minX;
                minX = previous;
            }
            PositionTextureVertex frontLeftTop = new PositionTextureVertex(minX, minY, minZ, 0.0f, 0.0f);
            PositionTextureVertex frontRightTop = new PositionTextureVertex(maxX, minY, minZ, 0.0f, 0.0f);
            PositionTextureVertex frontRightBottom = new PositionTextureVertex(maxX, maxY, minZ, 0.0f, 0.0f);
            PositionTextureVertex frontLeftBottom = new PositionTextureVertex(minX, maxY, minZ, 0.0f, 0.0f);
            PositionTextureVertex backLeftTop = new PositionTextureVertex(minX, minY, maxZ, 0.0f, 0.0f);
            PositionTextureVertex backRightTop = new PositionTextureVertex(maxX, minY, maxZ, 0.0f, 0.0f);
            PositionTextureVertex backRightBottom = new PositionTextureVertex(maxX, maxY, maxZ, 0.0f, 0.0f);
            PositionTextureVertex backLeftBottom = new PositionTextureVertex(minX, maxY, maxZ, 0.0f, 0.0f);
            float first = (float)textureX + depth;
            float second = first + width;
            float third = second + depth;
            float top = (float)textureY + depth;
            float bottom = top + height;
            this.faces = new TexturedQuad[]{FloatBox.face(parent, new PositionTextureVertex[]{backRightTop, frontRightTop, frontRightBottom, backRightBottom}, second, top, third, bottom), FloatBox.face(parent, new PositionTextureVertex[]{frontLeftTop, backLeftTop, backLeftBottom, frontLeftBottom}, textureX, top, first, bottom), FloatBox.face(parent, new PositionTextureVertex[]{backRightTop, backLeftTop, frontLeftTop, frontRightTop}, first, textureY, second, top), FloatBox.face(parent, new PositionTextureVertex[]{frontRightBottom, frontLeftBottom, backLeftBottom, backRightBottom}, second, top, second + width, textureY), FloatBox.face(parent, new PositionTextureVertex[]{frontRightTop, frontLeftTop, frontLeftBottom, frontRightBottom}, first, top, second, bottom), FloatBox.face(parent, new PositionTextureVertex[]{backLeftTop, backRightTop, backRightBottom, backLeftBottom}, third, top, third + width, bottom)};
            if (mirror) {
                for (TexturedQuad face : this.faces) {
                    face.func_78235_a();
                }
            }
        }

        private static TexturedQuad face(ModelRenderer parent, PositionTextureVertex[] vertices, float minU, float minV, float maxU, float maxV) {
            vertices[0] = vertices[0].func_78240_a(maxU / parent.field_78801_a, minV / parent.field_78799_b);
            vertices[1] = vertices[1].func_78240_a(minU / parent.field_78801_a, minV / parent.field_78799_b);
            vertices[2] = vertices[2].func_78240_a(minU / parent.field_78801_a, maxV / parent.field_78799_b);
            vertices[3] = vertices[3].func_78240_a(maxU / parent.field_78801_a, maxV / parent.field_78799_b);
            return new TexturedQuad(vertices);
        }

        public void func_178780_a(BufferBuilder renderer, float scale) {
            for (TexturedQuad face : this.faces) {
                face.func_178765_a(renderer, scale);
            }
        }
    }
}

