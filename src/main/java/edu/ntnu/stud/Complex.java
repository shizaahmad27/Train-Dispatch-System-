package edu.ntnu.stud;

/**
 * The class Complex represents a complex number with a real and an imaginary part.
 */
public class Complex extends Vector2D {

    /**
     * The constructor initializes the complex number with the given real and imaginary parts.
     *
     * @param realPart the real part
     * @param imaginaryPart the imaginary part
     */
public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    /**
     * Calculates the principal square root of the complex number.
     * The principal square root is the one with the non-negative real part.
     * If both square roots have a real part of zero, the one with positive imaginary part is considered principal.
     *
     * @return Complex - The principal square root of the complex number.
     *                  This is a new Complex object whose real part is the square root of the
     *                  magnitude (modulus) of the original complex number multiplied by the cosine of half the angle,
     *                  and whose imaginary part is the square root of the magnitude of the original
     *                  complex number multiplied by the sine of half the angle.
     */
  public Complex sqrt() {
        double magnitude = Math.sqrt(Math.sqrt(Math.pow(getX0(), 2) + Math.pow(getX1(), 2)));
        double angle = Math.atan2(getX1(), getX0()) / 2.0;

        double real = magnitude * Math.cos(angle);
        double imag = magnitude * Math.sin(angle);
        return new Complex(real, imag);
    }

}

