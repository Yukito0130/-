package com.example;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class CalendarController {

    @FXML
    private DatePicker calendar;

    @FXML
    private Button mainButton;

    @FXML
    private Button graphButton;

    @FXML
    private ListView<Expense> resultListView;

    @FXML
    private void initialize() {
        calendar.setEditable(false);
        calendar.setOpacity(0);
        calendar.setLayoutY(214);
        calendar.setLayoutX(250);  
        Platform.runLater(() -> calendar.show());
        calendar.setOnHidden(e -> {Platform.runLater(() -> calendar.show());});
        mainButton.setOnAction(e -> goMain());
        graphButton.setOnAction(e -> goGraph());
        calendar.setValue(LocalDate.now());
        calendar.valueProperty().addListener((obs, oldDate, newDate) -> {showExpensesByDate(newDate);});
        showExpensesByDate(LocalDate.now());
    }

    private void showExpensesByDate(LocalDate date) {
        List<Expense> filtered = ExpenseStore.getExpenses()
            .stream()
            .filter(e -> e.getSaveDate().equals(date))
            .toList();

        resultListView.setItems(
            FXCollections.observableArrayList(filtered)
        );
    }
    
    private void goMain() {
        try {
            FXMLLoader mainLoader = new FXMLLoader(getClass().getResource("main.fxml"));
            Parent mainRoot = mainLoader.load();

            Stage mainStage = (Stage) mainButton.getScene().getWindow();
            mainStage.setScene(new Scene(mainRoot));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    private void goGraph() {
        try {
            FXMLLoader graphLoader = new FXMLLoader(getClass().getResource("graph.fxml"));
            Parent graphRoot = graphLoader.load();

            GraphController graphController = graphLoader.getController();

            graphController.setExpenses();
            
            Stage graphStage = (Stage) graphButton.getScene().getWindow();
            graphStage.setScene(new Scene(graphRoot));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }
}
