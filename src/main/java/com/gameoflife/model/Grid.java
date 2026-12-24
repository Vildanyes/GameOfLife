package com.gameoflife.model;

/**
 * Represents the two-dimensional Game of Life grid.
 *
 * <p>This class holds the cell states and contains all simulation logic.
 * It is completely independent of any UI — pure model layer.</p>
 */
public class Grid {

    private final int rows;
    private final int cols;
    private boolean[][] cells;

    /**
     * Creates a new grid with all cells initially dead.
     *
     * @param rows number of rows in the grid
     * @param cols number of columns in the grid
     */
    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new boolean[rows][cols];
    }

    /**
     * Toggles the alive/dead state of a single cell.
     *
     * @param row row index of the cell
     * @param col column index of the cell
     */
    public void toggleCell(int row, int col) {
        if (isValidIndex(row, col)) {
            cells[row][col] = !cells[row][col];
        }
    }

    /**
     * Sets the state of a single cell explicitly.
     *
     * @param row   row index of the cell
     * @param col   column index of the cell
     * @param alive {@code true} to make the cell alive, {@code false} to kill it
     */
    public void setCell(int row, int col, boolean alive) {
        if (isValidIndex(row, col)) {
            cells[row][col] = alive;
        }
    }

    /**
     * Returns whether a cell is currently alive.
     *
     * @param row row index
     * @param col column index
     * @return {@code true} if the cell is alive
     */
    public boolean isAlive(int row, int col) {
        return cells[row][col];
    }

    /**
     * Advances the simulation by one generation.
     *
     * <p>Conway's rules applied to every cell simultaneously:</p>
     * <ul>
     *   <li>A live cell with fewer than 2 neighbours dies (underpopulation)</li>
     *   <li>A live cell with more than 3 neighbours dies (overpopulation)</li>
     *   <li>A live cell with 2 or 3 neighbours survives</li>
     *   <li>A dead cell with exactly 3 neighbours becomes alive (reproduction)</li>
     * </ul>
     */
    public void nextGeneration() {
        boolean[][] next = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int neighbours = countNeighbours(r, c);

                if (cells[r][c]) {
                    // Alive cell: survives only with 2 or 3 neighbours
                    next[r][c] = (neighbours == 2 || neighbours == 3);
                } else {
                    // Dead cell: becomes alive with exactly 3 neighbours
                    next[r][c] = (neighbours == 3);
                }
            }
        }

        cells = next;
    }

    /**
     * Counts the living neighbours of a cell.
     *
     * <p>Uses toroidal (wrap-around) topology: the grid wraps at the edges
     * so cells on the border see cells from the opposite side.</p>
     *
     * @param row row index of the cell
     * @param col column index of the cell
     * @return number of alive neighbours (0–8)
     */
    private int countNeighbours(int row, int col) {
        int count = 0;
        // Check all 8 surrounding positions (dr, dc = direction offsets)
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue; // skip the cell itself

                // Wrap around using modulo (+ size ensures positive remainder)
                int neighbourRow = (row + dr + rows) % rows;
                int neighbourCol = (col + dc + cols) % cols;

                if (cells[neighbourRow][neighbourCol]) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Clears the grid by setting all cells to dead.
     */
    public void clear() {
        cells = new boolean[rows][cols];
    }

    /**
     * Returns the number of rows.
     *
     * @return row count
     */
    public int getRows() {
        return rows;
    }

    /**
     * Returns the number of columns.
     *
     * @return column count
     */
    public int getCols() {
        return cols;
    }

    /** Returns {@code true} if the given indices are within bounds. */
    private boolean isValidIndex(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }
}
