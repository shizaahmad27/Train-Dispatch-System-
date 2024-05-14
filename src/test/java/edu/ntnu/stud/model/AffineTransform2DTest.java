//package edu.ntnu.stud.model;
//
//import edu.ntnu.stud.model.math.Matrix2x2;
//import edu.ntnu.stud.model.math.Vector2D;
//import edu.ntnu.stud.model.transformation.AffineTransform2D;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//import org.junit.jupiter.api.BeforeEach;
//
///**
// * The class AffineTransform2DTest is a test class for the AffineTransform2D class.
// * Responsibility: To test the AffineTransform2D class.
// */
//
//class AffineTransform2DTest {
//  private AffineTransform2D transform;
//  private Matrix2x2 matrix;
//  private Vector2D vector;
//
//  @BeforeEach
//  void setUp() {
//    matrix = new Matrix2x2(1, 2, 3, 4);
//    vector = new Vector2D(5, 6);
//    transform = new AffineTransform2D(matrix, vector);
//  }
//
//  @Nested
//    @DisplayName("Testing the constructor")
//    class Constructor{
//    @Test
//    void constructorShouldInitializeWithValidArguments() {
//      AffineTransform2D transform = new AffineTransform2D(matrix, vector);
//
//      assertNotNull(transform, "AffineTransform2D should be initialized.");
//    }
//
//    @Test
//    void constructorShouldThrowExceptionIfMatrixIsNull() {
//
//      Matrix2x2 matrix = null;
//      Vector2D vector = new Vector2D(5, 6);
//
//      IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
//        new AffineTransform2D(matrix, vector);
//      }, "Constructor should throw IllegalArgumentException if matrix is null.");
//
//      assertEquals("Matrix and Vector cannot be null", thrown.getMessage(), "Exception message should match expected message.");
//    }
//
//    @Test
//    void constructorShouldThrowExceptionIfVectorIsNull() {
//      Vector2D vector = null;
//
//      IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
//        new AffineTransform2D(matrix, vector);
//      }, "Constructor should throw IllegalArgumentException if vector is null.");
//
//      assertEquals("Matrix and Vector cannot be null", thrown.getMessage(), "Exception message should match expected message.");
//    }
//
//    @Test
//    void constructorShouldThrowExceptionIfBothAreNull() {
//
//      Matrix2x2 matrix = null;
//      Vector2D vector = null;
//
//      IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
//        new AffineTransform2D(matrix, vector);
//      }, "Constructor should throw IllegalArgumentException if both matrix and vector are null.");
//
//      assertEquals("Matrix and Vector cannot be null", thrown.getMessage(), "Exception message should match expected message.");
//    }
//  }
//
//  @Nested
//  @DisplayName("Testing the transform method")
//
//  class Transform {
//    @Test
//    @DisplayName("Transform should return correct result")
//    void transformShouldReturnCorrectResult() {
//
//      double[][] matrixData = {{0.5, 1}, {1, 0.5}};
//      Matrix2x2 matrix = new Matrix2x2(matrixData[0][0], matrixData[0][1], matrixData[1][0], matrixData[1][1]);
//      Vector2D vector = new Vector2D(3, 1);
//      AffineTransform2D transform = new AffineTransform2D(matrix, vector);
//      Vector2D point = new Vector2D(1, 2);
//
//      Vector2D result = transform.transform(point);
//
//      assertEquals(5.5, result.getX0(), "The X coordinate of the result should be 5.5");
//      assertEquals(3, result.getX1(), "The Y coordinate of the result should be 3");
//    }
//
//    @Test
//    @DisplayName("Transform should return incorrect result")
//    void transformShouldReturnIncorrectResult() {
//
//      double[][] matrixData = {{0.5, 1}, {1, 0.5}};
//      Matrix2x2 matrix = new Matrix2x2(matrixData[0][0], matrixData[0][1], matrixData[1][0], matrixData[1][1]);
//      Vector2D vector = new Vector2D(3, 1);
//      AffineTransform2D transform = new AffineTransform2D(matrix, vector);
//      Vector2D point = new Vector2D(1, 2);
//
//      Vector2D result = transform.transform(point);
//
//      assertNotEquals(4.5, result.getX0(), "The X coordinate of the result should be 5.5");
//      assertNotEquals(2, result.getX1(), "The Y coordinate of the result should be 3");
//    }
//
//    @Test
//    void testTransformPointWithZeroMatrix() {
//      Matrix2x2 matrix = new Matrix2x2(0, 0, 0, 0);
//      AffineTransform2D transform = new AffineTransform2D(matrix, vector);
//      Vector2D point = new Vector2D(1, 2);
//      Vector2D result = transform.transform(point);
//      assertEquals(5, result.getX0(), "The x0 component of the resulting point should be 5.");
//      assertEquals(6, result.getX1(), "The x1 component of the resulting point should be 6.");
//    }
//
//    @Test
//    void testTransformNullPointThrowsException() {
//      Exception exception = assertThrows(IllegalArgumentException.class, () -> {
//        transform.transform(null);
//      });
//      String expectedMessage = "Null Vector2D is not allowed";
//      String actualMessage = exception.getMessage();
//      assertTrue(actualMessage.contains(expectedMessage), "Expected exception message to indicate null Vector2D is not allowed.");
//    }
//  }
//
//
//}
