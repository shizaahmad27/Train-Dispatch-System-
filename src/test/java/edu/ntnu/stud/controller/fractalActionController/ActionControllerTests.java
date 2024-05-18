package edu.ntnu.stud.controller.fractalActionController;

import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.controller.parameterActionController.ParameterController;
import edu.ntnu.stud.model.chaosGame.*;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.exception.InvalidFormatException;
import edu.ntnu.stud.model.transformation.MandelbrotSet;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import edu.ntnu.stud.model.validators.InputValidator;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ActionController Tests")
public class ActionControllerTests {

  @Mock
  private ParameterController parameterController;

  @Mock
  private MediatorController mediatorController;

  @Mock
  private ChaosGameFractalFactory fractalFactory;

  @Mock
  private UIHandler uiHandler;

  @Mock
  private InputValidator inputValidator; // Ensure InputValidator is mocked

  @Mock
  private MandelbrotController mandelbrotController;

  @Mock
  private ChaosGameFileHandler chaosGameFileHandler;

  @InjectMocks
  private ActionController actionController;

  @BeforeEach
  public void setUp() {
    actionController.setChaosGameFileHandler(chaosGameFileHandler);
  }

  @Nested
  @DisplayName("Confirm Button Tests")
  class ConfirmButtonTests {

    @Test
    @DisplayName("Confirm Button - Valid File")
    public void testConfirmButtonValidFile() throws FileNotFoundException, FileOperationException {
      ComboBox<String> fileComboBox = new ComboBox<>();
      TextArea feedbackTextArea = new TextArea();
      File folder = new File("src/main/resources/textFiles");
      Button[] controlButtons = new Button[0];
      ChaosGameDescription description = mock(ChaosGameDescription.class);

      when(chaosGameFileHandler.validateAndLoadFile(any(File.class), eq(feedbackTextArea))).thenReturn(description);

      actionController.confirmButton(fileComboBox, folder, feedbackTextArea, controlButtons);

      verify(parameterController).setDescription(description, anyString());
      verify(uiHandler).updateUI(feedbackTextArea, controlButtons);
      assertNotNull(actionController.canvas);
      assertNotNull(actionController.game);
    }

    @Test
    @DisplayName("Confirm Button - File Not Found")
    public void testConfirmButtonFileNotFound() throws FileNotFoundException {
      ComboBox<String> fileComboBox = new ComboBox<>();
      TextArea feedbackTextArea = new TextArea();
      File folder = new File("src/main/resources/textFiles");
      Button[] controlButtons = new Button[0];

      when(chaosGameFileHandler.validateAndLoadFile(any(File.class), eq(feedbackTextArea))).thenThrow(FileNotFoundException.class);

      actionController.confirmButton(fileComboBox, folder, feedbackTextArea, controlButtons);

      verify(chaosGameFileHandler).validateAndLoadFile(any(File.class), eq(feedbackTextArea));
      assertTrue(feedbackTextArea.getText().contains("File not found"));
    }
  }

  @Nested
  @DisplayName("Confirm Name Button Tests")
  class ConfirmNameButtonTests {

    @Test
    @DisplayName("Confirm Name Button - Valid Input")
    public void testConfirmNameButtonValidInput() throws InvalidFormatException, FileOperationException {
      ComboBox<String> fileComboBox = new ComboBox<>();
      TextArea feedbackTextArea = new TextArea();
      ComboBox<String> createEmptyFractalCombo = new ComboBox<>();
      createEmptyFractalCombo.setValue("Affine");
      TextField emptyFractalName = new TextField("testFractal");
      TextField numTransformationsField = new TextField("3");

      ChaosGameDescription description = mock(ChaosGameDescription.class);
      when(fractalFactory.createDescription(anyString(), any(TextField.class))).thenReturn(description);

      actionController.confirmNameButton(fileComboBox, feedbackTextArea, createEmptyFractalCombo, emptyFractalName, numTransformationsField);

      verify(chaosGameFileHandler).writeToFile(eq(description), anyString());
      verify(mediatorController).updateFileComboBox(eq(fileComboBox));
      assertTrue(feedbackTextArea.getText().contains("New fractal file created successfully"));
    }

    @Test
    @DisplayName("Confirm Name Button - Invalid Input")
    public void testConfirmNameButtonInvalidInput() throws InvalidFormatException {
      ComboBox<String> fileComboBox = new ComboBox<>();
      TextArea feedbackTextArea = new TextArea();
      ComboBox<String> createEmptyFractalCombo = new ComboBox<>();
      createEmptyFractalCombo.setValue("Affine");
      TextField emptyFractalName = new TextField("");
      TextField numTransformationsField = new TextField("invalid");

      doThrow(new InvalidFormatException("Invalid input")).when(fractalFactory).createDescription(anyString(), any(TextField.class));

      actionController.confirmNameButton(fileComboBox, feedbackTextArea, createEmptyFractalCombo, emptyFractalName, numTransformationsField);

      assertTrue(feedbackTextArea.getText().contains("Invalid input"));
    }

