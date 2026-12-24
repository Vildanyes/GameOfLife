package com.gameoflife.view;

import com.gameoflife.model.Grid;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * JavaFX {@link Canvas} that renders the Game of Life grid.
 *
 * <p>Responsible only for drawing — it reads cell states from the
 * {@link Grid} model but never modifies them.</p>
 */
public class GridCanvas extends Canvas {

    /** Background colour for dead cells. */
    private static final Color COLOR_DEAD  = Color.web("#1a1a2e");
    /** Fill colour for living cells. */
    private static final Color COLOR_ALIVE = Color.web("#2ecc71");
    /** Colour of the grid lines. */
    private static final Color COLOR_GRID  = Color.web("#2c2c4e");

    private final Grid grid;
    /** Pixel size of each cell (computed from canvas dimensions). */
    private final double cellSize;
    private boolean showGrid = true;

    /**
     * Creates a canvas that will render the given grid.
     *
     * @param grid   the model to read cell states from
     * @param width  canvas width in pixels
     * @param height canvas height in pixels
     */
    public GridCanvas(Grid grid, double width, double height) {
        super(width, height);
        this.grid = grid;
        // Each cell gets the same square size; we take the smaller dimension
        this.cellSize = Math.min(width / grid.getCols(), height / grid.getRows());
        draw();
    }

    /**
     * Redraws the entire grid onto the canvas.
     *
     * <p>Call this after any change to the model (new generation, cell toggle, etc.).</p>
     */
    public void draw() {
        GraphicsContext gc = getGraphicsContext2D();

        // Fill background (dead colour covers the whole canvas)
        gc.setFill(COLOR_DEAD);
        gc.fillRect(0, 0, getWidth(), getHeight());

        // Draw alive cells
        gc.setFill(COLOR_ALIVE);
        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                if (grid.isAlive(r, c)) {
                    // 1-pixel inset so the grid lines remain visible
                    gc.fillRect(c * cellSize + 1, r * cellSize + 1,
                                cellSize - 1, cellSize - 1);
                }
            }
        }

        // Optionally draw grid lines on top
        if (showGrid) {
            gc.setStroke(COLOR_GRID);
            gc.setLineWidth(0.5);

            for (int r = 0; r <= grid.getRows(); r++) {
                double y = r * cellSize;
                gc.strokeLine(0, y, grid.getCols() * cellSize, y);
            }
            for (int c = 0; c <= grid.getCols(); c++) {
                double x = c * cellSize;
                gc.strokeLine(x, 0, x, grid.getRows() * cellSize);
            }
        }
    }

    /**
     * Converts a pixel x-coordinate to the corresponding grid column index.
     *
     * @param x pixel x position (e.g. from a mouse event)
     * @return column index
     */
    public int pixelToCol(double x) {
        return (int) (x / cellSize);
    }

    /**
     * Converts a pixel y-coordinate to the corresponding grid row index.
     *
     * @param y pixel y position (e.g. from a mouse event)
     * @return row index
     */
    public int pixelToRow(double y) {
        return (int) (y / cellSize);
    }

    /**
     * Toggles the visibility of the grid lines and redraws.
     */
    public void toggleGrid() {
        showGrid = !showGrid;
        draw();
    }
}
