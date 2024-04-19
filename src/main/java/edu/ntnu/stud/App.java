package edu.ntnu.stud;

import edu.ntnu.stud.view.Main;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaryStage) throws Exception {
        Main mainView = new Main();
        primaryStage.setScene(new Scene(mainView.asParent(), 800, 600));
        primaryStage.setTitle("Chaos Game Fractals");
        primaryStage.show();

    }
}

