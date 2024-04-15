package edu.ntnu.stud.view;

import edu.ntnu.stud.model.ChaosGame;
import edu.ntnu.stud.model.ChaosGameCanvas;
import edu.ntnu.stud.model.ChaosGameDescription;
import edu.ntnu.stud.model.ChaosGameFileHandler;


import java.io.FileNotFoundException;
import java.util.Scanner;

public class ChaosGameCLI {
    public static void main(String[] args) {
        ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
        Scanner scanner = new Scanner(System.in);
        ChaosGameDescription description = null;
        ChaosGame game;
        ChaosGameCanvas canvas = null;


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
                        String filepaths = "src/main/java/edu/ntnu/stud/resources/";
                        description = fileHandler.readFromFile(filepaths + filePath);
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
                        canvas = new ChaosGameCanvas(60, 20, description.getMinCoords(), description.getMaxCoords());
                        game = new ChaosGame(description, canvas);
                        game.runSteps(iterations);
                        System.out.println("Iterations completed successfully.");
                    } else {
                        System.out.println("No description available to run iterations.");
                    }
                    break;
                case 4:
                    if (description != null) {
                        if (canvas != null) {
                            canvas.printAsciiFractal();
                        }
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