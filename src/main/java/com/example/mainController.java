package com.example;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class mainController {
    @FXML private TableView<koltseg> table;
    @FXML private TableColumn<koltseg, Integer> idCol;
    @FXML private TableColumn<koltseg, String> chefNameCol;
    @FXML private TableColumn<koltseg, String> dateCol;
    @FXML private TableColumn<koltseg, String> catCol;
    @FXML private TableColumn<koltseg, Integer> amountCol;
    @FXML private TableColumn<koltseg, String> commentCol;

    @FXML private TextField chefNameField;
    @FXML private TextField dateField;
    @FXML private TextField catField;
    @FXML private TextField amountField;
    @FXML private TextField commentField;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        chefNameCol.setCellValueFactory(new PropertyValueFactory<>("chefName"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("datum"));
        catCol.setCellValueFactory(new PropertyValueFactory<>("kategoria"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("osszeg"));
        commentCol.setCellValueFactory(new PropertyValueFactory<>("megjegyzes"));

        refreshTable();
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(storage.readAll()));
    }

    @FXML
    void onAddClick() {
        List<koltseg> aktualis = storage.readAll();
        int ujId = aktualis.isEmpty() ? 1 : aktualis.get(aktualis.size() - 1).getId() + 1;

        koltseg uj = new koltseg(
            ujId,
            chefNameField.getText(),
            dateField.getText(),
            catField.getText(),
            Integer.parseInt(amountField.getText()),
            commentField.getText()
        );

        storage.save(uj);
        chefNameField.clear();
        dateField.clear();
        catField.clear();
        amountField.clear();
        commentField.clear();
        
        refreshTable();
    }
}