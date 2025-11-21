package nl.jpoint.conway;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class GameGrid {

    private final int width;
    private final int height;
    private final boolean[][] grid;
    private final Paint[][] colors;

    public GameGrid(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = initGrid(width, height);
        this.colors = initColors(width, height);
    }

    private static boolean[][] initGrid(int width, int height) {
        boolean[][] grid = new boolean[width][height];
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = false;
            }
        }
        return grid;
    }

    private static Paint[][] initColors(int width, int height) {
        Paint[][] grid = new Paint[width][height];
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = Color.rgb(3, 201, 169)
                        .deriveColor(0, 0.8, 1, 0.8);
            }
        }
        return grid;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isAlive(int row, int col) {
        return grid[col][row];
    }

    public void toggleAlive(int row, int col) {
        this.grid[col][row] = !this.grid[col][row];
    }

    public void randomize(double probability) {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = Math.random() < probability;
            }
        }
    }

    public void clear() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = false;
            }
        }
    }

    public void evolve() {
        boolean[][] newGrid = initGrid(width, height);
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                int liveNeighbours = countLiveNeighbours(col, row);
                // any live cell
                if (grid[col][row]) {
                    if (liveNeighbours < 2) {
                        // rule 1: underpopulation
                        newGrid[col][row] = false;
                    } else if (liveNeighbours == 2 || liveNeighbours == 3) {
                        // rule 2: survival
                        newGrid[col][row] = true;
                    } else { // if (liveNeighbours > 3) {
                        // rule 3: overpopulation
                        newGrid[col][row] = false;
                    }
                } else if (liveNeighbours == 3) {
                    // rule 4: reproduction
                    newGrid[col][row] = true;
                }
            }
        }
        this.copyFromGrid(newGrid);
    }

    private void copyFromGrid(boolean[][] source) {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = source[col][row];
            }
        }
    }

    private int countLiveNeighbours(int col, int row) {
        int aliveNeighbors = 0;

        // Check all 8 neighboring cells around (col, row) with toroidal wrapping
        for (int dCol = -1; dCol <= 1; dCol++) {
            for (int dRow = -1; dRow <= 1; dRow++) {
                // Skip the cell itself
                if (dCol == 0 && dRow == 0) {
                    continue;
                }
                // Wrap around edges (toroidal grid)
                int nCol = (col + dCol + width) % width;
                int nRow = (row + dRow + height) % height;

                if (grid[nCol][nRow]) {
                    aliveNeighbors++;
                }
            }
        }
        return aliveNeighbors;
    }

    public Paint getColor(int row, int col) {
        return colors[col][row];
    }
}
