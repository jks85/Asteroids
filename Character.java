package asteroids;

import javafx.geometry.Point2D;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;
import java.lang.Math;

    /**
     * The abstract class Character contains functionality for characters
     * in the Asteroid game. Characters include Asteroid and Ship objects,
     * while functionality includes movement, location, etc.
     *  
     * Character objects automatically move and have methods that permit them
     * to accelerate in the direction they face.
     * 
     */

public abstract class Character {
    
    // An object representing the character
    private Polygon character;

    // An object representing the current movement pattern of the character
    private Point2D movement;

    // indicates whether character is alive
    private boolean alive;

    /**
     * Constrcutor completes following tasks:
     * 
     * 1. Creates character object (Polygon)
     * 2. Sets initial location of the character based on parameters
     * provided
     * 3. Sets initial movement of the character. Initially the
     * it does not move.
     * 
     * @param x initial x-coordinate translation of the character
     * @param y initial y-coordinate translation of the character
     */
    public Character(Polygon polygon, int x, int y){
        character = polygon;

        character.setTranslateX(x);
        character.setTranslateY(y);

        this.movement = new Point2D(0, 0);
        alive = true;
    }

    /**
     * Returns the object corresponding to the character.
     * 
     * @return  Polygon object representing the character
     */
    public Polygon getCharacter() {
        return this.character;
    }

    /**
     * Getter to access the movement field of a character
     * 
     * @return Point2D object representing the current movement vector
     */
    public Point2D getMovement() {
        return this.movement;
    }

    /**
     * Sets the movement of a character. Used to alter the speed of projectiles
     * 
     * @param newMovemement new movement vector for a character
     */
    public void setMovement(Point2D newMovemement) {
        this.movement = newMovemement;
    }

    /**
     * Returns whether a character is alive
     */

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean lifeStatus) {
        alive = lifeStatus;
    }

    /**
     * Rotate direcion that character faces 5 degrees left (counterclockwise).
     */
    public void turnLeft() {
        this.character.setRotate(this.character.getRotate() - 5);
    }

    /**
     * Rotate direcion that character faces 5 degrees right (clockwise).
     */
    public void turnRight() {
        this.character.setRotate(this.character.getRotate() + 5);
    }

    /**
     * Moves the character based on the current *movement* attribute of 
     * the character class. If a character exits the window, it re-enters
     * from the other side.
     */

    public void move() {
        double currentX = this.character.getTranslateX();
        double currentY = this.character.getTranslateY();
        
        double xMax = AsteroidsApplication.WIDTH;
        double yMax = AsteroidsApplication.HEIGHT;

        this.character.setTranslateX(currentX + this.movement.getX());
        this.character.setTranslateY(currentY + this.movement.getY());

        if (currentX < 0) {
        this.character.setTranslateX(currentX + xMax);
        }

        if (currentX > xMax) {
            this.character.setTranslateX(currentX - xMax);
        }

        if (currentY < 0) {
            this.character.setTranslateY(currentY + yMax);
        }

        if (currentY > yMax) {
            this.character.setTranslateY(currentY - yMax);
        }
    }

    /**
     * Accelerates the character in the direction that it currently faces.
     * Also updates the *movement* attribute of the class. 
     * 
     * Acceleration is scaled by 10% overall to ease steering
     */
    public void accelerate() {
        double scale = 0.10;
        double xAccel = scale*Math.cos(Math.toRadians(this.character.getRotate()));
        double yAccel = scale*Math.sin(Math.toRadians(this.character.getRotate()));
        
        // double xMove = this.movement.getX() + xAccel;
        // double yMove = this.movement.getY() + yAccel;

        // this.movement = new Point2D(xMove, yMove);
        this.movement = this.movement.add(xAccel,yAccel);
    }

    /**
     * Checks whether a Character object has collided with another Character object.
     * Uses the static method intersect() from the Shape class to identify collisions.
     * 
     * @param other another character object in the window pane
     * @return  boolean indicating whether characters have collided
     */
    public boolean collide(Character other){
        Shape collisionShape = Shape.intersect(this.character, other.getCharacter());
        return collisionShape.getBoundsInLocal().getWidth() != -1;
    }
    
}
