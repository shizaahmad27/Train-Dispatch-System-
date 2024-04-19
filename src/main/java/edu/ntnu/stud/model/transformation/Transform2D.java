package edu.ntnu.stud.model.transformation;

import edu.ntnu.stud.model.math.Vector2D;

/**
 * The interface Transform2D represents a 2D transformation. Responsibility: Represent a 2D
 * transformation.
 */
public interface Transform2D {
  /**
   * Method for transforming a point using the transformation.
   *
   * @param point the point to be transformed
   * @return Vector2D The resulting point.
   */
  Vector2D transform(Vector2D point);
}
