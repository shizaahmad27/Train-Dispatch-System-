package edu.ntnu.stud.model.transformation;

import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;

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
    if (matrix == null || vector == null) {
      throw new IllegalArgumentException("Matrix and Vector cannot be null");
    }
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
    if (point == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
    return matrix.multiply(point).add(vector);
  }

    public Matrix2x2 getMatrix() {
        return matrix;
    }

    public Vector2D getVector() {
        return vector;
    }

    public void setMatrix(Matrix2x2 matrix2x2) {
        if (matrix2x2 == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        this.matrix = matrix2x2;
    }

  public void setVector(Vector2D vector2D) {
    if (vector2D == null) {
      throw new IllegalArgumentException("Vector cannot be null");
    }
    this.vector = vector2D;
  }

  public Vector2D inverseTransform(Vector2D point) {
    if (point == null) {
      throw new IllegalArgumentException("Null Vector2D is not allowed");
    }
    Matrix2x2 inverseMatrix = matrix.inverse();
    Vector2D inverseVector = inverseMatrix.multiply(vector).multiply(-1);
    return inverseMatrix.multiply(point.subtract(inverseVector));
  }
}
