package asteroids;

import javafx.scene.shape.Polygon;
/**
 * Class representing projectiles fired from a Ship object.
 * Projectiles disappear after hitting an asteroid or
 * after exiting the screen.
 */

public class Projectile extends Character {
    
    /**
     * Creates a projectile with verticies at the given coordinates with
     * the provided translation.
     * 
     * @param x x-coordinate translation
     * @param y y-coordinate translation
     */
    public Projectile(int x, int y) {
        super(new Polygon(2, -2, 2, 2, -2, 2, -2, -2), x, y);
    }

    /**
     * Moves the projectile. Overrides Character superclass method by
     * killing the projectile when it moves off screen. 
     */
    @Override
    public void move() {
        double currentX = super.getCharacter().getTranslateX();
        double currentY = super.getCharacter().getTranslateY();
        
        double xMax = AsteroidsApplication.WIDTH;
        double yMax = AsteroidsApplication.HEIGHT;

        super.getCharacter().setTranslateX(currentX + super.getMovement().getX());
        super.getCharacter().setTranslateY(currentY + super.getMovement().getY());

        if (currentX < 0 || currentX > xMax || currentY < 0 || currentY > yMax) {
        super.setAlive(false);
        }

        // if (currentX < 0) {
        // super.getCharacter().setTranslateX(currentX + xMax);
        // }

        // if (currentX > xMax) {
        //     super.getCharacter().setTranslateX(currentX - xMax);
        // }

        // if (currentY < 0) {
        //     super.getCharacter().setTranslateY(currentY + yMax);
        // }

        // if (currentY > yMax) {
        //     super.getCharacter().setTranslateY(currentY - yMax);
        // }
    }

}
