package com.example;

import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class HerbaController {

    @FXML
    private TableView<Herba> herbaTable;

    @FXML
    private TableColumn<Herba, Integer> idCol;

    @FXML
    private TableColumn<Herba, String> nameCol;

    List<Herba> herbaList;

    @FXML
    void onClickAboutButton(ActionEvent event) {

    }

    @FXML
    void onClickExitButton(ActionEvent event) {

    }

}
