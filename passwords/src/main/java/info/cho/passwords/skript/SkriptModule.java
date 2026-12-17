package info.cho.passwords.skript;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.util.SimpleEvent;
import info.cho.passwords.Passwords;
import info.cho.passwords.events.PasswordClickEvent;
import info.cho.passwords.events.PasswordLoginFailEvent;
import info.cho.passwords.events.PasswordLoginSuccessEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.skriptlang.skript.addon.SkriptAddon;
import org.skriptlang.skript.bukkit.lang.eventvalue.EventValue;
import org.skriptlang.skript.bukkit.lang.eventvalue.EventValueRegistry;
import org.skriptlang.skript.bukkit.registration.BukkitSyntaxInfos;

import java.util.function.Function;

public final class SkriptModule {
    private SkriptModule() {}

    public static void register() {
        register(Skript.instance().registerAddon(Passwords.class, "Passwords"));
    }

    static void register(SkriptAddon addon) {
        registerEvent(addon, "pin enter", PasswordClickEvent.class,
                PasswordClickEvent::getPlayer, PasswordClickEvent::getBehaviorName);
        registerEvent(addon, "login success", PasswordLoginSuccessEvent.class,
                PasswordLoginSuccessEvent::getPlayer, PasswordLoginSuccessEvent::getBehaviorName);
        registerEvent(addon, "login fail", PasswordLoginFailEvent.class,
                PasswordLoginFailEvent::getPlayer, PasswordLoginFailEvent::getBehaviorName);

        // Bukkit slots start at zero. Skript uses the number printed on the button.
        addon.registry(EventValueRegistry.class).register(EventValue.simple(
                PasswordClickEvent.class, Number.class, event -> event.getNumber() + 1));
    }

    private static <E extends Event> void registerEvent(SkriptAddon addon, String action, Class<E> type,
                                                        Function<E, Player> player, Function<E, String> behavior) {
        addon.syntaxRegistry().register(BukkitSyntaxInfos.Event.KEY,
                BukkitSyntaxInfos.Event.builder(SimpleEvent.class, "Passwords " + action)
                        .addEvent(type)
                        .addPatterns("passwords " + action)
                        .build());

        EventValueRegistry values = addon.registry(EventValueRegistry.class);
        values.register(EventValue.simple(type, Player.class, player::apply));
        values.register(EventValue.simple(type, String.class, behavior::apply));
    }
}