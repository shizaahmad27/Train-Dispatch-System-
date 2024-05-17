package edu.ntnu.stud.model.validators;

import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;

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
      throw new IllegalArgumentException("Max iterations must be greater than zero");
    }
  }

  public static void affineTransformConstructorValidator(boolean matrix, String s) {
    if (matrix) {
      throw new IllegalArgumentException(s);
    }
  }
  public static void vectorNotNullValidator(Vector2D vector2D) {
    affineTransformConstructorValidator(vector2D == null, "Vector cannot be null");
  }
  public static void matrixNotNullValidator(Matrix2x2 matrix2x2) {
    affineTransformConstructorValidator(matrix2x2 == null, "Matrix cannot be null");
  }
  public static void vectorPointNotNullValidator(Vector2D point) {
    affineTransformConstructorValidator(point == null, "vector point cannot be null.");
  }
}
