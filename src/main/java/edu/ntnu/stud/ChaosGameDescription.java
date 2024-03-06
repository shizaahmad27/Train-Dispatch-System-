package edu.ntnu.stud;

import edu.ntnu.stud.model.Vector2D;
import java.util.List;

public class ChaosGameDescription {
  private final Vector2D minCoords;
  private final Vector2D maxCoords;
  private final List<Vector2D> transforms;

  public ChaosGameDescription(Vector2D minCoords, Vector2D maxCoords, List<Vector2D> transforms) {
    this.minCoords = minCoords;
    this.maxCoords = maxCoords;
    this.transforms = transforms;
  }

  public Vector2D getMinCoords() {
    return minCoords;
  }

  public Vector2D getMaxCoords() {
    return maxCoords;
  }

  public List<Vector2D> getTransforms() {
    return transforms;
  }



}
