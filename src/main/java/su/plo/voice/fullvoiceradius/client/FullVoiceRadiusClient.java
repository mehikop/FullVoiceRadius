package su.plo.voice.fullvoiceradius.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class FullVoiceRadiusClient implements ClientModInitializer {

    public static final double VOICE_RADIUS = 256.0;

    private static final Path CONFIG_PATH =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve("fullvoiceradius.properties");

    private static boolean enabled = true;

    @Override
    public void onInitializeClient() {
        loadConfig();

        System.out.println(
                "[FullVoiceRadius] Client initialized. Enabled: " + enabled
        );
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        saveConfig();

        System.out.println("[FullVoiceRadius] Enabled: " + enabled);
    }

    public static void toggle() {
        setEnabled(!enabled);
    }

    private static void loadConfig() {
        if (!Files.exists(CONFIG_PATH)) {
            saveConfig();
            return;
        }

        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(CONFIG_PATH)) {
            properties.load(input);

            enabled = Boolean.parseBoolean(
                    properties.getProperty("enabled", "true")
            );

        } catch (IOException e) {
            System.err.println("[FullVoiceRadius] Failed to load config");
            e.printStackTrace();
        }
    }

    private static void saveConfig() {
        Properties properties = new Properties();
        properties.setProperty("enabled", Boolean.toString(enabled));

        try {
            Files.createDirectories(CONFIG_PATH.getParent());

            try (OutputStream output = Files.newOutputStream(CONFIG_PATH)) {
                properties.store(output, "FullVoiceRadius configuration");
            }

        } catch (IOException e) {
            System.err.println("[FullVoiceRadius] Failed to save config");
            e.printStackTrace();
        }
    }
}
