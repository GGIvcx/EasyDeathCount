# EasyDeathCount

> Todeszähler in der Tablist.

![Paper](https://img.shields.io/badge/Paper-26.3-blue) ![Java](https://img.shields.io/badge/Java-25-orange)

Zeigt die Anzahl der Tode jedes Spielers in der Tablist an.

## Features

- Todeszähler neben jedem Spielernamen in der Tablist
- Nutzt das Scoreboard-Objective `deaths` (Kriterium `DEATH_COUNT`), das automatisch mitzählt
- Bestehende Tode werden beim Beitritt aus der Spielerstatistik übernommen

## Befehle

Keine.

## Berechtigungen

Keine.

## Konfiguration

Keine. Das Plugin hat keine `config.yml`. Das Objective `deaths` wird im Haupt-Scoreboard des Servers angelegt (Anzeigename "Deaths" in Gold). Existiert dort bereits ein Objective `deaths`, wird es unverändert weiterverwendet.

## Installation

1. `EasyDeathCount-1.0.jar` in den Ordner `plugins/` legen.
2. Server neu starten.

Keine weiteren Plugins nötig.

## Build

Voraussetzung: JDK 25 und Maven.

```bash
JAVA_HOME=<JDK 25> mvn clean package
```

Das Ergebnis liegt in `target/EasyDeathCount-1.0.jar`.

---

Teil von **EasySystems** (Ivcx). Weitere Plugins: EasyBans, EasyHelp, EasyLogs, EasyMaintenance, EasyStats, EasyTeams, EasyTweaks, EasyVanish.
