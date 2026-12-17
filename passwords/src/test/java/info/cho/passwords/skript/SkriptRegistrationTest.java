package info.cho.passwords.skript;

import info.cho.passwords.events.PasswordClickEvent;
import info.cho.passwords.events.PasswordLoginFailEvent;
import info.cho.passwords.events.PasswordLoginSuccessEvent;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.Test;
import org.skriptlang.skript.Skript;
import org.skriptlang.skript.bukkit.lang.eventvalue.EventValueRegistry;
import org.skriptlang.skript.bukkit.registration.BukkitSyntaxInfos;

import java.util.Set;
import java.util.stream.Collectors;

public class SkriptRegistrationTest {
    @Test
    void registersEventsAndValues() {
        var skript = Skript.of(SkriptRegistrationTest.class, "Test");
        var values = EventValueRegistry.empty((Skript) null);
        skript.storeRegistry(EventValueRegistry.class, values);
        SkriptModule.register(skript.registerAddon(SkriptModule.class, "Passwords"));

        var patterns = skript.syntaxRegistry().syntaxes(BukkitSyntaxInfos.Event.KEY).stream()
                .flatMap(event -> event.patterns().stream()).collect(Collectors.toSet());
        if (!patterns.equals(Set.of("passwords pin enter", "passwords login success", "passwords login fail"))) {
            throw new AssertionError(patterns);
        }
        for (var type : Set.of(PasswordClickEvent.class, PasswordLoginSuccessEvent.class, PasswordLoginFailEvent.class)) {
            var types = values.elements(type).stream().map(value -> value.valueClass()).collect(Collectors.toSet());
            if (!types.containsAll(Set.of(Player.class, String.class))) throw new AssertionError(types);
        }
        var number = values.resolve(PasswordClickEvent.class, Number.class).all().getFirst();
        var behavior = values.resolve(PasswordClickEvent.class, String.class).all().getFirst();
        for (int slot = 0; slot < 9; slot++) {
            var click = new PasswordClickEvent(null, "Custom", slot);
            if (number.get(click).intValue() != slot + 1 || !"Custom".equals(behavior.get(click))) {
                throw new AssertionError("Unexpected value for slot " + slot);
            }
        }
    }
}