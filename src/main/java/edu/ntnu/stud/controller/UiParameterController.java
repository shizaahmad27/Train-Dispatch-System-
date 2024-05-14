package edu.ntnu.stud.controller;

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
  private ChaosGameFileHandler chaosGameFileHandler;
  private ChaosGameDescription description;
  private Stage editorStage = new Stage();


  public UiParameterController(ChaosGameFileHandler chaosGameFileHandler, ChaosGameDescription description) {
    this.chaosGameFileHandler = chaosGameFileHandler;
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
                if (!fileName.isEmpty()) {
                  chaosGameFileHandler.writeToFile(
                          description, "src/main/resources/textFiles/" + fileName + ".txt");
                  feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                }
              });
    } catch (Exception ex) {
      feedbackTextArea.appendText("Affine txt does not include constant C value \n");
    }
  }

  public void changeMinCoords(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(description.getMinCoords().getX0())),
                      new TextField(String.valueOf(description.getMinCoords().getX1())));
      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");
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
                if (!fileName.isEmpty()) {
                  chaosGameFileHandler.writeToFile(
                          description, "src/main/resources/textFiles/" + fileName + ".txt");
                  feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                }
              });
    } catch (Exception ex) {
      feedbackTextArea.appendText("Julia txt does not include min coordinates \n");
    }
  }

  public void changeMaxCoords(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getMaxCoords().getX0())),
              new TextField(String.valueOf(description.getMaxCoords().getX1()))
      );
      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");
      changeParameter(
              "Edit Max Coordinates", textFields,feedbackTextArea, (fields, feedbackArea) -> {

                description.setMaxCoords(
                        new Vector2D(
                                Double.parseDouble(fields.get(0).getText()),
                                Double.parseDouble(fields.get(1).getText())
                        )
                );
                String fileName = fileNameField.getText();
                if (!fileName.isEmpty()) {
                  chaosGameFileHandler.writeToFile(
                          description, "src/main/resources/textFiles/" + fileName + ".txt");
                  feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                }
              });
    } catch (Exception ex) {
      feedbackTextArea.appendText("Julia txt does not include max coordinates \n");
    }
  }

  public void changeVector(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getVector().getX0())),
              new TextField(String.valueOf(description.getVector().getX1()))
      );
      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");
      changeParameter(
              "Edit Vector Values", textFields,feedbackTextArea, (fields, feedbackArea) -> {

                description.updateVector(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()));
                String fileName = fileNameField.getText();
                if (!fileName.isEmpty()) {
                  chaosGameFileHandler.writeToFile(
                          description, "src/main/resources/textFiles/" + fileName + ".txt");
                  feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                }
              });
    }
    catch (Exception ex) {
      feedbackTextArea.appendText("Julia txt does not include vector values \n");
    }
  }
  public void changeMatrix(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getMatrix().get(0).getA00())),
              new TextField(String.valueOf(description.getMatrix().get(0).getA01())),
              new TextField(String.valueOf(description.getMatrix().get(0).getA10())),
              new TextField(String.valueOf(description.getMatrix().get(0).getA11())
              ));
      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");
      changeParameter(
              "Edit Matrix Values", textFields,feedbackTextArea, (fields, feedbackArea) -> {
                description.updateMatrix(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()),
                        Double.parseDouble(fields.get(2).getText()),
                        Double.parseDouble(fields.get(3).getText()));

                String fileName = fileNameField.getText();
                if (!fileName.isEmpty()) {
                  chaosGameFileHandler.writeToFile(
                          description, "src/main/resources/textFiles/" + fileName + ".txt");
                  feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                }
              } );
    }catch (Exception ex) {
      feedbackTextArea.appendText("Julia txt does not include matrix values \n");
    }
  }

}
