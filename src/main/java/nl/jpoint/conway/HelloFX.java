package nl.jpoint.conway;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class HelloFX extends Application {

    @Override
    public void start(Stage stage) {
        GameGrid grid = new GameGrid(640, 480);
        grid.randomize();

        Canvas canvas = new Canvas(grid.getWidth(), grid.getHeight());
        GraphicsContext gc = canvas.getGraphicsContext2D();

        GameLoop gameLoop = new GameLoop();
        gameLoop.setOnUpdate(() -> {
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
            
            grid.evolveCells();
        });

        Button buttonRandomize = new Button("Randomize");
        buttonRandomize.setOnAction(event -> grid.randomize());
        
        Button buttonPlay = new Button("Play");
        buttonPlay.setOnAction(event -> gameLoop.play());
        
        Button buttonPause = new Button("Pause");
        buttonPause.setOnAction(event -> gameLoop.pause());

        ButtonBar buttonBar = new ButtonBar();
        buttonBar.getButtons().addAll(buttonPlay, buttonPause, buttonRandomize);

        VBox root = new VBox();
        root.getChildren().add(buttonBar);
        root.getChildren().add(canvas);
        
        Scene scene = new Scene(root);
        stage.setTitle("Game of Life");
        stage.setScene(scene);
        stage.show();

        // Start the game loop
        gameLoop.start();

        // Stop engine when window closes
        stage.setOnCloseRequest(event -> gameLoop.stop());
    }

    public static void main(String[] args) {
        launch();
    }

}