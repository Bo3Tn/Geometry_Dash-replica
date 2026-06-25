package geometrydash.core;

import javafx.animation.AnimationTimer;

/**
 * Template method for a fixed update/render cycle driven by JavaFX's
 * per-frame callback. Subclasses only implement {@link #update(double)} and
 * {@link #render()}; this class is responsible for turning the raw
 * nanosecond timestamp JavaFX provides into a delta time in seconds, and for
 * clamping it so a long pause (e.g. window drag) doesn't cause a huge
 * physics jump on the next frame.
 */
public abstract class GameLoop extends AnimationTimer {

    private static final double MAX_DELTA_SECONDS = 0.05;

    private long lastUpdateNanos = -1;

    @Override
    public final void handle(long now) {
        if (lastUpdateNanos < 0) {
            // first frame: nothing to compare against yet
            lastUpdateNanos = now;
            return;
        }

        double deltaTime = (now - lastUpdateNanos) / 1_000_000_000.0;
        lastUpdateNanos = now;
        if (deltaTime > MAX_DELTA_SECONDS) {
            deltaTime = MAX_DELTA_SECONDS;
        }

        update(deltaTime);
        render();
    }

    @Override
    public void stop() {
        super.stop();
        lastUpdateNanos = -1;
    }

    /** Advances game state by {@code deltaTime} seconds. */
    protected abstract void update(double deltaTime);

    /** Draws the current state of the game. */
    protected abstract void render();
}
