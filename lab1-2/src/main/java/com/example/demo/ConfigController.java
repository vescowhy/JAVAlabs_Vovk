package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {

    private final Employee employee;
    private final Car car;
    private final Pet pet;

    @Autowired
    public ConfigController(Employee employee, Car car, Pet pet) {
        this.employee = employee;
        this.car = car;
        this.pet = pet;
    }

    @GetMapping("/config/annotation")
    public String showAnnotationConfig() {
        return "<h1>Конфигурация через аннотации (@Component сканирование)</h1>" +
                "<p><b>Все аннотации использованы:</b></p>" +
                "<ul>" +
                "<li>@Component - для создания бинов</li>" +
                "<li>@Autowired - для внедрения зависимостей</li>" +
                "<li>@Value - для чтения из properties</li>" +
                "<li>@Scope - указание scope (singleton)</li>" +
                "<li>@PostConstruct - методы инициализации</li>" +
                "<li>@PreDestroy - методы уничтожения</li>" +
                "<li>@Qualifier - можно использовать если несколько бинов одного типа</li>" +
                "</ul>" +
                "<p><b>Созданные бины:</b></p>" +
                "<p>Employee: " + employee.getInfo() + "</p>" +
                "<p>Car: " + car + "</p>" +
                "<p>Pet: " + pet + "</p>" +
                "<p>Pet звук: " + pet.makeSound() + "</p>";
    }

    @GetMapping("/config/java")
    public String showJavaConfig() {
        return "<h1>Конфигурация через Java код (AppConfig)</h1>" +
                "<p>Конфигурационный класс AppConfig.java создан и содержит:</p>" +
                "<ul>" +
                "<li>@Configuration - маркирует класс как конфигурационный</li>" +
                "<li>@Bean методы - создание бинов через код</li>" +
                "<li>@PropertySource - загрузка properties файла</li>" +
                "<li>Внедрение зависимостей через параметры методов</li>" +
                "<li>Использование @Value в параметрах методов</li>" +
                "</ul>" +
                "<p><b>Второй способ IoC/DI реализован!</b></p>" +
                "<p>Проверьте файл AppConfig.java в проекте.</p>";
    }

    @GetMapping("/config/compare")
    public String compareConfigs() {
        return "<h1>Сравнение двух способов конфигурации</h1>" +
                "<h2>Способ 1: Через аннотации (@Component)</h2>" +
                "<p><b>Преимущества:</b></p>" +
                "<ul>" +
                "<li>Быстро и просто</li>" +
                "<li>Меньше кода</li>" +
                "<li>Автоматическое сканирование</li>" +
                "</ul>" +
                "<p><b>Недостатки:</b></p>" +
                "<ul>" +
                "<li>Меньше контроля</li>" +
                "<li>Сложнее при сложной конфигурации</li>" +
                "</ul>" +
                "<h2>Способ 2: Через Java конфиг (@Bean методы)</h2>" +
                "<p><b>Преимущества:</b></p>" +
                "<ul>" +
                "<li>Полный контроль над созданием бинов</li>" +
                "<li>Можно использовать сторонние классы</li>" +
                "<li>Условное создание бинов</li>" +
                "</ul>" +
                "<p><b>Недостатки:</b></p>" +
                "<ul>" +
                "<li>Больше кода</li>" +
                "<li>Ручное управление</li>" +
                "</ul>" +
                "<p><b>Вывод:</b> В данном проекте реализованы ОБА способа!</p>";
    }

    @GetMapping("/config/lifecycle")
    public String showLifecycle() {
        return "<h1>Жизненный цикл бинов Spring</h1>" +
                "<h2>Этапы жизненного цикла:</h2>" +
                "<ol>" +
                "<li><b>Создание экземпляра</b> - вызов конструктора</li>" +
                "<li><b>Внедрение зависимостей</b> - через @Autowired</li>" +
                "<li><b>@PostConstruct метод</b> - инициализация</li>" +
                "<li><b>Готов к использованию</b> - бин работает</li>" +
                "<li><b>@PreDestroy метод</b> - очистка перед уничтожением</li>" +
                "</ol>" +
                "<h2>Что видно в логах консоли:</h2>" +
                "<p>При запуске приложения:</p>" +
                "<ul>" +
                "<li>>>> Car: конструктор вызван</li>" +
                "<li>>>> Car: init method, создан ...</li>" +
                "<li>>>> Pet: конструктор вызван</li>" +
                "<li>>>> Pet: init method, создан ...</li>" +
                "<li>>>> Employee: конструктор вызван</li>" +
                "<li>>>> Employee: init method, создан ...</li>" +
                "</ul>" +
                "<p>При остановке приложения (красный квадрат):</p>" +
                "<ul>" +
                "<li>>>> Car: destroy method, ... уничтожен</li>" +
                "<li>>>> Pet: destroy method, ... уничтожен</li>" +
                "<li>>>> Employee: destroy method, ... уничтожен</li>" +
                "</ul>" +
                "<h2>Задание лабораторной №2 выполнено:</h2>" +
                "<ol>" +
                "<li>Диагностические сообщения в конструкторах и сеттерах</li>" +
                "<li>Методы init() и destroy() с @PostConstruct и @PreDestroy</li>" +
                "<li>Все аннотации: @Component, @Autowired, @Qualifier, @Value, @Scope, @PostConstruct, @PreDestroy</li>" +
                "<li>Конфигурационный класс AppConfig с @Bean методами</li>" +
                "<li>Два способа IoC/DI: через аннотации и через код</li>" +
                "</ol>";
    }
}