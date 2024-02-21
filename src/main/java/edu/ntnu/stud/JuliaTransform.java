package edu.ntnu.stud;

/**
 * The class JuliaTransform represents a transformation in 2D space.
 * The transformation is a square root transformation of a complex number.
 * Responsibility: Represent a transformation in 2D space.
 */
public class JuliaTransform implements Transform2D {
    private Complex point;
    private int sign; // +1 or -1

  /**
   * Instantiates a new Julia transform.
   *
   * @param point the point
   * @param sign the sign
   */
  public JuliaTransform(Complex point, int sign) {
      this.point = point;
      this.sign = sign;
    }

    /**
     * Method for transforming a point using the transformation.
     * Overrides the transform method in the Transform2D interface.
     * The method transforms a point using the square root transformation of a complex number.
     *
     * @param v the point to be transformed
     * @return Vector2D The resulting point.
     */
    @Override
    public Vector2D transform(Vector2D v) {
        // Convert the Vector2D point to a Complex number
        Complex z = new Complex(v.getX0(), v.getX1());

        // Subtract the complex constant 'point' from 'z'
        Complex zMinusC = (Complex) z.subtract(this.point); // Make sure 'this.point' is a Complex object

        // Calculate the square root of the result
        Complex sqrtZMinusC = zMinusC.sqrt();

        // Depending on the sign, we use the positive or negative square root
        if (this.sign < 0) {
            sqrtZMinusC = new Complex(-sqrtZMinusC.getRealPart(), -sqrtZMinusC.getImaginaryPart());
        }

        // Return the result as a new Vector2D
        return new Vector2D(sqrtZMinusC.getRealPart(), sqrtZMinusC.getImaginaryPart());
    }

}

