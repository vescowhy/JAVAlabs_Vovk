package com.example.lab3;

public abstract class Product implements Stockable {
    private String name;
    private double weight;

    public Product(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    @Override
    public void goToWarehouse(Warehouse warehouse) {
        warehouse.store(this);
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return name + " (вес: " + weight + " кг)";
    }
}