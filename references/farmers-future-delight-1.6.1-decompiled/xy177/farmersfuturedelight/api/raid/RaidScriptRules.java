/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.api.raid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.EnumDifficulty;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;

public final class RaidScriptRules {
    private final NBTTagCompound data;
    private final Map<Integer, WaveRule> waves;
    private final List<String> targets;
    private final List<String> hostiles;
    private final Map<String, String> names;

    public RaidScriptRules(NBTTagCompound source) {
        this.data = source.func_74737_b();
        if (this.data.func_74764_b("NameKey")) {
            if (!this.data.func_150297_b("NameKey", 8)) {
                throw new IllegalArgumentException("Raid name key must be a string");
            }
            RaidScriptRules.nameText(this.data.func_74779_i("NameKey"));
        }
        if (this.data.func_74764_b("Names") && !this.data.func_150297_b("Names", 10)) {
            throw new IllegalArgumentException("Raid names must be a compound");
        }
        TreeMap<String, String> localized = new TreeMap<String, String>();
        NBTTagCompound entries = this.data.func_74775_l("Names");
        for (String language : entries.func_150296_c()) {
            if (!entries.func_150297_b(language, 8)) {
                throw new IllegalArgumentException("Raid name must be a string");
            }
            localized.put(RaidScriptRules.languageCode(language), RaidScriptRules.nameText(entries.func_74779_i(language)));
        }
        this.names = Collections.unmodifiableMap(localized);
        if (this.data.func_74764_b("Shape") && !"circle".equals(this.data.func_74779_i("Shape")) && !"square".equals(this.data.func_74779_i("Shape"))) {
            throw new IllegalArgumentException("Raid shape must be circle or square");
        }
        if (this.hasGeometry() && (!Double.isFinite(this.size()) || this.size() <= 0.0 || this.size() > 1024.0 || !Double.isFinite(this.height()) || this.height() <= 0.0 || this.height() > 2048.0)) {
            throw new IllegalArgumentException("Raid size must be in (0,1024], height in (0,2048]");
        }
        if (!("normal".equals(this.playerAttitude()) || "hostile".equals(this.playerAttitude()) || "attack".equals(this.playerAttitude()))) {
            throw new IllegalArgumentException("Player attitude must be normal, hostile or attack");
        }
        TreeMap<Integer, WaveRule> copy = new TreeMap<Integer, WaveRule>();
        NBTTagList list = this.data.func_150295_c("Waves", 10);
        for (int index = 0; index < list.func_74745_c(); ++index) {
            WaveRule rule = new WaveRule(list.func_150305_b(index));
            if (copy.put(rule.number, rule) == null) continue;
            throw new IllegalArgumentException("Duplicate raid wave " + rule.number);
        }
        if (copy.size() > 64) {
            throw new IllegalArgumentException("Too many raid waves");
        }
        this.waves = Collections.unmodifiableMap(copy);
        this.targets = this.selectors("Targets");
        this.hostiles = this.selectors("Hostiles");
    }

    private List<String> selectors(String key) {
        ArrayList<String> result = new ArrayList<String>();
        NBTTagList list = this.data.func_150295_c(key, 8);
        for (int index = 0; index < list.func_74745_c(); ++index) {
            String value = list.func_150307_f(index);
            if (value.startsWith("uuid:")) {
                UUID.fromString(value.substring(5));
            } else {
                RaidEventDefinition.identifier(value);
            }
            result.add(value);
        }
        return Collections.unmodifiableList(result);
    }

    public NBTTagCompound write() {
        return this.data.func_74737_b();
    }

    public static String languageCode(String language) {
        if (language == null) {
            throw new IllegalArgumentException("Expected a language code");
        }
        String code = language.toLowerCase(Locale.ROOT).replace('-', '_');
        if (code.length() > 32 || !code.matches("[a-z0-9]+(?:_[a-z0-9]+)*")) {
            throw new IllegalArgumentException("Invalid language code " + language);
        }
        return code;
    }

    public static String nameText(String text) {
        if (text == null || text.trim().isEmpty() || text.length() > 256) {
            throw new IllegalArgumentException("Expected a nonempty raid name or translation key of at most 256 characters");
        }
        return text;
    }

