package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.interfaces.KeyboardObserver;
import edu.ntnu.stud.view.display.ChaosGameDisplay;
import javafx.scene.input.KeyEvent;


public class KeyboardController implements KeyboardObserver {
  private final ChaosGameDisplay display;

  public KeyboardController(ChaosGameDisplay display) {
    this.display = display;
  }

  @Override
  public void onKeyPressed(KeyEvent e) {
    switch (e.getCode()) {
      case X -> display.xPressed();
      case Y -> display.yPressed();
      case P -> display.pPressed();
      case M -> display.mPressed();
    }
  }
}

