package edu.ntnu.stud.controller.fractalActionController;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class MandelbrotControllerTests {

  private MandelbrotController mandelbrotController;

  @BeforeEach
  void setup() {
    mandelbrotController = new MandelbrotController();
  }

  @Nested
  @DisplayName("Tests for the constructor")
  class ConstructorTests {

    @Test
    @DisplayName("Default iterations should be 40")
    void testDefaultIterations() {
      assertEquals(40, mandelbrotController.getMandelbrotIterations());
    }

    @Test
    @DisplayName("isActive should be false by default")
    void testDefaultIsActive() {
      assertFalse(mandelbrotController.isActive);
    }
  }

  @Nested
  @DisplayName("Tests for the getMandelbrotIterations method")
  class GetMandelbrotIterationsTests {

    @Test
    @DisplayName("Should return the current number of iterations")
    void testGetMandelbrotIterations() {
      assertEquals(40, mandelbrotController.getMandelbrotIterations());
    }
  }

  @Nested
  @DisplayName("Tests for the setActive method")
  class SetActiveTests {

    @Test
    @DisplayName("Should activate the controller")
    void testSetActiveTrue() {
      mandelbrotController.setActive(true);
      assertTrue(mandelbrotController.isActive);
    }

    @Test
    @DisplayName("Should deactivate the controller")
    void testSetActiveFalse() {
      mandelbrotController.setActive(false);
      assertFalse(mandelbrotController.isActive);
    }
  }

  @Nested
  @DisplayName("Tests for the increaseIterations method")
  class IncreaseIterationsTests {

    @BeforeEach
    void setup() {
      mandelbrotController.setActive(true);
    }

    @Test
    @DisplayName("Should increase iterations if active and key exists in map")
    void testIncreaseIterations() {
      mandelbrotController.setActive(true);
      mandelbrotController.mandelbrotIterations = 5;
      mandelbrotController.increaseIterations();
      assertEquals(6, mandelbrotController.getMandelbrotIterations());
    }

    @Test
    @DisplayName("Should not change iterations if key does not exist in map")
    void testIncreaseIterationsNonExistentKey() {
      mandelbrotController.setActive(true);
      mandelbrotController.mandelbrotIterations = 999;
      mandelbrotController.increaseIterations();
      assertEquals(999, mandelbrotController.getMandelbrotIterations());
    }

    @Test
    @DisplayName("Should not change iterations if controller is inactive")
    void testIncreaseIterationsWhenInactive() {
      mandelbrotController.setActive(false);
      mandelbrotController.mandelbrotIterations = 5;
      mandelbrotController.increaseIterations();
      assertEquals(5, mandelbrotController.getMandelbrotIterations());
    }
  }

  @Nested
  @DisplayName("Tests for the decreaseIterations method")
  class DecreaseIterationsTests {

    @BeforeEach
    void setup() {
      mandelbrotController.setActive(true);
    }

    @Test
    @DisplayName("Should decrease iterations if active and key exists in map")
    void testDecreaseIterations() {
      mandelbrotController.setActive(true);
      mandelbrotController.mandelbrotIterations = 1000;
      mandelbrotController.decreaseIterations();
      assertEquals(750, mandelbrotController.getMandelbrotIterations());
    }

    @Test
    @DisplayName("Should not change iterations if key does not exist in map")
    void testDecreaseIterationsNonExistentKey() {
      mandelbrotController.setActive(true);
      mandelbrotController.mandelbrotIterations = 999;
      mandelbrotController.decreaseIterations();
      assertEquals(999, mandelbrotController.getMandelbrotIterations());
    }

    @Test
    @DisplayName("Should not change iterations if controller is inactive")
    void testDecreaseIterationsWhenInactive() {
      mandelbrotController.setActive(false);
      mandelbrotController.mandelbrotIterations = 1000;
      mandelbrotController.decreaseIterations();
      assertEquals(1000, mandelbrotController.getMandelbrotIterations());
    }
  }
}
