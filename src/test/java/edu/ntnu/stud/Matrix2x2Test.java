package edu.ntnu.stud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test-class for the Matrix2x2 class.
 */
class Matrix2x2Test {

  /**
   * Test for the multiplying method in the Matrix2x2 class.
   */
  @Test
  void multiplyTest() {
    Matrix2x2 matrix = new Matrix2x2(1, 2, 3, 4);
    Vector2D vector = new Vector2D(5, 6);
    Vector2D result = matrix.multiply(vector);

    assertEquals(17, result.getX0());
    assertEquals(39, result.getX1());
  }
}