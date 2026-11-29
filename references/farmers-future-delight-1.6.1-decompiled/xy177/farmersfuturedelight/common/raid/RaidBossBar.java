/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.BossInfoServer
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.raid;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.BossInfoServer;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;

final class RaidBossBar {
    private static final Field LANGUAGE = ObfuscationReflectionHelper.findField(EntityPlayerMP.class, (String)"field_71148_cg");
    private final RaidEventDefinition.BossBar style;
    private final Map<EntityPlayerMP, BossInfoServer> bars = new LinkedHashMap<EntityPlayerMP, BossInfoServer>();
    private Function<String, ITextComponent> name;
    private boolean visible;
    private float percent = 1.0f;

    RaidBossBar(RaidEventDefinition.BossBar style) {
        this.style = style;
        this.name = language -> new TextComponentTranslation(style.getTitle(), new Object[0]);
    }

    private ITextComponent title(EntityPlayerMP player) {
        try {
            return this.name.apply((String)LANGUAGE.get(player));
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot read raid viewer language", exception);
        }
    }

    void addPlayer(EntityPlayerMP player) {
        BossInfoServer bar = this.bars.get(player);
        if (bar != null) {
            bar.func_186739_a(this.title(player));
            return;
        }
        bar = new BossInfoServer(this.title(player), this.style.getColor(), this.style.getOverlay());
        bar.func_186735_a(this.percent);
        bar.func_186758_d(this.visible);
        this.bars.put(player, bar);
        bar.func_186760_a(player);
    }

    void removePlayer(EntityPlayerMP player) {
        BossInfoServer bar = this.bars.remove(player);
        if (bar != null) {
            bar.func_186761_b(player);
        }
    }

    Collection<EntityPlayerMP> getPlayers() {
        return Collections.unmodifiableSet(this.bars.keySet());
    }

    void setVisible(boolean value) {
        if (this.visible == value) {
            return;
        }
        this.visible = value;
        for (BossInfoServer bar : this.bars.values()) {
            bar.func_186758_d(value);
        }
    }

    void setName(Function<String, ITextComponent> value) {
        this.name = value;
        for (Map.Entry<EntityPlayerMP, BossInfoServer> entry : this.bars.entrySet()) {
            entry.getValue().func_186739_a(this.title(entry.getKey()));
        }
    }

    void setPercent(float value) {
        if (this.percent == value) {
            return;
        }
        this.percent = value;
        for (BossInfoServer bar : this.bars.values()) {
            bar.func_186735_a(value);
        }
    }
}

