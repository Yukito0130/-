package com.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ExpenseStore {
    private static final ObservableList<Expense> expenses = FXCollections.observableArrayList();

    public static ObservableList<Expense> getExpenses() {
        return expenses;
    }
}
