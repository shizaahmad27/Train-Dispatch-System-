package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.FileOperationException;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Vector2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.function.BiConsumer;

public class UiParameterController {

  private static final String ENTER_FILE_NAME = "Enter file name";
  private static final String JULIA_ERROR = "Julia txt does not include the required values n\"";
  private static final String AFFINE_ERROR = "Affine txt does not include the required values n\"";
  private static final String FILE_ERROR = "An error occurred while writing to the file";
  private final ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
  private ChaosGameDescription description;
  private final Stage editorStage = new Stage();

  public void setDescription(ChaosGameDescription description) {
    this.description = description;
  }


  public void changeParameter(String title, List<TextField> textFields, TextArea feedbackTextArea, BiConsumer<List<TextField>, TextArea> action){
    editorStage.setTitle(title);
    editorStage.setAlwaysOnTop(true);

    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
    grid.setPadding(new Insets(10, 10, 10, 10));

    for (int i = 0; i < textFields.size(); i++) {
      grid.add(textFields.get(i), i %2, i/2);
    }

    TextField fileNameField = new TextField();
    fileNameField.setPromptText("Enter file name");

    Button submitButton = new Button("Submit Changes");
    submitButton.setOnAction(l -> {
      action.accept(textFields, feedbackTextArea);
      editorStage.close();
    });

    VBox vbox = new VBox(10, grid, fileNameField, submitButton);
    vbox.setAlignment(Pos.CENTER);

    editorStage.setScene(new Scene(vbox));

    editorStage.show();
  }


  private void writeChangesToFile(TextArea feedbackTextArea, String fileName) {
    if (!fileName.isEmpty()) {
      try {
        chaosGameFileHandler.writeToFile(
                description, "src/main/resources/textFiles/" + fileName + ".txt");
        feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
      } catch (FileOperationException e) {
        feedbackTextArea.appendText("An error occurred while writing to the file: " + fileName + ".txt\n");
      }
    }
  }

  public void changeConstantC(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getJuliaConstant().getX0())),
              new TextField(String.valueOf(description.getJuliaConstant().getX1()))
      );
      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");
      changeParameter(
              "Edit Constant C Value", textFields,feedbackTextArea, (fields, feedbackArea) -> {

                description.updateJuliaConstant(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()));
                String fileName = fileNameField.getText();
                writeChangesToFile(feedbackTextArea, fileName);
              });
    } catch (Exception ex) {
      feedbackTextArea.appendText(AFFINE_ERROR);
    }
  }

  public void changeMinCoords(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(description.getMinCoords().getX0())),
                      new TextField(String.valueOf(description.getMinCoords().getX1())));
      TextField fileNameField = new TextField();
      fileNameField.setPromptText(ENTER_FILE_NAME);
      changeParameter(
              "Edit Min Coordinates",
              textFields,
              feedbackTextArea,
              (fields, feedbackArea) -> {
                description.setMinCoords(
                        new Vector2D(
                                Double.parseDouble(fields.get(0).getText()),
                                Double.parseDouble(fields.get(1).getText())));
                String fileName = fileNameField.getText();
                writeChangesToFile(feedbackTextArea, fileName);
              });
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
    }
  }

  public void changeMaxCoords(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getMaxCoords().getX0())),
              new TextField(String.valueOf(description.getMaxCoords().getX1()))
      );
      TextField fileNameField = new TextField();
      fileNameField.setPromptText(ENTER_FILE_NAME);
      changeParameter(
              "Edit Max Coordinates", textFields,feedbackTextArea, (fields, feedbackArea) -> {

                description.setMaxCoords(
                        new Vector2D(
                                Double.parseDouble(fields.get(0).getText()),
                                Double.parseDouble(fields.get(1).getText())
                        )
                );
                String fileName = fileNameField.getText();
                writeChangesToFile(feedbackTextArea, fileName);

              });
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
    }
  }

  public void changeVector(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getVector().getX0())),
              new TextField(String.valueOf(description.getVector().getX1()))
      );
      TextField fileNameField = new TextField();
      fileNameField.setPromptText(ENTER_FILE_NAME);
      changeParameter(
              "Edit Vector Values", textFields,feedbackTextArea, (fields, feedbackArea) -> {

                description.updateVector(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()));
                String fileName = fileNameField.getText();
                writeChangesToFile(feedbackTextArea, fileName);
              });
    }
    catch (Exception ex) {
      feedbackTextArea.appendText(JULIA_ERROR);
    }
  }

  public void changeMatrix(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getMatrix().getFirst().getA00())),
              new TextField(String.valueOf(description.getMatrix().getFirst().getA01())),
              new TextField(String.valueOf(description.getMatrix().getFirst().getA10())),
              new TextField(String.valueOf(description.getMatrix().getFirst().getA11())
              ));
      TextField fileNameField = new TextField();
      fileNameField.setPromptText(ENTER_FILE_NAME);
      changeParameter(
              "Edit Matrix Values", textFields,feedbackTextArea, (fields, feedbackArea) -> {
                description.updateMatrix(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()),
                        Double.parseDouble(fields.get(2).getText()),
                        Double.parseDouble(fields.get(3).getText()));

                String fileName = fileNameField.getText();
                writeChangesToFile(feedbackTextArea, fileName);
              } );
    }catch (Exception ex) {
      System.out.println("Exception message: " + ex.getMessage());
      feedbackTextArea.appendText(JULIA_ERROR);
    }
  }

}
