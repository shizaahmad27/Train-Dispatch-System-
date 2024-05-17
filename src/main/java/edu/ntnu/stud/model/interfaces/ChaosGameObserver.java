package edu.ntnu.stud.model.interfaces;

/**
 * Interface for the ChaosGameObserver. The ChaosGameObserver is used to update the view when the model changes.
 * @author: Shiza Ahmad
 */

public interface ChaosGameObserver {
  void update(String action);
}
