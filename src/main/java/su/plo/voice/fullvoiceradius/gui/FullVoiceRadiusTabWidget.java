package su.plo.voice.fullvoiceradius.gui;

import su.plo.voice.client.gui.settings.VoiceSettingsScreen;
import su.plo.voice.client.gui.settings.tab.TabWidget;
import su.plo.voice.client.config.VoiceClientConfig;
import su.plo.voice.api.client.PlasmoVoiceClient;
import su.plo.slib.api.chat.component.McTextComponent;

public class FullVoiceRadiusTabWidget extends TabWidget {

    public FullVoiceRadiusTabWidget(
            VoiceSettingsScreen parent,
            PlasmoVoiceClient voiceClient,
            VoiceClientConfig config
    ) {
        super(parent, voiceClient, config);
    }

    @Override
    public void init() {
        super.init();

        addEntry(
                new CategoryEntry(
                        McTextComponent.translatable(
                                "fullvoiceradius.settings.general"
                        )
                )
        );

        addEntry(
                new FullWidthEntry<>(
                        new FullVoiceRadiusToggle(
                                0,
                                0,
                                ELEMENT_WIDTH,
                                20
                        )
                )
        );
    }
}
