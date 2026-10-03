package brentmaas.buildguide.neoforge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import brentmaas.buildguide.common.BuildGuide;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;

@Mixin(LevelRenderer.class)
public class MixinLevelRenderer {
	@Inject(method = "executeOutline", at = @At(value = "HEAD"), remap = false)
	private void executeOutlineBegin(final FeatureRenderDispatcher.PreparedFrame featureFrame, CallbackInfo callbackInfo) {
		BuildGuide.renderHandler.render();
	}
}
