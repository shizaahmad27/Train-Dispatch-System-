//package edu.ntnu.stud.controller;
//
//import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
//import edu.ntnu.stud.model.math.Complex;
//import edu.ntnu.stud.model.math.Matrix2x2;
//import edu.ntnu.stud.model.math.Vector2D;
//import edu.ntnu.stud.model.transformation.AffineTransform2D;
//import edu.ntnu.stud.model.transformation.JuliaTransform;
//import edu.ntnu.stud.model.interfaces.Transform2D;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * The class ChaosGameDescriptionTest represents a test class for the ChaosGameDescription.
// * Responsibility: Represent a test class for the ChaosGameDescription.
// */
//class ChaosGameDescriptionTest {
//
//  @Test
//  @DisplayName("Test that the ChaosGameDescription returns the right minimum coordinates.")
//  void getMinCoordsTest() {
//    Vector2D minCoords = new Vector2D(10,10);
//    Vector2D maxCoords = new Vector2D(20,20);
//
//    List<Transform2D> transforms = new ArrayList<>();
//
//    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transforms);
//    assertEquals(minCoords, description.getMinCoords());
//    assertNotEquals(maxCoords, description.getMinCoords());
//  }
//
//  @Test
//  @DisplayName("Test that the ChaosGameDescription returns the right maximum coordinates.")
//  void getMaxCoordsTest() {
//    Vector2D minCoords = new Vector2D(10,10);
//    Vector2D maxCoords = new Vector2D(20,20);
//
//    List<Transform2D> transforms = new ArrayList<>();
//
//    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transforms);
//    assertEquals(maxCoords, description.getMaxCoords());
//    assertNotEquals(minCoords, description.getMaxCoords());
//  }
//
//  @Test
//  @DisplayName("Test that the ChaosGameDescription returns the right affine-transformations.")
//  void getTransformsAffineTest() {
//    Vector2D minCoords = new Vector2D(10,10);
//    Vector2D maxCoords = new Vector2D(20,20);
//
//    List<Transform2D> transformations = new ArrayList<>();
//
//    Matrix2x2 matrix1 = new Matrix2x2(1, 0, 0, 2);
//    Vector2D vector1  = new Vector2D(1, 1);
//    AffineTransform2D affineTransform1 = new AffineTransform2D(matrix1, vector1);
//    transformations.add(affineTransform1);
//
//    Matrix2x2 matrix2 = new Matrix2x2(2, 0, 0, 2);
//    Vector2D vector2  = new Vector2D(2, 2);
//    AffineTransform2D affineTransform2 = new AffineTransform2D(matrix2, vector2);
//    transformations.add(affineTransform2);
//
//    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transformations);
//
//    assertEquals(transformations, description.getTransforms());
//  }
//
//  @Test
//  @DisplayName("Test that the ChaosGameDescription returns the right Julia-transformations.")
//  void getTransformsJuliaTest() {
//    Vector2D minCoords = new Vector2D(10,10);
//    Vector2D maxCoords = new Vector2D(20,20);
//
//    List<Transform2D> transformations = new ArrayList<>();
//
//    Complex point1 = new Complex(1, 1);
//    JuliaTransform transformation1 = new JuliaTransform(point1, 1);
//    transformations.add(transformation1);
//
//    Complex point2 = new Complex(2, 2);
//    JuliaTransform transformation2 = new JuliaTransform(point2, -1);
//    transformations.add(transformation2);
//
//    ChaosGameDescription description = new ChaosGameDescription(minCoords, maxCoords, transformations);
//
//    assertEquals(transformations, description.getTransforms());
//  }
//}