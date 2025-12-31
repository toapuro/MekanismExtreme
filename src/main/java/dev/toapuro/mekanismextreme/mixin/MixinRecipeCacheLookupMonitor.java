package dev.toapuro.mekanismextreme.mixin;

import dev.toapuro.mekanismextreme.mixinimpl.RecipeCacheLookupMonitorMixinImpl;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.common.recipe.lookup.IRecipeLookupHandler;
import mekanism.common.recipe.lookup.monitor.RecipeCacheLookupMonitor;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = RecipeCacheLookupMonitor.class, remap = false)
public class MixinRecipeCacheLookupMonitor<RECIPE extends MekanismRecipe> {

    @Shadow
    @Final
    private IRecipeLookupHandler<RECIPE> handler;

    @Inject(method = "createNewCachedRecipe", at = @At("RETURN"))
    public void createNewCachedRecipe(@NotNull RECIPE recipe, int cacheIndex, CallbackInfoReturnable<CachedRecipe<RECIPE>> cir) {
        RecipeCacheLookupMonitorMixinImpl.INSTANCE.createNewCachedRecipe(cir.getReturnValue(), handler);
    }
}
