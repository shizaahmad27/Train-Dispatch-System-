package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.ActionController;
import edu.ntnu.stud.controller.ParameterController;
import edu.ntnu.stud.view.display.ChaosGameDisplay;
import edu.ntnu.stud.view.panels.ParameterElements;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            TextArea feedbackTextArea = new TextArea();
            ParameterElements parameterElements = new ParameterElements(feedbackTextArea);
            ParameterController parameterController = new ParameterController(parameterElements);
            ActionController actionController = new ActionController(parameterController);
            ChaosGameDisplay display = new ChaosGameDisplay(actionController, parameterController);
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
        launch(args);
    }
}
