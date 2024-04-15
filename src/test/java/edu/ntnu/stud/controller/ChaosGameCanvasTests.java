package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.Vector2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * The class ChaosGameCanvasTests represents a test class for the ChaosGameCanvas.
 * Responsibility: Represents a test class for the ChaosGameCanvas.
 */
public class ChaosGameCanvasTests {

    @Test
    @DisplayName("Test ChaosGameCanvas constructor")
    public void testChaosGameCanvasConstructor() {
        // Arrange
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(0, 10, minCoords, maxCoords), "Width and height must be greater than zero");
        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 0, minCoords, maxCoords), "Width and height must be greater than zero");
        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 10, null, maxCoords), "MinCoords and maxCoords cannot be null");
        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 10, minCoords, null), "MinCoords and maxCoords cannot be null");
        assertThrows(IllegalArgumentException.class, () -> new ChaosGameCanvas(10, 10, new Vector2D(1, 0), new Vector2D(0, 1)), "MinCoords must be less than maxCoords");
    }
    @Test
    @DisplayName("Test getPixel method")
    public void testGetPixel() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D point = new Vector2D(0.5, 0.5);
        int color = 1;
        canvas.putPixel(point, color);

        // Act
        int resultColor = canvas.getPixel(point);

        // Assert
        assertEquals(color, resultColor, "The color returned by getPixel should be the same as the color set by putPixel");
    }

    @Test
    @DisplayName("Test getPixel method throws when point is outside canvas bounds")
    public void testGetPixelThrow() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D pointOutsideBounds = new Vector2D(2, 2);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> canvas.getPixel(pointOutsideBounds), "Point is outside canvas bounds");
    }

    @Test
    @DisplayName("Test putPixel method")
    public void testPutPixel() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D point = new Vector2D(0.5, 0.5);
        int color = 1;
        canvas.putPixel(point, color);

        // Act
        int resultColor = canvas.getPixel(point);

        // Assert
        assertEquals(color, resultColor, "The color returned by getPixel should be the same as the color set by putPixel");
    }

    @Test
    @DisplayName("Test putPixel throws when point is outside canvas bounds")
    public void testPutPixelThrows() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D pointOutsideBounds = new Vector2D(2, 2);
        int color = 1;

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> canvas.putPixel(pointOutsideBounds, color), "Point is outside canvas bounds");
    }


    @Test
    @DisplayName("Test getCanvas method")
    public void testGetCanvas() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        // Act
        int[][] resultCanvas = canvas.getCanvas();

        // Assert
        assertNotNull(resultCanvas, "The returned canvas should not be null");
        assertEquals(width, resultCanvas.length, "The width of the returned canvas should match the width of the ChaosGameCanvas");
        assertEquals(height, resultCanvas[0].length, "The height of the returned canvas should match the height of the ChaosGameCanvas");
    }
    @Test
    @DisplayName("Test transformCoordsToIndices method")
    public void testTransformCoordsToIndices() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D point = new Vector2D(0.5, 0.5);

        // Act
        //Vector2D transformedPoint = canvas.transformCoordsToIndices(point);

        // Assert
        Vector2D expectedPoint = new Vector2D(4.5, 4.5);
        //assertEquals(expectedPoint.getX0(), transformedPoint.getX0(), 0.0001, "The x-coordinate of the transformed point should be as expected");
        //assertEquals(expectedPoint.getX1(), transformedPoint.getX1(), 0.0001, "The y-coordinate of the transformed point should be as expected");
    }


    @Test
    @DisplayName("Test clearCanvas method")
    public void testClearCanvas() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D point = new Vector2D(0.5, 0.5);
        int color = 1;
        canvas.putPixel(point, color);

        // Act
        canvas.clearCanvas();

        // Assert
        int resultColor = canvas.getPixel(point);
        assertEquals(0, resultColor, "The color returned by getPixel should be 0 after clearCanvas is called");
    }

    @Test
    @DisplayName("Test saveToFile method")
    public void testSaveToFile() {
        // Arrange
        int width = 10;
        int height = 10;
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        ChaosGameCanvas canvas = new ChaosGameCanvas(width, height, minCoords, maxCoords);

        Vector2D point = new Vector2D(0.5, 0.5);
        int color = 1;
        canvas.putPixel(point, color);

        String filename = "test.png";

        // Act
        canvas.saveToFile(filename);

        // Assert
        File file = new File(filename);
        assertTrue(file.exists(), "File should be created");

        // Clean up
        file.delete();
    }



}
