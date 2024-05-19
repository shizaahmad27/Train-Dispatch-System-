package edu.ntnu.stud;

import edu.ntnu.stud.config.AppInitializer;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            AppInitializer appInitializer = new AppInitializer();
            appInitializer.initialize(primaryStage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
