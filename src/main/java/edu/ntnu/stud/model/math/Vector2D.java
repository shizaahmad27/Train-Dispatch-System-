package edu.ntnu.stud.model.math;

/** The class Vector2D represents a 2D vector with x and y components. */
public class Vector2D {
  private final double x0;
  private final double x1;

  /**
   * The constructor initializes the vector with the given x and y components.
   *
   * @param x0 the x 0
   * @param x1 the x 1
   */
  public Vector2D(double x0, double x1) {
    /*TODO: ask if this check is necessary (it cant read the empty files if its included*/
    /*
    if (Double.isNaN(x0) || Double.isNaN(x1)) {
      throw new IllegalArgumentException("NaN is not allowed");
    }*/
    this.x0 = x0;
    this.x1 = x1;
  }

  /**
   * Gets the x0 component.
   *
   * @return the x 0
   */
  public double getX0() {
    return x0;
  }

  /**
   * Gets the x1 component.
   *
   * @return the x 1
   */
  public double getX1() {
    return x1;
  }

  /**
   * Method that adds two vectors and returns the result.
   *
   * @param other the other vector to add to this vector
   * @return the vector 2 d
   * @throws IllegalArgumentException if the vector is null.
   */
  public Vector2D add(Vector2D other) {
    if (other == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
    return new Vector2D(x0 + other.x0, x1 + other.x1);
  }

  /**
   * Method that subtracts two vectors and returns the result.
   *
   * @param other the other vector to subtract from this vector
   * @return the vector 2 d
   * @throws IllegalArgumentException if the vector is null.

   */
  public Vector2D subtract(Vector2D other) {
    if (other == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
    return new Vector2D(x0 - other.x0, x1 - other.x1);
  }

  public Vector2D multiply(double scalar) {
    return new Vector2D(x0 * scalar, x1 * scalar);
  }
}
