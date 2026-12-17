package info.cho.passwordsApi;

import info.cho.passwords.customGui.CustomGui;
import info.cho.passwords.utls.Placeholders;
import info.cho.passwordsApi.password.PasswordConfig;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;
import java.util.function.Supplier;

public final class PasswordsApi {
    private static JavaPlugin plugin;
    private static DataManager dataManager;
    private static CustomGui customGui;
    private static Placeholders placeholders;
    private static Supplier<CustomGuiHandler> handler;

    private PasswordsApi() {}

    /** Called by Passwords during onLoad. The GUI listener is created later in onEnable. */
    public static void initialize(JavaPlugin owner, DataManager data, CustomGui gui,
                                  Placeholders registry, Supplier<CustomGuiHandler> guiHandler) {
        plugin = owner;
        dataManager = data;
        customGui = gui;
        placeholders = registry;
        handler = guiHandler;
    }

    public static JavaPlugin getPlugin() {
        return Objects.requireNonNull(plugin, "Passwords has not loaded yet");
    }

    public static DataManager getDataManager() {
        return dataManager;
    }

    public static CustomGui getCustomGui() {
        return customGui;
    }

    public static String getPluginVersion() {
        return getPlugin().getPluginMeta().getVersion();
    }

    public static CustomGuiHandler getCustomGuiHandler() {
        return handler.get();
    }

    public static String getConfigVersion() {
        return PasswordConfig.getVersion();
    }

    public static Placeholders getPlaceholders() {
        return placeholders;
    }
}