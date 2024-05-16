package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.MandelbrotSet;
import javafx.scene.image.Image;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import edu.ntnu.stud.model.math.Matrix2x2;
import javafx.scene.canvas.GraphicsContext;

public class ChaosGameCanvas {
    private final int width;
    private final int height;
    private final int[][] canvas;
    private final Vector2D minCoords;
    private final Vector2D maxCoords;
    public static int colorCounter = 0;
    private final AffineTransform2D transformCoordsToIndices;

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
  }


    public void putPixel(Vector2D point) {
        Vector2D transformedPoint = transformCoordsToIndices.transform(point);
        int i = (int) transformedPoint.getX0();
        int j = (int) transformedPoint.getX1();

        if (i >= 0 && i < height && j >= 0 && j < width) {
            canvas[i][j] = 1;
        }
    }

    private AffineTransform2D transformCoordsToIndices() {
        Matrix2x2 matrix = new Matrix2x2(
                (width - 1) / ((maxCoords.getX0() - minCoords.getX0())),
                0,
                0,
                (height - 1) / ((minCoords.getX1() - maxCoords.getX1()))
        );
        Vector2D vector = new Vector2D(
                (width - 1) * minCoords.getX0() / (minCoords.getX0() - maxCoords.getX0()),
                (height - 1) * maxCoords.getX1() / (maxCoords.getX1() - minCoords.getX1())
        );

        return new AffineTransform2D(matrix, vector);
    }

    public Color getColor(int pixelValue, int colorCounter, int x, int y) {
        double ratio = (double) y / (double) height;
        Color baseColor = switch (colorCounter % 10) {
          case 1 -> Color.GREEN;
          case 2 -> Color.BLUE;
          case 3 -> Color.RED;
          case 4 -> Color.YELLOW;
          case 5 -> Color.PURPLE;
          case 6 -> Color.ORANGE;
          default -> Color.GREY;
        };
      if (pixelValue == 1) {
          return Color.color(1 - (1 - baseColor.getRed()) * ratio, 1 - (1 - baseColor.getGreen()) * ratio, 1 - (1 - baseColor.getBlue()) * ratio);
        } else {
            return Color.BLACK;
        }
    }

    public Image generateFractalImage() {
        WritableImage fractalImage = new WritableImage(width, height);
        PixelWriter pixelWriter = fractalImage.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color = getColor(canvas[x][y], colorCounter, x, y);
                pixelWriter.setColor(x, y, color);
            }
        }

        return fractalImage;
    }
}
