package edu.ntnu.stud.model.chaosGame;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.validators.ArgumentValidator;

/**
 * A factory for creating ChaosGameDescription objects.
 * The class can create a few predefined fractals.
 * @author: Shiza Ahmad
 */

public class ChaosGameDescriptionFactory {

    public static ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();

    /**
     * Switch method for choosing the fractal to be generated.
     */
    public static ChaosGameDescription createFractal(String fractalType) throws FileNotFoundException{
        ArgumentValidator.createFractalFractalTypeValidator(fractalType);

        ChaosGameDescription description;
        switch (fractalType) {
            case "Julia set 1" -> description = createJulia();
            case "Julia set 2" -> description = createJuliaTwo();
            case "Julia set 3" -> description = createJuliaThree();
            case "Barnsley leaf" -> description = createBarnsleyFern();
            case "Sierpinski triangle" -> description = createSierpinskiTriangle();
            case "Mandelbrot" -> description = createMandelbrot();
            default -> throw new FileNotFoundException("Invalid fractal type: " + fractalType);
        }
        return description;
    }
    public static ChaosGameDescription createMandelbrot() {
        Vector2D minCoords = new Vector2D(-2, -2);
        Vector2D maxCoords = new Vector2D(2, 2);
        List<Transform2D> transforms = new ArrayList<>();
        ArgumentValidator.validateTransforms(transforms);
        return new ChaosGameDescription(minCoords, maxCoords, transforms);
    }

    /**
     * Create a new ChaosGameDescription object for the Sierpinski triangle fractal.
     * @return a new ChaosGameDescription object for the Sierpinski triangle fractal.
     */
    private static ChaosGameDescription createSierpinskiTriangle() throws FileNotFoundException {
        return readFractalFile("src/main/resources/textFiles/sierpinski.txt");
    }

    /**
     * Create a new ChaosGameDescription object for the Barnsley fern fractal.
     * @return a new ChaosGameDescription object for the Barnsley fern fractal.
     */
    private static ChaosGameDescription createBarnsleyFern() throws FileNotFoundException {
        return readFractalFile("src/main/resources/textFiles/barnsley.txt");
    }

    /**
     * Method that generates a julia fractal from a given point.
     * @return a new ChaosGameDescription object for the Julia fractal.
     */
    private static ChaosGameDescription createJulia() throws FileNotFoundException {
        return readFractalFile("src/main/resources/textFiles/julia_one.txt");
    }

    /**
     * Method that generates a julia fractal from a given point.
     * @return a new ChaosGameDescription object for the Julia fractal.
     */
    private static ChaosGameDescription createJuliaTwo() throws FileNotFoundException {
        return readFractalFile("src/main/resources/textFiles/julia_two.txt");
    }

    /**
     * Method that generates a julia fractal from a given point.
     * @return a new ChaosGameDescription object for the Julia fractal.
     */
    private static ChaosGameDescription createJuliaThree() throws FileNotFoundException {
        return readFractalFile("src/main/resources/textFiles/julia_three.txt");
    }

    /**
     * Reads a fractal file and returns the ChaosGameDescription.
     * @param filePath the path to the fractal file.
     * @return a new ChaosGameDescription object.
     * @throws FileNotFoundException if the file is not found.
     */
    private static ChaosGameDescription readFractalFile(String filePath) throws FileNotFoundException{
        File file = new File(filePath);
        ArgumentValidator.readFractalFileValidator(filePath, file);
      try {
        return fileHandler.readFromFile(filePath);
      } catch (FileOperationException e) {
          throw new RuntimeException("An unexpected error occurred while reading the file: " + filePath, e);
      }
    }
}
