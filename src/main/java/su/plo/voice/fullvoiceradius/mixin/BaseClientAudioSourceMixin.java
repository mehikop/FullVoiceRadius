package su.plo.voice.fullvoiceradius.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import su.plo.voice.client.audio.source.BaseClientAudioSource;
import su.plo.voice.fullvoiceradius.client.FullVoiceRadiusClient;

@Mixin(value = BaseClientAudioSource.class, remap = false)
public abstract class BaseClientAudioSourceMixin {

    @Inject(
            method = "calculateDistanceGain",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private void fullVoiceRadius$overrideDistanceGain(
            double sourceDistance,
            double maxDistance,
            CallbackInfoReturnable<Double> cir
    ) {
        if (!FullVoiceRadiusClient.isEnabled()) {
            return;
        }

        if (sourceDistance <= FullVoiceRadiusClient.VOICE_RADIUS) {
            cir.setReturnValue(1.0);
        } else {
            cir.setReturnValue(0.0);
        }
    }
}
