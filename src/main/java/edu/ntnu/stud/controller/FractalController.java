    package edu.ntnu.stud.controller;

    import edu.ntnu.stud.model.chaosGame.ChaosGame;
    import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
    import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
    import edu.ntnu.stud.model.chaosGame.ChaosGameDescriptionFactory;
    import edu.ntnu.stud.model.validators.ExceptionValidator;
    import javafx.scene.image.Image;

    import java.io.FileNotFoundException;

public class FractalController {

  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1070;
  public static ChaosGameCanvas chaosGameCanvas;
  public static ChaosGame chaosGame;

  public static Image drawFractal(String selectedFractal) {
    try {
      ChaosGameDescription chaosGameDescription =
          ChaosGameDescriptionFactory.createFractal(selectedFractal);

      chaosGameCanvas =
          new ChaosGameCanvas(
              WIDTH,
              HEIGHT,
              chaosGameDescription.getMinCoords(),
              chaosGameDescription.getMaxCoords());
      chaosGame = new ChaosGame(chaosGameDescription, chaosGameCanvas);

      // todo: remove systemoutprint and put this in validator class
      if (chaosGameCanvas == null) {
        System.out.println("ChaosGame or ChaosGameCanvas is not initialized");
        return null;
      }

      chaosGame.runSteps(10000000);
      return chaosGameCanvas.generateFractalImage();
    } catch (FileNotFoundException e) {
      ExceptionValidator.logException(
          e, "An error occurred while creating the fractal: " + selectedFractal);
      return null;
    }
  }
    }