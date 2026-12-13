package su.plo.voice.fullvoiceradius.mixin;

import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import su.plo.voice.client.gui.settings.VoiceSettingsScreen;
import su.plo.voice.client.gui.settings.VoiceSettingsNavigation;
import su.plo.voice.client.config.VoiceClientConfig;
import su.plo.voice.api.client.PlasmoVoiceClient;

import su.plo.voice.fullvoiceradius.gui.FullVoiceRadiusTabWidget;
import su.plo.slib.api.chat.component.McTextComponent;

import java.lang.reflect.Field;

@Mixin(value = VoiceSettingsScreen.class, remap = false)
public abstract class VoiceSettingsScreenMixin {

    @Shadow
    @Final
    private VoiceSettingsNavigation navigation;

    @Shadow
    @Final
    private VoiceClientConfig config;

    @Inject(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lsu/plo/voice/client/gui/settings/VoiceSettingsNavigation;init()V",
                    shift = At.Shift.BEFORE
            ),
            remap = false
    )
    private void fullVoiceRadius$addTab(CallbackInfo ci) {

        PlasmoVoiceClient voiceClient =
                fullVoiceRadius$getVoiceClient();

        if (voiceClient == null) {
            return;
        }

        navigation.addTab(
                McTextComponent.translatable(
                        "fullvoiceradius.settings.title"
                ),
                Identifier.tryParse(
                        "plasmovoice:textures/icons/tabs/advanced.png"
                ),
        new FullVoiceRadiusTabWidget(
                        (VoiceSettingsScreen) (Object) this,
                        voiceClient,
                        config
                )
        );
    }

    @Unique
    private PlasmoVoiceClient fullVoiceRadius$getVoiceClient() {
        try {
            Field field = VoiceSettingsScreen.class.getDeclaredField("voiceClient");
            field.setAccessible(true);

            Object value = field.get(this);

            if (value instanceof PlasmoVoiceClient client) {
                return client;
            }

        } catch (ReflectiveOperationException e) {
            System.err.println(
                    "[FullVoiceRadius] Cannot access Plasmo Voice client"
            );
            e.printStackTrace();
        }

        return null;
    }
}
