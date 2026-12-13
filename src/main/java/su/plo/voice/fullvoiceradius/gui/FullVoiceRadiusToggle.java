package su.plo.voice.fullvoiceradius.gui;

import org.lwjgl.glfw.GLFW;

import su.plo.lib.mod.client.gui.widget.GuiAbstractWidget;
import su.plo.slib.api.chat.component.McTextComponent;
import su.plo.voice.fullvoiceradius.client.FullVoiceRadiusClient;

public final class FullVoiceRadiusToggle extends GuiAbstractWidget {

    private static final McTextComponent ON =
            McTextComponent.translatable("message.plasmovoice.on");

    private static final McTextComponent OFF =
            McTextComponent.translatable("message.plasmovoice.off");

    public FullVoiceRadiusToggle(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    @Override
    public McTextComponent getText() {
        return FullVoiceRadiusClient.isEnabled() ? ON : OFF;
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        FullVoiceRadiusClient.toggle();
    }

    @Override
    public boolean keyPressed(int keyCode, int modifiers) {
        if (!active || !visible) {
            return false;
        }

        if (keyCode != GLFW.GLFW_KEY_ENTER
                && keyCode != GLFW.GLFW_KEY_SPACE
                && keyCode != GLFW.GLFW_KEY_KP_ENTER) {
            return false;
        }

        playDownSound();
        FullVoiceRadiusClient.toggle();

        return true;
    }
}
