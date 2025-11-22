package nl.jpoint.conway;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

import java.util.function.BiFunction;

public class GameGrid {

    private final int width;
    private final int height;
    private final boolean[][] grid;
    private final Paint[][] colors;

    public GameGrid(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = initGrid(width, height, (row, col) -> false);
        this.colors = initColors(width, height);
    }

    public GameGrid(int width, int height, boolean[][] grid, Paint[][] colors) {
        this.width = width;
        this.height = height;
        this.grid = grid;
        this.colors = colors;
    }

    private static boolean[][] initGrid(int width, int height, BiFunction<Integer, Integer, Boolean> f) {
        boolean[][] grid = new boolean[width][height];
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = f.apply(row, col);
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

    public GameGrid randomize(double probability) {
        boolean[][] newGrid = initGrid(width, height, (r, c) -> Math.random() < probability);
        return new GameGrid(width, height, newGrid, colors);
    }

    public GameGrid clear() {
        boolean[][] newGrid = initGrid(width, height, (r, c) -> false);
        return new GameGrid(width, height, newGrid, colors);
    }

    public GameGrid toggleAlive(int row, int col) {
        boolean[][] newGrid = initGrid(width, height, (r, c) -> {
            if (r == row && c == col) {
                return !this.grid[c][r];
            } else {
                return this.grid[c][r];
            }
        });
        return new GameGrid(width, height, newGrid, colors);
    }

    public GameGrid evolve() {
        boolean[][] newGrid = initGrid(width, height, this::evolveCell);
        return new GameGrid(width, height, newGrid, colors);
    }

    private boolean evolveCell(int row, int col) {
        boolean answer = grid[col][row];
        int liveNeighbours = countLiveNeighbours(col, row);
        // any live cell
        if (grid[col][row]) {
            if (liveNeighbours < 2) {
                // rule 1: underpopulation
                answer = false;
            } else if (liveNeighbours == 2 || liveNeighbours == 3) {
                // rule 2: survival
                answer = true;
            } else { // if (liveNeighbours > 3) {
                // rule 3: overpopulation
                answer = false;
            }
        } else if (liveNeighbours == 3) {
            // rule 4: reproduction
            answer = true;
        }
        return answer;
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
