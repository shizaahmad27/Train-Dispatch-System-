package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.ChaosGame;
import edu.ntnu.stud.controller.ChaosGameCanvas;
import edu.ntnu.stud.controller.ChaosGameDescription;
import edu.ntnu.stud.model.ChaosGameFileHandler;


import java.io.FileNotFoundException;
import java.util.Scanner;

public class ChaosGameCLI {
    public static void main(String[] args) {
        ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
        ChaosGameDescription description = null;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Read description from file");
            System.out.println("2. Write description to file");
            System.out.println("3. Run iterations");
            System.out.println("4. Print ASCII fractal");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter file path: ");
                    String filePath = scanner.next();
                    try {
                        description = fileHandler.readFromFile(filePath);
                        System.out.println("Description read from file successfully.");
                    } catch (FileNotFoundException e) {
                        System.out.println("File not found.");
                    }
                    break;
                case 2:
                    if (description != null) {
                        System.out.print("Enter file path: ");
                        filePath = scanner.next();
                        fileHandler.writeToFile(description, filePath);
                        System.out.println("Description written to file successfully.");
                    } else {
                        System.out.println("No description available to write.");
                    }
                    break;
                case 3:
                    if (description != null) {
                        System.out.print("Enter the number of iterations: ");
                        int iterations = scanner.nextInt();
                        ChaosGameCanvas canvas = new ChaosGameCanvas(500, 500, description.getMinCoords(), description.getMaxCoords());
                        ChaosGame game = new ChaosGame(description, canvas);
                        game.runSteps(iterations);
                        System.out.println("Iterations completed successfully.");
                    } else {
                        System.out.println("No description available to run iterations.");
                    }
                    break;
                case 4:
                    if (description != null) {
                        ChaosGameCanvas canvas = new ChaosGameCanvas(500, 500, description.getMinCoords(), description.getMaxCoords());
                        canvas.printAsciiFractal();
                    } else {
                        System.out.println("No description available to print ASCII fractal.");
                    }
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}