    public ITextComponent displayName(String language, String fallbackKey) {
        String code = language == null ? "en_us" : language.toLowerCase(Locale.ROOT).replace('-', '_');
        String text = this.names.get(code);
        if (text != null) {
            return new TextComponentString(text);
        }
        if (this.data.func_150297_b("NameKey", 8)) {
            return new TextComponentTranslation(this.data.func_74779_i("NameKey"), new Object[0]);
        }
        text = this.names.get("en_us");
        if (text == null && !this.names.isEmpty()) {
            text = this.names.values().iterator().next();
        }
        return text == null ? new TextComponentTranslation(fallbackKey, new Object[0]) : new TextComponentString(text);
    }

    public boolean hasGeometry() {
        return this.data.func_74764_b("Shape");
    }

    public boolean followsPlayer() {
        return this.data.func_74767_n("Follow");
    }

    public boolean replacesWaves() {
        return this.data.func_74767_n("ReplaceWaves");
    }

    public boolean hasFixedCenter() {
        return this.data.func_74764_b("Center");
    }

    public BlockPos fixedCenter() {
        return BlockPos.func_177969_a((long)this.data.func_74763_f("Center"));
    }

    public boolean hasDimension() {
        return this.data.func_74764_b("Dimension");
    }

    public int dimension() {
        return this.data.func_74762_e("Dimension");
    }

    public double size() {
        return this.data.func_74764_b("Size") ? this.data.func_74769_h("Size") : 96.0;
    }

    public double height() {
        return this.data.func_74764_b("Height") ? this.data.func_74769_h("Height") : 96.0;
    }

    public String playerAttitude() {
        return this.data.func_74764_b("Players") ? this.data.func_74779_i("Players") : "normal";
    }

    public WaveRule rule(int number) {
        return this.waves.get(number);
    }

    public Map<Integer, WaveRule> waves() {
        return this.waves;
    }

    public List<Integer> numbers(RaidEventDefinition definition, EnumDifficulty difficulty, int omen) {
        TreeSet<Integer> numbers = new TreeSet<Integer>();
        if (!this.replacesWaves()) {
            int count = definition.getWaves(difficulty).size();
            if (definition.getBonusOmenLevel() > 0 && omen >= definition.getBonusOmenLevel()) {
                count += definition.getBonusWaves(difficulty).size();
            }
            for (int index = 1; index <= count; ++index) {
                numbers.add(index);
            }
        }
        for (WaveRule rule : this.waves.values()) {
            if (rule.pools.isEmpty()) continue;
            numbers.add(rule.number);
        }
        return Collections.unmodifiableList(new ArrayList(numbers));
    }

    public boolean contains(BlockPos center, BlockPos position, double legacyRadius) {
        if (!this.hasGeometry()) {
            return center.func_177951_i((Vec3i)position) < legacyRadius * legacyRadius;
        }
        double horizontalX = (double)position.func_177958_n() - (double)center.func_177958_n();
        double horizontalZ = (double)position.func_177952_p() - (double)center.func_177952_p();
        double radius = this.size() / 2.0;
        return Math.abs((double)position.func_177956_o() - (double)center.func_177956_o()) <= this.height() && ("square".equals(this.data.func_74779_i("Shape")) ? Math.abs(horizontalX) <= radius && Math.abs(horizontalZ) <= radius : horizontalX * horizontalX + horizontalZ * horizontalZ <= radius * radius);
    }

    public boolean hasTargets() {
        return !this.targets.isEmpty() || "attack".equals(this.playerAttitude());
    }

    public boolean hasTargeting() {
        return this.hasTargets() || !this.hostiles.isEmpty() || "hostile".equals(this.playerAttitude());
    }

    public boolean isTarget(EntityLivingBase entity) {
        return entity instanceof EntityPlayer && "attack".equals(this.playerAttitude()) || RaidScriptRules.matches(this.targets, entity);
    }

    public boolean isHostile(EntityLivingBase entity) {
        return this.isTarget(entity) || entity instanceof EntityPlayer && "hostile".equals(this.playerAttitude()) || RaidScriptRules.matches(this.hostiles, entity);
    }

