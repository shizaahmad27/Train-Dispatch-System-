package edu.ntnu.stud;

public class Complex extends Vector2D {

    public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    public Complex sqrt() {
        double magnitude = Math.sqrt(Math.sqrt(Math.pow(getX0(), 2) + Math.pow(getX1(), 2)));
        double angle = Math.atan2(getX1(), getX0()) / 2.0;

        double real = magnitude * Math.cos(angle);
        double imag = magnitude * Math.sin(angle);
        return new Complex(real, imag);
    }

}

