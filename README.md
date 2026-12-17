# Passwords - Minecraft Plugin

Passwords is an innovative and user-friendly plugin designed to enhance the security of your Minecraft server. It allows both players and administrators to set personal passwords, ensuring a secure and personalized login experience. With its intuitive graphical user interface (GUI), managing passwords becomes seamless for everyone.

## Features

- **Custom Passwords for Each Player**  
  Players can create unique passwords, ensuring personalized and secure access to their accounts.

- **Adjustable Password Lengths**  
  Customize the password length to achieve the desired balance between security and convenience.

- **Seamless Integration**  
  Works effortlessly with any Minecraft server without requiring complex setup procedures.

## Upcoming Features

- **Enhanced Customization**  
  Future versions will introduce additional options for tailoring the plugin to meet diverse server needs.

## Installation

1. **Download the Plugin**  
   Obtain the latest version of the Passwords plugin from the [Modrinth website](https://modrinth.com/plugin/passwords).

2. **Add to Server Plugins Folder**  
   Place the downloaded plugin file into the `plugins` directory of your Minecraft server.

3. **Restart the Server**  
   Restart your server to allow the plugin to initialize and function correctly.

## Why Choose Passwords?

- **Enhanced Server Security**  
  Protect your server from unauthorized access with customizable password settings.

- **Personalized Player Experience**  
  Allow players to secure their accounts, enhancing their gameplay experience.

## Skript integration

Install Skript alongside Passwords on Paper and restart the server. The integration
targets Skript 2.15.3 and is disabled on Folia. Copy
[example.sk](passwords/src/main/resources/behavior/example.sk) to
`plugins/Skript/scripts/passwords.sk` and run `/sk reload passwords`.

| Event | Values |
| --- | --- |
| `on passwords pin enter:` | `player`, `event-string`, `event-number` (1–9 in the built-in keypad) |
| `on passwords login success:` | `player`, `event-string` |
| `on passwords login fail:` | `player`, `event-string` |

`event-string` contains the current `skript.behavior` from Passwords' config
(default `Example`). It is a label for filtering events. Scripts are loaded by
Skript. The last button event fires before the login result. Avoid logging
button numbers, since the sequence reveals the PIN.

## Building a Passwords add-on

Extract `passwords-api-2.6.3-maven.zip` into `passwords-repo/` next to your
add-on's `build.gradle.kts`. The directory should contain `info/cho/passwords-api/`.
Use JDK 25 or newer. You can build without cloning Passwords.

```kotlin
repositories {
    maven { url = uri("passwords-repo") }
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("info.cho:passwords-api:2.6.3")
}
```

Install Passwords on the server alongside the add-on. Passwords supplies the
API at runtime. In the add-on's `plugin.yml`, declare `depend: [Passwords]`.
For `paper-plugin.yml`, use this dependency instead.

```yaml
dependencies:
  server:
    Passwords:
      load: BEFORE
      required: true
      join-classpath: true
```

For example, register a public `CustomPlaceholder` subclass in your add-on's
`onEnable()` with `PasswordsApi.getPlaceholders().registerPlaceholder(ExampleName.class)`.

### Packaging the API

From the Passwords repository, run `./gradlew :passwords-api:apiRepositoryZip`
and distribute the ZIP in `passwords-api/build/distributions/`. For development
on the same machine, run `./gradlew :passwords-api:publishToMavenLocal` and
replace the local directory repository above with `mavenLocal()`.

## License

Passwords is licensed under the MIT License, allowing for free use, modification, and distribution. For more details, see the [LICENSE](https://github.com/HamburgBigJ/Passwords/blob/main/LICENSE.txt) file in the repository.

Enhance your Minecraft server's security and provide a personalized experience for your players with Passwords! 
