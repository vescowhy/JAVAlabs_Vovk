package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Employee {

    @Value("${employee.name:Иван}")
    private String name;

    @Value("${employee.age:30}")
    private int age;

    private final Car car;
    private final Pet pet;

    // DI через конструктор с @Qualifier (если бы было несколько реализаций)
    @Autowired
    public Employee(@Qualifier("car") Car car, @Qualifier("pet") Pet pet) {
        System.out.println(">>> Employee: конструктор вызван");
        this.car = car;
        this.pet = pet;
    }

    // Метод инициализации
    @PostConstruct
    public void init() {
        System.out.println(">>> Employee: init method, создан " + name + ", возраст: " + age);
    }

    // Метод уничтожения
    @PreDestroy
    public void destroy() {
        System.out.println(">>> Employee: destroy method, " + name + " уничтожен");
    }

    // Сеттеры с диагностикой
    public void setName(String name) {
        System.out.println(">>> Employee: setName() called with: " + name);
        this.name = name;
    }

    public void setAge(int age) {
        System.out.println(">>> Employee: setAge() called with: " + age);
        this.age = age;
    }

    // Геттеры
    public String getName() { return name; }
    public int getAge() { return age; }
    public Car getCar() { return car; }
    public Pet getPet() { return pet; }

    public String getInfo() {
        return "Employee: " + name + ", возраст: " + age +
                ", автомобиль: " + car + ", питомец: " + pet;
    }
}