package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.math.Vector2D;

import java.util.Random;

/**
 * The class ChaosGame represents the chaos game algorithm for generating fractals.
 * It uses a ChaosGameDescription for the rules of the game and a ChaosGameCanvas for drawing.
 */
public class ChaosGame {

    private final ChaosGameDescription description;
    private final ChaosGameCanvas canvas;
    private Vector2D currentPosition;
    private final Random random;


    /**
     * Constructs a ChaosGame with a given description and canvas.
     * Initializes the current position at (0,0) by default.
     *
     * @param description The game's rules and transformations.
     * @param canvas The canvas to draw the fractal on.
     */
    public ChaosGame(ChaosGameDescription description, ChaosGameCanvas canvas) throws IllegalArgumentException {
        if (description == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
        this.description = description;
        this.canvas = canvas;
        this.currentPosition = new Vector2D(0, 0);
        this.random = new Random();
    }

    /**
     * Runs a specified number of steps of the chaos game.
     * At each step, it randomly selects a transformation, applies it to the current position,
     * and draws a pixel at the resulting position on the canvas.
     *
     * @param steps The number of steps to run.
     */
    public void runSteps(int steps) {
            for (int i = 0; i < steps; i++) {
               // System.out.println("Number of transformations: " + description.getTransforms().size());
                int randomIndex = random.nextInt(description.getTransforms().size());
                Vector2D newPoint = description.getTransforms().get(randomIndex).transform(currentPosition);
                canvas.putPixel(newPoint, 1);
                currentPosition = newPoint;
            }
    }

    /**
     * Returns the ChaosGameDescription associated with this ChaosGame instance.
     *
     * @return The current game's description.
     */
    public ChaosGameDescription getDescription() {
        return this.description;
    }

}