    private static boolean matches(List<String> values, EntityLivingBase entity) {
        ResourceLocation type = EntityList.func_191301_a((Entity)entity);
        for (String value : values) {
            if (!value.equals("uuid:" + entity.func_110124_au()) && (type == null || !value.equals(type.toString()))) continue;
            return true;
        }
        return false;
    }

    public void validateReferences(RaidEventDefinition definition) {
        for (WaveRule rule : this.waves.values()) {
            for (Pool pool : rule.pools) {
                EntityEntry entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(pool.entity);
                if (entry != null && entry.getEntityClass() != null && EntityLiving.class.isAssignableFrom(entry.getEntityClass())) continue;
                throw new IllegalArgumentException("Expected registered living mob " + pool.entity);
            }
        }
        for (String selector : RaidScriptRules.concat(this.targets, this.hostiles)) {
            if (selector.startsWith("uuid:") || ForgeRegistries.ENTITIES.containsKey(new ResourceLocation(selector))) continue;
            throw new IllegalArgumentException("Unknown raid target " + selector);
        }
        for (WaveRule rule : this.waves.values()) {
            boolean found = false;
            for (EnumDifficulty difficulty : new EnumDifficulty[]{EnumDifficulty.EASY, EnumDifficulty.NORMAL, EnumDifficulty.HARD}) {
                if (!this.numbers(definition, difficulty, 255).contains(rule.number)) continue;
                found = true;
            }
            if (found) continue;
            throw new IllegalArgumentException("Undefined raid wave " + rule.number);
        }
        for (EnumDifficulty difficulty : definition.getWaves().keySet()) {
            if (this.numbers(definition, difficulty, 255).size() <= 64) continue;
            throw new IllegalArgumentException("Too many combined raid waves");
        }
    }

    private static List<String> concat(List<String> first, List<String> second) {
        ArrayList<String> result = new ArrayList<String>(first);
        result.addAll(second);
        return result;
    }

    public static final class Pool {
        public final ResourceLocation entity;
        public final int minimum;
        public final int maximum;
        public final double weight;
        public final boolean adjust;
        private final RaidEventDefinition.Participant participant;
        private final int cost;

        private Pool(NBTTagCompound value) {
            this.entity = RaidEventDefinition.identifier(value.func_74779_i("Entity"));
            this.minimum = value.func_74764_b("Min") ? value.func_74762_e("Min") : 0;
            this.maximum = value.func_74764_b("Max") ? value.func_74762_e("Max") : 1024;
            this.weight = value.func_74769_h("Weight");
            this.adjust = value.func_74767_n("Adjust");
            if (this.minimum < 0 || this.maximum < this.minimum || this.maximum > 1024 || !Double.isFinite(this.weight) || this.weight <= 0.0 || this.weight > 1.0E9) {
                throw new IllegalArgumentException("Invalid mob bounds or weight");
            }
            this.participant = new RaidEventDefinition.Participant(this.entity, 1, false, new NBTTagCompound(), Collections.emptyList());
            this.cost = 1;
        }

        private Pool(RaidEventDefinition.Participant source) {
            this.entity = source.getEntity();
            this.minimum = 0;
            this.maximum = 1024;
            this.weight = source.getCount();
            this.adjust = true;
            this.participant = new RaidEventDefinition.Participant(this.entity, 1, false, source.getNbt(), source.getPassengers());
            this.cost = new RaidEventDefinition.Wave(Collections.singletonList(this.participant)).getEntityCount();
        }
    }

    public static final class WaveRule {
        public final int number;
        public final int delay;
        public final int cycles;
        public final int minimum;
        public final int maximum;
        public final List<Pool> pools;
        private final boolean replacePool;

