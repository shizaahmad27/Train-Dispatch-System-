package edu.ntnu.stud.model.chaosGame;
import java.io.FileNotFoundException;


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

    public static ChaosGameDescription createFractal(String fractalType) {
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
        public static ChaosGameDescription createSierpinskiTriangle() {
            try {
                return fileHandler.readFromFile("src/main/resources/textFiles/sierpinski.txt");
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }

        /**
         * Create a new ChaosGameDescription object for the Barnsley fern fractal.
         * @return a new ChaosGameDescription object for the Barnsley fern fractal.
         */

        private static ChaosGameDescription createBarnsleyFern(){
            try {
                return fileHandler.readFromFile("src/main/resources/textFiles/barnsley.txt");
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }


    /**
     * Method that generates a julia fractal from a given point.
     * @return a new ChaosGameDescription object for the Julia fractal.
     */
        private static ChaosGameDescription createJulia(){
            try {
                return fileHandler.readFromFile("src/main/resources/textFiles/julia.txt");
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }

}
