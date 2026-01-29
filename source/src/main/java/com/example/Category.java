package com.example;

public enum Category {
    FOOD("食費"),
    TRANSPORT("交通費"),
    FUN("娯楽"),
    DAILY("日用品"),
    OTHER("その他");

    private final String ctgLabel;

    Category(String ctgLabel) {
        this.ctgLabel = ctgLabel;
    }

    public String getLabel() {
        return ctgLabel;
    }

    @Override
    public String toString() {
        return ctgLabel;
    }
}
