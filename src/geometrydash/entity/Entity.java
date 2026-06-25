package geometrydash.entity;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * Base class for every object that exists in the world (player and obstacles).
 * Holds a position/size in world coordinates and exposes a hitbox for collision
 * checks. World coordinates are independent of scrolling: the {@link
 * geometrydash.level.Camera} decides how a world x maps to a screen x at
 * render time.
 */
public abstract class Entity {

    protected double x;
    protected double y;
    protected final double width;
    protected final double height;

    protected Entity(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Draws this entity. {@code cameraOffsetX} is subtracted from world x to
     * get the screen x, so subclasses never need to know about the camera
     * itself.
     */
    public abstract void render(GraphicsContext gc, double cameraOffsetX);

    /** Axis-aligned hitbox in world coordinates, used for collision checks. */
    public Rectangle2D getBounds() {
        return new Rectangle2D(x, y, width, height);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
