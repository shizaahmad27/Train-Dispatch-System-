package edu.ntnu.stud.model.interfaces;

import javafx.scene.input.KeyEvent;

public interface KeyboardObserver {
  void onKeyPressed(KeyEvent e);
  void onKeyReleased(KeyEvent e);
}
