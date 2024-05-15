package edu.ntnu.stud.model.chaosGame;
import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * A factory for creating ChaosGameDescription objects.
 * The class can create a few predefined fractals.
 * author: Shiza Ahmad
 */

public class ChaosGameDescriptionFactory {

    private static final ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();

    /**
     * Switch method for choosing the fractal to be generated.
     */

    public static ChaosGameDescription createFractal(String fractalType) throws FileNotFoundException {
        ChaosGameDescription description;
        switch (fractalType) {
            case "JULIA" -> description = createJulia();
            case "BARNSLEY" -> description = createBarnsleyFern();
            case "SIERPINSKI"-> description = createSierpinskiTriangle();
            default -> throw new IllegalArgumentException("Invalid fractal type: " + fractalType);
        }
        return description;
    }

    /**
         * Create a new ChaosGameDescription object for the Sierpinski triangle fractal.
         * @return a new ChaosGameDescription object for the Sierpinski triangle fractal.
         */
    public static ChaosGameDescription createSierpinskiTriangle() throws FileNotFoundException {
        return fileHandler.readFromFile("src/main/resources/textFiles/sierpinski.txt");
    }

    /**
         * Create a new ChaosGameDescription object for the Barnsley fern fractal.
         * @return a new ChaosGameDescription object for the Barnsley fern fractal.
         */

        private static ChaosGameDescription createBarnsleyFern() throws FileNotFoundException{
            return fileHandler.readFromFile("src/main/resources/textFiles/barnsley.txt");
        }


    /**
     * Method that generates a julia fractal from a given point.
     * @return a new ChaosGameDescription object for the Julia fractal.
     */
        private static ChaosGameDescription createJulia() throws FileNotFoundException{
            return fileHandler.readFromFile("src/main/resources/textFiles/julia.txt");

        }

}
