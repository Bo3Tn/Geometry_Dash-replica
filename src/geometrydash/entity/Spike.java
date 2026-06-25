package geometrydash.entity;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** A triangular hazard: any touch is fatal, regardless of approach angle. */
public class Spike extends Obstacle {

    private static final double SIZE = 30;

    public Spike(double worldX, double groundY) {
        super(worldX, groundY - SIZE, SIZE, SIZE);
    }

    @Override
    public void onCollision(Player player, Rectangle2D overlap) {
        player.kill();
    }

    @Override
    public void render(GraphicsContext gc, double cameraOffsetX) {
        double screenX = x - cameraOffsetX;
        gc.setFill(Color.web("#e74c3c"));
        gc.fillPolygon(
                new double[] {screenX, screenX + width / 2, screenX + width},
                new double[] {y + height, y, y + height},
                3);
    }
}
