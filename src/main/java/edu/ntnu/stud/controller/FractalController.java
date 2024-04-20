    package edu.ntnu.stud.controller;

    import edu.ntnu.stud.model.chaosGame.ChaosGame;
    import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
    import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
    import edu.ntnu.stud.view.ChaosGameDescriptionFactory;
    import javafx.scene.image.Image;

    public class FractalController {

        public static ChaosGameCanvas chaosGameCanvas;
        public static ChaosGame chaosGame;
        public static Image drawFractal(String selectedFractal) {
            ChaosGameDescription chaosGameDescription = ChaosGameDescriptionFactory.createFractal(selectedFractal);

            // Initialize chaosGameCanvas with minCoords and maxCoords from chaosGameDescription
            chaosGameCanvas = new ChaosGameCanvas(80, 80, chaosGameDescription.getMinCoords(), chaosGameDescription.getMaxCoords());

            // Initialize chaosGame with chaosGameDescription and chaosGameCanvas
            chaosGame = new ChaosGame(chaosGameDescription, chaosGameCanvas);

            if (chaosGame == null || chaosGameCanvas == null) {
                System.out.println("ChaosGame or ChaosGameCanvas is not initialized");
                return null;
            }
            chaosGame.runSteps(100000);
            return chaosGameCanvas.generateFractalImage();
        }

    }