package edu.ntnu.stud.model.math;
import edu.ntnu.stud.model.validators.ArgumentValidator;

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
    ArgumentValidator.vector2DConctructorValidator(x0, x1);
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
   * @param otherVector the other vector to add to this vector
   * @return the vector 2 d
   * @throws IllegalArgumentException if the vector is null.
   */
  public Vector2D add(Vector2D otherVector) {
    ArgumentValidator.vector2DAddValidator(otherVector);
    return new Vector2D(x0 + otherVector.x0, x1 + otherVector.x1);
  }
}
