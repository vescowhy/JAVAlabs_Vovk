package com.example.lab3;

public class Furniture extends Product {
    private String material;

    public Furniture(String name, double weight, String material) {
        super(name, weight);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String toString() {
        return super.toString() + " [Материал: " + material + "]";
    }
}