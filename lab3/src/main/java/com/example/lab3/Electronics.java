package com.example.lab3;

public class Electronics extends Product {
    private String brand;

    public Electronics(String name, double weight, String brand) {
        super(name, weight);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public String toString() {
        return super.toString() + " [Бренд: " + brand + "]";
    }
}