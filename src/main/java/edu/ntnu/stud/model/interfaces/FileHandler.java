package edu.ntnu.stud.model.interfaces;

import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.exception.FileOperationException;
import javafx.scene.control.TextArea;

import java.io.File;
import java.io.FileNotFoundException;

public interface FileHandler {
  ChaosGameDescription readFromFile(String path) throws FileNotFoundException, FileOperationException;
  void writeToFile(ChaosGameDescription description, String path) throws FileOperationException;
  ChaosGameDescription validateAndLoadFile(File file, TextArea feedbackTextArea) throws FileNotFoundException, FileOperationException;
}
