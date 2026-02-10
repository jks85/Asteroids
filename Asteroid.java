package asteroids;

import javafx.geometry.Point2D;
import javafx.scene.shape.Polygon;
import java.util.Random;

/**
 * The Asteroid class is a subclass of the Character class.
 * Asteroids randomly spawn in the window at the start of 
 * the game and rotate as they move.
 * 
 * The attribute rotationalMovement determines how much the
 * asteroid rotates after moving.
 */

public class Asteroid extends Character {
    
    private double rotationalMovement;
    /**
     * Constructs an asteroid by generating its vertices and
     * determining its acceleration & rotation.
     * 
     * @param x x-coordinate
     * @param y y-coordinate
     */
    public Asteroid(int x, int y){
        super(new PolygonFactory().createPolygon(), x, y);

        Random random = new Random();
        super.getCharacter().setRotate(random.nextInt(360));

        int accelAmount = 1 + random.nextInt(10);
        for (int i = 0; i < accelAmount; i++){
            super.accelerate();
        }

        this.rotationalMovement = 0.5 - random.nextDouble();
    }

    /**
     * This method moves the asteroid and rotates it
     */

    @Override
    public void move() {
        super.move();
        double currentAngle = super.getCharacter().getRotate();
        super.getCharacter().setRotate(currentAngle + this.rotationalMovement);
    }
}
