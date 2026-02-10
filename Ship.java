package asteroids;

import javafx.geometry.Point2D;
import javafx.scene.shape.Polygon;
import java.lang.Math;

    /**
     * The Ship class contains functionality for the ship in the
     * Asteroid game (e.g. location, movement, etc).
     *  
     * A ship automatically moves in the direction it faces but the 
     * user can alter the ship's direction and movement using key presses.
     * 
     */

public class Ship extends Character {
    /**
     * Creates a Ship object using the Character super class constructor.
     * 
     * @param x x-coordinate of ship
     * @param y y-coordinate of ship
     */
    
    public Ship(int x, int y){
        super(new Polygon(-5, -5, 10, 0, -5, 5), x, y);
    }

    // // An object representing the ship
    // private Polygon character;

    // // An object representing the current movement pattern of the ship
    // private Point2D movement;

    // /**
    //  * Constructor completes following tasks:
    //  * 
    //  * 1. Creates ship object (Polygon)
    //  * 2. Sets initial location of ship based on parameters
    //  * provided
    //  * 3. Sets initial movement of ship. Initially the
    //  * ship does not move.
    //  * 
    //  * @param x initial x-coordinate of ship
    //  * @param y initial y-coordinate of ship
    //  */
    // public Ship(int x, int y){
    //     this.character = new Polygon(-5, -5, 10, 0, -5, 5);

    //     this.character.setTranslateX(x);
    //     this.character.setTranslateY(y);

    //     this.movement = new Point2D(0, 0);
    // }

    // /**
    //  * Returns the object corresponding to the ship.
    //  * 
    //  * @return  Polygon object representing the ship
    //  */
    // public Polygon getCharacter() {
    //     return this.character;
    // }

    // /**
    //  * Rotate direcion that ship faces 5 degrees left (counterclockwise).
    //  */
    // public void turnLeft() {
    //     this.character.setRotate(this.character.getRotate() - 5);
    // }

    // /**
    //  * Rotate direcion that ship faces 5 degrees right (clockwise).
    //  */
    // public void turnRight() {
    //     this.character.setRotate(this.character.getRotate() + 5);
    // }

    // /**
    //  * Moves the ship based on the current *movement* attribute of 
    //  * the Ship class.
    //  */

    // public void move() {
    //     this.character.setTranslateX(this.character.getTranslateX() + this.movement.getX());
    //     this.character.setTranslateY(this.character.getTranslateY() + this.movement.getY());
    // }

    // /**
    //  * Accelerates the ship in the direction that it currently faces.
    //  * Also updates the *movement* attribute of the class. 
    //  * 
    //  * Acceleration is scaled by 10% overall to ease steering
    //  */
    // public void accelerate() {
    //     double scale = 0.10;
    //     double xAccel = scale*Math.cos(Math.toRadians(this.character.getRotate()));
    //     double yAccel = scale*Math.sin(Math.toRadians(this.character.getRotate()));
        
    //     // double xMove = this.movement.getX() + xAccel;
    //     // double yMove = this.movement.getY() + yAccel;

    //     // this.movement = new Point2D(xMove, yMove);
    //     this.movement = this.movement.add(xAccel,yAccel);
    // }

    /**
     * Decelerates the ship (accelerates in oppsoite direction 
     * that it currently faces. Also updates the *movement* attribute of the class. 
     * 
     * Deceleration is scaled by 7.5% overall to ease steering. Note that the ship
     * accelerates faster than it decelerates.
     */
    public void decelerate() {
        double scale = 0.075;
        double xDecel = -scale*Math.cos(Math.toRadians(this.getCharacter().getRotate()));
        double yDecel = -scale*Math.sin(Math.toRadians(this.getCharacter().getRotate()));
        
        // double xMove = this.movement.getX() + xAccel;
        // double yMove = this.movement.getY() + yAccel;

        // this.movement = new Point2D(xMove, yMove);
        this.setMovement(this.getMovement().add(xDecel,yDecel));
    }

    
}
