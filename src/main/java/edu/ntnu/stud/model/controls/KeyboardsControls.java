package edu.ntnu.stud.model.controls;

import edu.ntnu.stud.model.interfaces.KeyboardObserver;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.event.EventHandler;
import edu.ntnu.stud.model.validators.ArgumentValidator;

import java.util.ArrayList;
import java.util.List;

public class KeyboardsControls implements EventHandler<KeyEvent> {
  private final List<KeyboardObserver> observers = new ArrayList<>();

  public void addObserver(KeyboardObserver observer) {
    ArgumentValidator.observerNotNullValidator(observer);
    observers.add(observer);
  }



  public void removeObserver(KeyboardObserver observer) {
    ArgumentValidator.observerNotNullValidator(observer);
    observers.remove(observer);
  }

  public static boolean X_DOWN = false;
  public static boolean Y_DOWN = false;
  public static boolean P_DOWN = false;
  public static boolean M_DOWN = false;

  @Override
  public void handle(KeyEvent e) {
    if (e.getEventType().getName().equals("KEY_PRESSED")) {
      if (e.getCode() == KeyCode.X) {
        X_DOWN = true;
      }
      if (e.getCode() == KeyCode.Y) {
        Y_DOWN = true;
      }
      if (e.getCode() == KeyCode.P) {
        P_DOWN = true;
      }
      if (e.getCode() == KeyCode.M) {
        M_DOWN = true;
      }
      for (KeyboardObserver observer : observers) {
        observer.onKeyPressed(e);
      }
    }
  }
  }

