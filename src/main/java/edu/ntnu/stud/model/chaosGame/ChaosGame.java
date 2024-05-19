package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.interfaces.ChaosGameObserver;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.validators.ArgumentValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The class ChaosGame represents the chaos game algorithm for generating fractals.
 * It uses a ChaosGameDescription for the rules of the game and a ChaosGameCanvas for drawing.
 *
 * author: Shiza Ahmad
 */

public class ChaosGame {

    private final ChaosGameDescription description;
    private final ChaosGameCanvas canvas;
    private Vector2D currentPosition;
    private final Random random;
    private List<ChaosGameObserver> observers = new ArrayList<>();

    /**
     * Constructs a ChaosGame with a given description and canvas.
     * Initializes the current position at (0,0) by default.
     *
     * @param description The game's rules and transformations.
     * @param canvas The canvas to draw the fractal on.
     */
    public ChaosGame(ChaosGameDescription description, ChaosGameCanvas canvas) {
        ArgumentValidator.validateChaosGameArguments(description, canvas);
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
        ArgumentValidator.validateSteps(steps);
        ArgumentValidator.validateTransformationsList(description.getTransformationsList());
        for (int i = 0; i < steps; i++) {
            int randomIndex = random.nextInt(description.getTransformationsList().size());
            Vector2D newPoint = description.getTransformationsList().get(randomIndex).transform(currentPosition);
            canvas.putPixel(newPoint);
            currentPosition = newPoint;
        }
    }

    public void addObserver(ChaosGameObserver observer) {
        if (observers.contains(observer)) {
            throw new IllegalArgumentException("Observer already added");
        }
        ArgumentValidator.validateObserver(observer);
        observers.add(observer);
    }

    public void notifyObservers(String action) {
        for (ChaosGameObserver observer : observers) {
            observer.update(action);
        }
    }

    public List<ChaosGameObserver> getObservers() {
        return observers;
    }
}
