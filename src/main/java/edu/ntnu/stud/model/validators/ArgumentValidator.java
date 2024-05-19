package edu.ntnu.stud.model.validators;

import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.exception.InvalidFormatException;
import edu.ntnu.stud.model.exception.InvalidRangeException;
import edu.ntnu.stud.model.exception.NullArgumentException;
import edu.ntnu.stud.model.interfaces.ChaosGameObserver;
import edu.ntnu.stud.model.interfaces.KeyboardObserver;
import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Vector2D;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

public class ArgumentValidator {

  public static void JuliaTransformConstructorValidator(Complex point, int sign) {
    if (point == null) {
      throw new IllegalArgumentException("Complex point cannot be null");
    }
    if (sign != 1 && sign != -1) {
      throw new IllegalArgumentException("Sign must be either +1 or -1");
    }
  }

  public static void transformPointNullValidator(Vector2D point, String Vector_v_cannot_be_null) {
    if (point == null) {
      throw new IllegalArgumentException(Vector_v_cannot_be_null);
    }
  }

  /**
   * Mandelbrot set constructor validator. Illegalargumentexception is an unchecked exception, and
   * does therefore not need to be caught or declared. The method checks if the width and height are
   * 1000, and if the maxIterations is greater than zero.
   */
  public static void mandelbrotSetConstructorValidator(int width, int height, int maxIterations) {
    if (width != 1000) {
      throw new IllegalArgumentException("Width must be 1000");
    }
    if (height != 1000) {
      throw new IllegalArgumentException("Height must be 1000");
    }
    if (maxIterations <= 0 || maxIterations > 1000) {
      throw new InvalidRangeException("Max iterations must be greater than zero");
    }
  }

  public static void affineTransformConstructorValidator(boolean matrix, String s) {
    if (matrix) {
      throw new IllegalArgumentException(s);
    }
  }

  public static void vector2DConstructorValidator(double x0, double x1) {
    if (Double.isNaN(x0) || Double.isNaN(x1)) {
      throw new IllegalArgumentException("NaN is not allowed");
    }
    if (x0 < -1e6 || x0 > 1e6 || x1 < -1e6 || x1 > 1e6) {
      throw new InvalidRangeException("Coordinates must be within the range -1e5 to 1e5.");
    }
  }

