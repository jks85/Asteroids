package asteroids;

// application shell
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

// application layout 
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;


import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import java.lang.Math;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.concurrent.atomic.AtomicInteger;

public class AsteroidsApplication extends Application {
    // note for MOOC run code in terminal using below command below
    // mvn clean javafx:run 

    public static int WIDTH = 600;
    public static int HEIGHT = 400;
    public static void main(String[] args) {
        System.out.println("Displaying Asteroids...");
        // launch(AsteroidsApplication.class);
        launch(args);
    }

    public static int partsCompleted() {
        // State how many parts you have completed using the return value of this method
        return 4;
    }

    @Override
    public void start(Stage window) throws Exception {
        Pane windowPane = new Pane();
        AtomicInteger score = new AtomicInteger();
        Text scoreText = new Text(10, 20, "Score: " + score);
        
        
        windowPane.setPrefSize(WIDTH, HEIGHT);
        // pane children are game elements. ships, enemies etc
        
        
        //create ship
        Ship triangularShip = new Ship(WIDTH/2, HEIGHT/2);
        
        //create asteroids in random locations and add to window
        int numAsteroids = 5;
        double spawnProbability = 0.005;
        List<Asteroid> asteroidList = new ArrayList<>();
        List<Projectile> projectileList = new ArrayList<>();

        
        for (int count = 0; count < numAsteroids; count++){
            Random random = new Random();
            Asteroid tempAsteroid = new Asteroid(random.nextInt((int) WIDTH/3), random.nextInt((int) HEIGHT));
            asteroidList.add(tempAsteroid);
        }

        asteroidList.forEach(asteroid -> windowPane.getChildren().add(asteroid.getCharacter()));

        windowPane.getChildren().add(triangularShip.getCharacter());
        windowPane.getChildren().add(scoreText);
        
        Scene scene = new Scene(windowPane);

        /*
         * Handling object rotation using setOnKeyPressed results in choppy rotation.
         * This is due to how key presses are handled. Presses are not read continuously
         * otherwise typing a letter could result in multiple letters.
         * 
         * Instead use setOnKeyPressed to track whether a key has been pressed. Then
         * use an AnimationTimer object to handle rotation. The object can identify whether
         * the key has been pressed and rotate accordingly
         */

    
        Map<KeyCode, Boolean> pressedKeys = new HashMap<>();
        scene.setOnKeyPressed((event) -> {
            pressedKeys.put(event.getCode(), Boolean.TRUE);
            
        });

        scene.setOnKeyReleased((event) -> {
            pressedKeys.put(event.getCode(), Boolean.FALSE);
        });

        // AnimationTimer moves object smoothly based on key press state
        new AnimationTimer() {
            
            /**
             * Animation timer updates game state/window 60 times per second. The
             * user can rotate the ship using the LEFT or RIGHT arrow keys, accelerate
             * the ship by pressing the UP arrow key, or fire a Projectile object by
             * pressing SPACE bar.
             */
            @Override
            public void handle(long now){
            
                if (pressedKeys.getOrDefault(KeyCode.LEFT, false)){
                    triangularShip.turnLeft();
                }

                if (pressedKeys.getOrDefault(KeyCode.RIGHT, false)){
                    triangularShip.turnRight();
                }

                if (pressedKeys.getOrDefault(KeyCode.UP, false)){
                    triangularShip.accelerate();
                }

                if (pressedKeys.getOrDefault(KeyCode.SPACE, false)){
                    Projectile projectile = new Projectile((int) triangularShip.getCharacter().getTranslateX(), 
                                            (int) triangularShip.getCharacter().getTranslateY());
                                                  
                    projectile.getCharacter().setRotate(triangularShip.getCharacter().getRotate());
                    projectileList.add(projectile);
                    
                    projectile.accelerate();
                    projectile.setMovement(projectile.getMovement().normalize().multiply(3));

                    windowPane.getChildren().add(projectile.getCharacter());
                }

                if (pressedKeys.getOrDefault(KeyCode.DOWN, false)){
                    triangularShip.decelerate();
                }

                // move objects
                triangularShip.move();
                asteroidList.forEach(asteroid -> asteroid.move());
                projectileList.forEach(proj -> proj.move());


                // check collisions and udpate score
                for (Asteroid asteroid : asteroidList){
                    for (Projectile projectile : projectileList){
                        if (projectile.collide(asteroid)){
                            projectile.setAlive(false);
                            asteroid.setAlive(false);
                            
                            scoreText.setText("Score : " + score.addAndGet(1000));
                        }
                    }
                }


                // update window
                projectileList.stream()
                                .filter(projectile -> !projectile.isAlive())
                                .forEach(projectile -> windowPane.getChildren().remove(projectile.getCharacter()));
                projectileList.removeAll(projectileList.stream()
                                                        .filter(projectile -> !projectile.isAlive())
                                                        .collect(Collectors.toList()));
                
                asteroidList.stream()
                            .filter(asteroid -> !asteroid.isAlive())
                            .forEach(asteroid -> windowPane.getChildren().remove(asteroid.getCharacter()));
                asteroidList.removeAll(asteroidList.stream()
                                                    .filter(asteroid -> !asteroid.isAlive())
                                                    .collect(Collectors.toList()));


                

                asteroidList.forEach(asteroid -> {
                    if (triangularShip.collide(asteroid)){
                        stop();
                    }
                });

                
                // continuously spawn asteroids
                if (Math.random() < spawnProbability) {
                    Random random = new Random();
                    Asteroid tempAsteroid = new Asteroid(random.nextInt((int) WIDTH/3), random.nextInt((int) HEIGHT));
                    if (!tempAsteroid.collide(triangularShip)){
                        asteroidList.add(tempAsteroid);
                        windowPane.getChildren().add(tempAsteroid.getCharacter());
                    } else {
                        tempAsteroid = null;
                    }
                    
                }

            }
        }.start();

        // create window
        window.setTitle("Asteroids!");
        window.setScene(scene);
        window.show();
    }

}
