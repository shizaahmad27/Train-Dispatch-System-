package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.Transform2D;
import edu.ntnu.stud.model.Vector2D;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ChaosGameDescriptionTest {

  @Test
  void getMinCoords() {
    Vector2D minCoords = new Vector2D(10,10);
    Vector2D maxCoords = new Vector2D(20,20);

    List<Transform2D> transforms = new ArrayList<>();

    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transforms);
    assertEquals(minCoords, description.getMinCoords());
    assertNotEquals(maxCoords, description.getMinCoords());
  }

  @Test
  void getMaxCoords() {
    Vector2D minCoords = new Vector2D(10,10);
    Vector2D maxCoords = new Vector2D(20,20);

    List<Transform2D> transforms = new ArrayList<>();

    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transforms);
    assertEquals(maxCoords, description.getMaxCoords());
    assertNotEquals(minCoords, description.getMaxCoords());
  }

  @Test
  void getTransforms() {
  }
}