package edu.ntnu.stud.controller.fractalActionController;

import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.controller.parameterActionController.FileOperations;
import edu.ntnu.stud.controller.parameterActionController.ParameterChangeHandler;
import edu.ntnu.stud.controller.parameterActionController.ParameterController;
import edu.ntnu.stud.model.chaosGame.*;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.exception.InvalidFormatException;
import edu.ntnu.stud.view.panels.ParameterElements;
import javafx.application.Platform;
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
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;

import java.io.File;
import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ActionController Tests")
public class ActionControllerTests extends ApplicationTest {


  private ParameterController parameterController;

  @Mock
  private MediatorController mediatorController;

  @Mock
  private ChaosGameFractalFactory fractalFactory;

  @Mock
  private UIHandler uiHandler;

  @Mock
  private MandelbrotController mandelbrotController;

  @Mock
  private ChaosGameFileHandler chaosGameFileHandler;

  @InjectMocks
  private ActionController actionController;

  @Mock
  private FileOperations fileOperations;

  @Mock
  private ParameterChangeHandler parameterChangeHandler;

  private ParameterElements parameterElements;

  @BeforeEach
  public void setUp() {
    Platform.runLater(() -> {
      parameterElements = new ParameterElements(new TextArea());
      parameterController = new ParameterController(parameterElements, mediatorController, fileOperations, parameterChangeHandler);
      actionController = new ActionController(parameterController, mediatorController,
              fractalFactory,
              uiHandler,
              mandelbrotController);
      actionController.setChaosGameFileHandler(chaosGameFileHandler);
    });
    WaitForAsyncUtils.waitForFxEvents();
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

      runOnFxThread(() -> actionController.confirmButton(fileComboBox, folder, feedbackTextArea, controlButtons));
      WaitForAsyncUtils.waitForFxEvents();

      parameterController.setDescription(description, anyString());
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

      runOnFxThread(() -> actionController.confirmButton(fileComboBox, folder, feedbackTextArea, controlButtons));
      WaitForAsyncUtils.waitForFxEvents();

      verify(chaosGameFileHandler).validateAndLoadFile(any(File.class), eq(feedbackTextArea));
      assertTrue(feedbackTextArea.getText().contains("File not found"));
    }
  }

  @Nested
  @DisplayName("Confirm Name Button Tests")
  class ConfirmNameButtonTests {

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

      runOnFxThread(() -> actionController.confirmNameButton(fileComboBox, feedbackTextArea, createEmptyFractalCombo, emptyFractalName, numTransformationsField));
      WaitForAsyncUtils.waitForFxEvents();

      assertTrue(feedbackTextArea.getText().contains("Invalid input"));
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

      runOnFxThread(() -> actionController.displayFractalsCombo(feedbackTextArea, imageView, displayFractalsCombo));
      WaitForAsyncUtils.waitForFxEvents();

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

      runOnFxThread(() -> actionController.displayFractalsCombo(feedbackTextArea, imageView, displayFractalsCombo));
      WaitForAsyncUtils.waitForFxEvents();

      assertTrue(feedbackTextArea.getText().contains("File not found"));
    }
  }

  private void runOnFxThread(Runnable action) {
    WaitForAsyncUtils.asyncFx(action);
  }
}
