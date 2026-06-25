package geometrydash.physics;

import javafx.geometry.Rectangle2D;

/**
 * Stateless helper for axis-aligned bounding box (AABB) collision checks.
 * Kept separate from the entity classes so the "how do two boxes overlap"
 * math isn't duplicated across {@link geometrydash.entity.Obstacle}
 * subclasses.
 */
public final class CollisionDetector {

    private CollisionDetector() {
        // utility class, not meant to be instantiated
    }

    /** True if the two boxes overlap with a positive area (touching edges do not count). */
    public static boolean intersects(Rectangle2D a, Rectangle2D b) {
        return a.getMinX() < b.getMaxX() && a.getMaxX() > b.getMinX()
                && a.getMinY() < b.getMaxY() && a.getMaxY() > b.getMinY();
    }

    /** The overlapping rectangle between two boxes. Width/height are 0 if they don't overlap. */
    public static Rectangle2D overlap(Rectangle2D a, Rectangle2D b) {
        double left = Math.max(a.getMinX(), b.getMinX());
        double right = Math.min(a.getMaxX(), b.getMaxX());
        double top = Math.max(a.getMinY(), b.getMinY());
        double bottom = Math.min(a.getMaxY(), b.getMaxY());
        return new Rectangle2D(left, top, Math.max(0, right - left), Math.max(0, bottom - top));
    }

    /**
     * Decides whether an overlap should be treated as "landed on top of" rather
     * than "hit the side/underneath of". A falling player whose overlap is wider
     * than it is tall is resting on the surface; anything else is a hard hit.
     */
    public static boolean isLanding(Rectangle2D overlap, double playerVelocityY) {
        return playerVelocityY >= 0 && overlap.getWidth() > overlap.getHeight();
    }
}
