package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.interfaces.ChaosGameObserver;
import javafx.scene.paint.Color;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import javafx.scene.image.Image;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The class ChaosGameCanvas represents a canvas for the chaos game.
 * The canvas iss represented by a two-dimensional array of pixels.
 * Responsibility: Represent a canvas for the chaos game.
 */
public class ChaosGameCanvas {

    private final int width;
    private final int height;
    private final int[][] canvas;

    private final Vector2D minCoords;

    private final Vector2D maxCoords;

    private final AffineTransform2D transformCoordsToIndices;

    private final List<ChaosGameObserver> observers;


    /**
     * Constructor for the ChaosGameCanvas class.
     *
     * @param width the width of the canvas.
     * @param height the height of the canvas.
     * @param minCoords the minimum coordinates of the canvas.
     * @param maxCoords the maximum coordinates of the canvas.
     * @throws IllegalArgumentException if the width or height is less than or equal to zero.
     * @throws IllegalArgumentException if the minimum coordinates are greater than the maximum coordinates.
     */

    public ChaosGameCanvas(int width, int height, Vector2D minCoords, Vector2D maxCoords) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be greater than zero");
        }
        if (minCoords == null || maxCoords == null) {
            throw new IllegalArgumentException("MinCoords and maxCoords cannot be null");
        }
        if (minCoords.getX0() > maxCoords.getX0() || minCoords.getX1() > maxCoords.getX1()) {
            throw new IllegalArgumentException("MinCoords must be less than maxCoords");
        }
        this.width = width;
        this.height = height;
        this.minCoords = minCoords;
        this.maxCoords = maxCoords;
        this.canvas = new int[width][height];
        this.transformCoordsToIndices = transformCoordsToIndices();
        this.observers = new ArrayList<>();

        }


    /**
     * Method to put a pixel on the canvas at a specified point.
     * The method transforms the point from the chaos game coordinate space to canvas coordinate space.
      * @param point The point to put the pixel.
     * @return int The color of the pixel.
     */
    public int getPixel(Vector2D point) {
        Vector2D transformedPoint = transformCoordsToIndices.transform(point);
        int i = (int) transformedPoint.getX0();
        int j = (int) transformedPoint.getX1();

        if (i >= 0 && i < height && j >= 0 && j < width) {
            return canvas[i][j];
        } else {
            throw new IllegalArgumentException("Point is outside canvas bounds");
        }
    }


    /**
     * Method to put a pixel on the canvas at a specified point after applying the transformation.
     * The method transforms the point from chaos game coordinate space to canvas coordinate space and sets the color of the pixel.
     * @param point The point to put the pixel.
     * @param color The color of the pixel.
     */

    public void putPixel(Vector2D point, Color color) {
        Vector2D transformedPoint = transformCoordsToIndices.transform(point);
        int i = (int) transformedPoint.getX0();
        int j = (int) transformedPoint.getX1();

        canvas[i][j] = 1;
    }


    /**
     * Method to transform the coordinates from game coordinates to canvas coordinates.
     * @return Vector2D The resulting point.
     */

    private AffineTransform2D transformCoordsToIndices() {
        Matrix2x2 matrix = new Matrix2x2(
                (width - 1) / (maxCoords.getX0() - minCoords.getX0()),
                0,
                0,
                (height - 1) / (minCoords.getX1() - maxCoords.getX1())
        );
        Vector2D vector = new Vector2D(
                (width - 1) * minCoords.getX0() / (minCoords.getX0() - maxCoords.getX0()),
                (height - 1) * maxCoords.getX1() / (maxCoords.getX1() - minCoords.getX1())
        );

        return new AffineTransform2D(matrix, vector);
    }

    /**
     * Method to get the canvas array.
     *
     * @return int[][] The canvas array.
     */

    public int[][] getCanvas(){
        return canvas;
    }

    public Image generateFractalImage() {
        WritableImage fractalImage = new WritableImage(width, height);
        PixelWriter pixelWriter = fractalImage.getPixelWriter();


        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color = canvas[x][y] == 1 ? Color.BLACK : Color.BLUE;

                pixelWriter.setColor(x, y, color);
            }
        }

        return fractalImage;
    }

}
