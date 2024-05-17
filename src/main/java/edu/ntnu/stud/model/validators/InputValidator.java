package edu.ntnu.stud.model.validators;

import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Vector2D;

public class InputValidator {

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
}
