package com.example.lab3;

public class Box extends Product {
    private String contents;

    public Box(String name, double weight, String contents) {
        super(name, weight);
        this.contents = contents;
    }

    public String getContents() {
        return contents;
    }

    @Override
    public String toString() {
        return super.toString() + " [Содержимое: " + contents + "]";
    }
}