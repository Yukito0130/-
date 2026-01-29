package com.example;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Expense {
    private final Category category;
    private final int amount;
    private final LocalDateTime saveTime;
    private final LocalDate saveDate;

    public Expense(Category category, int amount) {
        this.category = category;
        this.amount = amount;
        this.saveTime = LocalDateTime.now();
        this.saveDate = saveTime.toLocalDate();
    }

    public Category getCategory() {
        return category;
    }

    public int getAmount() {
        return amount;
    }

    public LocalDateTime getSaveTime() {
        return saveTime;
    }

    public LocalDate getSaveDate() {
        return saveDate;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        return category.getLabel() + ": " + amount + " 円" + " (" +saveTime.format(formatter) + ")";
    }
}