package edu.ntnu.stud.model.math;

/**
 * The class Matrix2x2 represents a 2x2 matrix with four values. The class contains a method for
 * multiplying the matrix with a vector.
 */
public class Matrix2x2 {
  private final double a00;
  private final double a01;
  private final double a10;
  private final double a11;

  /**
   * Constructor for the Matrix2x2 class.
   *
   * @param a00 value of first row and first column.
   * @param a01 value of first row and second column.
   * @param a10 value of second row and first column.
   * @throws IllegalArgumentException if any of the values are NaN.
   */
  public Matrix2x2(double a00, double a01, double a10, double a11) {
    if (Double.isNaN(a00) || Double.isNaN(a01) || Double.isNaN(a10) || Double.isNaN(a11)) {
      throw new IllegalArgumentException("NaN is not allowed");
    }
    this.a00 = a00;
    this.a01 = a01;
    this.a10 = a10;
    this.a11 = a11;
  }

  /**
   * Method for multiplying the matrix with a vector.
   *
   * @param vector the vector to be multiplied with the matrix.
   * @return Vector2D The resulting vector.
   * @throws IllegalArgumentException if the vector is null.
   */
  public Vector2D multiply(Vector2D vector) {
    if (vector == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
    double x0 = a00 * vector.getX0() + a01 * vector.getX1();
    double x1 = a10 * vector.getX0() + a11 * vector.getX1();
    return new Vector2D(x0, x1);
  }

  /**
   * Method for getting the value of the first row and first column.
   *
   * @return double The value of the first row and first column.
   */
  public double getA00() {
    return a00;
  }

  /**
   * Method for getting the value of the first row and second column.
   *
   * @return double The value of the first row and second column.
   */
  public double getA01() {
    return a01;
  }

  /**
   * Method for getting the value of the second row and first column.
   *
   * @return double The value of the second row and first column.
   */
  public double getA10() {
    return a10;
  }

  /**
   * Method for getting the value of the second row and second column.
   *
   * @return double The value of the second row and second column.
   */
  public double getA11() {
    return a11;
  }

  public Matrix2x2 inverse() {
    double determinant = a00 * a11 - a01 * a10;
    if (determinant == 0) {
      throw new ArithmeticException("Matrix cannot be inverted");
    }
    double invDet = 1.0 / determinant;
    return new Matrix2x2(a11 * invDet, -a01 * invDet, -a10 * invDet, a00 * invDet);
  }}
