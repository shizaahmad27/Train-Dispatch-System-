package edu.ntnu.stud.model.transformation;

import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.validators.ArgumentValidator;

/**
 * The class AffineTransform2D represents an affine transformation in 2D space. Responsibility:
 * Represent an affine transformation in 2D space.
 */
public class AffineTransform2D implements Transform2D {
  private Matrix2x2 matrix;
  private Vector2D vector;

  /**
   * The constructor initializes the affine transformation with the given matrix and vector.
   *
   * @param matrix the matrix
   * @param vector the vector
   */
  public AffineTransform2D(Matrix2x2 matrix, Vector2D vector) {
    ArgumentValidator.affineTransformConstructorValidator(matrix == null || vector == null, "Matrix and Vector cannot be null");
    this.matrix = matrix;
    this.vector = vector;
  }


  /**
   * Method for transforming a point using the affine transformation.
   *
   * @param point the point to be transformed
   * @return Vector2D The resulting point.
   * @throws IllegalArgumentException if the vector is null.
   */
  @Override
  public Vector2D transform(Vector2D point) {
    ArgumentValidator.affineTransformConstructorValidator(point == null, "Point cannot be null");
    return matrix.multiply(point).add(vector);
  }

  public Matrix2x2 getMatrix() {
    return matrix;
    }

  public Vector2D getVector() {
    return vector;
    }

  public void setMatrix(Matrix2x2 matrix2x2) {
    ArgumentValidator.affineTransformConstructorValidator(matrix2x2 == null, "Matrix cannot be null");
    this.matrix = matrix2x2;
    }

  public void setVector(Vector2D vector2D) {
    ArgumentValidator.affineTransformConstructorValidator(vector2D == null, "Vector cannot be null");
    this.vector = vector2D;
  }


}
