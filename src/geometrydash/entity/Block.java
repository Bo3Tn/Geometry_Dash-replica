package geometrydash.entity;

import geometrydash.physics.CollisionDetector;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * A solid platform. Landing cleanly on top is safe; hitting any other face
 * (side or underneath) kills the player, same as in the real game.
 */
public class Block extends Obstacle {

    public Block(double worldX, double topY, double width, double height) {
        super(worldX, topY, width, height);
    }

    @Override
    public void onCollision(Player player, Rectangle2D overlap) {
        if (CollisionDetector.isLanding(overlap, player.getVelocityY())) {
            player.landOn(this.y);
        } else {
            player.kill();
        }
    }

    @Override
    public void render(GraphicsContext gc, double cameraOffsetX) {
        double screenX = x - cameraOffsetX;
        gc.setFill(Color.web("#3498db"));
        gc.fillRect(screenX, y, width, height);
        gc.setStroke(Color.web("#1b4f72"));
        gc.setLineWidth(2);
        gc.strokeRect(screenX, y, width, height);
    }
}