  public static void vector2DAddValidator(Vector2D otherVector) {
    if (otherVector == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
  }

  public static void matrix2x2Validators(boolean a00, String NaN_is_not_allowed) {
    if (a00) {
      throw new IllegalArgumentException(NaN_is_not_allowed);
    }
  }

  /**
   * Validates the real part value.
   *
   * @param realPart the real part value to validate
   * @throws IllegalArgumentException if the real part is not within the valid range
   */
  public static void validateRealPartValue(double realPart) {
    if (realPart < -10 || realPart > 10) {
      throw new InvalidRangeException("Real part must be between -10 and 10");
    }
  }

  /**
   * Validates the imaginary part value.
   *
   * @param imaginaryPart the imaginary part value to validate
   * @throws IllegalArgumentException if the imaginary part is not within the valid range
   */
  public static void validateImaginaryPartValue(double imaginaryPart) {
    if (imaginaryPart < -10 || imaginaryPart > 10) {
      throw new InvalidRangeException("Imaginary part must be between -10 and 10");
    }
  }


  public static void complexNumberNotNullValidator(Complex otherComplexNum) {
    if (otherComplexNum == null) {
      throw new IllegalArgumentException("Null Complex number is not allowed.");
    }
  }

  public static void observerNotNullValidator(KeyboardObserver observer) {
    if (observer == null) {
      throw new IllegalArgumentException("Observer cannot be null");
    }
  }


  public static void readFractalFileValidator(String filePath, File file) throws FileNotFoundException {
    if (!file.exists() || !file.canRead()) {
      throw new FileNotFoundException("File not found or cannot be read: " + filePath);
    }
  }

  /**
   * Validates the list of Transform2D objects.
   * @param transforms the list of Transform2D objects to validate.
   */
  public static void validateTransforms(List<Transform2D> transforms) {
    if (transforms == null) {
      throw new IllegalArgumentException("Transforms list cannot be null");
    }
    for (Transform2D transform : transforms) {
      if (transform == null) {
        throw new IllegalArgumentException("Transform2D object cannot be null");
      }
    }
  }

  public static void createFractalFractalTypeValidator(String fractalType) {
    if (fractalType == null || fractalType.trim().isEmpty()) {
      throw new IllegalArgumentException("Fractal type cannot be null or empty");
    }
  }

  public static void validateFilePath(String filePath) {
    if (filePath == null || filePath.trim().isEmpty()) {
      throw new NullArgumentException("File path cannot be null or empty");
    }
  }

  public static void validateDirectoryPathMediator(String textFilesDir) {
    File dir = new File(textFilesDir);
    if (!dir.exists() || !dir.isDirectory()) {
      throw new NullArgumentException("Invalid directory path: " + textFilesDir);
    }
  }
  public static void validateIndex(int index, int size) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Invalid index: " + index);
    }
  }

  public static void validateMatrixValues(double a, double b, double c, double d) {
    if (Double.isNaN(a) || Double.isNaN(b) || Double.isNaN(c) || Double.isNaN(d) ||
            Double.isInfinite(a) || Double.isInfinite(b) || Double.isInfinite(c) || Double.isInfinite(d)) {
      throw new IllegalArgumentException("Matrix values must be valid numbers");
    }
  }

  public static void validateVectorValues(double x, double y) {
    if (Double.isNaN(x) || Double.isNaN(y) || Double.isInfinite(x) || Double.isInfinite(y)) {
      throw new InvalidFormatException("Vector values must be valid numbers");
    }
  }

  public static void validateCoordinate(Vector2D coordinate, String message) {
    if (coordinate == null) {
      throw new NullArgumentException(message);
    }
  }

  public static void validateMinMaxCoordinates(Vector2D minCoords, Vector2D maxCoords) {
    if (minCoords == null || maxCoords == null) {
      throw new NullArgumentException("Coordinates cannot be null");
    }
  }

  public static void validateDimensionsCanvas(int width, int height) {
    if (width <= 0 || height <= 0) {
      throw new InvalidRangeException("Width and height must be greater than zero");
    }
  }

  public static void validateCoordinatesCanvas(Vector2D minCoords, Vector2D maxCoords) {
    if (minCoords == null || maxCoords == null) {
      throw new NullArgumentException("MinCoords and MaxCoords cannot be null");
    }
    if (minCoords.getX0() > maxCoords.getX0() || minCoords.getX1() > maxCoords.getX1()) {
      throw new IllegalArgumentException("MinCoords must be less than MaxCoords");
    }
  }

  public static void validateCoordinateDifferencesCanvas(Vector2D minCoords, Vector2D maxCoords) {
    if (minCoords.getX0() == maxCoords.getX0() || minCoords.getX1() == maxCoords.getX1()) {
      throw new IllegalArgumentException("Coordinates must have a difference");
    }
  }
  public static void validateChaosGameArguments(ChaosGameDescription description, ChaosGameCanvas canvas) {
    if (description == null) {
      throw new IllegalArgumentException("Description cannot be null");
    }
    if (canvas == null) {
      throw new IllegalArgumentException("Canvas cannot be null");
    }
  }

  public static void validateSteps(int steps) {
    if (steps < 0) {
      throw new InvalidRangeException("Number of steps must be non-negative");
    }
  }

  public static void validateObserver(ChaosGameObserver observer) {
    if (observer == null) {
      throw new IllegalArgumentException("Observer cannot be null");
    }
  }
  public static void validateNonNullParameterController(boolean parameterElements, String s) {
    if (parameterElements) {
      throw new IllegalArgumentException(s);
    }
  }

  public static void validatePoint(Vector2D point) {
    if (point == null) {
      throw new IllegalArgumentException("Point cannot be null");
    }
  }

  public static void validateTransformationsList(List<Transform2D> transformationsList) {
    if (transformationsList.isEmpty()) {
      throw new IllegalArgumentException("TransformationsList is empty");
    }
  }
}
