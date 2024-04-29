package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.DisplayController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            DisplayController displayController = new DisplayController();
            ChaosGameDisplay display = new ChaosGameDisplay(displayController);
            Scene scene = new Scene(display.getLayout(), 1200, 800);

            primaryStage.setTitle("Chaos Game");
            primaryStage.setScene(scene);
            primaryStage.setFullScreen(true);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args); // This line launches the JavaFX runtime
    }
}
