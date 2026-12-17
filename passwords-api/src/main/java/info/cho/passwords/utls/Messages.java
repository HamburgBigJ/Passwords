package info.cho.passwords.utls;

import info.cho.passwordsApi.PasswordsApi;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Messages {

    public static void sendActonBar(@NotNull Player player, String message) {
        player.sendActionBar(Component.text(PasswordsApi.getPlaceholders().applyPlaceholder(message, player)));
    }

    public static void sendTitle(@NotNull Player player, String message, String second) {
        player.showTitle(Title.title(Component.text(PasswordsApi.getPlaceholders().applyPlaceholder(message, player)), Component.text(PasswordsApi.getPlaceholders().applyPlaceholder(second, player))));
    }

    public static void sendMessage(@NotNull Player player, String message) {
        player.sendMessage(PasswordsApi.getPlaceholders().applyPlaceholder(message, player));
    }
}
