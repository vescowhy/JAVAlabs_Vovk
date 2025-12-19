package com.example.lab3;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Warehouse warehouse = context.getBean(Warehouse.class);

        System.out.println("=== НАЧАЛО РАБОТЫ СО СКЛАДОМ ===\n");

        // Создаем товары
        Box box1 = new Box("Коробка с книгами", 5.0, "Книги");
        Furniture chair = new Furniture("Стул", 3.5, "Дерево");
        Electronics tv = new Electronics("Телевизор", 15.0, "Samsung");
        Box box2 = new Box("Коробка с одеждой", 2.0, "Одежда");

        // Размещаем товары на складе
        System.out.println("=== РАЗМЕЩЕНИЕ ТОВАРОВ НА СКЛАДЕ ===");
        box1.goToWarehouse(warehouse);
        chair.goToWarehouse(warehouse);
        tv.goToWarehouse(warehouse);
        box2.goToWarehouse(warehouse);

        System.out.println("\nВсего товаров на складе: " + warehouse.getTotalItems());

        // Демонстрация различных сценариев

        System.out.println("\n\n=== ДЕМОНСТРАЦИЯ 1: Успешное получение товара ===");
        try {
            Product taken = warehouse.takeProduct("Стул", "Иванов И.И.");
            System.out.println("Взятый товар: " + taken);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n\n=== ДЕМОНСТРАЦИЯ 2: Получение несуществующего товара (исключение) ===");
        try {
            warehouse.takeProduct("Стол", "Петров П.П.");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n\n=== ДЕМОНСТРАЦИЯ 3: Получение товара по весу ===");
        try {
            Product taken = warehouse.takeProductByWeight(10.0, "Сидоров С.С.");
            System.out.println("Взятый товар по весу: " + taken);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n\n=== ДЕМОНСТРАЦИЯ 4: Around advice с изменением аргументов ===");
        try {
            // Добавим еще товаров для демонстрации
            for (int i = 1; i <= 5; i++) {
                new Box("Коробка " + i, i * 2.0, "Разное").goToWarehouse(warehouse);
            }

            System.out.println("Товаров на складе перед взятием: " + warehouse.getTotalItems());

            // Запрашиваем больше, чем разрешено в around advice
            var products = warehouse.takeMultipleProducts(15, "Большая компания");
            System.out.println("Взято товаров: " + products.size());

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n\n=== ДЕМОНСТРАЦИЯ 5: Around advice с обработкой исключения ===");
        try {
            // Пытаемся взять больше, чем есть
            warehouse.takeMultipleProducts(10, "ООО 'Много'");
        } catch (Exception e) {
            System.out.println("Исключение в main: " + e.getMessage());
        }

        System.out.println("\n\n=== ИТОГОВОЕ СОСТОЯНИЕ СКЛАДА ===");
        System.out.println("Осталось товаров на складе: " + warehouse.getTotalItems());

        // Покажем оставшиеся товары
        System.out.println("Оставшиеся товары:");
        for (Product product : warehouse.getAllProducts()) {
            System.out.println("  - " + product);
        }

        context.close();
    }
}