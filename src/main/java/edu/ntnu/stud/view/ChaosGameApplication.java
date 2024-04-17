package edu.ntnu.stud.view;
import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.Transform2D;

import java.util.Arrays;
import java.util.List;

public class ChaosGameApplication {

  public static void main(String[] args) {
    // Adjust the transformations according to the Transform2D interface implementation
    List<Transform2D> transforms =
        Arrays.asList(
            new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0, 0)),
            new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0.5, 0)),
            new AffineTransform2D(
                new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0.25, Math.sqrt(3) / 4)));

    Vector2D minCoords = new Vector2D(0, 0);
    Vector2D maxCoords = new Vector2D(1, 1);

    // Create the description and canvas.
    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transforms);
    ChaosGameCanvas canvas =
        new ChaosGameCanvas(800, 800, minCoords, maxCoords); // Adjust the size as needed.

    ChaosGame game = new ChaosGame(description, canvas);
    game.runSteps(1000);

    canvas.saveToFile("sierpinski.png");
}
}