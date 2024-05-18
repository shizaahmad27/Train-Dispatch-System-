package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;
import edu.ntnu.stud.model.interfaces.Transform2D;
import javafx.scene.control.TextArea;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ChaosGameFileHandler {
  private static final String FILE_NOT_FOUND = "File not found: ";
  private static final String FILE_DOES_NOT_EXIST = "File does not exist: ";

  public ChaosGameDescription readFromFile(String path) throws FileNotFoundException {
    FileExceptionValidator.validateFilePath(path);
    try (Scanner scanner = new Scanner(new File(path))) {
      scanner.useDelimiter(",|\\s+");
      String transformType = identifyTransformation(scanner);
      Vector2D minCoords = readMinMaxCoords(scanner);
      Vector2D maxCoords = readMinMaxCoords(scanner);
      List<Transform2D> transforms = new ArrayList<>();
      scanner.useDelimiter("\\R");
      scanner.tokens()
              .map(String::trim)
              .filter(line -> !line.startsWith("#") && !line.isEmpty())
              .forEach(line -> {
                String[] parts = line.split("#")[0].split(",");
                if (transformType.equals("Affine2D")) {
                  addAffineTransformation(parts, transforms);
                }
                if (transformType.equals("Julia2D")) {
                  addJuliaTransformation(parts, transforms);
                }
              });
      ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transforms);
      description.setFilePath(path);
      return description;
    } catch (FileNotFoundException e) {
      FileExceptionValidator.logException(e, "File not found: " + path);
      throw e;
    } catch (Exception e) {  // Catching any other exceptions
      FileExceptionValidator.logException(e, "An unexpected error occurred: " + path);
      throw new RuntimeException("An unexpected error occurred while reading the file: " + path, e);
    }
  }

  public void writeToFile(ChaosGameDescription description, String path) throws FileOperationException {
    FileExceptionValidator.validateFilePath(path);
    FileExceptionValidator.validateDescription(description);
    File file = new File(path);
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
      FileExceptionValidator.ensureFileExistValidator(path, file);
      Set<String> transformTypes = extractTransformTypes(description);
      transformTypes.forEach(
              type -> {
                try {
                  writer.write(type + "\n");
                } catch (IOException e) {
                  FileExceptionValidator.logException(e, "An error occurred while writing to the file: " + path);
                }
              });
      writeCoordinates(writer, description);
      writeTransformations(writer, description);
      writer.flush();
    } catch (IOException e) {
      FileExceptionValidator.throwException(e, "An error occurred while writing to the file: ", path);
    } catch (Exception e) {  // Catching any other exceptions
      FileExceptionValidator.logException(e, "An unexpected error occurred: " + path);
      throw new RuntimeException("An unexpected error occurred while writing to the file: " + path, e);
    }
  }

  private Set<String> extractTransformTypes(ChaosGameDescription description) {
    return description.getTransforms().stream()
            .map(transform -> {
              if (transform instanceof AffineTransform2D) {
                return "Affine2D";
              } else if (transform instanceof JuliaTransform) {
                return "Julia2D";
              }
              return null;
            })
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
  }

  private void writeCoordinates(BufferedWriter writer, ChaosGameDescription description) throws IOException {
    writer.write(description.getMinCoords().getX0() + "," + description.getMinCoords().getX1() + "\n");
    writer.write(description.getMaxCoords().getX0() + "," + description.getMaxCoords().getX1() + "\n");
  }

  private void writeTransformations(BufferedWriter writer, ChaosGameDescription description) throws FileOperationException {
    final boolean[] hasWrittenJulia = {false};
    description.getTransforms().forEach(transform -> {
      try {
        if (transform instanceof AffineTransform2D affine) {
          writeAffine(writer, affine);
        } else if (transform instanceof JuliaTransform julia && !hasWrittenJulia[0]) {
          writeJulia(writer, julia, hasWrittenJulia);
        }
      } catch (IOException e) {
        FileExceptionValidator.logException(e, "An error occurred while writing transformations to the file");
      }
    });
  }

  private static void writeJulia(BufferedWriter writer, JuliaTransform julia, boolean[] hasWrittenJulia) throws IOException {
    Complex c = julia.getComplex();
    writer.write(c.getRealPart() + "," + c.getImaginaryPart() + "\n");
    hasWrittenJulia[0] = true;
  }

  private static void writeAffine(BufferedWriter writer, AffineTransform2D affine) throws IOException {
    Matrix2x2 matrix = affine.getMatrix();
    Vector2D vector = affine.getVector();
    writer.write(matrix.getA00() + "," +
            matrix.getA01() + "," +
            matrix.getA10() + "," +
            matrix.getA11() + "," +
            vector.getX0() + "," +
            vector.getX1() + "\n"
    );
  }

  private static void addJuliaTransformation(String[] parts, List<Transform2D> transforms) {
    FileExceptionValidator.validateArrayLength(parts, 2, "Invalid Julia transformation data");
    Complex c = new Complex(
            Double.parseDouble(parts[0].trim()),
            Double.parseDouble(parts[1].trim())
    );
    transforms.add(new JuliaTransform(c, 1));
    transforms.add(new JuliaTransform(c, -1));
  }



  private static void addAffineTransformation(String[] parts, List<Transform2D> transforms) {
    FileExceptionValidator.validateArrayLength(parts, 6, "Invalid Affine transformation data");
    Matrix2x2 matrix = new Matrix2x2(
            Double.parseDouble(parts[0].trim()), Double.parseDouble(parts[1].trim()),
            Double.parseDouble(parts[2].trim()), Double.parseDouble(parts[3].trim())
    );
    Vector2D vector = new Vector2D(
            Double.parseDouble(parts[4].trim()),
            Double.parseDouble(parts[5].trim())
    );
    transforms.add(new AffineTransform2D(matrix, vector));
  }


  private static Vector2D readMinMaxCoords(Scanner scanner) {
    FileExceptionValidator.validateHasNextLine(scanner);
    String[] lowerLeft = scanner.nextLine().split("#")[0].split(",");
    FileExceptionValidator.validateArrayLength(lowerLeft, 2, "Invalid coordinate data");
    return new Vector2D(
            Double.parseDouble(lowerLeft[0].trim()),
            Double.parseDouble(lowerLeft[1].trim())
    );
  }

  private static String identifyTransformation(Scanner scanner) {
    return Stream.generate(scanner::nextLine)
            .map(String::trim)
            .filter(line -> !line.startsWith("#") && !line.isEmpty())
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Invalid or missing transformation type"));
  }

  public ChaosGameDescription validateAndLoadFile(File file, TextArea feedbackTextArea) throws FileNotFoundException {
    if (file.exists() && !file.isDirectory()) {
      if (!file.canRead()) {
        throw new FileNotFoundException(FILE_NOT_FOUND + file.getName());
      }
      FileExceptionValidator.validateFileExists(file);
      return readDescriptionFromFile(file);
    } else {
      throw new FileNotFoundException(FILE_DOES_NOT_EXIST + file.getName());
    }
  }

  private ChaosGameDescription readDescriptionFromFile(File file) throws FileNotFoundException {
    return readFromFile(file.getAbsolutePath());
  }


  public void handleFileOperationError(Exception e, TextArea feedbackTextArea, String fileName) {
    FileExceptionValidator.logException(e, "Error handling file: " + fileName);
    feedbackTextArea.appendText("Error occurred while handling file: " + fileName + "\n");
  }
}
