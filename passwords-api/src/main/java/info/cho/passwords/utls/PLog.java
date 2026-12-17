package info.cho.passwords.utls;

import info.cho.passwordsApi.PasswordsApi;
import info.cho.passwordsApi.password.PasswordConfig;

public class PLog {

    public static void info(String message) {
        PasswordsApi.getPlugin().getLogger().info(message);
    }

    public static void warning(String message) {
        PasswordsApi.getPlugin().getLogger().warning("[WARNING] " + message);
    }

    public static void debug(String message) {
        if (PasswordConfig.isDebugMode()) {
            PasswordsApi.getPlugin().getLogger().warning("[PSDebug] " + message);
        }
    }

}
