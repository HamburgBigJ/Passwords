package info.cho.passwords;

import info.cho.passwords.customGui.CustomGui;
import info.cho.passwords.customGui.CustomGuiHandler;
import info.cho.passwords.placeholder.PlayerPlaceholder;
import info.cho.passwords.player.PasswordPlayerMode;
import info.cho.passwords.server.PasswordNoneMode;
import info.cho.passwords.server.PasswordPatternMode;
import info.cho.passwords.server.PasswordServerMode;
import info.cho.passwords.skript.SkriptModule;
import info.cho.passwords.utls.PLog;
import info.cho.passwords.utls.DataManager;
import info.cho.passwords.utls.Placeholders;
import info.cho.passwords.utls.PlayerInventorySave;
import info.cho.passwordsApi.PasswordsApi;
import info.cho.passwordsApi.password.PasswordConfig;
import io.papermc.paper.ServerBuildInfo;
import net.kyori.adventure.key.Key;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public class Passwords extends JavaPlugin {

    public static Passwords instance;
    private DataManager dataManager;

    public DataManager getDataManager() {
        return dataManager;
    }
    public static CustomGui customGui;
    public static CustomGuiHandler customGuiHandler;
    public static Placeholders placeholders;
    public static String version = "2.6.5";

    @Override
    public void onLoad() {
        instance = this;
        dataManager = new DataManager();
        customGui = new CustomGui();
        placeholders = new Placeholders();
        PasswordsApi.initialize(this, dataManager, customGui, placeholders, () -> customGuiHandler);
        saveDefaultConfig();
    }

    @Override
    public void onEnable() {
        customGuiHandler = new CustomGuiHandler();


        versionCheck();

        // PasswordGui registration
        customGui.registerGui("server", PasswordServerMode.class);
        customGui.registerGui("player", PasswordPlayerMode.class);
        customGui.registerGui("none", PasswordNoneMode.class);
        customGui.registerGui("pattern", PasswordPatternMode.class);

        // Placeholders
        placeholders.registerPlaceholder(PlayerPlaceholder.class);

        if (PasswordConfig.useAutoSave()) {
            PlayerInventorySave.savePlayerInventory();
        }

        if (!isFolia() && Bukkit.getPluginManager().isPluginEnabled("Skript")) {
            try {
                SkriptModule.register();
                PLog.info("Registered Passwords events for Skript.");
            } catch (LinkageError | RuntimeException error) {
                getLogger().log(java.util.logging.Level.WARNING,
                        "Could not register Passwords events. Check the installed Skript version.", error);
            }
        }

        PasswordsApi.getCustomGuiHandler().updateCurrentMode();

    }

    @Override
    public void onDisable() {
        PLog.debug("Disabling passwords plugin");
    }


    private void versionCheck() {
        if(!Objects.equals(version, getConfig().getString("version"))) {
            PLog.warning("!!!!!!!!-----------------------------------------------------------------------------------!!!!!!!!");
            PLog.warning("Your version is outdated! Please delete the config.yml and restart the server to get the latest version!");
            PLog.warning("DO NOT DELETE THE Data FOLDER OR ALL INVENTORIES WILL BE LOST!");
            PLog.warning("Your version: " + version);
            PLog.warning("Config version: " + PasswordConfig.getVersion());
            PLog.warning("!!!!!!!!-----------------------------------------------------------------------------------!!!!!!!!");
        } else {
            PLog.info("Your version is up to date!");

            PLog.debug("!!!!!!!!------------------------ This is not an Error -------------------------------------!!!!!!!!");
            PLog.debug("Your version: " + version);
            if (isFolia()) { PLog.debug("Version: Folia"); }
            else { PLog.debug("Version: Paper"); }
            PLog.debug("Config version: " + PasswordConfig.getVersion());
            PLog.debug("!!!!!!!!-----------------------------------------------------------------------------------!!!!!!!!");

        }
    }

    public static boolean isFolia() {
        return ServerBuildInfo.buildInfo().isBrandCompatible(Key.key("papermc", "folia"));
    }
}
