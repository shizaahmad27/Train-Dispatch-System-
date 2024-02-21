package edu.ntnu.stud;

public class JuliaTransform implements Transform2D  {
  private Complex point;
  private int sign;

public JuliaTransform(Complex point, int sign) {
    this.point = point;
    this.sign = sign;
  }
  @Override
  public Vector2D transform(Vector2D point) {
    Complex z = new Complex(point.getX0(), point.getX1());

    Complex sub = z.subtract(point);

    return new Vector2D(x0, x1);
  }

  /*
    public static void main(String[] args) {
        System.out.println("Hello, world!");
   */
}
