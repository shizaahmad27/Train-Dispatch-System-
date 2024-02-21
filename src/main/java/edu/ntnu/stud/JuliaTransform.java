package edu.ntnu.stud;

public class JuliaTransform {
  private Complex point;
  private int sign;

public JuliaTransform(Complex point, int sign) {
    this.point = point;
    this.sign = sign;
  }

  @Override
  public Vector2D transform(Complex point) {
    double x0 = point.getReal() * point.getReal() - point.getImaginary() * point.getImaginary() + this.point.getReal();
    double x1 = 2 * point.getReal() * point.getImaginary() + this.point.getImaginary();
    return new Vector2D(x0, x1);
  }

  /*
    public static void main(String[] args) {
        System.out.println("Hello, world!");
   */
}
