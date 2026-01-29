package com.example;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class GraphController {

    @FXML
    private PieChart pieChart;

    @FXML
    private Button mainButton;

    @FXML
    private Button calendarButton;

    @FXML
    private void initialize() {
        mainButton.setOnAction(e -> goMain());
        calendarButton.setOnAction(e -> goCalendar());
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

    private void goCalendar() {
        try {
            FXMLLoader calendarLoader = new FXMLLoader(getClass().getResource("calendar.fxml"));
            Parent calendarRoot = calendarLoader.load();

            Stage calendarStage = (Stage) calendarButton.getScene().getWindow();
            calendarStage.setScene(new Scene(calendarRoot));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void setExpenses() {
        List<Expense> expenses = ExpenseStore.getExpenses();
        Map<Category, Integer> sumByCategory = expenses.stream().collect(Collectors.groupingBy(Expense::getCategory, Collectors.summingInt(Expense::getAmount)));

        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();

        for (Map.Entry<Category, Integer> entry : sumByCategory.entrySet()) {
            pieData.add(
                new PieChart.Data(
                    entry.getKey().getLabel(),
                    entry.getValue()
                )
            );
        }

        pieChart.setData(pieData);
    }
}
