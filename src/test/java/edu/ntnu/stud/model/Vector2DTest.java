package edu.ntnu.stud.model;

import edu.ntnu.stud.model.math.Vector2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * The class Vector2DTest is a test class for the Vector2D class.
 * Responsibility: To test the Vector2D class.
 */
public class Vector2DTest {

    private static final double DELTA = 1e-6;

    @Nested
    @DisplayName("Tests for the Vector2D class constructor and getters")
    class Vector2DConstructorTest {
        @Test
        @DisplayName("Test constructor with zero values")
        public void testConstructorZero() {
            Vector2D vector = new Vector2D(0.0, 0.0);
            Assertions.assertEquals(0.0, vector.getX0(), DELTA, "X0 component not set correctly with zero value.");
            Assertions.assertEquals(0.0, vector.getX1(), DELTA, "X1 component not set correctly with zero value.");
        }

        @Test
        @DisplayName("Test constructor with positive values")
        public void testConstructorPositive() {
            Vector2D vector = new Vector2D(1.0, 1.0);
            Assertions.assertEquals(1.0, vector.getX0(), DELTA, "X0 component not set correctly.");
            Assertions.assertEquals(1.0, vector.getX1(), DELTA, "X1 component not set correctly.");
        }

        @Test
        @DisplayName("Test constructor with negative values")
        public void testConstructorNegative() {
            Vector2D vector = new Vector2D(-1.0, -1.0);
            Assertions.assertEquals(-1.0, vector.getX0(), DELTA, "X0 component not set correctly with negative value.");
            Assertions.assertEquals(-1.0, vector.getX1(), DELTA, "X1 component not set correctly with negative value.");
        }

        @Test
        @DisplayName("Constructor with NaN should throw IllegalArgumentException")
        void constructorWithNaNShouldThrow() {
            assertThrows(IllegalArgumentException.class, () -> new Vector2D(Double.NaN, 1.0), "Constructor did not throw for NaN x0");
            assertThrows(IllegalArgumentException.class, () -> new Vector2D(1.0, Double.NaN), "Constructor did not throw for NaN x1");
        }
    }

    @Nested
    @DisplayName("Tests for the Vector2D class add")
    class Vector2DAddTest {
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
        @DisplayName("Add method with null vector should throw IllegalArgumentException")
        void addWithNullVectorShouldThrow() {
            Vector2D vector = new Vector2D(1.0, 2.0);
            assertThrows(IllegalArgumentException.class, () -> vector.add(null), "Add did not throw for null vector");
        }
    }

    @Nested
    @DisplayName("Tests for the Vector2D class subtract")
    class Vector2DsubtractTest {
        @Test
        @DisplayName("Test subtract method")
        public void testSubtract() {
            Vector2D vector1 = new Vector2D(5.0, 4.0);
            Vector2D vector2 = new Vector2D(2.0, 3.0);
            Vector2D result = vector1.subtract(vector2);
            Assertions.assertEquals(3.0, result.getX0(), DELTA, "Subtraction of X0 components is incorrect.");
            Assertions.assertEquals(1.0, result.getX1(), DELTA, "Subtraction of X1 components is incorrect.");
        }


        @Test
        @DisplayName("Subtract method with null vector should throw IllegalArgumentException")
        void subtractWithNullVectorShouldThrow() {
            Vector2D vector = new Vector2D(1.0, 2.0);
            assertThrows(IllegalArgumentException.class, () -> vector.subtract(null), "Subtract did not throw for null vector");
        }
    }

}

