package nl.jpoint.conway;

import javafx.animation.AnimationTimer;

public class GameLoop {

    private AnimationTimer gameLoop;
    private Runnable onUpdate;
    private long lastUpdate = 0;
    private final long targetFrameTime = 1_000_000_000L / 60; // 60 FPS

    public void setOnUpdate(Runnable onUpdate) {
        this.onUpdate = onUpdate;
    }
    
    public void play() {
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
