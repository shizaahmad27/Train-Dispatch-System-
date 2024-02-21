package edu.ntnu.stud;

public class AffineTransform2D implements Transform2D {
  private Matrix2x2 matrix;
  private Vector2D vector;

  public AffineTransform2D(Matrix2x2 matrix, Vector2D vector) {
    this.matrix= matrix;
    this.vector = vector;
  }

  @Override
  public Vector2D transform(Vector2D point) {
    double x0 = matrix.getA00() * point.getX0() + matrix.getA01() * point.getX1() + vector.getX0();
    double x1 = matrix.getA10() * point.getX0() + matrix.getA11() * point.getX1() + vector.getX1();
    return new Vector2D(x0, x1);
  }

}
