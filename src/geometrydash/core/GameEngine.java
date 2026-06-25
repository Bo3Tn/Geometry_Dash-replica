package geometrydash.core;

import geometrydash.entity.Obstacle;
import geometrydash.entity.Player;
import geometrydash.level.Camera;
import geometrydash.level.Level;
import geometrydash.physics.CollisionDetector;
import geometrydash.state.GameState;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * Wires together the camera, level, player and collision detection into one
 * running game. This is the only class that knows about all of the other
 * pieces; everything else only knows about the abstractions it directly
 * depends on.
 */
public class GameEngine extends GameLoop {

    private static final double PLAYER_SCREEN_X = 150;
    private static final double SCROLL_SPEED = 400;
    private static final double LEVEL_LENGTH = 8000;
    private static final double GROUND_HEIGHT = 80;

    private final GraphicsContext gc;
    private final double viewWidth;
    private final double viewHeight;
    private final double groundY;
    private final Camera camera;

    private Level level;
    private Player player;
    private GameState state;

    public GameEngine(GraphicsContext gc, double viewWidth, double viewHeight) {
        this.gc = gc;
        this.viewWidth = viewWidth;
        this.viewHeight = viewHeight;
        this.groundY = viewHeight - GROUND_HEIGHT;
        this.camera = new Camera(SCROLL_SPEED);
        restart();
    }

    /** Resets the camera, rebuilds the level and respawns the player at the start. */
    public final void restart() {
        camera.reset();
        level = new Level(groundY, LEVEL_LENGTH);
        player = new Player(PLAYER_SCREEN_X, groundY);
        state = GameState.PLAYING;
    }

    /** Triggers a jump if the game is currently running. */
    public void handleJump() {
        if (state == GameState.PLAYING) {
            player.jump();
        }
    }

    public GameState getState() {
        return state;
    }

    @Override
    protected void update(double deltaTime) {
        if (state != GameState.PLAYING) {
            return;
        }

        camera.update(deltaTime);
        player.update(deltaTime, camera.getOffsetX() + PLAYER_SCREEN_X);

        Rectangle2D playerBounds = player.getBounds();
        for (Obstacle obstacle : level.getObstacles()) {
            Rectangle2D obstacleBounds = obstacle.getBounds();
            if (!CollisionDetector.intersects(playerBounds, obstacleBounds)) {
                continue;
            }
            Rectangle2D overlap = CollisionDetector.overlap(playerBounds, obstacleBounds);
            obstacle.onCollision(player, overlap);
            playerBounds = player.getBounds();
        }

        if (player.getY() > viewHeight + 200) {
            player.kill();
        }

        if (!player.isAlive()) {
            state = GameState.DEAD;
        }
    }

    @Override
    protected void render() {
        gc.setFill(Color.web("#1c2331"));
        gc.fillRect(0, 0, viewWidth, viewHeight);

        for (Obstacle obstacle : level.getObstacles()) {
            obstacle.render(gc, camera.getOffsetX());
        }
        player.render(gc, camera.getOffsetX());

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));
        gc.fillText(String.format("Distance: %.0f m", camera.getOffsetX() / 10), 20, 30);

        if (state == GameState.DEAD) {
            gc.setFill(Color.rgb(0, 0, 0, 0.6));
            gc.fillRect(0, 0, viewWidth, viewHeight);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(36));
            gc.fillText("You Died! Press R to Restart", viewWidth / 2 - 230, viewHeight / 2);
        }
    }
}
