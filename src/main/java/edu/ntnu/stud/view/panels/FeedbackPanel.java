package edu.ntnu.stud.view.panels;

import javafx.geometry.Insets;
import javafx.scene.control.TextArea;

public class FeedbackPanel {
  private static TextArea feedbackTextArea;

  public FeedbackPanel() {
    feedbackTextArea = createFeedbackTextArea();
  }

  public TextArea getFeedbackTextArea() {
    return feedbackTextArea;
  }

  public static TextArea createFeedbackTextArea() {
    TextArea feedbackTextArea = new TextArea();
    feedbackTextArea.setPrefSize(200, 150);
    feedbackTextArea.setEditable(false);
    feedbackTextArea.setStyle("-fx-background-color: #f0f0f0;");
    feedbackTextArea.setPadding(new Insets(10, 10, 10, 10));
    feedbackTextArea.setWrapText(true);

    return feedbackTextArea;
  }

}