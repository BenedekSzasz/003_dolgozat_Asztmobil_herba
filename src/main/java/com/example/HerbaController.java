/*
* File: HerbaController.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft II-N
* Date: 2026-12-10
* Github: https://github.com/BenedekSzasz
* Licenc: MIT
*/

package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class HerbaController {

    @FXML
    private TableView<Herba> herbaTable;

    @FXML
    private TableColumn<Herba, Integer> idCol;

    @FXML
    private TableColumn<Herba, String> nameCol;

    List<Herba> herbaList;

    @FXML
    @SuppressWarnings("unused")
    private void initialize() {
        System.out.println("initializing.....");
        initCols();
        initTable();
    }

    private void initCols() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
    }

    private void initTable() {
        HerbaRepository herbaRep = new HerbaRepository();
        herbaList = herbaRep.findAll();
        herbaTable.getItems().addAll(herbaList);
    }

    @FXML
    @SuppressWarnings("unused")
    void onClickAboutButton(ActionEvent event) {
        showAbout();
    }

    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("herba");
        alert.setContentText("Készítette: Szász Benedek\n2026-12-10\nVerzió: 0.0.1\nSZOFT II-N");
        alert.initOwner(App.currentStage);
        alert.showAndWait();
    }

    @FXML
    @SuppressWarnings("unused")
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

}