    @Test
    @DisplayName("Confirm Name Button - File Operation Error")
    public void testConfirmNameButtonFileOperationError() throws FileOperationException, InvalidFormatException {
      ComboBox<String> fileComboBox = new ComboBox<>();
      TextArea feedbackTextArea = new TextArea();
      ComboBox<String> createEmptyFractalCombo = new ComboBox<>();
      createEmptyFractalCombo.setValue("Affine");
      TextField emptyFractalName = new TextField("testFractal");
      TextField numTransformationsField = new TextField("3");

      ChaosGameDescription description = mock(ChaosGameDescription.class);
      when(fractalFactory.createDescription(anyString(), any(TextField.class))).thenReturn(description);
      doThrow(new FileOperationException("File operation error")).when(chaosGameFileHandler).writeToFile(eq(description), anyString());

      actionController.confirmNameButton(fileComboBox, feedbackTextArea, createEmptyFractalCombo, emptyFractalName, numTransformationsField);

      assertTrue(feedbackTextArea.getText().contains("File operation error"));
    }
  }

  @Nested
  @DisplayName("Display Fractals Combo Tests")
  class DisplayFractalsComboTests {

    @Test
    @DisplayName("Display Fractals Combo - Valid Fractal")
    public void testDisplayFractalsComboValid() throws FileNotFoundException {
      TextArea feedbackTextArea = new TextArea();
      ImageView imageView = new ImageView();
      ComboBox<String> displayFractalsCombo = new ComboBox<>();
      displayFractalsCombo.setValue("Mandelbrot");

      ChaosGameDescription description = mock(ChaosGameDescription.class);
      when(ChaosGameDescriptionFactory.createFractal(anyString())).thenReturn(description);
      when(mandelbrotController.getMandelbrotIterations()).thenReturn(1000);

      actionController.displayFractalsCombo(feedbackTextArea, imageView, displayFractalsCombo);

      verify(mandelbrotController).setActive(true);
      assertNotNull(imageView.getImage());
      assertTrue(feedbackTextArea.getText().contains("Fractal displayed"));
    }

    @Test
    @DisplayName("Display Fractals Combo - File Not Found")
    public void testDisplayFractalsComboFileNotFound() throws FileNotFoundException {
      TextArea feedbackTextArea = new TextArea();
      ImageView imageView = new ImageView();
      ComboBox<String> displayFractalsCombo = new ComboBox<>();
      displayFractalsCombo.setValue("InvalidFractal");

      when(ChaosGameDescriptionFactory.createFractal(anyString())).thenThrow(FileNotFoundException.class);

      actionController.displayFractalsCombo(feedbackTextArea, imageView, displayFractalsCombo);

      assertTrue(feedbackTextArea.getText().contains("File not found"));
    }
  }

  @Nested
  @DisplayName("Mandelbrot Iteration Tests")
  class MandelbrotIterationTests {

    @Test
    @DisplayName("Increase Mandelbrot Iterations")
    public void testIncreaseMandelbrotIterations() {
      actionController.increaseMandelbrotIterations();
      verify(mandelbrotController).increaseIterations();
    }

    @Test
    @DisplayName("Decrease Mandelbrot Iterations")
    public void testDecreaseMandelbrotIterations() {
      actionController.decreaseMandelbrotIterations();
      verify(mandelbrotController).decreaseIterations();
    }
  }

  @Nested
  @DisplayName("Canvas Color Tests")
  class CanvasColorTests {

    @Test
    @DisplayName("Change Color of Canvas")
    public void testChangeColorOfCanvas() {
      ImageView imageView = new ImageView();
      actionController.canvas = mock(ChaosGameCanvas.class);
      when(actionController.canvas.generateFractalImage()).thenReturn(mock(Image.class));

      actionController.changeColorOfCanvas(imageView);

      assertNotNull(imageView.getImage());
    }

    @Test
    @DisplayName("Reset Color of Canvas")
    public void testResetColorOfCanvas() {
      ImageView imageView = new ImageView();
      actionController.canvas = mock(ChaosGameCanvas.class);
      when(actionController.canvas.generateFractalImage()).thenReturn(mock(Image.class));

      actionController.resetColorOfCanvas(imageView);

      assertNotNull(imageView.getImage());
    }
  }

  @Nested
  @DisplayName("Iteration Tests")
  class IterationTests {

    @Test
    @DisplayName("Confirm Iterations Button - Valid Input")
    public void testConfirmIterationsButtonValidInput() throws InvalidFormatException {
      TextArea feedbackTextArea = new TextArea();
      TextField iterationsField = new TextField("1000");
      actionController.description = mock(ChaosGameDescription.class);
      actionController.game = mock(ChaosGame.class);

      actionController.confirmIterationsButton(feedbackTextArea, iterationsField);

      verify(actionController.game).runSteps(1000);
      assertTrue(feedbackTextArea.getText().contains("Iterations completed successfully"));
    }

    @Test
    @DisplayName("Confirm Iterations Button - Invalid Input")
    public void testConfirmIterationsButtonInvalidInput() throws InvalidFormatException {
      TextArea feedbackTextArea = new TextArea();
      TextField iterationsField = new TextField("invalid");

      doThrow(new InvalidFormatException("Invalid number of iterations entered")).when(InputValidator.class);
      InputValidator.validateNumberInput(anyString(), anyString());

      actionController.confirmIterationsButton(feedbackTextArea, iterationsField);

      assertTrue(feedbackTextArea.getText().contains("Invalid number of iterations entered"));
    }
  }
}
