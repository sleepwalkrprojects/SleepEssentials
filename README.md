# SleepEssentials

A lightweight Minecraft essentials plugin for Spigot/Paper servers.

## Features

### Player Commands
- `/heal [player]` - Restore health and hunger
- `/feed [player]` - Restore hunger
- `/fly [player]` - Toggle flight mode
- `/speed <1-10> [player]` - Set movement speed

### Gamemode
- `/gm <mode> [player]` - Quick gamemode switching
  - Supports: survival/s/0, creative/c/1, adventure/a/2, spectator/sp/3

### Teleportation
- `/tpa <player>` - Request to teleport to a player
- `/tpaccept` - Accept teleport request
- `/tpdeny` - Deny teleport request

### Homes
- `/home [name]` - Teleport to your home (default: "home")
- `/sethome [name]` - Set a home location
- `/delhome <n>` - Delete a home

### Warps (Admin)
- `/warp <n>` - Teleport to a warp
- `/setwarp <n>` - Create a warp point
- `/delwarp <n>` - Delete a warp

### Spawn
- `/spawn` - Teleport to spawn
- `/setspawn` - Set server spawn point (admin)

### Other Features
- Customizable join/leave messages
- Lightweight and efficient
- Easy configuration

## Installation

1. Download the latest release or build from source
2. Place `SleepEssentials.jar` in your server's `plugins` folder
3. Restart your server
4. Configure `plugins/SleepEssentials/config.yml` to your liking

## Building from Source

### Prerequisites
- Java 17 or higher
- Maven

### Build Steps

1. **Set up the project structure:**
```
SleepEssentials/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── sleepessentials/
│   │   │           ├── SleepEssentials.java
│   │   │           ├── commands/
│   │   │           │   ├── FeedCommand.java
│   │   │           │   ├── FlyCommand.java
│   │   │           │   ├── GamemodeCommand.java
│   │   │           │   ├── HealCommand.java
│   │   │           │   ├── HomeCommand.java
│   │   │           │   ├── SpawnCommand.java
│   │   │           │   ├── SpeedCommand.java
│   │   │           │   ├── TpaCommand.java
│   │   │           │   └── WarpCommand.java
│   │   │           └── listeners/
│   │   │               └── PlayerListener.java
│   │   └── resources/
│   │       ├── plugin.yml
│   │       └── config.yml
```

2. **Place all the Java files in their respective directories:**
   - Main class goes in `src/main/java/com/sleepessentials/`
   - Command classes go in `src/main/java/com/sleepessentials/commands/`
   - Listener class goes in `src/main/java/com/sleepessentials/listeners/`
   - Configuration files go in `src/main/resources/`

3. **Build with Maven:**
```bash
mvn clean package
```

4. **Find the compiled plugin:**
   - The JAR file will be in the `target` folder
   - File name: `SleepEssentials.jar`

## Configuration

Edit `plugins/SleepEssentials/config.yml`:

```yaml
# Join/Leave Messages
join-messages:
  enabled: true
  format: '&e{player} joined the game'

leave-messages:
  enabled: true
  format: '&e{player} left the game'
```

Color codes use the `&` symbol (e.g., `&a` for green, `&c` for red).

## Permissions

### All Permissions
- `sleepessentials.*` - Access to all commands

### Individual Permissions
- `sleepessentials.heal` - Use /heal on yourself
- `sleepessentials.heal.others` - Heal other players
- `sleepessentials.feed` - Use /feed on yourself
- `sleepessentials.feed.others` - Feed other players
- `sleepessentials.fly` - Toggle your own flight
- `sleepessentials.fly.others` - Toggle flight for others
- `sleepessentials.speed` - Set your own speed
- `sleepessentials.speed.others` - Set speed for others
- `sleepessentials.gamemode` - Change your gamemode
- `sleepessentials.gamemode.others` - Change gamemode for others
- `sleepessentials.tpa` - Use teleport requests
- `sleepessentials.home` - Teleport to homes
- `sleepessentials.sethome` - Set home locations
- `sleepessentials.delhome` - Delete homes
- `sleepessentials.warp` - Use warps
- `sleepessentials.setwarp` - Create warps
- `sleepessentials.delwarp` - Delete warps
- `sleepessentials.spawn` - Teleport to spawn
- `sleepessentials.setspawn` - Set spawn location

## Default Permissions
- Regular players: heal (self), feed (self), tpa, homes, warps, spawn
- Operators: All commands including admin features

## Requirements

- Spigot or Paper 1.20+
- Java 17 or higher

## Support

If you encounter any issues or have suggestions, please open an issue on the repository.

## License

Free to use and modify for your server!
