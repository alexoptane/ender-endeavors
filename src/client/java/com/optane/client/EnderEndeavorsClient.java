package com.optane.client;

import com.optane.particle.EndcloudAmbientParticles;
import com.optane.particle.EnderEndeavorsParticles;
import com.optane.potion.EnderEndeavorsPotions;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.particle.v1.FabricSpriteSet;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ReversePortalParticle;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;

import java.util.List;

/** Provides the mod's client initialization entry point. */
public class EnderEndeavorsClient implements ClientModInitializer {
	private static final float PALE_RED = 0.78F;
	private static final float PALE_GREEN = 0.74F;
	private static final float PALE_BLUE = 0.76F;

	/** Client setup hook. */
	@Override
	public void onInitializeClient() {
		ItemTooltipCallback.EVENT.register(
				(stack, context, type, tooltip) -> addLevitationPotionTooltip(stack, tooltip)
		);

		ParticleProviderRegistry registry = ParticleProviderRegistry.getInstance();
		registry.register(
				EnderEndeavorsParticles.ENDCLOUD_DUST_PALE,
				sprites -> createReversePortalProvider(sprites, null, true)
		);
		registry.register(
				EnderEndeavorsParticles.CHARGED_ENDCLOUD_DUST,
				sprites -> createReversePortalProvider(
						sprites, EndcloudAmbientParticles.CHARGED_LIFETIME_MIN_TICKS, false)
		);
		registry.register(
				EnderEndeavorsParticles.CHARGED_ENDCLOUD_DUST_PALE,
				sprites -> createReversePortalProvider(
						sprites, EndcloudAmbientParticles.CHARGED_LIFETIME_MIN_TICKS, true)
		);
	}

	/**
	 * Styles this mod's levitation potion effect as positive in its tooltip.
	 *
	 * @param stack hovered item
	 * @param tooltip assembled tooltip lines
	 */
	private static void addLevitationPotionTooltip(ItemStack stack, List<Component> tooltip) {
		if (!stack.is(Items.POTION) && !stack.is(Items.SPLASH_POTION) && !stack.is(Items.LINGERING_POTION)) {
			return;
		}

		PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
		if (contents == null || (!contents.is(EnderEndeavorsPotions.LEVITATION)
				&& !contents.is(EnderEndeavorsPotions.LONG_LEVITATION))) {
			return;
		}

		String effectName = Component.translatable(MobEffects.LEVITATION.value().getDescriptionId()).getString();
		for (int index = 0; index < tooltip.size(); index++) {
			Component line = tooltip.get(index);
			if (line.getString().startsWith(effectName)) {
				tooltip.set(index, line.copy().withStyle(ChatFormatting.BLUE));
				break;
			}
		}
	}

	/**
	 * Wraps vanilla's {@link ReversePortalParticle.ReversePortalProvider} with optional
	 * custom lifetime and pale tint.
	 *
	 * @param sprites particle sprite set
	 * @param minLifetimeTicks base lifetime in ticks ({@code null} keeps vanilla's 60-61 ticks)
	 * @param paleTint whether to apply the pale Endcloud dust color
	 * @return configured particle provider
	 */
	private static ParticleProvider<SimpleParticleType> createReversePortalProvider(FabricSpriteSet sprites, Integer minLifetimeTicks, boolean paleTint
	) {
		ParticleProvider<SimpleParticleType> reversePortal = new ReversePortalParticle.ReversePortalProvider(sprites);
		return (type, level, x, y, z, velocityX, velocityY, velocityZ, random) -> {
			SingleQuadParticle particle = (SingleQuadParticle) reversePortal.createParticle(
					type, level, x, y, z, velocityX, velocityY, velocityZ, random
			);
			if (minLifetimeTicks != null) {
				particle.setLifetime(minLifetimeTicks
						+ random.nextInt(EndcloudAmbientParticles.LIFETIME_RANDOM_SPAN_TICKS));
			}
			if (paleTint) {
				particle.setColor(PALE_RED, PALE_GREEN, PALE_BLUE);
			}
			return particle;
		};
	}
}
