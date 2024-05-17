package edu.ntnu.stud.model.validators;

import edu.ntnu.stud.model.interfaces.KeyboardObserver;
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

  public static void vector2DConctructorValidator(double x0, double x1) {
    if (Double.isNaN(x0) || Double.isNaN(x1)) {
      throw new IllegalArgumentException("NaN is not allowed");
    }
    if (x0 < -1e5 || x0 > 1e5 || x1 < -1e5 || x1 > 1e5) {
      throw new IllegalArgumentException("Coordinates must be within the range -1e5 to 1e5.");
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
    if (realPart < -3.5 || realPart > 2) {
      throw new IllegalArgumentException("Real part must be between -3.5 and 2");
    }
  }

  /**
   * Validates the imaginary part value.
   *
   * @param imaginaryPart the imaginary part value to validate
   * @throws IllegalArgumentException if the imaginary part is not within the valid range
   */
  public static void validateImaginaryPartValue(double imaginaryPart) {
    if (imaginaryPart < -1 || imaginaryPart > 1) {
      throw new IllegalArgumentException("Imaginary part must be between -1 and 1");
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
}
