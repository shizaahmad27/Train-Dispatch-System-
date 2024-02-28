package edu.ntnu.stud.model;

/**
 * The class JuliaTransform represents a transformation in 2D space.
 * The transformation is a square root transformation of a complex number.
 * Responsibility: Represent a transformation in 2D space.
 */
public class JuliaTransform implements Transform2D {
    private Complex point;
    private int sign;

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
     * Method for transforming a point using the transformation.
     * Overrides the transform method in the Transform2D interface.
     * The method transforms a point using the square root transformation of a complex number.
     *
     * @param z the point to be transformed
     * @return Vector2D The resulting point.
     */
    @Override
    public Vector2D transform(Vector2D z) {
        if (z == null) {
            throw new IllegalArgumentException("Vector v cannot be null");
        }
        Complex zComplex = new Complex(z.getX0(), z.getX1());
        Complex temp = zComplex.subtract(point);
        Complex result = temp.sqrt();

        if(sign == -1) {
            return new Vector2D(result.getRealPart() * -1, result.getImaginaryPart() * -1);
        }

        return new Vector2D(result.getRealPart(), result.getImaginaryPart());

    }
}

