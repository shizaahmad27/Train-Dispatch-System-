package edu.ntnu.stud;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The class AffineTransform2DTest is a test class for the AffineTransform2D class.
 * Responsibility: To test the AffineTransform2D class.
 */
class AffineTransform2DTest {

  @Test
  @DisplayName("Test Identity Transformation")
  public void testIdentityTransformation() {
    // A, x and b
    Matrix2x2 identityMatrix = new Matrix2x2(0.5, 1, 1, 0.5);
    Vector2D translationVector = new Vector2D(3, 3);
    Vector2D inputVector = new Vector2D(1, 2);
    AffineTransform2D affineTransform2D = new AffineTransform2D(identityMatrix, translationVector);

    Vector2D transformedVector = affineTransform2D.transform(inputVector);

    Vector2D expectedResult = new Vector2D(5.5, 5.0);

    assertEquals(expectedResult, transformedVector);

}