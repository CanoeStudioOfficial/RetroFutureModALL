/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.CraftTweakerAPI
 *  crafttweaker.IAction
 *  crafttweaker.annotations.ZenRegister
 *  crafttweaker.api.entity.IEntity
 *  crafttweaker.api.entity.IEntityDefinition
 *  crafttweaker.api.entity.IEntityLiving
 *  crafttweaker.api.minecraft.CraftTweakerMC
 *  crafttweaker.api.world.IBlockPos
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.BossInfo$Color
 *  net.minecraft.world.BossInfo$Overlay
 *  net.minecraft.world.EnumDifficulty
 *  stanhebben.zenscript.annotations.ZenClass
 *  stanhebben.zenscript.annotations.ZenMethod
 */
package xy177.farmersfuturedelight.common.raid;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.api.entity.IEntityLiving;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.BossInfo;
import net.minecraft.world.EnumDifficulty;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistry;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;
import xy177.farmersfuturedelight.common.raid.RaidEventConfiguration;
import xy177.farmersfuturedelight.common.raid.RaidScriptValidation;

@ZenRegister
@ZenClass(value="mods.farmersfuturedelight.RaidBuilder")
public final class ScriptRaidBuilder {
    private final ResourceLocation id;
    private final boolean existing;
    private final List<Consumer<NBTTagCompound>> edits = new ArrayList<Consumer<NBTTagCompound>>();
    private boolean registered;

    ScriptRaidBuilder(String id, boolean existing) {
        this.id = RaidEventDefinition.identifier(id);
        this.existing = existing;
    }

    private ScriptRaidBuilder edit(Consumer<NBTTagCompound> operation) {
        if (this.registered) {
            throw new IllegalStateException("Raid builder has already been registered");
        }
        this.edits.add(operation);
        return this;
    }

