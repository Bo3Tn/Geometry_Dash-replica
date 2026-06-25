package geometrydash.entity;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.transform.Affine;
import javafx.scene.transform.Rotate;

/**
 * The player-controlled cube. Encapsulates all jump/gravity/rotation physics
 * and exposes only the actions the rest of the game needs: {@link #jump()},
 * {@link #update(double, double)} and the collision callbacks used by
 * {@link Obstacle} subclasses ({@link #landOn(double)}, {@link #kill()}).
 */
public class Player extends Entity {

    public static final double SIZE = 32;

    private static final double GRAVITY = 2200;          // px / s^2
    private static final double JUMP_VELOCITY = -780;     // px / s (negative = up)
    private static final double MAX_FALL_SPEED = 1400;    // px / s, terminal velocity
    private static final double ROTATION_SPEED = 360;     // degrees / s while airborne

    private double velocityY;
    private double rotation;
    private boolean onGround;
    private boolean alive;

    public Player(double startWorldX, double groundY) {
        super(startWorldX, groundY - SIZE, SIZE, SIZE);
        this.velocityY = 0;
        this.rotation = 0;
        this.onGround = true;
        this.alive = true;
    }

    /**
     * Advances the physics simulation by {@code deltaTime} seconds.
     * {@code worldX} is supplied by the engine each frame: in this auto-runner
     * the player's horizontal position always tracks the camera, so only
     * gravity/jumping/rotation are simulated here.
     */
    public void update(double deltaTime, double worldX) {
        this.x = worldX;
        if (!alive) {
            return;
        }

        velocityY = Math.min(velocityY + GRAVITY * deltaTime, MAX_FALL_SPEED);
        y += velocityY * deltaTime;

        if (onGround) {
            rotation = Math.round(rotation / 90.0) * 90.0 % 360;
        } else {
            rotation = (rotation + ROTATION_SPEED * deltaTime) % 360;
        }
    }

    /** Starts a jump if currently standing on something. No double-jumping. */
    public void jump() {
        if (onGround && alive) {
            velocityY = JUMP_VELOCITY;
            onGround = false;
        }
    }

    /** Called by an {@link Obstacle} when the player lands safely on its top surface. */
    public void landOn(double surfaceTopY) {
        y = surfaceTopY - height;
        velocityY = 0;
        onGround = true;
    }

    /** Called by an {@link Obstacle} (or the engine) when the player dies. */
    public void kill() {
        alive = false;
        onGround = false;
    }

    public boolean isAlive() {
        return alive;
    }

    public boolean isOnGround() {
        return onGround;
    }

    public double getVelocityY() {
        return velocityY;
    }

    @Override
    public void render(GraphicsContext gc, double cameraOffsetX) {
        double screenX = x - cameraOffsetX;
        double centerX = screenX + width / 2;
        double centerY = y + height / 2;

        gc.save();
        gc.setTransform(new Affine(new Rotate(rotation, centerX, centerY)));
        gc.setFill(alive ? Color.web("#2ecc71") : Color.web("#7f8c8d"));
        gc.fillRect(screenX, y, width, height);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeRect(screenX, y, width, height);
        gc.restore();
    }
}
