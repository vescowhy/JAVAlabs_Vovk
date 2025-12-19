package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")  // Указываем scope (singleton по умолчанию, но показываем явно)
public class Pet {

    @Value("${pet.name:Бобик}")  // Значение из properties или по умолчанию
    private String name;

    @Value("${pet.type:Собака}")
    private String type;

    // Конструктор
    public Pet() {
        System.out.println(">>> Pet: конструктор вызван");
    }

    // Метод инициализации (вызывается после внедрения зависимостей)
    @PostConstruct
    public void init() {
        System.out.println(">>> Pet: init method, создан " + name + " (" + type + ")");
    }

    // Метод уничтожения (вызывается перед удалением бина)
    @PreDestroy
    public void destroy() {
        System.out.println(">>> Pet: destroy method, " + name + " уничтожен");
    }

    // Сеттеры с диагностикой
    public void setName(String name) {
        System.out.println(">>> Pet: setName() called with: " + name);
        this.name = name;
    }

    public void setType(String type) {
        System.out.println(">>> Pet: setType() called with: " + type);
        this.type = type;
    }

    // Геттеры
    public String getName() { return name; }
    public String getType() { return type; }

    public String makeSound() {
        if ("Собака".equals(type)) {
            return "Гав-гав!";
        } else if ("Кошка".equals(type)) {
            return "Мяу!";
        } else {
            return "Издает звук!";
        }
    }

    @Override
    public String toString() {
        return "Pet{name='" + name + "', type='" + type + "'}";
    }
}