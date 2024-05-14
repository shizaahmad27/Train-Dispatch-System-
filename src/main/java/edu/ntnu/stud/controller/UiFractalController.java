    package edu.ntnu.stud.controller;

    import edu.ntnu.stud.model.chaosGame.ChaosGame;
    import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
    import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
    import edu.ntnu.stud.model.chaosGame.ChaosGameDescriptionFactory;
    import javafx.scene.image.Image;

    public class UiFractalController {

        public static final int HEIGHT = 1000;
        public static final int WIDTH = 1070;
        public static ChaosGameCanvas chaosGameCanvas;
        public static ChaosGame chaosGame;
        public static Image drawFractal(String selectedFractal) {
            ChaosGameDescription chaosGameDescription = ChaosGameDescriptionFactory.createFractal(selectedFractal);

            chaosGameCanvas = new ChaosGameCanvas(WIDTH, HEIGHT, chaosGameDescription.getMinCoords(), chaosGameDescription.getMaxCoords());
            chaosGame = new ChaosGame(chaosGameDescription, chaosGameCanvas);

            if (chaosGameCanvas == null) {
                System.out.println("ChaosGame or ChaosGameCanvas is not initialized");
                return null;
            }

            chaosGame.runSteps(10000000);
            return chaosGameCanvas.generateFractalImage();
        }

    }