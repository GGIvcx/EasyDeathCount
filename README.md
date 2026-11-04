# EasyDeathCount

Zeigt die Anzahl der Tode jedes Spielers in der Tablist an.

Teil der **EasySystems**-Pluginreihe von Ivcx.

## Features

- Todeszähler neben jedem Spielernamen in der Tablist
- Nutzt das Scoreboard-Objective `deaths` (Kriterium `DEATH_COUNT`), das automatisch mitzählt
- Bestehende Tode werden beim Beitritt aus der Spielerstatistik übernommen

## Voraussetzungen

- Paper 26.3
- Java 25
- Keine weiteren Plugins nötig

## Installation

1. `EasyDeathCount-1.0.jar` in den Ordner `plugins/` legen.
2. Server neu starten.

Keine Datenordner-Migration nötig.

## Befehle

Keine.

## Permissions

Keine.

## Konfiguration

Keine. Das Plugin hat keine `config.yml`. Das Objective `deaths` wird im Haupt-Scoreboard des Servers angelegt (Anzeigename "Tode").

## Bauen

```bash
JAVA_HOME=/pfad/zu/jdk-25 mvn clean package
```

Das Ergebnis liegt in `target/EasyDeathCount-1.0.jar`.
