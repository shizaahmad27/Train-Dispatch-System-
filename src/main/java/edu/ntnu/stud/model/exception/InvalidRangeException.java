package edu.ntnu.stud.model.exception;

public class InvalidRangeException extends IllegalArgumentException {
  public InvalidRangeException(String message) {
    super(message);
  }
}