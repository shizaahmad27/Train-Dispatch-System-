package edu.ntnu.stud.model;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

import edu.ntnu.stud.controller.KeyboardController;
import edu.ntnu.stud.model.interfaces.KeyboardObserver;

public class KeyboardsControls implements KeyListener{
  private final List<KeyboardObserver> observers = new ArrayList<>();


  public void addObserver(KeyboardObserver observer) {
    observers.add(observer);
  }

  public void removeObserver(KeyboardObserver observer) {
    observers.remove(observer);
  }

  /**
     * Whether a key is currently pressed down.
     */
    public static boolean W_DOWN = false,		// Movement
            A_DOWN = false,
            S_DOWN = false,
            D_DOWN = false,
            X_DOWN = false,						// Zoom
            Y_DOWN = false;

    @Override
    public void keyPressed(KeyEvent e) {
      switch(e.getKeyCode()) {
        case KeyEvent.VK_W:
          W_DOWN = true;
          break;
        case KeyEvent.VK_A:
          A_DOWN = true;
          break;
        case KeyEvent.VK_S:
          S_DOWN = true;
          break;
        case KeyEvent.VK_D:
          D_DOWN = true;
          break;
        case KeyEvent.VK_X:
          X_DOWN = true;
          break;
        case KeyEvent.VK_Y:
          Y_DOWN = true;
          break;


      }
    }

    @Override
    public void keyReleased(KeyEvent e) {
      switch(e.getKeyCode()) {
        case KeyEvent.VK_W:
          W_DOWN = false;
          break;
        case KeyEvent.VK_A:
          A_DOWN = false;
          break;
        case KeyEvent.VK_S:
          S_DOWN = false;
          break;
        case KeyEvent.VK_D:
          D_DOWN = false;
          break;
        case KeyEvent.VK_X:
          X_DOWN = false;
          break;
        case KeyEvent.VK_Y:
          Y_DOWN = false;
          break;

      }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

}
