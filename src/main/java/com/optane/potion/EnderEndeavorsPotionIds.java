package com.optane.potion;

import com.optane.EnderEndeavors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.alchemy.Potion;

/** Defines potion registry keys. */
public final class EnderEndeavorsPotionIds {
    /** Prevents instantiation. */
    private EnderEndeavorsPotionIds() {}

    public static final ResourceKey<Potion> LEVITATION = create("levitation");
    public static final ResourceKey<Potion> LONG_LEVITATION = create("long_levitation");

    /**
     * Creates a potion key in the mod namespace.
     *
     * @param name registry path
     * @return potion registry key
     */
    private static ResourceKey<Potion> create(String name) {
        return ResourceKey.create(Registries.POTION, EnderEndeavors.id(name));
    }
}
