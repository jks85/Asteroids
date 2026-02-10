package asteroids;

import java.util.Random;
import javafx.scene.shape.Polygon;


/**
 * Class that generates multiple asteroids (Polygon objects) in the
 * game window. The asteroid shapes are pentagons generated with random
 * side length.
 * 
 */

public class PolygonFactory {
    
    /**
     * Computes a polygon of random size.
     * 
     * The method for computing the vertices of an asteroid comes from Wolfram Alpha.
     * (See link below)
     * 
     * https://mathworld.wolfram.com/RegularPentagon.html
     * @return
     */

    public Polygon createPolygon() {
        Random random = new Random();
        double size = 10 + random.nextInt(10);

        // compute angles
        Polygon polygon = new Polygon();
        double c1 = Math.cos(Math.PI * 2 / 5);
        double c2 = Math.cos(Math.PI / 5);
        double s1 = Math.sin(Math.PI * 2 / 5);
        double s2 = Math.sin(Math.PI * 4 / 5);

        // compute vertices of pentagon
        polygon.getPoints().addAll(
            size, 0.0,
            size * c1, -1 * size * s1,
            -1 * size * c2, -1 * size * s2,
            -1 * size * c2, size * s2,
            size * c1, size * s1);

        // randomly distort vertices of polygon
        for (int count = 0; count < polygon.getPoints().size(); count++){
            double currentCoordinate = polygon.getPoints().get(count);
            int distortion = random.nextInt(5) - 2;
            polygon.getPoints().set(count, currentCoordinate + distortion);
        }
        
        return polygon;
    }
}