        private WaveRule(NBTTagCompound value) {
            this.number = value.func_74762_e("Number");
            this.delay = value.func_74764_b("Delay") ? value.func_74762_e("Delay") : -1;
            this.cycles = value.func_74764_b("Cycles") ? value.func_74762_e("Cycles") : 1;
            this.minimum = value.func_74764_b("Min") ? value.func_74762_e("Min") : -1;
            this.maximum = value.func_74764_b("Max") ? value.func_74762_e("Max") : this.minimum;
            this.replacePool = value.func_74767_n("ReplacePool");
            if (this.number <= 0 || this.delay < -1 || this.cycles < 0 || this.minimum < -1 || this.maximum < this.minimum || this.maximum > 1024) {
                throw new IllegalArgumentException("Invalid wave number, delay, cycles or count range");
            }
            ArrayList<Pool> entries = new ArrayList<Pool>();
            LinkedHashSet<ResourceLocation> seen = new LinkedHashSet<ResourceLocation>();
            NBTTagList list = value.func_150295_c("Pools", 10);
            long sumMin = 0L;
            for (int index = 0; index < list.func_74745_c(); ++index) {
                Pool entry = new Pool(list.func_150305_b(index));
                if (!seen.add(entry.entity)) {
                    throw new IllegalArgumentException("Duplicate wave mob " + entry.entity);
                }
                if (entry.adjust) {
                    sumMin += (long)entry.minimum;
                }
                entries.add(entry);
            }
            if (entries.size() > 1024 || sumMin > 1024L) {
                throw new IllegalArgumentException("Wave exceeds entity limit");
            }
            this.pools = Collections.unmodifiableList(entries);
        }

        public List<RaidEventDefinition.Participant> draw(Random random, List<RaidEventDefinition.Participant> original, int budget) {
            int index;
            List<Pool> entries = this.pools;
            if (entries.isEmpty() && this.minimum < 0) {
                return original;
            }
            if (!this.replacePool && !original.isEmpty()) {
                entries = new ArrayList<Pool>();
                for (RaidEventDefinition.Participant participant : original) {
                    boolean overridden = false;
                    for (Pool configured : this.pools) {
                        if (!configured.entity.equals((Object)participant.getEntity())) continue;
                        overridden = true;
                    }
                    if (overridden) continue;
                    entries.add(new Pool(participant));
                }
                entries.addAll(this.pools);
            }
            if (entries.isEmpty()) {
                return Collections.emptyList();
            }
            int count = this.minimum < 0 ? (original.isEmpty() ? entries.size() : WaveRule.count(original)) : this.minimum + random.nextInt(this.maximum - this.minimum + 1);
            int[] quantities = new int[entries.size()];
            double[] weights = new double[entries.size()];
            for (index = 0; index < weights.length; ++index) {
                weights[index] = entries.get((int)index).weight;
            }
            for (int slot = 0; slot < count; ++slot) {
                int selected = WaveRule.pick(random, weights);
                while (selected >= 0 && quantities[selected] >= entries.get((int)selected).maximum && entries.get((int)selected).adjust) {
                    weights[selected] = 0.0;
                    selected = WaveRule.pick(random, weights);
                }
                if (selected < 0) break;
                if (quantities[selected] >= entries.get((int)selected).maximum) continue;
                int n = selected;
                quantities[n] = quantities[n] + 1;
            }
            for (index = 0; index < quantities.length; ++index) {
                if (!entries.get((int)index).adjust) continue;
                quantities[index] = Math.max(quantities[index], entries.get((int)index).minimum);
            }
            ArrayList<RaidEventDefinition.Participant> result = new ArrayList<RaidEventDefinition.Participant>();
            for (int index2 = 0; index2 < quantities.length; ++index2) {
                Pool entry = entries.get(index2);
                for (int quantity = 0; quantity < quantities[index2] && budget >= entry.cost; budget -= entry.cost, ++quantity) {
                    result.add(entry.participant);
                }
            }
            return result;
        }

        private static int count(List<RaidEventDefinition.Participant> participants) {
            int count = 0;
            for (RaidEventDefinition.Participant participant : participants) {
                count += participant.getCount();
            }
            return count;
        }

        private static int pick(Random random, double[] weights) {
            double total = 0.0;
            for (double weight : weights) {
                total += weight;
            }
            if (total <= 0.0) {
                return -1;
            }
            double value = random.nextDouble() * total;
            for (int index = 0; index < weights.length; ++index) {
                if (!((value -= weights[index]) < 0.0)) continue;
                return index;
            }
            return -1;
        }
    }
}

