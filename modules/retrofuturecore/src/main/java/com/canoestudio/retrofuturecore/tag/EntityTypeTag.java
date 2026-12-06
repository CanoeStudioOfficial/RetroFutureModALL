package com.canoestudio.retrofuturecore.tag;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class EntityTypeTag extends Tag<EntityEntry> {

    EntityTypeTag(ResourceLocation id) {
        super(TagRegistry.ENTITY_TYPE, id);
    }

    public boolean contains(Entity entity) {
        return entity != null && contains(entity.getClass());
    }

    public boolean contains(Class<? extends Entity> type) {
        EntityEntry entry = type == null ? null : EntityRegistry.getEntry(type);
        return entry != null && contains(entry);
    }

    @Override
    protected boolean add(TagEntry entry, Contents<EntityEntry> out) {
        ResourceLocation rl = Tags.location(entry.id);
        if (!ForgeRegistries.ENTITIES.containsKey(rl)) {
            return false;
        }
        out.addWhole(ForgeRegistries.ENTITIES.getValue(rl));
        return true;
    }
}
