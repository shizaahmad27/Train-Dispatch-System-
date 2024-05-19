package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.exception.InvalidFormatException;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;
import edu.ntnu.stud.model.interfaces.Transform2D;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ChaosGameFractalFactory {
  private static final String TEXT_FILES_DIR = "src/main/resources/textFiles/";

  public ChaosGameDescription createEmptyAffineDescription(int numTransformations) {
    Vector2D minCoords = new Vector2D(0.0, 0.0);
    Vector2D maxCoords = new Vector2D(1.0, 1.0);
    List<Transform2D> transformationList = IntStream.range(0, numTransformations)
            .mapToObj(i -> new AffineTransform2D(new Matrix2x2(0.0, 0.0, 0.0, 0.0), new Vector2D(0.0, 0.0)))
            .collect(Collectors.toList());
    return new ChaosGameDescription(minCoords, maxCoords, transformationList);
  }


  public ChaosGameDescription createEmptyJuliaDescription() {
    Vector2D minCoords = new Vector2D(0.0, 0.0);
    Vector2D maxCoords = new Vector2D(1.0, 1.0);
    List<Transform2D> transforms = new ArrayList<>();
    transforms.add(new JuliaTransform(new Complex(0.0, 0.0), 1));
    return new ChaosGameDescription(minCoords, maxCoords, transforms);
  }

  public void handleFractalComboBoxAction(ComboBox<String> createEmptyFractalCombo, HBox nameNumField, TextField numTransformationsField) {
    String selectedType = createEmptyFractalCombo.getValue();
    if ("Affine".equals(selectedType)) {
      numTransformationsField.setVisible(true);
      if (!nameNumField.getChildren().contains(numTransformationsField)) {
        nameNumField.getChildren().add(numTransformationsField);
      }
    } else {
      numTransformationsField.setVisible(false);
      nameNumField.getChildren().remove(numTransformationsField);
    }
  }

  public ChaosGameDescription createDescription(String selectedFractalType, TextField numTransformationsField) throws InvalidFormatException {
    if ("Affine".equalsIgnoreCase(selectedFractalType)) {
      try {
        int numTransformations = Integer.parseInt(numTransformationsField.getText());
        return createEmptyAffineDescription(numTransformations);
      } catch (NumberFormatException e) {
        throw new InvalidFormatException("Number of transformations must be a valid integer.");
      }
    } else if ("Julia".equalsIgnoreCase(selectedFractalType)) {
      return createEmptyJuliaDescription();
    } else {
      throw new InvalidFormatException("Invalid fractal type selected.");
    }
  }


  public File populateFileComboBox(ComboBox<String> fileComboBox) {
    List<String> files = listFilesInDirectory(TEXT_FILES_DIR, name -> name.endsWith(".txt"));
    files.forEach(fileComboBox.getItems()::add);
    return new File(TEXT_FILES_DIR);
  }

  public List<String> listFilesInDirectory(String directory, Predicate<String> filter) {
    File folder = new File(directory);
    return Arrays.stream(Optional.ofNullable(folder.listFiles()).orElse(new File[0]))
            .filter(File::isFile)
            .map(File::getName)
            .filter(filter)
            .collect(Collectors.toList());
  }
}