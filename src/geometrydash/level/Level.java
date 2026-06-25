package geometrydash.level;

import geometrydash.entity.Block;
import geometrydash.entity.Ground;
import geometrydash.entity.Obstacle;
import geometrydash.entity.Spike;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the ground strip and the fixed layout of obstacles for one run.
 * The pattern built in {@link #build()} is just a placeholder sequence to
 * exercise every obstacle type fairly -- replace it with your own designed
 * layout for the actual game-design part of the assignment.
 */
public class Level {

    private final double groundY;
    private final double length;
    private final List<Obstacle> obstacles = new ArrayList<>();

    public Level(double groundY, double length) {
        this.groundY = groundY;
        this.length = length;
        build();
    }

    private void build() {
        obstacles.add(new Ground(length, groundY, 80));

        double cursor = 600;
        int pattern = 0;
        while (cursor < length - 300) {
            switch (pattern % 4) {
                case 0:
                    obstacles.add(new Spike(cursor, groundY));
                    cursor += 260;
                    break;
                case 1:
                    obstacles.add(new Block(cursor, groundY - 60, 60, 60));
                    cursor += 280;
                    break;
                case 2:
                    obstacles.add(new Spike(cursor, groundY));
                    obstacles.add(new Spike(cursor + 40, groundY));
                    cursor += 320;
                    break;
                default:
                    obstacles.add(new Block(cursor, groundY - 50, 50, 50));
                    obstacles.add(new Spike(cursor + 110, groundY));
                    cursor += 340;
                    break;
            }
            pattern++;
        }
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public double getGroundY() {
        return groundY;
    }

    public double getLength() {
        return length;
    }
}
