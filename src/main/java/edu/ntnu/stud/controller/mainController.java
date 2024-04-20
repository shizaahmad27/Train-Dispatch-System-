package edu.ntnu.stud.controller;

import edu.ntnu.stud.view.DisplayPage;
import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;

public class mainController {
    private DisplayPage view;


    private ComboBox<String> myComboBox;

    public mainController(DisplayPage view) {
        this.view = view;
        initialize();
    }

    private void initialize( ) {
        myComboBox.setItems(FXCollections.observableArrayList("Option 1", "Option 2", "Option 3"));

        // Set a listener for selection changes
        myComboBox.setOnAction(event -> {
            String selected = myComboBox.getSelectionModel().getSelectedItem();
            System.out.println("Selected item: " + selected);
        });
    }
}
