/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelBox
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.model.PositionTextureVertex
 *  net.minecraft.client.model.TexturedQuad
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityPolarBear
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityChicken
 *  net.minecraft.entity.passive.EntityDonkey
 *  net.minecraft.entity.passive.EntityLlama
 *  net.minecraft.entity.passive.EntityMule
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.entity.passive.EntityRabbit
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.BabyKeyframeAnimation;
import xy177.farmersfuturedelight.client.model.ModernRabbitAnimationState;

public class ModelModernBaby
extends ModelBiped {
    private final Map<String, ModelRenderer> parts = new LinkedHashMap<String, ModelRenderer>();
    private final Map<ModelRenderer, float[]> poses = new LinkedHashMap<ModelRenderer, float[]>();
    private final ModelRenderer empty = new ModelRenderer((ModelBase)this);
    private final ModelRenderer root;
    private float partialTicks;
    private final BabyKeyframeAnimation hopAnimation;
    private final BabyKeyframeAnimation idleAnimation;
    private final boolean adultRabbit;
    private final Map<EntityRabbit, RabbitAnimationState> rabbitStates = new WeakHashMap<EntityRabbit, RabbitAnimationState>();

    public ModelModernBaby(String name) {
        this.adultRabbit = "rabbit_adult".equals(name);
        BabyKeyframeAnimation babyKeyframeAnimation = this.adultRabbit ? new BabyKeyframeAnimation("rabbit", "hop") : (this.hopAnimation = "rabbit".equals(name) ? new BabyKeyframeAnimation("rabbit_hop") : null);
        this.idleAnimation = this.adultRabbit ? new BabyKeyframeAnimation("rabbit", "idle_head_tilt") : ("rabbit".equals(name) ? new BabyKeyframeAnimation("rabbit_idle_head_tilt") : null);
        String modelPath = this.adultRabbit ? "rabbit/adult" : "baby/" + name;
        try (InputStream stream = ModelModernBaby.class.getResourceAsStream("/assets/farmers_future_delight/models/entity/" + modelPath + ".json");){
            if (stream == null) {
                throw new IllegalArgumentException("Missing baby model: " + name);
            }
            JsonObject data = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            this.root = this.load("root", data);
        }
        catch (IOException exception) {
            throw new IllegalStateException("Failed to load baby model: " + name, exception);
        }
        this.field_78116_c = this.part("head");
        this.field_178720_f = this.part("hat");
        this.field_78115_e = this.part("body");
        this.field_178723_h = this.part("right_arm");
        this.field_178724_i = this.part("left_arm");
        this.field_178721_j = this.part("right_leg");
        this.field_178722_k = this.part("left_leg");
    }

    private ModelRenderer load(String name, JsonObject data) {
        ModelRenderer result = new ModelRenderer((ModelBase)this);
        this.parts.put(name, result);
        float[] pose = new float[6];
        for (int index = 0; index < pose.length; ++index) {
            pose[index] = data.getAsJsonArray("pose").get(index).getAsFloat();
        }
        this.poses.put(result, pose);
        for (JsonElement cube : data.getAsJsonArray("cubes")) {
            result.field_78804_l.add(new BakedBox(result, cube.getAsJsonArray()));
        }
        for (Map.Entry entry : data.getAsJsonObject("children").entrySet()) {
            result.func_78792_a(this.load((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsJsonObject()));
        }
        this.reset(result, pose);
        return result;
    }

    public ModelRenderer part(String name) {
        ModelRenderer result = this.parts.get(name);
        return result == null ? this.empty : result;
    }

    private void reset(ModelRenderer part, float[] pose) {
        part.func_78793_a(pose[0], pose[1], pose[2]);
        part.field_78795_f = pose[3];
        part.field_78796_g = pose[4];
        part.field_78808_h = pose[5];
        part.field_78806_j = true;
    }

    public void func_78086_a(EntityLivingBase entity, float swing, float amount, float partial) {
        this.partialTicks = partial;
    }

    public void func_78088_a(Entity entity, float swing, float amount, float age, float yaw, float pitch, float scale) {
        this.func_78087_a(swing, amount, age, yaw, pitch, scale, entity);
        this.renderPrepared(scale);
    }

    protected void renderPrepared(float scale) {
        this.root.func_78785_a(scale);
    }

    protected void copyPose(ModelModernBaby source) {
        for (Map.Entry<String, ModelRenderer> entry : this.parts.entrySet()) {
            ModelRenderer original = source.parts.get(entry.getKey());
            if (original == null) continue;
            ModelRenderer destination = entry.getValue();
            this.reset(destination, this.poses.get(destination));
            float[] origin = source.poses.get(original);
            destination.field_78800_c += original.field_78800_c - origin[0];
            destination.field_78797_d += original.field_78797_d - origin[1];
            destination.field_78798_e += original.field_78798_e - origin[2];
            destination.field_78795_f += original.field_78795_f - origin[3];
            destination.field_78796_g += original.field_78796_g - origin[4];
            destination.field_78808_h += original.field_78808_h - origin[5];
        }
    }

    public void func_78087_a(float swing, float amount, float age, float yaw, float pitch, float scale, Entity entity) {
        for (Map.Entry<ModelRenderer, float[]> entry : this.poses.entrySet()) {
            this.reset(entry.getKey(), entry.getValue());
        }
        this.part((String)"head").field_78795_f += pitch * ((float)Math.PI / 180);
        this.part((String)"head").field_78796_g += yaw * ((float)Math.PI / 180);
        float walk = MathHelper.func_76134_b((float)(swing * 0.6662f)) * 1.4f * amount;
        float opposite = MathHelper.func_76134_b((float)(swing * 0.6662f + (float)Math.PI)) * 1.4f * amount;
        if (!(entity instanceof EntityRabbit) && !(entity instanceof AbstractHorse)) {
            this.part((String)"right_hind_leg").field_78795_f += walk;
            this.part((String)"left_hind_leg").field_78795_f += opposite;
            this.part((String)"right_front_leg").field_78795_f += opposite;
            this.part((String)"left_front_leg").field_78795_f += walk;
        }
        if (entity instanceof EntityLlama) {
            this.part((String)"right_hind_leg").field_78795_f = walk;
            this.part((String)"left_hind_leg").field_78795_f = opposite;
            this.part((String)"right_front_leg").field_78795_f = opposite;
            this.part((String)"left_front_leg").field_78795_f = walk;
        } else if (entity instanceof AbstractHorse) {
            this.animateHorse((AbstractHorse)entity, swing, amount, age, yaw, pitch);
        }
        if (entity instanceof EntityChicken) {
            this.part((String)"right_leg").field_78795_f = walk;
            this.part((String)"left_leg").field_78795_f = opposite;
            this.part((String)"right_wing").field_78808_h = age;
            this.part((String)"left_wing").field_78808_h = -age;
        }
        if (entity instanceof EntitySheep) {
            EntitySheep sheep = (EntitySheep)entity;
            this.part((String)"head").field_78797_d += sheep.func_70894_j(this.partialTicks) * 4.5f;
            this.part((String)"head").field_78795_f = sheep.func_70890_k(this.partialTicks);
        }
        if (entity instanceof EntityWolf) {
            this.animateWolf((EntityWolf)entity, swing, amount);
        }
        if (entity instanceof EntityOcelot) {
            this.animateOcelot((EntityOcelot)entity, swing, amount);
        }
        if (entity instanceof EntityPolarBear) {
            this.animateBear((EntityPolarBear)entity);
        }
        if (entity instanceof EntityRabbit) {
            this.animateRabbit((EntityRabbit)entity);
        }
        if (entity instanceof EntityZombie) {
            this.animateZombie((EntityZombie)entity, swing, amount, age);
        }
        this.part((String)"left_chest").field_78806_j = false;
        this.part((String)"right_chest").field_78806_j = false;
    }

    private void animateWolf(EntityWolf wolf, float swing, float amount) {
        this.part((String)"tail").field_78796_g = wolf.func_70919_bu() ? 0.0f : MathHelper.func_76134_b((float)(swing * 0.6662f)) * 1.4f * amount;
        this.part((String)"tail").field_78795_f = wolf.func_70920_v();
        if (wolf.func_70906_o()) {
            this.part((String)"body").field_78797_d += 2.0f;
            this.part((String)"body").field_78798_e -= 1.0f;
            this.part((String)"body").field_78795_f = -0.7853982f;
            this.part((String)"tail").field_78797_d += 4.5f;
            this.part((String)"tail").field_78798_e -= 1.0f;
            for (String leg : new String[]{"right_hind_leg", "left_hind_leg"}) {
                this.part((String)leg).field_78797_d += 3.35f;
                this.part((String)leg).field_78798_e -= 2.5f;
                this.part((String)leg).field_78795_f = 4.712389f;
            }
            for (String leg : new String[]{"right_front_leg", "left_front_leg"}) {
                this.part((String)leg).field_78795_f = 5.811947f;
                this.part((String)leg).field_78797_d += 0.5f;
            }
            this.part((String)"right_front_leg").field_78800_c += 0.005f;
            this.part((String)"left_front_leg").field_78800_c -= 0.005f;
        }
        this.part((String)"body").field_78808_h = wolf.func_70923_f(this.partialTicks, -0.16f);
        this.part((String)"head").field_78808_h = wolf.func_70917_k(this.partialTicks) + wolf.func_70923_f(this.partialTicks, 0.0f);
        this.part((String)"tail").field_78808_h = wolf.func_70923_f(this.partialTicks, -0.2f);
    }

    private void animateOcelot(EntityOcelot cat, float swing, float amount) {
        if (cat.func_70093_af()) {
            this.part((String)"body").field_78797_d += 0.5f;
            this.part((String)"head").field_78797_d += 1.0f;
            this.part((String)"tail1").field_78797_d += 0.5f;
            this.part((String)"tail2").field_78797_d -= 2.0f;
            this.part((String)"tail2").field_78798_e += 1.0f;
            this.part((String)"tail1").field_78795_f = 1.5707964f;
            this.part((String)"tail2").field_78795_f = 1.5707964f;
        } else if (cat.func_70051_ag()) {
            this.part((String)"tail2").field_78797_d = this.part((String)"tail1").field_78797_d;
            this.part((String)"tail2").field_78798_e += 1.0f;
            this.part((String)"tail1").field_78795_f = 1.5707964f;
            this.part((String)"tail2").field_78795_f = 1.5707964f;
        }
        if (cat.func_70906_o()) {
            this.part((String)"body").field_78795_f -= 0.43633232f;
            this.part((String)"body").field_78797_d += 1.25f;
            this.part((String)"head").field_78798_e += 0.75f;
            this.part((String)"tail1").field_78795_f += 0.5454154f;
            this.part((String)"tail1").field_78797_d += 4.0f;
            this.part((String)"tail1").field_78798_e -= 0.9f;
            this.part((String)"left_hind_leg").field_78798_e -= 0.9f;
            this.part((String)"right_hind_leg").field_78798_e -= 0.9f;
        } else {
            float sprint = cat.func_70051_ag() ? 0.3f : (float)Math.PI;
            this.part((String)"left_hind_leg").field_78795_f = MathHelper.func_76134_b((float)(swing * 0.6662f)) * amount;
            this.part((String)"right_hind_leg").field_78795_f = MathHelper.func_76134_b((float)(swing * 0.6662f + sprint)) * amount;
            this.part((String)"left_front_leg").field_78795_f = MathHelper.func_76134_b((float)(swing * 0.6662f + (float)Math.PI + (cat.func_70051_ag() ? 0.3f : 0.0f))) * amount;
            this.part((String)"right_front_leg").field_78795_f = MathHelper.func_76134_b((float)(swing * 0.6662f + (cat.func_70051_ag() ? (float)Math.PI : 0.0f))) * amount;
            this.part((String)"tail2").field_78795_f = 1.7278761f + (cat.func_70051_ag() ? 0.31415927f : (cat.func_70093_af() ? 0.47123894f : 0.7853982f)) * MathHelper.func_76134_b((float)swing) * amount;
        }
    }

    private void animateBear(EntityPolarBear bear) {
        float standing = bear.func_189795_r(this.partialTicks);
        standing *= standing;
        this.part((String)"body").field_78795_f -= standing * (float)Math.PI * 0.35f;
        this.part((String)"body").field_78797_d += standing;
        for (String leg : new String[]{"right_front_leg", "left_front_leg"}) {
            this.part((String)leg).field_78797_d -= standing * 10.0f;
            this.part((String)leg).field_78798_e += standing * 2.0f;
            this.part((String)leg).field_78795_f -= standing * (float)Math.PI * 0.45f;
        }
        this.part((String)"head").field_78797_d -= standing * 24.0f;
        this.part((String)"head").field_78798_e += standing * 13.0f;
        this.part((String)"head").field_78795_f += standing * (float)Math.PI * 0.15f;
    }

    private void animateRabbit(EntityRabbit rabbit) {
        if (this.adultRabbit) {
            this.part((String)"head").field_78795_f -= this.poses.get(this.part("head"))[3];
            this.part((String)"head").field_78796_g -= this.poses.get(this.part("head"))[4];
            ModernRabbitAnimationState state = ModernRabbitAnimationState.get(rabbit);
            if (state.idleStart >= 0) {
                this.part((String)"head").field_78795_f = this.poses.get(this.part("head"))[3];
                this.part((String)"head").field_78796_g = this.poses.get(this.part("head"))[4];
                this.idleAnimation.apply(this, (float)rabbit.field_70173_aa + this.partialTicks - (float)state.idleStart);
            }
            if (state.hopping) {
                this.hopAnimation.apply(this, MathHelper.func_76131_a((float)rabbit.func_175521_o(this.partialTicks), (float)0.0f, (float)0.99999f) * 15.0f);
            }
            return;
        }
        RabbitAnimationState state = this.rabbitStates.computeIfAbsent(rabbit, ignored -> new RabbitAnimationState());
        float jump = rabbit.func_175521_o(0.0f);
        if (state.lastTick != rabbit.field_70173_aa) {
            int elapsed;
            int n = elapsed = state.lastTick < 0 ? 1 : Math.max(1, rabbit.field_70173_aa - state.lastTick);
            if (state.idleTimeout <= 0 && !rabbit.func_110167_bD() && !rabbit.func_175446_cd()) {
                state.idleTimeout = rabbit.func_70681_au().nextInt(40) + 180;
                state.idleStart = rabbit.field_70173_aa;
            } else if (jump > 0.0f) {
                if (state.hopStart < 0 || jump < state.previousJump) {
                    state.hopStart = rabbit.field_70173_aa;
                }
                state.idleStart = -1;
            } else {
                RabbitAnimationState rabbitAnimationState = state;
                rabbitAnimationState.idleTimeout = rabbitAnimationState.idleTimeout - elapsed;
                state.hopStart = -1;
            }
            state.lastTick = rabbit.field_70173_aa;
            state.previousJump = jump;
        }
        if (rabbit.func_110167_bD()) {
            state.idleStart = -1;
        }
        if (state.idleStart >= 0) {
            this.part((String)"head").field_78795_f = this.poses.get(this.part("head"))[3];
            this.part((String)"head").field_78796_g = this.poses.get(this.part("head"))[4];
            this.idleAnimation.apply(this, (float)rabbit.field_70173_aa + this.partialTicks - (float)state.idleStart);
        }
        if (state.hopStart >= 0) {
            this.hopAnimation.apply(this, (float)rabbit.field_70173_aa + this.partialTicks - (float)state.hopStart);
        }
    }

    private void animateHorse(AbstractHorse horse, float swing, float amount, float age, float yaw, float pitch) {
        float headPitch;
        boolean donkey = horse instanceof EntityDonkey || horse instanceof EntityMule;
        float eating = horse.func_110258_o(this.partialTicks);
        float standing = horse.func_110223_p(this.partialTicks);
        float feeding = horse.func_110201_q(this.partialTicks);
        float inverse = 1.0f - standing;
        float f = headPitch = donkey ? -0.5235988f : pitch * ((float)Math.PI / 180);
        if (!donkey && amount > 0.2f) {
            headPitch += MathHelper.func_76134_b((float)(swing * 0.8f)) * 0.15f * amount;
        }
        ModelRenderer neck = this.part("head_parts");
        this.part((String)"head").field_78795_f = this.poses.get(this.part("head"))[3];
        this.part((String)"head").field_78796_g = this.poses.get(this.part("head"))[4];
        neck.field_78795_f = standing * (0.2617994f + headPitch) + eating * ((donkey ? 1.5707964f : 2.1816616f) + MathHelper.func_76126_a((float)age) * 0.05f) + (1.0f - Math.max(standing, eating)) * (0.5235988f + headPitch + feeding * MathHelper.func_76126_a((float)age) * 0.05f);
        neck.field_78796_g = (standing + 1.0f - Math.max(standing, eating)) * MathHelper.func_76131_a((float)yaw, (float)-20.0f, (float)20.0f) * ((float)Math.PI / 180);
        if (donkey) {
            neck.field_78797_d += eating * (-1.2f - neck.field_78797_d);
            neck.field_78798_e += standing * (-3.6f - neck.field_78798_e);
        } else {
            neck.field_78797_d += -2.0f * standing * (1.0f - eating) + 2.0f * eating;
            neck.field_78798_e += standing * (-4.0f - neck.field_78798_e);
        }
        this.part((String)"body").field_78795_f = -0.7853982f * standing + this.part((String)"body").field_78795_f * inverse;
        this.part((String)"left_front_leg").field_78797_d = this.part((String)"left_front_leg").field_78797_d - (donkey ? 1.0f : 4.0f) * standing;
        this.part((String)"left_front_leg").field_78798_e = this.part((String)"left_front_leg").field_78798_e + (donkey ? 0.5f : 0.0f) * standing;
        this.part((String)"right_front_leg").field_78797_d = this.part((String)"left_front_leg").field_78797_d;
        this.part((String)"right_front_leg").field_78798_e = this.part((String)"left_front_leg").field_78798_e;
        float leg = MathHelper.func_76134_b((float)((horse.func_70090_H() ? 0.2f : 1.0f) * swing * 0.6662f + (float)Math.PI));
        float bob = MathHelper.func_76134_b((float)(age * 0.6f + (float)Math.PI));
        float offset = donkey ? 0.0f : -1.0471976f;
        float standAngle = (donkey ? 1.0471976f : 0.2617994f) * standing;
        this.part((String)"left_hind_leg").field_78795_f = standAngle - leg * 0.5f * amount * inverse;
        this.part((String)"right_hind_leg").field_78795_f = standAngle + leg * 0.5f * amount * inverse;
        this.part((String)"left_front_leg").field_78795_f = (offset + bob) * standing + leg * 0.8f * amount * inverse;
        this.part((String)"right_front_leg").field_78795_f = (offset - bob) * standing - leg * 0.8f * amount * inverse;
        if (donkey) {
            this.part((String)"left_hind_leg").field_78797_d += standing * (-0.3f - this.part((String)"left_hind_leg").field_78797_d);
            this.part((String)"right_hind_leg").field_78797_d = this.part((String)"left_hind_leg").field_78797_d + standing * (-0.3f - this.part((String)"left_hind_leg").field_78797_d);
        }
        this.part((String)"tail").field_78795_f = (donkey ? -0.7853982f : -1.5707964f) + 0.5235988f + amount * 0.75f;
        this.part((String)"tail").field_78797_d += amount * 0.5f;
        this.part((String)"tail").field_78798_e += amount;
        this.part((String)"tail").field_78796_g = horse.field_110278_bp > 0 ? MathHelper.func_76134_b((float)(age * 0.7f)) : 0.0f;
    }

    private void animateZombie(EntityZombie zombie, float swing, float amount, float age) {
        this.field_178721_j.field_78795_f = MathHelper.func_76134_b((float)(swing * 0.6662f)) * 1.4f * amount;
        this.field_178722_k.field_78795_f = MathHelper.func_76134_b((float)(swing * 0.6662f + (float)Math.PI)) * 1.4f * amount;
        boolean raisedArms = zombie.func_184614_ca().func_190926_b();
        float attack = (raisedArms ? 1.0f : -1.0f) * MathHelper.func_76126_a((float)(this.field_78095_p * (float)Math.PI));
        float recovery = MathHelper.func_76126_a((float)((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * (float)Math.PI));
        this.field_178723_h.field_78808_h = 0.0f;
        this.field_178724_i.field_78808_h = 0.0f;
        this.field_178723_h.field_78796_g = (raisedArms ? -1.0f : 1.0f) * (0.1f - attack * 0.6f);
        this.field_178724_i.field_78796_g = -this.field_178723_h.field_78796_g;
        float raised = raisedArms ? (float)(-Math.PI) / (zombie.func_184734_db() ? 1.5f : 2.25f) : 0.0f;
        this.field_178723_h.field_78795_f = raised + attack * 1.2f - recovery * 0.4f;
        this.field_178724_i.field_78795_f = raised + attack * 1.2f - recovery * 0.4f;
        this.field_178723_h.field_78808_h += MathHelper.func_76134_b((float)(age * 0.09f)) * 0.05f + 0.05f;
        this.field_178724_i.field_78808_h -= MathHelper.func_76134_b((float)(age * 0.09f)) * 0.05f + 0.05f;
        this.field_178723_h.field_78795_f += MathHelper.func_76126_a((float)(age * 0.067f)) * 0.05f;
        this.field_178724_i.field_78795_f -= MathHelper.func_76126_a((float)(age * 0.067f)) * 0.05f;
        if (zombie instanceof EntityPigZombie) {
            float frequency = age * 0.1f + swing * 0.5f;
            float amplitude = 0.08f + amount * 0.4f;
            this.part((String)"left_ear").field_78808_h = -0.08726646f - MathHelper.func_76134_b((float)(frequency * 1.2f)) * amplitude;
            this.part((String)"right_ear").field_78808_h = 0.08726646f + MathHelper.func_76134_b((float)frequency) * amplitude;
        }
    }

    static final class BakedBox
    extends ModelBox {
        private final TexturedQuad[] faces;

        BakedBox(ModelRenderer renderer, JsonArray data) {
            super(renderer, 0, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f);
            this.faces = new TexturedQuad[data.size()];
            for (int faceIndex = 0; faceIndex < data.size(); ++faceIndex) {
                JsonArray vertices = data.get(faceIndex).getAsJsonObject().getAsJsonArray("vertices");
                PositionTextureVertex[] quad = new PositionTextureVertex[4];
                for (int vertexIndex = 0; vertexIndex < 4; ++vertexIndex) {
                    JsonArray vertex = vertices.get(vertexIndex).getAsJsonArray();
                    quad[vertexIndex] = new PositionTextureVertex(vertex.get(0).getAsFloat(), vertex.get(1).getAsFloat(), vertex.get(2).getAsFloat(), vertex.get(3).getAsFloat(), vertex.get(4).getAsFloat());
                }
                this.faces[faceIndex] = new TexturedQuad(quad);
            }
        }

        public void func_178780_a(BufferBuilder buffer, float scale) {
            for (TexturedQuad face : this.faces) {
                face.func_178765_a(buffer, scale);
            }
        }
    }

    private static final class RabbitAnimationState {
        private int lastTick = -1;
        private int idleTimeout;
        private int idleStart = -1;
        private int hopStart = -1;
        private float previousJump;

        private RabbitAnimationState() {
        }
    }
}

