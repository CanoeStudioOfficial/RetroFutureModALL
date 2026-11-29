/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 */
package com.canoestudio.retrofuturetrailsandtales.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import com.canoestudio.retrofuturetrailsandtales.client.model.AnimatedEntityModelParts;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntitySniffer;

public final class ModelSniffer
extends ModelBase {
    private final AnimatedEntityModelParts parts;
    private final AnimatedEntityModelParts.Animation walk;
    private final AnimatedEntityModelParts.Animation search;
    private final AnimatedEntityModelParts.Animation dig;
    private final AnimatedEntityModelParts.Animation sniff;
    private final AnimatedEntityModelParts.Animation sniffSearch;
    private final AnimatedEntityModelParts.Animation rise;
    private final AnimatedEntityModelParts.Animation happy;

    public ModelSniffer(String modelName) {
        this.textureHeight = "snifflet".equals(modelName) ? 128 : 192;
        this.textureWidth = this.textureHeight;
        this.parts = new AnimatedEntityModelParts(this, "sniffer", modelName);
        this.walk = this.parts.animation("walk");
        this.search = this.parts.animation("sniff_search");
        this.dig = this.parts.animation("dig");
        this.sniff = this.parts.animation("longsniff");
        this.sniffSearch = this.parts.animation("sniffsniff");
        this.rise = this.parts.animation("stand_up");
        this.happy = this.parts.animation("happy");
    }

    public void render(Entity entity, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch, float scale) {
        EntitySniffer sniffer = (EntitySniffer)entity;
        this.parts.reset();
        float partial = age - (float)sniffer.ticksExisted;
        float actionTicks = sniffer.getActionTicks(partial);
        this.parts.part("head").addRotation(headPitch * ((float)Math.PI / 180), netHeadYaw * ((float)Math.PI / 180), 0.0f);
        float walking = Math.min(limbSwingAmount * 100.0f, 1.0f);
        (sniffer.getAction() == EntitySniffer.Action.SEARCHING ? this.search : this.walk).apply(limbSwing * 9.0f, walking);
        switch (sniffer.getAction()) {
            case SCENTING: {
                this.sniffSearch.apply(actionTicks, 1.0f);
                break;
            }
            case SNIFFING: {
                this.sniff.apply(actionTicks, 1.0f);
                break;
            }
            case DIGGING: {
                this.dig.apply(actionTicks, 1.0f);
                break;
            }
            case RISING: {
                this.rise.apply(actionTicks, 1.0f);
                break;
            }
            case HAPPY: {
                this.happy.apply(actionTicks, 1.0f);
                break;
            }
        }
        this.parts.render(scale);
    }
}

