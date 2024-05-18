package edu.ntnu.stud.controller.fractalActionController;

import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

public class UIHandler {


  public void updateUI(TextArea feedbackTextArea, Button... controls) {
    setControlVisibility(controls);
    feedbackTextArea.appendText("File loaded successfully.\n");
  }

  public void setControlVisibility(Button... buttons) {
    for (Button button : buttons) {
      button.setVisible(true);
    }
  }
}
