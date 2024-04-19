package edu.ntnu.stud.view;

import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;

import java.util.Arrays;

/**
 * A factory for creating ChaosGameDescription objects.
 * The class can create a few predefined fractals.
 *
 * author: Shiza Ahmad
 */

public class ChaosGameDescriptionFactory {

        /**
         * Create a new ChaosGameDescription object for the Sierpinski triangle fractal.
         * @return a new ChaosGameDescription object for the Sierpinski triangle fractal.
         */
        public static ChaosGameDescription createSierpinskiTriangle() {
            return new ChaosGameDescription(
                    new Vector2D(0, 0),
                    new Vector2D(1, 1),
                    Arrays.asList(
                            new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0, 0)),
                            new AffineTransform2D(new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0.5, 0)),
                            new AffineTransform2D(
                                    new Matrix2x2(0.5, 0, 0, 0.5), new Vector2D(0.25, Math.sqrt(3) / 4))
                    )
            );
        }

        /**
         * Create a new ChaosGameDescription object for the Barnsley fern fractal.
         * @return a new ChaosGameDescription object for the Barnsley fern fractal.
         */
        public static ChaosGameDescription createBarnsleyFern() {
            return new ChaosGameDescription(
                    new Vector2D(-2.1820, 0),
                    new Vector2D(2.6558, 9.9983),
                    Arrays.asList(
                            new AffineTransform2D(new Matrix2x2(0, 0, 0, 0.16), new Vector2D(0, 0)),
                            new AffineTransform2D(new Matrix2x2(0.85, 0.04, -0.04, 0.85), new Vector2D(0, 1.6)),
                            new AffineTransform2D(new Matrix2x2(0.2, -0.26, 0.23, 0.22), new Vector2D(0, 1.6)),
                            new AffineTransform2D(new Matrix2x2(-0.15, 0.28, 0.26, 0.24), new Vector2D(0, 0.44))
                    )
            );
        }

        public static ChaosGameDescription createKochSnowflake() {
            return new ChaosGameDescription(
                    new Vector2D(0, 0),
                    new Vector2D(1, Math.sqrt(3) / 3),
                    Arrays.asList(
                            new AffineTransform2D(new Matrix2x2(1.0 / 3.0, 0, 0, 1.0 / 3.0), new Vector2D(0, 0)),
                            new AffineTransform2D(new Matrix2x2(1.0 / 6.0, -Math.sqrt(3) / 6.0, Math.sqrt(3) / 6.0, 1.0 / 6.0), new Vector2D(0.5, 0)),
                            new AffineTransform2D(new Matrix2x2(1.0 / 6.0, Math.sqrt(3) / 6.0, -Math.sqrt(3) / 6.0, 1.0 / 6.0), new Vector2D(0.25, Math.sqrt(3) / 6.0)),
                            new AffineTransform2D(new Matrix2x2(1.0 / 3.0, 0, 0, 1.0 / 3.0), new Vector2D(0.5, 0))
                    )
            );
        }


}
