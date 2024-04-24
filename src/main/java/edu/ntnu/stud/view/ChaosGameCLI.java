package edu.ntnu.stud.view;

import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Vector2D;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * A command line interface for the Chaos Game application.
 * Class to be deleted in the final version. Only used for testing purposes.
 */
public class ChaosGameCLI {
    private static final String FILE_NOT_FOUND = "File not found.";
    private static final String NO_DESCRIPTION = "No description available to write.";
    private static final String SUCCESSFUL_ITERATIONS = "Iterations completed successfully.";
    private static final String ENTER_FILE_PATH = "Enter file path: ";
    private static final String ENTER_ITERATIONS = "Enter the number of iterations: ";
    private static final String FILE_PATH_PREFIX = "src/main/resources/textFiles/";

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
        ChaosGameDescription description = null;
        ChaosGameCanvas canvas = null;

        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    description = readDescriptionFromFile(fileHandler);
                    break;
                case 2:
                    writeDescriptionToFile(description, fileHandler);
                    break;
                case 3:
                    canvas = runIterations(description);
                    break;
                case 4:
                    printAsciiFractal(description, canvas);
                    break;
                case 5:
                   // description = ChaosGameDescriptionFactory.createBarnsleyFern();
                    canvas = new ChaosGameCanvas(40, 100, description.getMinCoords(), description.getMaxCoords());
                    ChaosGame game = new ChaosGame(description, canvas);
                    game.runSteps(1000000);
                    canvas.printAsciiFractal();
                    break;
                case 6:
                 //   description = ChaosGameDescriptionFactory.createBarnsleyFern();
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("-----------------------------");
        System.out.println("Chaos Game Application");
        System.out.println("-----------------------------\n");
        System.out.println("1. Read description from file");
        System.out.println("2. Write description to file");
        System.out.println("3. Run iterations");
        System.out.println("4. Print ASCII fractal");
        System.out.println("5. Print predefined sierpinski triangle fractal");
        System.out.println("6. Print predefined barnsley fern fractal");
        System.out.println("7. Exit");
        System.out.println("\n-----------------------------\n");
        System.out.print("Enter your choice: ");
    }

    private static ChaosGameDescription readDescriptionFromFile(ChaosGameFileHandler fileHandler) {
        System.out.print(ENTER_FILE_PATH);
        String filePath = scanner.next();
        try {
            return fileHandler.readFromFile(FILE_PATH_PREFIX + filePath);
        } catch (FileNotFoundException e) {
            System.out.println(FILE_NOT_FOUND);
            return null;
        }
    }

    private static void writeDescriptionToFile(ChaosGameDescription description, ChaosGameFileHandler fileHandler) {
        if (description != null) {
            String newFileName = printWriteToFileMenu();
            if (switchForWriteToFile(description)) return;
            fileHandler.writeToFile(description, FILE_PATH_PREFIX + newFileName + ".txt");
        } else {
            System.out.println(NO_DESCRIPTION);
        }
    }

    private static boolean switchForWriteToFile(ChaosGameDescription description) {
        int changeChoice = scanner.nextInt();
        switch (changeChoice) {
            case 1:
                changeMinimumCoords(description);
                break;
            case 2:
                changeMaximumCoords(description);
                break;
            case 3:
                changeC(description);
                break;
            case 4:
                changeMatrix(description);
                break;
            case 5:
                changeVector(description);
                break;
            default:
                System.out.println("Invalid choice. Please enter a number between 1 and 2.");
                return true;
        }
        return false;
    }

    private static void changeVector(ChaosGameDescription description) {
        System.out.print("Enter new vector values (x,y): ");
        double x = scanner.nextDouble();
        double y = scanner.nextDouble();
        description.updateVector(x, y);
    }

    private static void changeMatrix(ChaosGameDescription description) {
        System.out.print("Enter new matrix values (a,b,c,d): ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        double d = scanner.nextDouble();
        description.updateMatrix(a, b, c, d);
    }

    private static void changeC(ChaosGameDescription description) {
        System.out.print("Enter new real part of c: ");
        double realPart = scanner.nextDouble();
        System.out.print("Enter new imaginary part of c: ");
        double imaginaryPart = scanner.nextDouble();
        description.updateJuliaConstant(realPart, imaginaryPart);
    }

    private static void changeMaximumCoords(ChaosGameDescription description) {
        System.out.print("Enter new maximum X coordinate: ");
        double maxX = scanner.nextDouble();
        System.out.print("Enter new maximum Y coordinate: ");
        double maxY = scanner.nextDouble();
        description.setMaxCoords(new Vector2D(maxX, maxY));
    }

    private static void changeMinimumCoords(ChaosGameDescription description) {
        System.out.print("Enter new minimum X coordinate: ");
        double minX = scanner.nextDouble();
        System.out.print("Enter new minimum Y coordinate: ");
        double minY = scanner.nextDouble();
        description.setMinCoords(new Vector2D(minX, minY));
    }

    private static String printWriteToFileMenu() {
        System.out.print("Enter new file name: ");
        String newFileName = scanner.next();

        System.out.println("-----------------------------");
        System.out.println("1. Change minimum coordinates");
        System.out.println("2. Change maximum coordinates");
        System.out.println("3. Change the constant c in the Julia set");
        System.out.println("4. Change the matrix in the Affine set");
        System.out.println("5. Change the vector in the Affine set");
        System.out.println("-----------------------------\n");
        System.out.print("Choose an option: ");
        return newFileName;
    }

    private static ChaosGameCanvas runIterations(ChaosGameDescription description) {
        if (description != null) {
            System.out.print(ENTER_ITERATIONS);
            int iterations = scanner.nextInt();
            ChaosGameCanvas canvas = new ChaosGameCanvas(60, 20, description.getMinCoords(), description.getMaxCoords());
            ChaosGame game = new ChaosGame(description, canvas);
            game.runSteps(iterations);
            System.out.println(SUCCESSFUL_ITERATIONS);
            return canvas;
        } else {
            System.out.println("No description available to run iterations.");
            return null;
        }
    }

    private static void printAsciiFractal(ChaosGameDescription description, ChaosGameCanvas canvas) {
        if (description != null && canvas != null) {
            canvas.printAsciiFractal();
        } else {
            System.out.println("No description available to print ASCII fractal.");
        }
    }
}
