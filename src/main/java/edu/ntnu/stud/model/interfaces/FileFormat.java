package edu.ntnu.stud.model.interfaces;

import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.exception.FileOperationException;

import java.io.FileNotFoundException;

public interface FileFormat {
  ChaosGameDescription readFromFile(String path) throws FileNotFoundException, FileOperationException;
  void writeToFile(ChaosGameDescription description, String path) throws FileOperationException;
}
