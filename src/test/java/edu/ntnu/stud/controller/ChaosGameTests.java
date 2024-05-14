//package edu.ntnu.stud.controller;
//
//import edu.ntnu.stud.model.chaosGame.ChaosGame;
//import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
//import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
//import edu.ntnu.stud.model.math.Vector2D;
//import edu.ntnu.stud.model.interfaces.Transform2D;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * This class is a test class for the ChaosGame class.
// * Responsibility: To test the ChaosGame class.
// */
//public class ChaosGameTests {
//    ChaosGameDescription description;
//    ChaosGameCanvas canvas;
//    @BeforeEach
//    void setUp() {
//        Vector2D minCoords = new Vector2D(0, 0);
//        Vector2D maxCoords = new Vector2D(100, 100);
//        List<Transform2D> transforms = new ArrayList<>();
//
//        description = new ChaosGameDescription(minCoords, maxCoords, transforms);
//
//        Vector2D minCoordsCanvas = new Vector2D(0, 0);
//        Vector2D maxCoordsCanvas = new Vector2D(1, 1);
//        canvas = new ChaosGameCanvas(800, 600, minCoordsCanvas, maxCoordsCanvas);
//
//        // Add a predictable transform for testing
//        Transform2D testTransform = new Transform2D() {
//            @Override
//            public Vector2D transform(Vector2D point) {
//                // Move the point right by 10 and up by 10
//                return new Vector2D(point.getX0() + 10, point.getX1() + 10);
//            }
//        };
//        transforms.add(testTransform);
//    }
//
//
//    @Test
//    @DisplayName("Positive test for the Chaos Game constructor")
//    public void testConstructor_ValidArguments() {
//        assertDoesNotThrow(() -> {
//           ChaosGame chaosGame = new ChaosGame(description, canvas);
//        });
//
//    }
//
//    @Test
//    @DisplayName("Negative test for the Chaos Game constructor")
//    public void testConstructor_NullDescription() {
//        assertThrows(IllegalArgumentException.class, () -> {
//            ChaosGame chaosGame = new ChaosGame(null, canvas);
//        }, "Description cannot be null");
//    }
//
//}
