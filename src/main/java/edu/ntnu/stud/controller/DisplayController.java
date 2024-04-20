package edu.ntnu.stud.controller;

import edu.ntnu.stud.view.ChaosGameDisplay;
import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;

public class DisplayController {
    private ChaosGameDisplay view;


    private ComboBox<String> myComboBox;

    public DisplayController(ChaosGameDisplay view) {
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
