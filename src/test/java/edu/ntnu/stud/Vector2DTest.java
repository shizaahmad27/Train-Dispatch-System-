package edu.ntnu.stud;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Vector2DTest {

    private static final double DELTA = 1e-6;

    @Test
    @DisplayName("Test constructor and getters")
    public void testConstructorAndGetters() {
        Vector2D vector = new Vector2D(1.0, -1.0);
        Assertions.assertEquals(1.0, vector.getX0(), DELTA, "X0 component not set correctly.");
        Assertions.assertEquals(-1.0, vector.getX1(), DELTA, "X1 component not set correctly.");
    }

    @Test
    @DisplayName("Test add method")
    public void testAdd() {
        Vector2D vector1 = new Vector2D(1.0, 2.0);
        Vector2D vector2 = new Vector2D(-1.0, -2.0);
        Vector2D result = vector1.add(vector2);
        Assertions.assertEquals(0.0, result.getX0(), DELTA, "Addition of X0 components is incorrect.");
        Assertions.assertEquals(0.0, result.getX1(), DELTA, "Addition of X1 components is incorrect.");
    }

    @Test
    @DisplayName("Test subtract method")
    public void testSubtract() {
        Vector2D vector1 = new Vector2D(5.0, 4.0);
        Vector2D vector2 = new Vector2D(2.0, 3.0);
        Vector2D result = vector1.subtract(vector2);
        Assertions.assertEquals(3.0, result.getX0(), DELTA, "Subtraction of X0 components is incorrect.");
        Assertions.assertEquals(1.0, result.getX1(), DELTA, "Subtraction of X1 components is incorrect.");
    }

}

