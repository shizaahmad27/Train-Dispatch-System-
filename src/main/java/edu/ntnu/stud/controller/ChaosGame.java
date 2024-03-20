package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.Transform2D;
import edu.ntnu.stud.model.Vector2D;

import java.util.Arrays;
import java.util.List;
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
        List<Transform2D> transforms = description.getTransforms();
        for (int i = 0; i < steps; i++) {
            int index = random.nextInt(transforms.size()); // Randomly choose a transformation.
            Transform2D transformation = (Transform2D) transforms.get(index);
            currentPosition = transformation.transform(currentPosition); // Apply the transformation.
            canvas.putPixel(currentPosition, 1); // Draw the pixel (assuming color 1 represents a pixel).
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
