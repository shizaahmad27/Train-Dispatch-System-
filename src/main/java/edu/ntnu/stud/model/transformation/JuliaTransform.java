package edu.ntnu.stud.model.transformation;

import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Vector2D;

/**
 * The class JuliaTransform represents a transformation in 2D space. The transformation is a square
 * root transformation of a complex number. Responsibility: Represent a transformation in 2D space.
 */
public class  JuliaTransform implements Transform2D {
  private Complex point;
  private final int sign;

  /**
   * Instantiates a new Julia transform.
   *
   * @param point the point
   * @param sign the sign
   */
  public JuliaTransform(Complex point, int sign) {
    if (point == null) {
      throw new IllegalArgumentException("Complex point cannot be null");
    }
    if (sign != 1 && sign != -1) {
      throw new IllegalArgumentException("Sign must be either +1 or -1");
    }
    this.point = point;
    this.sign = sign;
  }

  /**
   * Method for transforming a point using the transformation. Overrides the transform method in the
   * Transform2D interface. The method transforms a point using the square root transformation of a
   * complex number.
   *
   * @param point the point to be transformed
   * @return Vector2D The resulting point.
   */
  @Override
  public Vector2D transform(Vector2D point) {
    if (point == null) {
      throw new IllegalArgumentException("Vector v cannot be null");
    }
    Complex z = new Complex(point.getX0(), point.getX1());
    Complex subtracted = z.subtract(this.point);
    Complex result = subtracted.sqrt();

    if (this.sign == -1) {
      return new Vector2D(result.getRealPart() * -1, result.getImaginaryPart() * -1);
    }

    return new Vector2D(result.getRealPart(), result.getImaginaryPart());
  }

  public Complex getComplex() {
    return point;
  }

  public void setComplex(Complex complex) {
    if (complex == null) {
      throw new IllegalArgumentException("Complex cannot be null");
    }
    this.point = complex;
  }
  }