    private static NBTTagCompound wave(NBTTagCompound data, int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Wave number must be positive");
        }
        NBTTagList waves = data.func_150295_c("Waves", 10);
        for (int index = 0; index < waves.func_74745_c(); ++index) {
            if (waves.func_150305_b(index).func_74762_e("Number") != number) continue;
            return waves.func_150305_b(index);
        }
        NBTTagCompound result = new NBTTagCompound();
        result.func_74768_a("Number", number);
        waves.func_74742_a((NBTBase)result);
        data.func_74782_a("Waves", (NBTBase)waves);
        return result;
    }

    @ZenMethod
    public ScriptRaidBuilder setName(String translationKey) {
        String key = RaidScriptRules.nameText(translationKey);
        return this.edit(data -> data.func_74778_a("NameKey", key));
    }

    @ZenMethod
    public ScriptRaidBuilder setName(String language, String text) {
        String code = RaidScriptRules.languageCode(language);
        String name = RaidScriptRules.nameText(text);
        return this.edit(data -> {
            NBTTagCompound names = data.func_74775_l("Names");
            names.func_74778_a(code, name);
            data.func_74782_a("Names", (NBTBase)names);
        });
    }

    @ZenMethod
    public ScriptRaidBuilder setRestTime(int number, int ticks) {
        if (ticks < 0) {
            throw new IllegalArgumentException("Rest time must be nonnegative");
        }
        return this.edit(data -> ScriptRaidBuilder.wave(data, number).func_74768_a("Delay", ticks));
    }

    @ZenMethod
    public ScriptRaidBuilder setWaveMobCount(int number, int count) {
        return this.setWaveMobCount(number, count, count);
    }

    @ZenMethod
    public ScriptRaidBuilder setWaveMobCount(int number, int minimum, int maximum) {
        if (minimum < 0 || maximum < minimum || maximum > 1024) {
            throw new IllegalArgumentException("Expected a wave count range in 0..1024");
        }
        return this.edit(data -> {
            NBTTagCompound rule = ScriptRaidBuilder.wave(data, number);
            rule.func_74768_a("Min", minimum);
            rule.func_74768_a("Max", maximum);
        });
    }

    @ZenMethod
    public ScriptRaidBuilder addWaveMob(int number, String entity, Integer maximum, Integer minimum, double weight, boolean adjust) {
        ResourceLocation type = RaidEventDefinition.identifier(entity);
        if (maximum != null && (maximum < 0 || maximum > 1024) || minimum != null && (minimum < 0 || minimum > 1024) || maximum != null && minimum != null && minimum > maximum || !Double.isFinite(weight) || weight <= 0.0 || weight > 1.0E9) {
            throw new IllegalArgumentException("Invalid mob bounds or weight");
        }
        return this.edit(data -> {
            NBTTagCompound rule = ScriptRaidBuilder.wave(data, number);
            NBTTagList pools = rule.func_150295_c("Pools", 10);
            for (int index = pools.func_74745_c() - 1; index >= 0; --index) {
                if (!pools.func_150305_b(index).func_74779_i("Entity").equals(type.toString())) continue;
                pools.func_74744_a(index);
            }
            NBTTagCompound pool = new NBTTagCompound();
            pool.func_74778_a("Entity", type.toString());
            if (maximum != null) {
                pool.func_74768_a("Max", maximum.intValue());
            }
            if (minimum != null) {
                pool.func_74768_a("Min", minimum.intValue());
            }
            pool.func_74780_a("Weight", weight);
            pool.func_74757_a("Adjust", adjust);
            pools.func_74742_a((NBTBase)pool);
            rule.func_74782_a("Pools", (NBTBase)pools);
        });
    }

    @ZenMethod
    public ScriptRaidBuilder addWaveMob(int number, String entity, double weight, boolean adjust) {
        return this.addWaveMob(number, entity, null, null, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder addWaveMob(int number, IEntityDefinition entity, Integer maximum, Integer minimum, double weight, boolean adjust) {
        return this.addWaveMob(number, entity.getId(), maximum, minimum, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder addWaveMob(int number, IEntityLiving entity, Integer maximum, Integer minimum, double weight, boolean adjust) {
        return this.addWaveMob(number, entity.getDefinition().getId(), maximum, minimum, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder addWaveMob(int number, IEntityDefinition entity, double weight, boolean adjust) {
        return this.addWaveMob(number, entity, null, null, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder addWaveMob(int number, IEntityLiving entity, double weight, boolean adjust) {
        return this.addWaveMob(number, entity, null, null, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder setWaveMob(int number, String entity, Integer maximum, Integer minimum, double weight, boolean adjust) {
        this.edit(data -> {
            ScriptRaidBuilder.wave(data, number).func_74782_a("Pools", (NBTBase)new NBTTagList());
            ScriptRaidBuilder.wave(data, number).func_74757_a("ReplacePool", true);
        });
        return this.addWaveMob(number, entity, maximum, minimum, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder setWaveMob(int number, IEntityDefinition entity, Integer maximum, Integer minimum, double weight, boolean adjust) {
        return this.setWaveMob(number, entity.getId(), maximum, minimum, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder setWaveMob(int number, IEntityLiving entity, Integer maximum, Integer minimum, double weight, boolean adjust) {
        return this.setWaveMob(number, entity.getDefinition().getId(), maximum, minimum, weight, adjust);
    }

    @ZenMethod
    public ScriptRaidBuilder setLoop(int number, int cycles) {
        if (cycles < 0) {
            throw new IllegalArgumentException("Cycle count must be nonnegative");
        }
        return this.edit(data -> ScriptRaidBuilder.wave(data, number).func_74768_a("Cycles", cycles));
    }

    @ZenMethod
    public ScriptRaidBuilder setRange(String shape, double size) {
        return this.setRange(shape, size, 96.0);
    }

    @ZenMethod
    public ScriptRaidBuilder setRange(String shape, double size, double height) {
        if (!"circle".equals(shape) && !"square".equals(shape)) {
            throw new IllegalArgumentException("Shape must be circle or square");
        }
        if (!Double.isFinite(size) || size <= 0.0 || size > 1024.0 || !Double.isFinite(height) || height <= 0.0 || height > 2048.0) {
            throw new IllegalArgumentException("Invalid raid size or height");
        }
        return this.edit(data -> {
            data.func_74778_a("Shape", shape);
            data.func_74780_a("Size", size);
            data.func_74780_a("Height", height);
        });
    }

    @ZenMethod
    public ScriptRaidBuilder setCenter(IBlockPos position) {
        long location = CraftTweakerMC.getBlockPos((IBlockPos)position).func_177986_g();
        return this.edit(data -> {
            data.func_74772_a("Center", location);
            data.func_74757_a("Follow", false);
            data.func_82580_o("Dimension");
        });
    }

    @ZenMethod
    public ScriptRaidBuilder setCenter(IBlockPos position, int dimension) {
        this.setCenter(position);
        return this.edit(data -> data.func_74768_a("Dimension", dimension));
    }

    @ZenMethod
    public ScriptRaidBuilder setCenter(String source) {
        if (!"triggerer".equals(source)) {
            throw new IllegalArgumentException("Center source must be triggerer");
        }
        return this.edit(data -> {
            data.func_74757_a("Follow", true);
            data.func_82580_o("Center");
            data.func_82580_o("Dimension");
        });
    }

    private ScriptRaidBuilder target(String list, String selector) {
        if (!selector.startsWith("uuid:")) {
            RaidEventDefinition.identifier(selector);
        }
        return this.edit(data -> {
            NBTTagList targets = data.func_150295_c(list, 8);
            boolean found = false;
            for (int index = 0; index < targets.func_74745_c(); ++index) {
                if (!targets.func_150307_f(index).equals(selector)) continue;
                found = true;
            }
            if (!found) {
                targets.func_74742_a((NBTBase)new NBTTagString(selector));
            }
            data.func_74782_a(list, (NBTBase)targets);
        });
    }

    @ZenMethod
    public ScriptRaidBuilder setRaidTarget(String entity) {
        return this.target("Targets", entity);
    }

    @ZenMethod
    public ScriptRaidBuilder setRaidTarget(IEntityDefinition entity) {
        return this.setRaidTarget(entity.getId());
    }

    @ZenMethod
    public ScriptRaidBuilder setRaidTarget(IEntityLiving entity) {
        return this.target("Targets", "uuid:" + CraftTweakerMC.getEntity((IEntity)entity).func_110124_au());
    }

    @ZenMethod
    public ScriptRaidBuilder setHostileTarget(String entity) {
        return this.target("Hostiles", entity);
    }

    @ZenMethod
    public ScriptRaidBuilder setHostileTarget(IEntityDefinition entity) {
        return this.setHostileTarget(entity.getId());
    }

    @ZenMethod
    public ScriptRaidBuilder setHostileTarget(IEntityLiving entity) {
        return this.target("Hostiles", "uuid:" + CraftTweakerMC.getEntity((IEntity)entity).func_110124_au());
    }

    @ZenMethod
    public ScriptRaidBuilder setPlayerAttitude(String attitude) {
        if (!("normal".equals(attitude) || "attack".equals(attitude) || "hostile".equals(attitude))) {
            throw new IllegalArgumentException("Attitude must be normal, attack or hostile");
        }
        return this.edit(data -> data.func_74778_a("Players", attitude));
    }

    @ZenMethod
    public void register() {
        if (this.registered) {
            throw new IllegalStateException("Raid builder has already been registered");
        }
        this.registered = true;
        final ArrayList<Consumer<NBTTagCompound>> operations = new ArrayList<Consumer<NBTTagCompound>>(this.edits);
        CraftTweakerAPI.apply((IAction)new IAction(){

            public void apply() {
                RaidEventConfiguration.applyScriptAction(() -> {
                    try {
                        ScriptRaidBuilder.this.publish(operations);
                    }
                    catch (RuntimeException exception) {
                        RaidScriptValidation.record(ScriptRaidBuilder.this.id.toString(), exception.getMessage());
                        CraftTweakerAPI.logError((String)("FFD raid " + ScriptRaidBuilder.this.id + ": " + exception.getMessage()));
                    }
                });
            }

            public String describe() {
                return (ScriptRaidBuilder.this.existing ? "Edit" : "Create") + " raid event " + ScriptRaidBuilder.this.id;
            }
        });
    }

    private void publish(List<Consumer<NBTTagCompound>> operations) {
        RaidEventDefinition.Builder builder;
        NBTTagCompound data;
        RaidEventDefinition previous = RaidEventRegistry.get(this.id);
        if (this.existing && previous == null) {
            throw new IllegalArgumentException("Unknown raid event " + this.id);
        }
        if (!this.existing && previous != null) {
            throw new IllegalArgumentException("Raid event already exists; use Raids.get: " + this.id);
        }
        NBTTagCompound nBTTagCompound = data = this.existing && previous.getScriptRules() != null ? previous.getScriptRules().write() : new NBTTagCompound();
        if (!this.existing) {
            data.func_74757_a("ReplaceWaves", true);
            data.func_74757_a("Follow", true);
            data.func_74778_a("Shape", "circle");
            data.func_74780_a("Size", 96.0);
            data.func_74780_a("Height", 96.0);
        }
        for (Consumer<NBTTagCompound> operation : operations) {
            operation.accept(data);
        }
        RaidScriptRules rules = new RaidScriptRules(data);
        if (this.existing) {
            builder = previous.toBuilder();
        } else {
            builder = RaidEventDefinition.builder(this.id).trigger(new RaidEventDefinition.Trigger(new ResourceLocation("farmers_future_delight:manual"), Collections.emptyList(), Collections.emptyList(), false, 0, 255)).radius(48.0).timing(new RaidEventDefinition.Timing(0, 0, 0, 200, Integer.MAX_VALUE)).bossBar(new RaidEventDefinition.BossBar(true, this.id.toString(), this.id + ".victory", this.id + ".defeat", BossInfo.Color.RED, BossInfo.Overlay.PROGRESS));
            ArrayList<RaidEventDefinition.Wave> templates = new ArrayList<RaidEventDefinition.Wave>();
            for (RaidScriptRules.WaveRule rule : rules.waves().values()) {
                if (rule.pools.isEmpty()) continue;
                templates.add(new RaidEventDefinition.Wave(Collections.singletonList(new RaidEventDefinition.Participant(rule.pools.get((int)0).entity, 1, false, new NBTTagCompound(), Collections.emptyList()))));
            }
            if (templates.isEmpty()) {
                throw new IllegalArgumentException("At least one wave needs mobs");
            }
            for (EnumDifficulty difficulty : new EnumDifficulty[]{EnumDifficulty.EASY, EnumDifficulty.NORMAL, EnumDifficulty.HARD}) {
                builder.waves(difficulty, templates);
            }
        }
        builder.scriptRules(rules);
        if (rules.hasGeometry()) {
            builder.radius(rules.size() / 2.0);
        }
        RaidEventDefinition definition = builder.build();
        if (this.existing) {
            RaidEventRegistry.registerData(definition);
        } else {
            RaidEventRegistry.register(definition);
        }
    }
}

