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
            chaosGameCanvas = new ChaosGameCanvas(1000, 1000, chaosGameDescription.getMinCoords(), chaosGameDescription.getMaxCoords());

            // Initialize chaosGame with chaosGameDescription and chaosGameCanvas
            chaosGame = new ChaosGame(chaosGameDescription, chaosGameCanvas);

            if (chaosGameCanvas == null) {
                System.out.println("ChaosGame or ChaosGameCanvas is not initialized");
                return null;
            }

            //TODO:er det galt med så mange iterasjoner?
            chaosGame.runSteps(10000000);
            return chaosGameCanvas.generateFractalImage();
        }

    }