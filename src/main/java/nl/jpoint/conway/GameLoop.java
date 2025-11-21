package nl.jpoint.conway;

import javafx.animation.AnimationTimer;

public class GameLoop {

    private AnimationTimer gameLoop;
    private Runnable onUpdate;
    private boolean running = false;
    private long lastUpdate = 0;
    private final long targetFrameTime;

    public GameLoop(int framesPerSecond) {
        this.targetFrameTime = 1_000_000_000L / framesPerSecond;
    }

    public boolean isRunning() {
        return running;
    }

    public void setOnUpdate(Runnable onUpdate) {
        this.onUpdate = onUpdate;
    }
    
    public void play() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - lastUpdate >= targetFrameTime) {
                    update();
                    lastUpdate = now;
                }
            }
        };
        gameLoop.start();
    }
    
    public void pause() {
        gameLoop.stop();
    }

    public void start() {
        play();
    }

    public void stop() {
        pause();
    }

    private void update() {
        onUpdate.run();
    }
}
