package com.optane.client.datagen.recipes;

import com.optane.block.EnderEndeavorsBlocks;
import com.optane.item.EnderEndeavorsItems;
import com.optane.potion.EnderEndeavorsPotions;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBrewingProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

/** Provides mod recipes. */
public class EnderEndeavorsRecipeProvider extends FabricRecipeProvider {

    /**
     * Creates the recipe provider.
     *
     * @param output pack output destination for generated files
     * @param registriesFuture async registry lookup used by the data generation pipeline
     */
    public EnderEndeavorsRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    /**
     * Creates the recipe generator.
     *
     * @param registries registry lookup
     * @param recipes recipe registry context
     * @param advancements advancement registry context
     * @return recipe generator
     */
    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries,
                                                  BootstrapContext<Recipe<?>> recipes,
                                                  BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            /** Registers recipe groups. */
            @Override
            public void buildRecipes() {
                registerEndcloudRecipe();
                registerChargedEndcloudRecipe();
                registerLevitationPotionRecipes();
            }

            /** Endcloud recipe hook. */
            private void registerEndcloudRecipe() {
                twoByTwoPacker(
                        RecipeCategory.BUILDING_BLOCKS,
                        EnderEndeavorsBlocks.ENDCLOUD,
                        EnderEndeavorsItems.ENDCLOUD_DUST
                );
            }

            /** Registers the Charged Endcloud crafting recipe. */
            private void registerChargedEndcloudRecipe() {
                threeByThreePacker(
                        RecipeCategory.BUILDING_BLOCKS,
                        EnderEndeavorsBlocks.CHARGED_ENDCLOUD,
                        EnderEndeavorsBlocks.ENDCLOUD
                );
            }

            /** Generates the base, extended and vanilla container transformations for levitation potions. */
            private void registerLevitationPotionRecipes() {
                FabricBrewingProvider brewingProvider = new FabricBrewingProvider(output) {
                    @Override
                    protected void buildMixes() {
                        buildMix(Potions.AWKWARD, EnderEndeavorsItems.ENDCLOUD_DUST, EnderEndeavorsPotions.LEVITATION);
                        buildMix(EnderEndeavorsPotions.LEVITATION, Items.REDSTONE, EnderEndeavorsPotions.LONG_LEVITATION);
                    }
                };

                brewingProvider.buildRecipes();
            }
        };
    }

}
