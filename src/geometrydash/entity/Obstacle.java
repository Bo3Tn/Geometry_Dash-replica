package geometrydash.entity;

import javafx.geometry.Rectangle2D;

/**
 * A fixed hazard or platform placed in the level. Each concrete subclass
 * decides for itself what happens when the player touches it (die, land,
 * etc.) via {@link #onCollision(Player, Rectangle2D)} -- the engine never
 * needs an if/else chain over obstacle types, it just calls this method
 * polymorphically.
 */
public abstract class Obstacle extends Entity {

    protected Obstacle(double x, double y, double width, double height) {
        super(x, y, width, height);
    }

    /**
     * Reacts to the player's hitbox overlapping this obstacle.
     *
     * @param player  the player involved in the collision
     * @param overlap the overlapping rectangle between player and obstacle bounds,
     *                 as produced by {@link geometrydash.physics.CollisionDetector#overlap}
     */
    public abstract void onCollision(Player player, Rectangle2D overlap);
}
