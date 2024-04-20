package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;

public class FractalController {

    public void drawFractal(ChaosGameDescription description, ChaosGameCanvas canvas) {
        if (description != null && canvas != null) {
            ChaosGame game = new ChaosGame(description, canvas);
            game.runSteps(1000); // You can adjust the number of steps as needed
            canvas.printAsciiFractal();
        } else {
            System.out.println("No description or canvas available to draw fractal.");
        }
    }
}