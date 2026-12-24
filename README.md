# Game of Life

Conway's Game of Life – Semesterprojekt für Java Development mit JavaFX.

![Game of Life mit Gleiterkanone und Pulsar](screenshot.png)

Eine nachgebaute Fassung für den Browser gibt es zum Ausprobieren auf [vildanyes.github.io](https://vildanyes.github.io/#projekte).

## Beschreibung

Eine interaktive Desktop-Simulation des zellulären Automaten „Game of Life" von John Horton Conway.
Das Programm zeigt ein 70 × 50 Zellen-Raster. Zellen können per Mausklick aktiviert werden;
anschließend läuft die Simulation automatisch nach Conways Regeln ab.

## Regeln

| Bedingung | Ergebnis |
|---|---|
| Lebende Zelle, < 2 Nachbarn | stirbt (Unterbevölkerung) |
| Lebende Zelle, 2–3 Nachbarn | überlebt |
| Lebende Zelle, > 3 Nachbarn | stirbt (Überbevölkerung) |
| Tote Zelle, genau 3 Nachbarn | wird lebendig (Reproduktion) |

## Voraussetzungen

- Java 25 oder höher
- Maven 3.8+

## Starten

```bash
mvn javafx:run
```

## Bedienung

| Aktion | Beschreibung |
|---|---|
| Mausklick auf Zelle | Zelle ein-/ausschalten |
| Maus ziehen | Mehrere Zellen aktivieren |
| **▶ Start** | Simulation starten |
| **⏸ Pause** | Simulation anhalten |
| **↺ Reset** | Alles zurücksetzen |
| **Grid ein/aus** | Gitternetzlinien ein-/ausblenden |
| Geschwindigkeits-Slider | Simulationsgeschwindigkeit (1 = langsam, 20 = schnell) |

## Projektstruktur

```
src/main/java/com/gameoflife/
├── GameOfLifeApp.java      # JavaFX-Anwendung, UI-Setup, AnimationTimer
├── module-info.java        # Java-Modul-Deklaration
├── model/
│   └── Grid.java           # Spiellogik (rein, kein UI)
└── view/
    └── GridCanvas.java     # Darstellung (liest Grid, zeichnet auf Canvas)
```

## Architektur

Das Projekt trennt Logik und Darstellung konsequent:

- **`Grid`** (Model): Kennt keine JavaFX-Klassen. Verwaltet den Zellzustand und berechnet Generationen.
- **`GridCanvas`** (View): Zeichnet den aktuellen Zustand des Grid auf einen JavaFX-Canvas.
- **`GameOfLifeApp`** (Controller + Entry Point): Verbindet Model und View, registriert Event-Handler, steuert den AnimationTimer.

## KI-Nutzung

Dieses Projekt wurde mit Unterstützung von **Claude (claude-sonnet-4-6, Anthropic)** erstellt.

**Was Claude gemacht hat:**
- Grundstruktur des Maven-Projekts (pom.xml, Verzeichnislayout)
- Initiale Implementierung aller drei Klassen (`Grid`, `GridCanvas`, `GameOfLifeApp`)
- Javadoc-Kommentare

**Was eigenständig überprüft und verstanden wurde:**
- Jede Zeile Code wurde durchgelesen und kann erklärt werden
- Die Spielregeln wurden anhand von `Grid.nextGeneration()` und `countNeighbours()` verifiziert
- Die JavaFX-APIs (Canvas, AnimationTimer, Event-Handler) wurden nachgeschlagen und verstanden

**Quellen zum Nachschlagen:**
- [Conway's Game of Life – Wikipedia](https://en.wikipedia.org/wiki/Conway%27s_Game_of_Life)
- [JavaFX Canvas API – OpenJFX Docs](https://openjfx.io/javadoc/21/)
- [AnimationTimer – JavaFX Docs](https://openjfx.io/javadoc/21/javafx.graphics/javafx/animation/AnimationTimer.html)
