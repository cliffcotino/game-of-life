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
    
    public void randomize() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[col][row] = Math.random() < 0.5;
            }
        }
    }
}
