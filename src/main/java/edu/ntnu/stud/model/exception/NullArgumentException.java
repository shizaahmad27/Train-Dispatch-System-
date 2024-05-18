package edu.ntnu.stud.model.exception;

public class NullArgumentException extends IllegalArgumentException {
  public NullArgumentException(String message) {
    super(message);
  }
}