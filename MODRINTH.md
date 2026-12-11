# EasyDeathCount

Show every player's death count in the tab list.

EasyDeathCount displays the number of deaths next to each player's name in the tab list, using a vanilla scoreboard objective that counts automatically.

## Features

- Death counter next to every player name in the tab list
- Uses the scoreboard objective `deaths` (criteria `DEATH_COUNT`), which counts deaths on its own
- Existing deaths are taken over from the player's statistics when they join
- If an objective named `deaths` already exists on the main scoreboard, it is reused unchanged
- No setup needed

## Commands

None.

## Permissions

None.

## Configuration

None. The plugin has no `config.yml`. The `deaths` objective is created on the server's main scoreboard with the display name "Deaths" (gold).

## Requirements

- Paper 26.3 (`api-version: 26.3`); Spigot/Bukkit is not supported as the plugin uses the Paper API
- Java 25
- No other plugins required, no optional dependencies

## Installation

1. Put `EasyDeathCount-1.0.jar` into your server's `plugins/` folder.
2. Restart the server.

## Part of EasySystems

EasyDeathCount is part of the EasySystems plugin suite by Ivcx (EasyBans, EasyHelp, EasyLogs, EasyMaintenance, EasyStats, EasyTeams, EasyTweaks, EasyVanish).

## Support

Source and issues: https://github.com/GGIvcx/EasyDeathCount
