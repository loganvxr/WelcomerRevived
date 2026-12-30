# WelcomerRevived
A lightweight, customizable player welcome plugin for Minecraft Java Edition servers running Paper.  

WelcomerRevived gives server administrators control over player join and leave messages with modern text formatting and optional PlaceholderAPI integration. No client-side mods or mandatory third-party plugins are required.  
  
[Download](https://github.com/loganvxr/WelcomerRevived/releases) • [Report a Bug](https://github.com/loganvxr/WelcomerRevived/issues) • [Contribute](CONTRIBUTING.md) 

![WelcomerRevived banner](images/WelcomerRevived-banner.png)

# Features
- Custom first-join, returning player, and goodbye messages.
- MiniMessage formatting, including colors, gradients, and text decorations
- Optional PlaceholderAPI integration for additional placeholders.
- Built-in player placeholders that work without PlaceholderAPI.
- Persistent unique-player join counter.
- Administrative commands for managing messages and the join counter.
- YAML-based configuration.
- Open-source under the MIT license.

# Installation
1. Download the latest stable JAR from the [Releases](https://github.com/loganvxr/WelcomerRevived/releases) page.
2. Stop your Paper server.
3. Place the JAR in the server's `plugins/` directory.
4. Start the server to generate the default configuration.
5. Edit `plugins/WelcomerRevived/config.yml` to customize your messages.
6. Restart the server to apply your changes.
  
Use a Paper and Java version supported by the release you download.
See the release notes for compatibility information.

# Configuration
Example Configuration
```yaml
total-joins: 0

first-welcome-message: "Welcome, <gold>%player%</gold>."
welcome-back-message: "Welcome back, <gold>%player%</gold>."
goodbye-message: "Goodbye, <gold>%player%</gold>."
```
The `%player%` placeholder represents the player's username. It is available without installing PlaceholderAPI

## MiniMessage
Messages support [MiniMessage formatting](https://docs.papermc.io/adventure/minimessage/format/), allowing you to customize their appearance.
```yaml
first-welcome-message: "<gradient:#9333ea:#ec4899>Welcome to the server!</gradient> <gold>%player%</gold>"
welcome-back-message: "<green>Welcome back, <bold>%player%</bold>!</green>"
goodbye-message: "<gray>Goodbye, %player%.</gray>"
```

# PlaceholderAPI
[PlaceholderAPI](https://github.com/PlaceholderAPI/PlaceholderAPI) is an optional dependency. When installed, WelcomerRevived can resolve placeholders provided by the registered expansions.  

For example, install the Player expansion with:
```
/papi ecloud download Player
/papi reload
```
You can then use its placeholders in your messages:
```yaml
welcome-back-message: "Welcome back, <gold>%player%</gold>! Ping: %player_ping% ms."
```
Additional placeholder may require other plugins and expansions. See the [PlaceholderAPI documentation](https://wiki.placeholderapi.com/) for details.

# Nightly builds
Development builds, when available, are published as pre-releases on GitHub. These builds may contain unfinished features or bugs. Stable releases are recommended for production servers.

# Building from source
Clone the repository:
```bash
git clone https://github.com/loganvxr/WelcomerRevived.git
cd WelcomeerRevived
```
Install the JDK required by the Gradle build configuration, then run the Gradle wrapper.
### Windows
```powershell
.\gradlew.bat clean build
```
### Linux / macOS
```bash
chmod +x gradlew
./gradlew clean build
```
Build output is located in `build/libs/`.
# Contributing
Contributions, bug reports, and feature suggestions are welcome. Please read the [Contributing Guidelines](CONTRIBUTING.md) before submitting a pull request.
# Security
Report security vulnerabilities through GitHub's Security tab. Reports will be triaged within 72 hours. See the [Security Policy](SECURITY.md) for details.
# License
WelcomerRevived is licensed under the [MIT License](LICENSE)

_This project is not affiliated with Mojang Studios or Microsoft_
