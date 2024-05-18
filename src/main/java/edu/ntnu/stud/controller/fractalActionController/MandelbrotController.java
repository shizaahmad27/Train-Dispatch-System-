package edu.ntnu.stud.controller.fractalActionController;

import java.util.HashMap;

public class MandelbrotController {
  private static final HashMap<Integer, Integer> INCREASE_MANDELBROT_ITERATIONS =
          new HashMap<>() {
            {
              put(5, 6);
              put(6, 7);
              put(7, 8);
              put(8, 9);
              put(9, 10);
              put(10, 12);
              put(12, 15);
              put(15, 20);
              put(20, 25);
              put(25, 30);
              put(30, 40);
              put(40, 50);
              put(50, 75);
              put(75, 100);
              put(100, 200);
              put(200, 350);
              put(350, 500);
              put(500, 750);
              put(750, 1000);
              put(1000, 1000);
            }
          };
  private static final HashMap<Integer, Integer> DECREASE_MANDELBROT_ITERATIONS =
          new HashMap<>() {
            {
              put(1000, 750);
              put(750, 500);
              put(500, 350);
              put(350, 200);
              put(200, 100);
              put(100, 75);
              put(75, 50);
              put(50, 40);
              put(40, 30);
              put(30, 25);
              put(25, 20);
              put(20, 15);
              put(15, 12);
              put(12, 10);
              put(10, 9);
              put(9, 8);
              put(8, 7);
              put(7, 6);
              put(6, 5);
              put(5, 5);
            }
          };
  private static int MANDELBROT_ITERATIONS = 40;
  private boolean isActive;

  public int getMandelbrotIterations() {
    return MANDELBROT_ITERATIONS;
  }

  public void setActive(boolean active) {
    isActive = active;
  }

  public void increaseIterations() {
    if (isActive) {
      MANDELBROT_ITERATIONS = INCREASE_MANDELBROT_ITERATIONS.get(MANDELBROT_ITERATIONS);
      }
  }

  public void decreaseIterations() {
    if (isActive) {
      MANDELBROT_ITERATIONS = DECREASE_MANDELBROT_ITERATIONS.get(MANDELBROT_ITERATIONS);
    }
  }
}
