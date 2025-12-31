package dev.toapuro.mekanismextreme.mixin.accessor;

import mekanism.api.recipes.cache.CachedRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.IntSupplier;

@Mixin(value = CachedRecipe.class, remap = false)
public interface CachedRecipeAccessor {

    @Accessor("baselineMaxOperations")
    IntSupplier getBaselineMaxOperations();
}
