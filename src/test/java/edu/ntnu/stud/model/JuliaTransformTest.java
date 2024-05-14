//package edu.ntnu.stud.model;
//import edu.ntnu.stud.model.math.Complex;
//import edu.ntnu.stud.model.math.Vector2D;
//import edu.ntnu.stud.model.transformation.JuliaTransform;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * The class JuliaTransformTest is a test class for the JuliaTransform class.
// * Responsibility: To test the JuliaTransform class.
// */
//public class JuliaTransformTest {
//
//        @Test
//        @DisplayName("Test that the constructor initializes the instance variables correctly.")
//        public void testConstructor_ValidArguments() {
//            Complex validPoint = new Complex(1.0, 1.0);
//            int validSign = 1;
//
//            JuliaTransform transform = new JuliaTransform(validPoint, validSign);
//
//            assertDoesNotThrow(() -> {
//                new JuliaTransform(validPoint, validSign);
//            });
//        }
//        @Test
//        @DisplayName("Test that the constructor throws IllegalArgumentException when the point is null")
//        void testConstructorWithNullPoint() {
//            assertThrows(IllegalArgumentException.class, () -> {
//                new JuliaTransform(null, 1);
//            }, "Complex point cannot be null");
//        }
//
//        @Test
//        @DisplayName("Test constructor with invalid arguments")
//        void testConstructorWithInvalidSign() {
//            Complex point = new Complex(1, 1);
//            assertThrows(IllegalArgumentException.class, () -> {
//                new JuliaTransform(point, 0);
//            }, "Sign must be either +1 or -1");
//        }
//
//        @Test
//        @DisplayName("Test that the transform method throws IllegalArgumentException when the vector is null")
//        void testTransformWithNullVector() {
//            Complex point = new Complex(1, 1);
//            JuliaTransform transform = new JuliaTransform(point, 1);
//            assertThrows(IllegalArgumentException.class, () -> {
//                transform.transform(null);
//            }, "Vector v cannot be null");
//        }
//
//  @Nested
//  @DisplayName("Tests for the transform method")
//    class TransformMethodTest {
//      @Test
//      @DisplayName("Test that the transform method returns the correct result")
//      void testTransform() {
//          Complex point = new Complex(0, 0);
//          JuliaTransform transform = new JuliaTransform(point, 1);
//          Vector2D vector = new Vector2D(1, 1);
//          Vector2D result = transform.transform(vector);
//
//          assertEquals(1.09868411346781, result.getX0(), 1e-10);
//          assertEquals(0.45508986056222733, result.getX1(), 1e-10);
//      }
//      @Test
//        @DisplayName("Test that the transform method returns the correct result when the sign is negative")
//      public void testTransformWithNegativeSign() {
//          Complex point = new Complex(0, 0);
//          Vector2D vector = new Vector2D(1, 1);
//          JuliaTransform transform = new JuliaTransform(point, -1);
//
//          Vector2D result = transform.transform(vector);
//
//          assertEquals(-1.09868411346781, result.getX0(), 1e-10);
//          assertEquals(-0.45508986056222733, result.getX1(), 1e-10);
//      }
//  }
//    }
//
//
//
//
