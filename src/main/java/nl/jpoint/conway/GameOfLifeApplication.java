package nl.jpoint.conway;

import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameOfLifeApplication extends Application {

    private final int scaleFactor = 10;
    private final double initialPopulationDensity = 0.15D;
    private final Pane root;
    private final Canvas gameCanvas;
    private final GameGrid gameGrid;
    private final GameLoop gameLoop;

    public GameOfLifeApplication() {
        this.gameGrid = new GameGrid(800, 600);
        this.gameGrid.randomize(initialPopulationDensity);

        this.gameCanvas = new Canvas(gameGrid.getWidth(), gameGrid.getHeight());
        this.gameCanvas.setOnMouseClicked(event -> {
            registerClick(event);
            drawGrid();
        });

        this.gameLoop = new GameLoop(4);
        this.gameLoop.setOnUpdate(() -> {
            drawGrid();
            gameGrid.evolve();
        });

        this.root = new VBox();
        this.root.getChildren().add(createButtonBar());
        this.root.getChildren().add(gameCanvas);
    }

    private ButtonBar createButtonBar() {
        Button actionButton = createButton("Pause", event -> {
            Button button = (Button) event.getSource();
            if (gameLoop.isRunning()) {
                gameLoop.stop();
                button.setText("Play");
            } else {
                gameLoop.start();
                button.setText("Pause");
            }
        });
        Button clearButton = createButton("Clear", event -> {
            gameGrid.clear();
            drawGrid();
        });
        Button randomizeButton = createButton("Randomize", event -> {
            gameGrid.randomize(initialPopulationDensity);
            drawGrid();
        });

        ButtonBar buttonBar = new ButtonBar();
        buttonBar.getButtons().addAll(actionButton, clearButton, randomizeButton);
        return buttonBar;
    }

    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(root);
        stage.setTitle("Game of Life");
        stage.setScene(scene);
        stage.show();

        // Start the game loop
        gameLoop.start();

        // Stop engine when window closes
        stage.setOnCloseRequest(event -> gameLoop.stop());
    }

    private void registerClick(MouseEvent event) {
        // X and Y relative to the Canvas node (not screen coordinates)
        double x = event.getX();
        double y = event.getY();

        // Clamp to canvas bounds just in case
        x = Math.max(0, Math.min(x, gameCanvas.getWidth()));
        y = Math.max(0, Math.min(y, gameCanvas.getHeight()));

        int col = (int) (x / scaleFactor);
        int row = (int) (y / scaleFactor);

        gameGrid.toggleAlive(row, col);
    }

    private static Button createButton(String text, EventHandler<Event> action) {
        Button button = new Button(text);
        button.setOnAction(action::handle);
        return button;
    }

    private void drawGrid() {
        GraphicsContext gc = gameCanvas.getGraphicsContext2D();

        gc.clearRect(0, 0, gameGrid.getWidth() * scaleFactor, gameGrid.getHeight() * scaleFactor);

        // grid line settings
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1);

        // draw rows
        for (int row = 0; row <= gameGrid.getHeight(); row += scaleFactor) {
            gc.strokeLine(0, row, gameGrid.getWidth(), row);
        }

        // draw columns
        for (int col = 0; col <= gameGrid.getWidth(); col += scaleFactor) {
            gc.strokeLine(col, 0, col, gameGrid.getHeight());
        }
        
        // draw live cells
        for (int row = 0; row < gameGrid.getHeight(); row++) {
            for (int col = 0; col < gameGrid.getWidth(); col++) {
                if (gameGrid.isAlive(row, col)) {
                    gc.setFill(gameGrid.getColor(row, col));
                    gc.fillRect(col * scaleFactor, row * scaleFactor, scaleFactor, scaleFactor);
                }
            }
        }
    }

    public static void main(String[] args) {
        launch();
    }
}