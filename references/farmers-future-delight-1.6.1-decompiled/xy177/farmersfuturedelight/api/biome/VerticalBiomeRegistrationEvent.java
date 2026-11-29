/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package xy177.farmersfuturedelight.api.biome;

import net.minecraftforge.fml.common.eventhandler.Event;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeRegistry;

public final class VerticalBiomeRegistrationEvent
extends Event {
    public VerticalBiomeDefinition register(VerticalBiomeDefinition definition) {
        return VerticalBiomeRegistry.register(definition);
    }
}

