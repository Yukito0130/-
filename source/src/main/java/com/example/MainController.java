package com.example;

import java.io.IOException;
import java.util.*;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class MainController {
    @FXML
    private ListView<Expense> resultListView;

    @FXML
    private Button saveButton;

    @FXML
    private Button categoryButton;

    @FXML
    private Label numberLabel;

    @FXML
    private Button doubleZeroInputButton;

    @FXML
    private Button zeroInputButton;

    @FXML
    private Button oneInputButton;

    @FXML
    private Button twoInputButton;

    @FXML
    private Button threeInputButton;

    @FXML
    private Button fourInputButton;

    @FXML
    private Button fiveInputButton;

    @FXML
    private Button sixInputButton;

    @FXML
    private Button sevenInputButton;

    @FXML
    private Button eightInputButton;

    @FXML
    private Button nineInputButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button graphButton;

    @FXML
    private Button calendarButton;

    private Category selectedCategory;

    private final StringBuilder amountBuffer = new StringBuilder();
    private boolean isFirstInput = true;

    @FXML
    private void initialize() {
        resultListView.setItems(ExpenseStore.getExpenses());
        oneInputButton.setOnAction((e) -> appendNumber(1));
        twoInputButton.setOnAction((e) -> appendNumber(2));
        threeInputButton.setOnAction((e) -> appendNumber(3));
        fourInputButton.setOnAction((e) -> appendNumber(4));
        fiveInputButton.setOnAction((e) -> appendNumber(5));
        sixInputButton.setOnAction((e) -> appendNumber(6));
        sevenInputButton.setOnAction((e) -> appendNumber(7));
        eightInputButton.setOnAction((e) -> appendNumber(8));
        nineInputButton.setOnAction((e) -> appendNumber(9));
        zeroInputButton.setOnAction((e) -> appendNumber(0));
        doubleZeroInputButton.setOnAction((e) -> appendDoubleZero());
        saveButton.setOnAction((e) -> saveNumber());
        deleteButton.setOnAction((e) -> deleteNumber());
        categoryButton.setOnAction((e) -> selectCategory());
        graphButton.setOnAction((e) -> goGraph());
        calendarButton.setOnAction(e -> goCalendar());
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

    private void appendDoubleZero() {
        if(isFirstInput) {
            amountBuffer.setLength(0);
            isFirstInput = false;
        }
        amountBuffer.append("00");
        numberLabel.setText(amountBuffer.toString());
    }

    private void  appendNumber(int digit) {
        if(isFirstInput) {
            amountBuffer.setLength(0);
            isFirstInput = false;
        }
        amountBuffer.append(digit);
        numberLabel.setText(amountBuffer.toString());
    }

    private void deleteNumber() {
        if(amountBuffer != null && amountBuffer.length() > 0) {
            amountBuffer.deleteCharAt(amountBuffer.length() - 1);
            numberLabel.setText(amountBuffer.toString());
        }
    }

    private void selectCategory() {
        ChoiceDialog<Category> dialog = new ChoiceDialog<>(Category.FOOD, Category.values());
        dialog.setTitle("カテゴリ選択");
        dialog.setHeaderText("カテゴリを選択してください");
        dialog.setContentText("カテゴリ：");

        Optional<Category> choiceCtgResult = dialog.showAndWait();

        choiceCtgResult.ifPresent(category -> {
            selectedCategory = category;
            categoryButton.setText(category.getLabel());
        });
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("入力エラー");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void saveNumber() {
        if(amountBuffer.isEmpty() && selectedCategory == null) {
            showAlert("金額の入力とカテゴリの選択をしてください");
            return;
        }

        if(amountBuffer == null || amountBuffer.isEmpty()) {
            showAlert("金額を入力してください");
            return;
        }

        if (selectedCategory == null) {
            showAlert("カテゴリを選択してください");
            return;
        }

        int amount = Integer.parseInt(amountBuffer.toString());

        ExpenseStore.getExpenses().add(new Expense(selectedCategory, amount));

        amountBuffer.setLength(0);
        numberLabel.setText("収支記録");
        categoryButton.setText("カテゴリ");
        selectedCategory = null;
        isFirstInput = true;
    }
}
