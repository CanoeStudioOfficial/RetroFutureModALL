/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.api.raid;

import xy177.farmersfuturedelight.api.raid.RaidEventContext;

public interface RaidEventCallbacks {
    public static final RaidEventCallbacks NONE = new RaidEventCallbacks(){};

    default public boolean canTrigger(RaidEventContext context) {
        return true;
    }

    default public void onLifecycle(RaidEventContext context, Lifecycle phase) {
    }

    default public Outcome getOutcome(RaidEventContext context) {
        return Outcome.CONTINUE;
    }

    default public void onReward(RaidEventContext context, Outcome outcome) {
    }

    public static enum Outcome {
        CONTINUE,
        VICTORY,
        DEFEAT,
        STOPPED;

    }

    public static enum Lifecycle {
        START,
        RESTORE,
        TICK,
        WAVE_START,
        WAVE_END,
        FINISH;

    }
}

