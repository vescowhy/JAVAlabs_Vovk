package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Value("${car.model:Toyota Camry}")
    private String model;

    @Value("${car.color:Черный}")
    private String color;

    @Value("${car.year:2020}")
    private int year;

    // Конструктор
    public Car() {
        System.out.println(">>> Car: конструктор вызван");
    }

    // Метод инициализации
    @PostConstruct
    public void init() {
        System.out.println(">>> Car: init method, создан " + model + " " + color);
    }

    // Метод уничтожения
    @PreDestroy
    public void destroy() {
        System.out.println(">>> Car: destroy method, " + model + " уничтожен");
    }

    // Сеттеры с диагностикой
    public void setModel(String model) {
        System.out.println(">>> Car: setModel() called with: " + model);
        this.model = model;
    }

    public void setColor(String color) {
        System.out.println(">>> Car: setColor() called with: " + color);
        this.color = color;
    }

    public void setYear(int year) {
        System.out.println(">>> Car: setYear() called with: " + year);
        this.year = year;
    }

    // Геттеры
    public String getModel() { return model; }
    public String getColor() { return color; }
    public int getYear() { return year; }

    // Методы
    public void startEngine() {
        System.out.println("Двигатель автомобиля " + model + " завелся");
    }

    public void drive() {
        System.out.println("Автомобиль " + model + " едет");
    }

    @Override
    public String toString() {
        return "Car{model='" + model + "', color='" + color + "', year=" + year + "}";
    }
}