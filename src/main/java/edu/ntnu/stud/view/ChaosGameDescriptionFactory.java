package edu.ntnu.stud.view;

import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;

import java.util.ArrayList;
import java.util.List;

/**
 * A factory for creating ChaosGameDescription objects.
 * The class can create a few predefined fractals.
 *
 * author: Shiza Ahmad
 */

public class ChaosGameDescriptionFactory {

    /**
     * Switch method for choosing the fractal to be generated.
     */

    public static ChaosGameDescription createFractal(String fractalType) {
        ChaosGameDescription description;
        switch (fractalType) {
            case "JULIA" -> description = createJulia();
            case "BARNSLEY" -> description = createBarnsleyFern();
            case "SIERPINSKI"-> description = createSierpinskiTriangle();
            case "RESET CANVAS" -> description = resetCanvas();
            default -> throw new IllegalArgumentException("Invalid fractal type: " + fractalType);
        }
        return description;
    }

    /**
         * Create a new ChaosGameDescription object for the Sierpinski triangle fractal.
         * @return a new ChaosGameDescription object for the Sierpinski triangle fractal.
         */
        public static ChaosGameDescription createSierpinskiTriangle() {
            Vector2D minCoords = new Vector2D(0, 0);
            Vector2D maxCoords = new Vector2D(1, 1);
            List<Transform2D> transformations = new ArrayList<>();
            transformations.add(new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0, 0)));
            transformations.add(new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0.5, 0)));
            transformations.add(new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0.25, Math.sqrt(3) / 4)));
            return new ChaosGameDescription(minCoords, maxCoords, transformations);
        }

        /**
         * Create a new ChaosGameDescription object for the Barnsley fern fractal.
         * @return a new ChaosGameDescription object for the Barnsley fern fractal.
         */

        private static ChaosGameDescription createBarnsleyFern(){
            Vector2D minCoords = new Vector2D(-2.65, 0);
            Vector2D maxCoords = new Vector2D(2.65, 9.9983);
            List<Transform2D> transformations = new ArrayList<>();

          /*TODO: er det greit å lage sånne nøstede linjer? eller burde man skrive det i flere linjer*/
            transformations.add(new AffineTransform2D(new Matrix2x2(0, 0, 0, 0.16), new Vector2D(0, 0)));
            transformations.add(new AffineTransform2D(new Matrix2x2(0.85, 0.04, -0.04, 0.85), new Vector2D(0, 1.6)));
            transformations.add(new AffineTransform2D(new Matrix2x2(0.2, -0.26, 0.23, 0.22), new Vector2D(0, 1.6)));
            transformations.add(new AffineTransform2D(new Matrix2x2(-0.15, 0.28, 0.26, 0.24), new Vector2D(0, 0.44)));
            return new ChaosGameDescription(minCoords, maxCoords, transformations);
        }


    /**
     * Method that generates a julia fractal from a given point.
     * @return a new ChaosGameDescription object for the Julia fractal.
     */
        private static ChaosGameDescription createJulia(){
            Vector2D minCoords = new Vector2D(-1.6, -1);
            Vector2D maxCoords = new Vector2D(1.6, 1);
            List<Transform2D> transformations = new ArrayList<>();
            Complex point = new Complex(-0.74543, 0.11301);
            transformations.add(new JuliaTransform(point, 1));
            transformations.add(new JuliaTransform(point, -1));
            return new ChaosGameDescription(minCoords, maxCoords, transformations);
        }


        /**
         * Method that resets the canvas.
         * @return a new ChaosGameDescription object for the reset canvas.
         */

        private static ChaosGameDescription resetCanvas(){
            Vector2D minCoords = new Vector2D(0, 0);
            Vector2D maxCoords = new Vector2D(1, 1);
            List<Transform2D> transformations = new ArrayList<>();
            transformations.add(new AffineTransform2D(new Matrix2x2(1, 0, 0, 1), new Vector2D(0, 0)));
            return new ChaosGameDescription(minCoords, maxCoords, transformations);
            }
}
