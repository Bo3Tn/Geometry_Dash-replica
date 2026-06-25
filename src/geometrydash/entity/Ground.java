package geometrydash.entity;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * The floor strip that spans the whole level. Unlike {@link Block}, touching
 * it is always safe -- it only ever resolves as a landing, never a death.
 */
public class Ground extends Obstacle {

    public Ground(double levelWidth, double topY, double height) {
        super(0, topY, levelWidth, height);
    }

    @Override
    public void onCollision(Player player, Rectangle2D overlap) {
        player.landOn(this.y);
    }

    @Override
    public void render(GraphicsContext gc, double cameraOffsetX) {
        double screenX = x - cameraOffsetX;
        gc.setFill(Color.web("#34495e"));
        gc.fillRect(screenX, y, width, height);
    }
}
