package edu.ntnu.stud;

public class JuliaTransform implements Transform2D {
    private Complex point;
    private int sign; // +1 or -1

    public JuliaTransform(Complex point, int sign) {
      this.point = point;
      this.sign = sign;
    }

    @Override
    public Vector2D transform(Vector2D v) {
        // Convert the Vector2D point to a Complex number
        Complex z = new Complex(v.getX0(), v.getX1());

        // Subtract the complex constant 'point' from 'z'
        Complex zMinusC = (Complex) z.subtract(this.point); // Make sure 'this.point' is a Complex object

        // Calculate the square root of the result
        Complex sqrtZMinusC = zMinusC.sqrt();

        // Depending on the sign, we use the positive or negative square root
        if (this.sign < 0) {
            sqrtZMinusC = new Complex(-sqrtZMinusC.getRealPart(), -sqrtZMinusC.getImaginaryPart());
        }

        // Return the result as a new Vector2D
        return new Vector2D(sqrtZMinusC.getRealPart(), sqrtZMinusC.getImaginaryPart());
    }

}

