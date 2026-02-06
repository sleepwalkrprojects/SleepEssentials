# SleepEssentials
A lightweight essentials plugin for Minecraft servers with core server management features.

## Core Features
- Player management (heal, feed, fly, speed)
- Quick gamemode switching with aliases
- Teleportation request system (TPA)
- Personal home locations with named homes
- Server-wide warp points
- Global spawn system
- Customizable join/leave messages
- Granular permission system

## Installation
1. Download the latest release
2. Place `SleepEssentials.jar` in `plugins/` folder
3. Restart server
4. Configure `plugins/SleepEssentials/config.yml`

## Commands
| Command | Description | Permission |
|---------|-------------|------------|
| `/heal [player]` | Restore health and hunger | `sleepessentials.heal` |
| `/feed [player]` | Restore hunger | `sleepessentials.feed` |
| `/fly [player]` | Toggle flight mode | `sleepessentials.fly` |
| `/speed <1-10> [player]` | Set movement speed | `sleepessentials.speed` |
| `/gm <mode> [player]` | Change gamemode | `sleepessentials.gamemode` |
| `/tpa <player>` | Request teleport | `sleepessentials.tpa` |
| `/tpaccept` | Accept teleport request | `sleepessentials.tpa` |
| `/tpdeny` | Deny teleport request | `sleepessentials.tpa` |
| `/home [name]` | Teleport to home | `sleepessentials.home` |
| `/sethome [name]` | Set home location | `sleepessentials.sethome` |
| `/delhome <name>` | Delete home | `sleepessentials.delhome` |
| `/warp <name>` | Teleport to warp | `sleepessentials.warp` |
| `/setwarp <name>` | Create warp | `sleepessentials.setwarp` |
| `/delwarp <name>` | Delete warp | `sleepessentials.delwarp` |
| `/spawn` | Teleport to spawn | `sleepessentials.spawn` |
| `/setspawn` | Set spawn location | `sleepessentials.setspawn` |

**Aliases**: `/gamemode` for `/gm`

## Permissions
| Permission | Description | Default |
|------------|-------------|---------|
| `sleepessentials.*` | All permissions | `op` |
| `sleepessentials.heal` | Heal yourself | `true` |
| `sleepessentials.heal.others` | Heal other players | `op` |
| `sleepessentials.feed` | Feed yourself | `true` |
| `sleepessentials.feed.others` | Feed other players | `op` |
| `sleepessentials.fly` | Toggle flight | `op` |
| `sleepessentials.fly.others` | Toggle flight for others | `op` |
| `sleepessentials.speed` | Set your speed | `op` |
| `sleepessentials.speed.others` | Set speed for others | `op` |
| `sleepessentials.gamemode` | Change your gamemode | `op` |
| `sleepessentials.gamemode.others` | Change gamemode for others | `op` |
| `sleepessentials.tpa` | Use teleport requests | `true` |
| `sleepessentials.home` | Use homes | `true` |
| `sleepessentials.sethome` | Set homes | `true` |
| `sleepessentials.delhome` | Delete homes | `true` |
| `sleepessentials.warp` | Use warps | `true` |
| `sleepessentials.setwarp` | Create warps | `op` |
| `sleepessentials.delwarp` | Delete warps | `op` |
| `sleepessentials.spawn` | Use spawn | `true` |
| `sleepessentials.setspawn` | Set spawn | `op` |

## Gamemode Modes
Supports multiple input formats:
- **Survival**: `survival`, `s`, `0`
- **Creative**: `creative`, `c`, `1`
- **Adventure**: `adventure`, `a`, `2`
- **Spectator**: `spectator`, `sp`, `3`

## Data Storage
Configuration stored in `plugins/SleepEssentials/config.yml`:
```yaml
# Join/Leave Messages
join-messages:
  enabled: true
  format: '&e{player} joined the game'

leave-messages:
  enabled: true
  format: '&e{player} left the game'

# Homes, warps, and spawn data stored automatically
```

Color codes use `&` symbol (e.g., `&a` for green, `&c` for red).

All homes, warps, and spawn save immediately and load automatically on server start.

## Building from Source
Requires Java 17+ and Maven 3.6+

```bash
git clone https://github.com/yourusername/SleepEssentials.git
cd SleepEssentials
mvn clean package
```

Output: `target/SleepEssentials.jar`

## Compatibility
- **Minecraft**: 1.20.4+
- **Server**: Spigot, Paper, Purpur
- **Java**: 17+

## Examples
```
> /heal
You have been healed!

> /gm c
Gamemode set to creative!

> /sethome base
Home 'base' set!

> /tpa Steve
Teleport request sent to Steve!

> /setwarp spawn
Warp 'spawn' created!

> /speed 5
Speed set to 5!
```

## Known Limitations
- No teleport warmup/cooldown timers
- No economy integration
- No teleport cost system
- Single teleport request per player (new request overwrites old)

## License
Open source. Modify and distribute freely.

## Contributing
Contributions welcome via issues and pull requests.

## Support
For issues, verify Minecraft 1.20.4+ and Java 17+, then check console errors.

---
Simple, reliable essentials functionality for Minecraft servers.
