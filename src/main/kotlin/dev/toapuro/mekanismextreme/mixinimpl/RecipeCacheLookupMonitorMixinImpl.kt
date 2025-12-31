package dev.toapuro.mekanismextreme.mixinimpl

import com.google.common.primitives.Ints
import dev.toapuro.mekanismextreme.mixin.accessor.CachedRecipeAccessor
import dev.toapuro.mekanismextreme.upgrades.MEUpgrades.PARALLEL_UPGRADE
import mekanism.api.recipes.MekanismRecipe
import mekanism.api.recipes.cache.CachedRecipe
import mekanism.common.recipe.lookup.IRecipeLookupHandler
import mekanism.common.tile.base.TileEntityMekanism

object RecipeCacheLookupMonitorMixinImpl {

    fun <RECIPE: MekanismRecipe> createNewCachedRecipe(cachedRecipe: CachedRecipe<RECIPE>, handler: IRecipeLookupHandler<RECIPE>) {
        val access = cachedRecipe as CachedRecipeAccessor
        val baselineMaxOperations = access.getBaselineMaxOperations()

        if (handler is TileEntityMekanism) {
            if (!handler.supportsUpgrade(PARALLEL_UPGRADE.get())) {
                return
            }

            cachedRecipe.setBaselineMaxOperations({
                Ints.saturatedCast((baselineMaxOperations.getAsInt() * getOperationsMultiplier(handler)).toLong())
            })
        }
    }

    fun getOperationsMultiplier(tile: TileEntityMekanism): Float {
        val upgrades = tile.component.getUpgrades(PARALLEL_UPGRADE.get())

        return 1.0f + upgrades * 0.5f
    }
}
