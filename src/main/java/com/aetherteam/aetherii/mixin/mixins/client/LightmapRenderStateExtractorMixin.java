package com.aetherteam.aetherii.mixin.mixins.client;

import com.aetherteam.aetherii.mixin.ClientMixinHooks;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {
    @Inject(method = "extract(Lnet/minecraft/client/renderer/state/LightmapRenderState;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", shift = At.Shift.BEFORE))
    private void render(LightmapRenderState renderState, float partialTicks, CallbackInfo ci, @Local(name = "brightnessOption") float brightnessOption) {
        ClientMixinHooks.adjustLightmapBrightness(renderState, brightnessOption);
    }
}
