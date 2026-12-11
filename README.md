# EasyDeathCount

> Death counter in the tablist.

![Paper](https://img.shields.io/badge/Paper-26.3-blue) ![Java](https://img.shields.io/badge/Java-25-orange)

Shows the number of deaths of each player in the tablist.

## Features

- Death counter next to each player name in the tablist
- Uses the scoreboard objective `deaths` (criterion `DEATH_COUNT`), which counts automatically
- Existing deaths are taken over from the player statistics when a player joins

## Commands

None.

## Permissions

None.

## Configuration

None. The plugin has no `config.yml`. The objective `deaths` is created on the server's main scoreboard (display name "Deaths" in gold). If an objective `deaths` already exists there, it is kept and used unchanged.

## Installation

1. Put `EasyDeathCount-1.0.jar` into the `plugins/` folder.
2. Restart the server.

No other plugins required.

## Build

Requirements: JDK 25 and Maven.

```bash
JAVA_HOME=<JDK 25> mvn clean package
```

The result is in `target/EasyDeathCount-1.0.jar`.

---

Part of **EasySystems** (Ivcx). Other plugins: EasyBans, EasyHelp, EasyLogs, EasyMaintenance, EasyStats, EasyTeams, EasyTweaks, EasyVanish.
