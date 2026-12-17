package info.cho.passwordsApi;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public interface CustomGuiHandler {
    void onGuiOpen(PlayerJoinEvent event);

    void onGuiInteract(InventoryClickEvent event);

    void onGuiClose(InventoryCloseEvent event);

    void playerQuit(PlayerQuitEvent event);

    void updateCurrentMode();
}
