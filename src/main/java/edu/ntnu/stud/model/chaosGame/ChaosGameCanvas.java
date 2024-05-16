package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.interfaces.ChaosGameObserver;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import edu.ntnu.stud.model.math.Matrix2x2;
import java.util.ArrayList;
import java.util.List;

import static edu.ntnu.stud.controller.FractalController.chaosGame;
import static edu.ntnu.stud.controller.FractalController.drawFractal;

public class ChaosGameCanvas extends javafx.scene.canvas.Canvas {
    private final int width;
    private final int height;
    private final int[][] canvas;
    private double zoomFactor = 1.1;
    private final Vector2D minCoords;
    private final Vector2D maxCoords;
    private AffineTransform2D transformCoordsToIndices;
    private final List<ChaosGameObserver> observers;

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

    public void putPixel(Vector2D point, Color color) {
        Vector2D transformedPoint = transformCoordsToIndices.transform(point);
        int i = (int) transformedPoint.getX0();
        int j = (int) transformedPoint.getX1();

        if (i >= 0 && i < height && j >= 0 && j < width) {
            canvas[i][j] = 1;
        }
    }

    private AffineTransform2D transformCoordsToIndices() {
        Matrix2x2 matrix = new Matrix2x2(
                (width - 1) / ((maxCoords.getX0() - minCoords.getX0()) * zoomFactor),
                0,
                0,
                (height - 1) / ((minCoords.getX1() - maxCoords.getX1()) * zoomFactor)
        );
        Vector2D vector = new Vector2D(
                (width - 1) * minCoords.getX0() / (minCoords.getX0() - maxCoords.getX0()),
                (height - 1) * maxCoords.getX1() / (maxCoords.getX1() - minCoords.getX1())
        );

        return new AffineTransform2D(matrix, vector);
    }

    public Image generateFractalImage() {
        WritableImage fractalImage = new WritableImage(width, height);
        PixelWriter pixelWriter = fractalImage.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color;
                if (edu.ntnu.stud.model.controls.KeyboardsControls.X_DOWN) {
                    color = canvas[x][y] == 1 ? Color.BLUE : Color.BLACK;
                } else {
                    color = canvas[x][y] == 1 ? Color.BLACK : Color.GREY;
                }
                pixelWriter.setColor(x, y, color);
            }
        }

        return fractalImage;
    }

    public Image zoomIn() {
        zoomFactor *= 1.1;
        transformCoordsToIndices = transformCoordsToIndices();
        return generateFractalImage();
    }

}
