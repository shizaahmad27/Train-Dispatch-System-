package edu.ntnu.stud;

/** The class Vector2D represents a 2D vector with x and y components. */
public class Vector2D {
  private double x0;
  private double x1;

  /**
   * The constructor initializes the vector with the given x and y components.
   *
   * @param x0 the x 0
   * @param x1 the x 1
   */
  public Vector2D(double x0, double x1) {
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
   */
  public Vector2D add(Vector2D other) {
    return new Vector2D(x0 + other.x0, x1 + other.x1);
  }

  /**
   * Method that subtracts two vectors and returns the result.
   *
   * @param other the other vector to subtract from this vector
   * @return the vector 2 d
   */
  public Vector2D subtract(Vector2D other) {
    return new Vector2D(x0 - other.x0, x1 - other.x1);
  }
}
