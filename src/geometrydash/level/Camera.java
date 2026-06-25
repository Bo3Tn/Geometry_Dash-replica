package geometrydash.level;

/**
 * Tracks how far the world has auto-scrolled. {@link #getOffsetX()} is the
 * world x that should currently appear at the left edge of the screen; every
 * entity renders itself at {@code worldX - offsetX}.
 */
public class Camera {

    private double offsetX;
    private double scrollSpeed;

    public Camera(double initialScrollSpeed) {
        this.offsetX = 0;
        this.scrollSpeed = initialScrollSpeed;
    }

    /** Advances the scroll position by {@code scrollSpeed * deltaTime} pixels. */
    public void update(double deltaTime) {
        offsetX += scrollSpeed * deltaTime;
    }

    /** Returns the camera to the start of the level. */
    public void reset() {
        offsetX = 0;
    }

    public double getOffsetX() {
        return offsetX;
    }

    public double getScrollSpeed() {
        return scrollSpeed;
    }

    /** Allows the speed to be changed at runtime (e.g. a future speed-portal feature). */
    public void setScrollSpeed(double scrollSpeed) {
        this.scrollSpeed = scrollSpeed;
    }
}
