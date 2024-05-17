package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.interfaces.KeyboardObserver;
import edu.ntnu.stud.view.display.ChaosGameDisplay;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;

public class KeyboardController implements KeyboardObserver {
  ChaosGameDisplay display;

  public KeyboardController(ChaosGameDisplay display) {
    this.display = display;
  }

  @Override
  public void onKeyPressed(KeyEvent e) {
    if (e.getCode() == javafx.scene.input.KeyCode.X) {
      display.xPressed();
    }

    if (e.getCode() == javafx.scene.input.KeyCode.Y) {
      display.yPressed();
    }

    if (e.getCode() == javafx.scene.input.KeyCode.P) {
      display.pPressed();
    }

    if (e.getCode() == javafx.scene.input.KeyCode.M) {
      display.mPressed();
    }
  }
}