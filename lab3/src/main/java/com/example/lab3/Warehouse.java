package com.example.lab3;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("singleton")
public class Warehouse {
    private final List<Product> storedProducts = new ArrayList<>();
    private int totalItems = 0;

    public void store(Product product) {
        storedProducts.add(product);
        totalItems++;
        System.out.println("На склад добавлен: " + product.getName());
    }

    public Product takeProduct(String productName, String takenBy) {
        if (storedProducts.isEmpty()) {
            throw new IllegalStateException("Склад пуст!");
        }

        for (int i = 0; i < storedProducts.size(); i++) {
            Product product = storedProducts.get(i);
            if (product.getName().equals(productName)) {
                storedProducts.remove(i);
                totalItems--;
                System.out.println(takenBy + " взял: " + product.getName());
                return product;
            }
        }

        throw new IllegalArgumentException("Товар '" + productName + "' не найден на складе!");
    }

    public Product takeProductByWeight(double maxWeight, String takenBy) {
        if (storedProducts.isEmpty()) {
            throw new IllegalStateException("Склад пуст!");
        }

        for (Product product : storedProducts) {
            if (product.getWeight() <= maxWeight) {
                storedProducts.remove(product);
                totalItems--;
                System.out.println(takenBy + " взял товар по весу: " + product.getName());
                return product;
            }
        }

        throw new IllegalStateException("Нет товаров с весом до " + maxWeight + " кг!");
    }

    public List<Product> takeMultipleProducts(int quantity, String takenBy) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным!");
        }

        if (storedProducts.size() < quantity) {
            throw new IllegalStateException("На складе недостаточно товаров! Запрошено: " +
                    quantity + ", доступно: " + storedProducts.size());
        }

        List<Product> taken = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            Product product = storedProducts.remove(0);
            totalItems--;
            taken.add(product);
            System.out.println(takenBy + " взял: " + product.getName());
        }

        return taken;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(storedProducts);
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void clearWarehouse() {
        storedProducts.clear();
        totalItems = 0;
        System.out.println("Склад очищен");
    }
}