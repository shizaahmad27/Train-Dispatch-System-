package edu.ntnu.stud.controller.mediatorControllerTests;

import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.model.exception.NullArgumentException;
import javafx.scene.control.ComboBox;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import java.io.File;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MediatorControllerTest {

  private static final String VALID_DIR_PATH = "src/test/resources/textFiles";
  private static final String INVALID_DIR_PATH = "invalid/path";

  private MediatorController mediatorController;

  @BeforeAll
  static void setupAll() {
    // Create test directories and files if needed
    new File(VALID_DIR_PATH).mkdirs();
    try {
      new File(VALID_DIR_PATH + "/file1.txt").createNewFile();
      new File(VALID_DIR_PATH + "/file2.txt").createNewFile();
      new File(VALID_DIR_PATH + "/file3.log").createNewFile();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @AfterAll
  static void tearDownAll() {
    // Cleanup test directories and files if needed
    new File(VALID_DIR_PATH + "/file1.txt").delete();
    new File(VALID_DIR_PATH + "/file2.txt").delete();
    new File(VALID_DIR_PATH + "/file3.log").delete();
    new File(VALID_DIR_PATH).delete();
  }

  @BeforeEach
  void setup() {
    mediatorController = new MediatorController(VALID_DIR_PATH);
  }

  @Nested
  @DisplayName("Tests for the constructor")
  class ConstructorTests {

    @Test
    @DisplayName("Should create MediatorController with valid directory path")
    void testConstructorWithValidPath() {
      assertDoesNotThrow(() -> new MediatorController(VALID_DIR_PATH));
    }

    @Test
    @DisplayName("Should throw exception for invalid directory path")
    void testConstructorWithInvalidPath() {
      assertThrows(NullArgumentException.class, () -> new MediatorController(INVALID_DIR_PATH));
    }
  }

  @Nested
  @DisplayName("Tests for the updateFileComboBox method")
  class UpdateFileComboBoxTests {

    private ComboBox<String> fileComboBox;

    @BeforeEach
    void setup() {
      fileComboBox = new ComboBox<>();
    }

    @Test
    @DisplayName("Should update ComboBox with .txt files")
    void testUpdateFileComboBox() {
      mediatorController.updateFileComboBox(fileComboBox);
      assertTrue(fileComboBox.getItems().contains("file1.txt"));
      assertTrue(fileComboBox.getItems().contains("file2.txt"));
      assertFalse(fileComboBox.getItems().contains("file3.log"));
    }

    @Test
    @DisplayName("Should not add duplicate entries")
    void testUpdateFileComboBoxNoDuplicates() {
      fileComboBox.getItems().add("file1.txt");
      mediatorController.updateFileComboBox(fileComboBox);
      long count = fileComboBox.getItems().stream().filter("file1.txt"::equals).count();
      assertEquals(1, count);
    }
  }

  @Nested
  @DisplayName("Tests for the listFilesInDirectory method")
  class ListFilesInDirectoryTests {

    @Test
    @DisplayName("Should list .txt files")
    void testListFilesInDirectory() {
      List<String> files = mediatorController.listFilesInDirectory(name -> name.endsWith(".txt"));
      assertTrue(files.contains("file1.txt"));
      assertTrue(files.contains("file2.txt"));
      assertFalse(files.contains("file3.log"));
    }

    @Test
    @DisplayName("Should return empty list for non-matching files")
    void testListFilesInDirectoryNoMatch() {
      List<String> files = mediatorController.listFilesInDirectory(name -> name.endsWith(".doc"));
      assertTrue(files.isEmpty());
    }
  }

  @Nested
  @DisplayName("Tests for the createFolder method")
  class CreateFolderTests {

    @Test
    @DisplayName("Should create folder from valid path")
    void testCreateFolder() {
      File folder = mediatorController.createFolder();
      assertTrue(folder.exists());
      assertTrue(folder.isDirectory());
    }
  }

  @Nested
  @DisplayName("Integration Tests")
  class IntegrationTests {

    @Test
    @DisplayName("Should update ComboBox with filtered files")
    void testIntegrationUpdateComboBox() {
      ComboBox<String> fileComboBox = new ComboBox<>();
      mediatorController.updateFileComboBox(fileComboBox);

      assertAll(
              () -> assertTrue(fileComboBox.getItems().contains("file1.txt")),
              () -> assertTrue(fileComboBox.getItems().contains("file2.txt")),
              () -> assertFalse(fileComboBox.getItems().contains("file3.log"))
      );
    }
  }
}
