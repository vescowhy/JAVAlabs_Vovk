package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class AppConfig {

    // Убираем initMethod и destroyMethod, так как их нет в Pet классе
    @Bean(name = "petBean")
    public Pet pet() {
        Pet pet = new Pet();
        pet.setName("Шарик");
        pet.setType("Собака");
        return pet;
    }

    @Bean(name = "carBean")
    public Car car() {
        Car car = new Car();
        car.setModel("BMW X5");
        car.setColor("Белый");
        car.setYear(2022);
        return car;
    }

    @Bean(name = "employeeBean")
    public Employee employee() {
        // Создаем Employee через конструктор с зависимостями
        Employee employee = new Employee(car(), pet());
        employee.setName("Петр");
        employee.setAge(35);
        return employee;
    }

    // Создаем отдельный класс для демонстрации init/destroy методов через конфиг
    @Bean(name = "manualPet", initMethod = "customInit", destroyMethod = "customDestroy")
    public ManualPet createManualPet() {
        ManualPet manualPet = new ManualPet();
        manualPet.setName("Тузик");
        manualPet.setType("Пёс");
        return manualPet;
    }

    @Bean
    public String companyName(@Value("${company.name:IT Company}") String name) {
        return "Компания: " + name;
    }
}

// Отдельный класс для демонстрации lifecycle методов через конфиг
class ManualPet {
    private String name;
    private String type;

    public ManualPet() {
        System.out.println(">>> ManualPet: конструктор вызван");
    }

    // Метод должен быть public void без параметров
    public void customInit() {
        System.out.println(">>> ManualPet: customInit() - инициализация через конфиг");
    }

    // Метод должен быть public void без параметров
    public void customDestroy() {
        System.out.println(">>> ManualPet: customDestroy() - уничтожение через конфиг");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "ManualPet{name='" + name + "', type='" + type + "'}";
    }
}