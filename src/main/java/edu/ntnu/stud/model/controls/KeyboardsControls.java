package edu.ntnu.stud.model.controls;

import edu.ntnu.stud.model.interfaces.KeyboardObserver;
import javafx.scene.input.KeyEvent;
import javafx.event.EventHandler;

import java.util.ArrayList;
import java.util.List;

public class KeyboardsControls implements EventHandler<KeyEvent> {
  private final List<KeyboardObserver> observers = new ArrayList<>();

  public void addObserver(KeyboardObserver observer) {
    observers.add(observer);
  }

  public void removeObserver(KeyboardObserver observer) {
    observers.remove(observer);
  }

  public static boolean X_DOWN = false;
  public static boolean Y_DOWN = false;

  @Override
  public void handle(KeyEvent e) {
    switch (e.getEventType().getName()) {
      case "KEY_PRESSED":
        if (e.getCode() == javafx.scene.input.KeyCode.X) {
          X_DOWN = true;
        }
        if (e.getCode() == javafx.scene.input.KeyCode.Y) {
          Y_DOWN = true;
        }
        for (KeyboardObserver observer : observers) {
          observer.onKeyPressed(e);
        }
        break;
      case "KEY_RELEASED":
        if (e.getCode() == javafx.scene.input.KeyCode.X) {
          X_DOWN = false;
        }
        if (e.getCode() == javafx.scene.input.KeyCode.Y) {
          Y_DOWN = false;
        }
        for (KeyboardObserver observer : observers) {
          observer.onKeyReleased(e);
        }
        break;
    }
  }
  }

