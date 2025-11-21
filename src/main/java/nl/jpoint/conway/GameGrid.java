package nl.jpoint.conway;

public class GameGrid {
    
    private final int width;
    private final int height;
    private final boolean[][] grid;

    public GameGrid(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = initGrid(width, height);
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

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isAlive(int row, int col) {
        return grid[col][row];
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
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                // apply rules
                int liveNeighbours = countLiveNeighbours(col, row);
                // any live cell
                if (grid[col][row]) {
                    // rule 1: underpopulation
                    if (liveNeighbours < 2) {
                        grid[col][row] = false;
                    }
                    // rule 3: overpopulation
                    if (liveNeighbours > 3) {
                        grid[col][row] = false;
                    }
                    // a dead cell can come to life by reproduction
                } else if (liveNeighbours == 3) {
                    // rule 4: reproduction
                    grid[col][row] = true;
                }
            }
        }
    }

    private int countLiveNeighbours(int col, int row) {
        int aliveNeighbors = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (col + i < 0 || col + i >= width || row + j < 0 || row + j >= height) {
                    continue;
                }
                if (grid[col + i][row + j]) {
                    aliveNeighbors++;
                }
            }
        }
        return aliveNeighbors;
    }
}
