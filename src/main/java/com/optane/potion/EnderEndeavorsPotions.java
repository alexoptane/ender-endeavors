package com.optane.potion;

import com.optane.EnderEndeavors;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;

/** Registers Ender Endeavors potions using vanilla effects. */
public final class EnderEndeavorsPotions {
    /** Prevents instantiation. */
    private EnderEndeavorsPotions() {}

    private static final int EFFECT_AMPLIFIER = 9; // Amplifier 9 displays as Levitation X.
    private static final int BASE_DURATION_TICKS = 5 * 20;
    private static final int LONG_DURATION_TICKS = 10 * 20;

    public static final Holder<Potion> LEVITATION = register(
            "levitation", EnderEndeavorsPotionIds.LEVITATION, BASE_DURATION_TICKS
    );
    public static final Holder<Potion> LONG_LEVITATION = register(
            "levitation", EnderEndeavorsPotionIds.LONG_LEVITATION, LONG_DURATION_TICKS
    );

    /** Triggers static potion registration during mod initialization. */
    public static void register() {
        EnderEndeavors.LOGGER.info("Registering potions for " + EnderEndeavors.MOD_ID);
    }

    /**
     * Registers a potion with the vanilla levitation effect.
     *
     * @param name potion name used to construct its translation key
     * @param key potion registry key
     * @param duration effect duration in game ticks
     * @return the registered potion holder
     */
    private static Holder<Potion> register(String name, ResourceKey<Potion> key, int duration) {
        return Registry.registerForHolder(
                BuiltInRegistries.POTION,
                key,
                new Potion(name, new MobEffectInstance(MobEffects.LEVITATION, duration, EFFECT_AMPLIFIER))
        );
    }
}
