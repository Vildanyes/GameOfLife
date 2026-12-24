package com.gameoflife;

import com.gameoflife.model.Grid;
import com.gameoflife.view.GridCanvas;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Entry point for the Game of Life JavaFX application.
 *
 * <p>Sets up the {@link Grid} model, the {@link GridCanvas} view, and all
 * UI controls (Start/Pause, Reset, speed slider, grid toggle).
 * An {@link AnimationTimer} drives the simulation loop.</p>
 */
public class GameOfLifeApp extends Application {

    // Grid dimensions in cells
    private static final int ROWS = 50;
    private static final int COLS = 70;

    // Canvas size in pixels
    private static final double CANVAS_WIDTH  = 700;
    private static final double CANVAS_HEIGHT = 500;

    // Dark-theme colours (CSS strings)
    private static final String BG_DARK    = "#1a1a2e";
    private static final String BG_CONTROL = "#16213e";
    private static final String BTN_COLOR  = "#0f3460";

    private Grid       grid;
    private GridCanvas gridCanvas;

    private boolean running    = false;
    private int     generation = 0;

    /**
     * Interval between generations in nanoseconds.
     * Default: 150 ms → ~6.6 generations per second.
     */
    private long intervalNanos = 150_000_000L;

    /** Timestamp of the last generation step (from AnimationTimer). */
    private long lastUpdate = 0;

    /**
     * JavaFX lifecycle method — called once to build and show the UI.
     *
     * @param stage the primary window provided by JavaFX
     */
    @Override
    public void start(Stage stage) {
        // --- Model & Canvas ---
        grid       = new Grid(ROWS, COLS);
        gridCanvas = new GridCanvas(grid, CANVAS_WIDTH, CANVAS_HEIGHT);

        // --- Mouse interaction ---
        // Single click: toggle the clicked cell
        gridCanvas.setOnMousePressed(e -> {
            int col = gridCanvas.pixelToCol(e.getX());
            int row = gridCanvas.pixelToRow(e.getY());
            grid.toggleCell(row, col);
            gridCanvas.draw();
        });

        // Drag: paint cells alive (like a brush)
        gridCanvas.setOnMouseDragged(e -> {
            int col = gridCanvas.pixelToCol(e.getX());
            int row = gridCanvas.pixelToRow(e.getY());
            grid.setCell(row, col, true);
            gridCanvas.draw();
        });

        // --- Controls ---
        Button startPauseBtn = styledButton("▶  Start");
        Button resetBtn      = styledButton("↺  Reset");
        Button toggleGridBtn = styledButton("Grid ein/aus");

        Label genLabel   = styledLabel("Generation: 0");
        Label speedLabel = styledLabel("Geschwindigkeit:");

        // Speed slider: 1 (slow) … 20 (fast)
        Slider speedSlider = new Slider(1, 20, 5);
        speedSlider.setShowTickLabels(true);
        speedSlider.setShowTickMarks(true);
        speedSlider.setMajorTickUnit(5);
        speedSlider.setStyle("-fx-control-inner-background: #0f3460;");

        // Map slider value to interval: value 1 → 500 ms, value 20 → 10 ms
        speedSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            long ms = (long) (510 - newVal.doubleValue() * 25);
            intervalNanos = ms * 1_000_000L;
        });

        // Start / Pause toggle
        startPauseBtn.setOnAction(e -> {
            running = !running;
            startPauseBtn.setText(running ? "⏸  Pause" : "▶  Start");
        });

        // Reset: stop simulation, clear grid, reset counter
        resetBtn.setOnAction(e -> {
            running = false;
            startPauseBtn.setText("▶  Start");
            generation = 0;
            genLabel.setText("Generation: 0");
            grid.clear();
            gridCanvas.draw();
        });

        toggleGridBtn.setOnAction(e -> gridCanvas.toggleGrid());

        // --- Animation timer (runs every frame, ~60 fps) ---
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (running && now - lastUpdate >= intervalNanos) {
                    grid.nextGeneration();
                    generation++;
                    genLabel.setText("Generation: " + generation);
                    gridCanvas.draw();
                    lastUpdate = now;
                }
            }
        };
        timer.start();

        // --- Layout ---
        HBox controls = new HBox(12,
            startPauseBtn, resetBtn, toggleGridBtn,
            new Separator(),
            speedLabel, speedSlider,
            new Separator(),
            genLabel
        );
        controls.setPadding(new Insets(8, 12, 8, 12));
        controls.setAlignment(Pos.CENTER_LEFT);
        controls.setStyle("-fx-background-color: " + BG_CONTROL + ";");

        VBox root = new VBox(gridCanvas, controls);
        root.setStyle("-fx-background-color: " + BG_DARK + ";");

        Scene scene = new Scene(root);
        stage.setTitle("Game of Life – Conway's Cellular Automaton");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    /** Creates a button with the dark-theme style. */
    private Button styledButton(String text) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + BTN_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 6 14 6 14;"
        );
        return btn;
    }

    /** Creates a white label for the dark-theme toolbar. */
    private Label styledLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        return lbl;
    }

    /**
     * Application entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
