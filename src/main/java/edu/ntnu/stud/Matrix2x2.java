package edu.ntnu.stud;

/**
 * The class Matrix2x2 represents a 2x2 matrix with four values.
 * The class contains a method for multiplying the matrix with a vector.
 */
public class Matrix2x2 {
  private double a00;
  private double a01;
  private double a10;
  private double a11;

  /**
   * Constructor for the Matrix2x2 class.
   *
   * @throws IllegalArgumentException if any of the values are NaN.
   * @param a00 value of first row and first column.
   * @param a01 value of first row and second column.
   * @param a10 value of second row and first column.
   * @param a11 value of second row and second column.
   */
  public Matrix2x2(double a00, double a01, double a10, double a11) {
    if(Double.isNaN(a00) || Double.isNaN(a01) || Double.isNaN(a10) || Double.isNaN(a11)) {
      throw new IllegalArgumentException("NaN is not allowed");
    }
    this.a00 = a00;
    this.a01 = a01;
    this.a10 = a10;
    this.a11 = a11;
  }

  /**
   * Method for multiplying a matrix with a vector.
   *
   * @throws IllegalArgumentException if the vector is null.
   * @param vector the vector to be multiplied with the matrix.
   * @return Vector2D The resulting vector.
   */
  public Vector2D multiply(Vector2D vector) {
    if (vector == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
    double x0 = a00 * vector.getX0() + a01 * vector.getX1();
    double x1 = a10 * vector.getX0() + a11 * vector.getX1();
    return new Vector2D(x0, x1);
  }
}
