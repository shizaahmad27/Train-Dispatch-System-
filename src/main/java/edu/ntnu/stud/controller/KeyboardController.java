package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.interfaces.KeyboardObserver;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;

public class KeyboardController implements KeyboardObserver {
  private ChaosGameCanvas canvas;
  private ImageView imageView;

  public KeyboardController(ChaosGameCanvas canvas, ImageView imageView) {
    this.canvas = canvas;
    this.imageView = imageView;
  }

  @Override
  public void onKeyPressed(KeyEvent e) {
    if (e.getCode() == javafx.scene.input.KeyCode.X) {
      System.out.println("X is pressed");
      imageView.setImage(canvas.generateFractalImage());
    }
  }

  @Override
  public void onKeyReleased(KeyEvent e) {
    if (e.getCode() == javafx.scene.input.KeyCode.X) {
      System.out.println("X is released");
    }
  }
}