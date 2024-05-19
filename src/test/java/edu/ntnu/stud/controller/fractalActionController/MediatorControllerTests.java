package edu.ntnu.stud.controller.fractalActionController;

import edu.ntnu.stud.controller.MediatorController;
import javafx.application.Platform;
import javafx.scene.control.ComboBox;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationTest;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("MediatorController Tests")
public class MediatorControllerTests extends ApplicationTest {

  private MediatorController mediatorController;
  private final String textFilesDir;

  public MediatorControllerTests(String textFilesDir) {
    this.textFilesDir = textFilesDir;
  }

  @BeforeEach
  void setUp() {
    mediatorController = new MediatorController(textFilesDir);
  }

  @Nested
  @DisplayName("listFilesInDirectory Tests")
  class ListFilesInDirectoryTests {

    @Test
    @DisplayName("Should return list of .txt files")
    void shouldReturnListOfTxtFiles() {
      File folder = mock(File.class);
      File file1 = mock(File.class);
      File file2 = mock(File.class);
      File file3 = mock(File.class);

      // Mocking folder.listFiles() to return the mock files
      when(folder.listFiles()).thenReturn(new File[]{file1, file2, file3});
      when(file1.isFile()).thenReturn(true);
      when(file2.isFile()).thenReturn(true);
      when(file3.isFile()).thenReturn(true);
      when(file1.getName()).thenReturn("file1.txt");
      when(file2.getName()).thenReturn("file2.txt");
      when(file3.getName()).thenReturn("file3.pdf");

      Predicate<String> filter = name -> name.endsWith(".txt");

      // Overriding the folder creation in listFilesInDirectory to use the mocked folder
      MediatorController controllerSpy = Mockito.spy(mediatorController);
      doReturn(folder).when(controllerSpy).createFolder();

      List<String> result = controllerSpy.listFilesInDirectory(filter);

      assertEquals(Arrays.asList("file1.txt", "file2.txt"), result);
    }

    @Test
    @DisplayName("Should return empty list if no files match the filter")
    void shouldReturnEmptyListIfNoFilesMatchFilter() {
      File folder = mock(File.class);
      File file1 = mock(File.class);
      File file2 = mock(File.class);

      when(folder.listFiles()).thenReturn(new File[]{file1, file2});
      when(file1.isFile()).thenReturn(true);
      when(file2.isFile()).thenReturn(true);
      when(file1.getName()).thenReturn("file1.pdf");
      when(file2.getName()).thenReturn("file2.pdf");

      Predicate<String> filter = name -> name.endsWith(".txt");

      MediatorController controllerSpy = Mockito.spy(mediatorController);
      doReturn(folder).when(controllerSpy).createFolder();

      List<String> result = controllerSpy.listFilesInDirectory(filter);

      assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should handle null listFiles result")
    void shouldHandleNullListFilesResult() {
      File folder = mock(File.class);

      when(folder.listFiles()).thenReturn(null);

      Predicate<String> filter = name -> name.endsWith(".txt");

      MediatorController controllerSpy = Mockito.spy(mediatorController);
      doReturn(folder).when(controllerSpy).createFolder();

      List<String> result = controllerSpy.listFilesInDirectory(filter);

      assertTrue(result.isEmpty());
    }
  }

  @Nested
  @DisplayName("updateFileComboBox Tests")
  class UpdateFileComboBoxTests {

    @Test
    @DisplayName("Should update ComboBox with .txt files")
    void shouldUpdateComboBoxWithTxtFiles() {
      Platform.runLater(() -> {
        ComboBox<String> fileComboBox = new ComboBox<>();
        fileComboBox.getItems().add("existingFile.txt");

        MediatorController mediatorControllerSpy = Mockito.spy(mediatorController);

        List<String> mockFiles = Arrays.asList("file1.txt", "file2.txt");
        doReturn(mockFiles).when(mediatorControllerSpy).listFilesInDirectory(any());

        mediatorControllerSpy.updateFileComboBox(fileComboBox);

        assertTrue(fileComboBox.getItems().contains("file1.txt"));
        assertTrue(fileComboBox.getItems().contains("file2.txt"));
        assertTrue(fileComboBox.getItems().contains("existingFile.txt"));
      });

      sleep(100); // Allow JavaFX to process events
    }

    @Test
    @DisplayName("Should not add duplicate files to ComboBox")
    void shouldNotAddDuplicateFilesToComboBox() {
      Platform.runLater(() -> {
        ComboBox<String> fileComboBox = new ComboBox<>();
        fileComboBox.getItems().add("file1.txt");

        MediatorController mediatorControllerSpy = Mockito.spy(mediatorController);

        List<String> mockFiles = Arrays.asList("file1.txt", "file2.txt");
        doReturn(mockFiles).when(mediatorControllerSpy).listFilesInDirectory(any());

        mediatorControllerSpy.updateFileComboBox(fileComboBox);

        assertEquals(2, fileComboBox.getItems().size());
        assertTrue(fileComboBox.getItems().contains("file1.txt"));
        assertTrue(fileComboBox.getItems().contains("file2.txt"));
      });

      sleep(100); // Allow JavaFX to process events
    }

    private void sleep(long millis) {
      try {
        Thread.sleep(millis);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }
}
