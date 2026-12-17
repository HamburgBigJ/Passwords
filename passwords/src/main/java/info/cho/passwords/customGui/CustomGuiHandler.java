package info.cho.passwords.customGui;

import info.cho.passwords.Passwords;
import info.cho.passwords.utls.DataManager;
import info.cho.passwords.utls.PLog;
import info.cho.passwordsApi.password.PasswordConfig;
import info.cho.passwordsApi.password.customgui.PasswordsGui;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;

import java.util.Objects;

public class CustomGuiHandler implements Listener, info.cho.passwordsApi.CustomGuiHandler {

    private final CustomGui customGui;
    private PasswordsGui passwordsGui; // no new instance for every event for static variables in gui

    public CustomGuiHandler() {
        this.customGui = Passwords.customGui;
        Passwords.instance.getServer().getPluginManager().registerEvents(this, Passwords.instance);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onGuiOpen(PlayerJoinEvent event) {

        // Basic Variables
        DataManager dataManager = Passwords.instance.getDataManager();
        dataManager.addValue(event.getPlayer(), "isLogin", false);
        dataManager.setPlayerValue(event.getPlayer(), "isLogin", false);
        dataManager.addValue(event.getPlayer(), "password", "n/a");

        PLog.debug("onGuiOpen");


        if (event.getPlayer().isDead()) {
            event.getPlayer().spigot().respawn();
        }

        passwordsGui.openGui(event);

        if (passwordsGui.getInventory(event.getPlayer()) == null) {
            PLog.debug("Password GUI is null, returning.");
            return;
        }

        Inventory inv = passwordsGui.getInventory(event.getPlayer());
        if (inv != null) {
            if (PasswordConfig.invulnerableOnLogin()) {
                event.getPlayer().setInvulnerable(true);
            }

            event.getPlayer().openInventory(inv);
            PLog.debug("onGuiOpen end");
        } else {
            PLog.debug("Inventory is null, skipping openInventory.");
        }


    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onGuiInteract(InventoryClickEvent event) {
        PLog.debug("onGuiInteract");


        // Dot use items for cheking
        if (!event.getView().title().equals(Component.text(PasswordConfig.getGuiName()))) {
            if (!event.getView().title().equals(Component.text(PasswordConfig.getSetPasswordName()))) {
                return;
            }
        }


        event.setCancelled(true);
        if (!(event.getWhoClicked() instanceof Player player)
                || event.getRawSlot() < 0 || event.getRawSlot() >= event.getView().getTopInventory().getSize()
                || event.getCurrentItem() == null
                || Boolean.TRUE.equals(Passwords.instance.getDataManager().getPlayerValue(player, "isLogin"))) {
            return;
        }

        CustomGui.EventPasswordClick(player, event.getSlot());
        passwordsGui.interactGui(event);

        PLog.debug("onGuiInteract end");

    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onGuiClose(InventoryCloseEvent event) {
        PLog.debug("onGuiClose");



        if (event.getReason() == InventoryCloseEvent.Reason.DISCONNECT) {
            return;
        }
        passwordsGui.closeGui(event);

        if (PasswordConfig.invulnerableOnLogin()) {
            event.getPlayer().setInvulnerable(false);
        }

        PLog.debug("onGuiClose end");

    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void playerQuit(PlayerQuitEvent event) {
        PLog.debug("playerQuit");


        DataManager dataManager = Passwords.instance.getDataManager();
        if (Objects.equals(dataManager.getPlayerValue(event.getPlayer(), "isLogin").toString(), "false")) {
            PLog.debug("Player is not logged in");
            return;
        }
        passwordsGui.playerQuit(event);
        PLog.debug("playerQuit end");
    }

    public void updateCurrentMode() {
        try {
            PLog.debug("Setting mode: " + PasswordConfig.getCheckType());
            passwordsGui = (PasswordsGui) customGui.customGuiList.get(PasswordConfig.getCheckType()).getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}