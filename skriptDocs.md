# Using Passwords with Skript

Install Passwords and Skript on Paper. This project uses Skript 2.17.2.
The Skript integration is disabled on Folia.

## Set up a welcome message

All paths are relative to the server directory. If you use Gradle’s `runServer` task,
that directory is `passwords/run/`.

1. Set the behavior in `plugins/Passwords/config.yml`.

   ```yaml
   skript:
     behavior: "Login"
   ```

2. Save this example as `plugins/Skript/scripts/Login.sk`.

   ```vb
   on passwords login success:
       if event-string is "Login":
           send "&aWelcome back!" to player
   ```

3. Restart the server after setup. If you later change only `Login.sk`, run
   `sk reload Login` in the server console or `/sk reload Login` in the game.
4. Reconnect and enter the correct password.

**The behavior acts as a filter.** Skript loads files from the `scripts` folder.
Passwords passes the value of `skript.behavior` to each event as `event-string`.
You can name the file anything you like. Remove the `if` condition and unindent
the `send` line to welcome players regardless of the configured behavior.

## Events

| Skript event | When it fires |
| --- | --- |
| `on passwords pin enter:` | When a player presses a button in the login menu |
| `on passwords login success:` | When a player logs in successfully |
| `on passwords login fail:` | When a login fails, before Passwords kicks the player |

All three events provide `player` and `event-string`. Only `pin enter` also provides
`event-number`, the number on the button the player pressed (1–9). Avoid logging
button presses because the sequence reveals the PIN.

## Troubleshooting a missing welcome message

Add this line directly below `on passwords login success:`, before the `if` condition.

```vb
    send "[Login.sk] Login successful, behavior = %event-string%" to console
```

Reload the script and log in again. If the message appears in the console, compare
the behavior it shows with the value in your filter. If it’s missing, check the
output of `sk reload Login` and look for `Registered Passwords events for Skript.`
in the server startup log.
