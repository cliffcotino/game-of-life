package nl.jpoint.conway;

import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameOfLifeApplication extends Application {

    @Override
    public void start(Stage stage) {
        double probability = 0.1D;
        GameGrid grid = new GameGrid(800, 600);
        grid.randomize(probability);

        Canvas canvas = new Canvas(grid.getWidth(), grid.getHeight());
        GraphicsContext gc = canvas.getGraphicsContext2D();

        GameLoop gameLoop = new GameLoop(4);
        gameLoop.setOnUpdate(() -> {
            updateGrid(gc, grid);
            grid.evolve();
        });

        Button buttonAction = createButton("Pause", event -> {
            Button button = (Button) event.getSource();
            if (gameLoop.isRunning()) {
                gameLoop.stop();
                button.setText("Play");
            } else {
                gameLoop.play();
                button.setText("Pause");
            }
        });
        Button buttonClear = createButton("Clear", event -> {
            grid.clear();
            updateGrid(gc, grid);
        });
        Button buttonRandomize = createButton("Randomize", event -> {
            grid.randomize(probability);
            updateGrid(gc, grid);
        });

        ButtonBar buttonBar = new ButtonBar();
        buttonBar.getButtons().addAll(buttonAction, buttonClear, buttonRandomize);

        VBox root = new VBox();
        root.getChildren().add(buttonBar);
        root.getChildren().add(canvas);

        Scene scene = new Scene(root);
        stage.setTitle("Game of Life");
        stage.setScene(scene);
        stage.show();

        // Start the game loop
        gameLoop.play();

        // Stop engine when window closes
        stage.setOnCloseRequest(event -> gameLoop.stop());
    }

    private static Button createButton(String text, EventHandler<Event> action) {
        Button button = new Button(text);
        button.setOnAction(action::handle);
        return button;
    }

    private static void updateGrid(GraphicsContext gc, GameGrid grid) {
        final int scaleFactor = 10;

        // Clear and redraw each frame
        gc.clearRect(0, 0, grid.getWidth(), grid.getHeight());

        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1);

        // draw live cells
        gc.setFill(Color.DARKGREY);
        for (int row = 0; row < grid.getHeight(); row++) {
            for (int col = 0; col < grid.getWidth(); col++) {
                if (grid.isAlive(row, col)) {
                    gc.setFill(grid.getColor(row, col));
                    gc.fillRect(col * scaleFactor, row * scaleFactor, scaleFactor, scaleFactor);
                }
            }
        }

        // draw rows
        for (int row = 0; row <= grid.getHeight(); row += scaleFactor) {
            gc.strokeLine(0, row, grid.getWidth(), row);
        }

        // draw columns
        for (int col = 0; col <= grid.getWidth(); col += scaleFactor) {
            gc.strokeLine(col, 0, col, grid.getHeight());
        }
    }

    public static void main(String[] args) {
        launch();
    }

}