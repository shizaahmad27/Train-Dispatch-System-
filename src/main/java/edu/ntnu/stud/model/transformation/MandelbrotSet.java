package edu.ntnu.stud.model.transformation;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

public class MandelbrotSet {
  private final int width;
  private final int height;
  private final double zoom;
  private final int maxIterations;
  private final ColorUtils colorUtils = new ColorUtils();

  public MandelbrotSet(int width, int height, double zoom, int maxIterations) {
    this.width = width;
    this.height = height;
    this.zoom = zoom;
    this.maxIterations = maxIterations;
  }

  public WritableImage generateMandelbrotSet() {
    WritableImage image = new WritableImage(width, height);
    PixelWriter pixelWriter = image.getPixelWriter();

    for (int x = 0; x < width; x++) {
      for (int y = 0; y < height; y++) {
        double zReal = 0;
        double zImag = 0;
        double cReal = (x - width / 2) / (0.5 * zoom * width);
        double cImag = (y - height / 2) / (0.5 * zoom * height);
        int iter = maxIterations;
        while (zReal * zImag + zReal * zImag < 4 && iter > 0) {
          double tmp = zReal * zReal - zImag * zImag + cReal;
          zImag = 2.0 * zReal * zImag + cImag;
          zReal = tmp;
          iter--;
        }
        int rgb = ColorUtils.hsbToRgb((float) iter / maxIterations, 1, iter > 0 ? 1 : 0);
        pixelWriter.setColor(x, y, Color.rgb((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF));
      }
    }
    return image;
  }
}
