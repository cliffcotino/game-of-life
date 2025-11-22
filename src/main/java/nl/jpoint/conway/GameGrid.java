package nl.jpoint.conway;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class GameGrid {

    private final int width;
    private final int height;
    private final boolean[][] grid;
    private final Paint[][] colors;

    public GameGrid(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = initGrid(width, height, (_, _) -> false);
        this.colors = initColors(width, height);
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
                grid[col][row] = Color.DARKORANGE;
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

    private void iterate(BiFunction<Integer, Integer, Boolean> f) {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = f.apply(row, col);
            }
        }
    }

    public GameGrid randomize(double probability) {
        iterate((_, _) -> Math.random() < probability);
        return this;
    }

    public GameGrid clear() {
        iterate((_, _) -> false);
        return this;
    }

    public GameGrid toggleAlive(int row, int col) {
        this.grid[col][row] = !this.grid[col][row];
        return this;
    }

    public GameGrid evolve() {
        List<Runnable> actions = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                int liveNeighbours = countLiveNeighbours(col, row);
                // any live cell
                if (grid[col][row]) {
                    if (liveNeighbours < 2) {
                        // rule 1: underpopulation
                        actions.add(setTo(col, row, false));
                    } else if (liveNeighbours > 3) {
                        // rule 3: overpopulation
                        actions.add(setTo(col, row, false));
                    }
                    // rule 2: survival -> stays alive
                    // if (liveNeighbours == 2 || liveNeighbours == 3)
                } else if (liveNeighbours == 3) {
                    // rule 4: reproduction
                    actions.add(setTo(col, row, true));
                }
            }
        }
        actions.forEach(Runnable::run);
        return this;
    }

    public Runnable setTo(int col, int row, boolean alive) {
        return () -> grid[col][row] = alive;
    }
    
    private int countLiveNeighbours(int col, int row) {
        int aliveNeighbors = 0;

        // Check all 8 neighboring cells around (col, row)
        for (int dCol = -1; dCol <= 1; dCol++) {
            for (int dRow = -1; dRow <= 1; dRow++) {
                // Skip the cell itself
                if (dCol == 0 && dRow == 0) {
                    continue;
                }
                int nCol = (col + dCol);
                int nRow = (row + dRow);
                if (nRow < 0 || nCol < 0 || nRow >= height || nCol >= width) {
                    continue;
                }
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
