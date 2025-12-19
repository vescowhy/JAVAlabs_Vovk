package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/")
    public String home() {
        return """
            <h1>Лабораторная работа №1, 2</h1>
            <p>IoC и DI с аннотациями и кодом</p>
            <p>Доступные маршруты:</p>
            <ul>
                <li><a href="/">Главная</a></li>
                <li><a href="/hello">/hello</a> - Hello world!</li>
                <li><a href="/hello?name=John">/hello?name=John</a></li>
                <li><a href="/about">/about</a> - about us</li>
                <li><a href="/options">/options</a> - options</li>
                <li><a href="/options?option=test">/options?option=test</a></li>
                <hr>
                <li><a href="/employee">/employee</a> - Employee (1 лаба)</li>
                <li><a href="/config/annotation">/config/annotation</a> - Конфиг через аннотации</li>
                <li><a href="/config/java">/config/java</a> - Конфиг через Java код</li>
                <li><a href="/config/compare">/config/compare</a> - Сравнение способов</li>
                <li><a href="/config/lifecycle">/config/lifecycle</a> - Жизненный цикл</li>
            </ul>
            <p><b>Задание:</b> Смотреть логи в консоли IDEA для lifecycle методов</p>
            """;
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", required = false) String name) {
        if (name != null && !name.isEmpty()) {
            return "Hello " + name + "!";
        } else {
            return "Hello world!";
        }
    }

    @GetMapping("/about")
    public String about() {
        return "about us";
    }

    @GetMapping("/options")
    public String options(@RequestParam(value = "option", required = false) String option) {
        if (option != null && !option.isEmpty()) {
            return "not an option";
        } else {
            return "options";
        }
    }
}