package edu.ntnu.stud.model.interfaces;

import java.awt.event.KeyEvent;

public interface KeyboardObserver {
  void onKeyPressed(KeyEvent e);
  void onKeyReleased(KeyEvent e);
}
