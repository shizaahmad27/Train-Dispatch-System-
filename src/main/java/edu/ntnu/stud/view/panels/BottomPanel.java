package edu.ntnu.stud.view.panels;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class BottomPanel {
  private static Button clearCanvasButton;
  private static Button exitButton;


  public  Button getClearCanvasButton() {
    return clearCanvasButton;
  }

  public  Button getExitButton() {
    return exitButton;
  }

  public BottomPanel() {
    this.clearCanvasButton = createButton("Clear canvas");
    this.exitButton = createButton("Exit application");
  }

  public static Button createButton(String text) {
    Button button = new Button(text);
    button.setPrefWidth(220);
    return button;
  }


  public static HBox createBottomHBox() {
    clearCanvasButton = createButton("Clear canvas");
    exitButton = createButton("Exit application");
    exitButton.setStyle(
            "-fx-background-color: rgba(56, 20, 20, 0.9); -fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    exitButton.setPrefWidth(220);

    HBox bottomHBox = new HBox(160);
    bottomHBox.getChildren().addAll(clearCanvasButton, exitButton);

    return bottomHBox;
  }

}