package edu.ntnu.stud.controller.fractalActionController;

import java.util.HashMap;
import java.util.Map;

public class MandelbrotController {
  private static final Map<Integer, Integer> INCREASE_MANDELBROT_ITERATIONS = createIncreaseMap();
  private static final Map<Integer, Integer> DECREASE_MANDELBROT_ITERATIONS = createDecreaseMap();

  public int mandelbrotIterations;
  public boolean isActive;

  public MandelbrotController() {
    this.mandelbrotIterations = 40;
  }

  public int getMandelbrotIterations() {
    return mandelbrotIterations;
  }

  public void setActive(boolean active) {
    isActive = active;
  }

  public void increaseIterations() {
    if (isActive) {
      mandelbrotIterations = INCREASE_MANDELBROT_ITERATIONS.getOrDefault(mandelbrotIterations, mandelbrotIterations);
    }
  }

  public void decreaseIterations() {
    if (isActive) {
      mandelbrotIterations = DECREASE_MANDELBROT_ITERATIONS.getOrDefault(mandelbrotIterations, mandelbrotIterations);
    }
  }

  private static Map<Integer, Integer> createIncreaseMap() {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(5, 6);
    // add other entries
    map.put(1000, 1000);
    return map;
  }

  private static Map<Integer, Integer> createDecreaseMap() {
    Map<Integer, Integer> map = new HashMap<>();
    map.put(1000, 750);
    // add other entries
    map.put(5, 5);
    return map;
  }
}
