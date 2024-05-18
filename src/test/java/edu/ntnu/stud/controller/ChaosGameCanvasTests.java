//package edu.ntnu.stud.controller;
//
//import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
//import edu.ntnu.stud.model.math.Vector2D;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import javafx.scene.paint.Color; // Make sure to import this at the top of your file
//
//import java.io.File;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
///**
// * The class ChaosGameCanvasTests represents a test class for the ChaosGameCanvas.
// * Responsibility: Represents a test class for the ChaosGameCanvas.
// */
//public class ChaosGameCanvasTests {
//
//    @Test
//    @DisplayName("Test ChaosGameCanvas constructor")
//    public void testChaosGameCanvasConstructor() {
//        // Arrange
//        Vector2D minCoords = new Vector2D(0, 0);
//        Vector2D maxCoords = new Vector2D(1, 1);
//
//        // Act and Assert
//        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(0, 10, minCoords, maxCoords), "Width and height must be greater than zero");
//        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 0, minCoords, maxCoords), "Width and height must be greater than zero");
//        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 10, null, maxCoords), "MinCoords and maxCoords cannot be null");
//        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 10, minCoords, null), "MinCoords and maxCoords cannot be null");
//        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 10, new Vector2D(1, 0), new Vector2D(0, 1)), "MinCoords must be less than maxCoords");
//    }
//
//    @Test
//    @DisplayName("Test putPixel throws when point is outside canvas bounds")
//    public void testPutPixelThrows() {
//        // Arrange
//        int width = 10;
//        int height = 10;
//        Vector2D minCoords = new Vector2D(0, 0);
//        Vector2D maxCoords = new Vector2D(1, 1);
//        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);
//
//        Vector2D pointOutsideBounds = new Vector2D(2, 2);
//        Color color = Color.BLACK;
//
//        // Act and Assert
//        assertThrows(IllegalArgumentException.class, () -> canvas.putPixel(pointOutsideBounds), "Point is outside canvas bounds");
//    }
//
//
//}
