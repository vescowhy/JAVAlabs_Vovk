package com.example.lab3;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class WarehouseAspect {

    @Before("execution(* com.example.lab3.Warehouse.takeProduct(..))")
    public void beforeTakingProduct(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("\n=== BEFORE ADVICE ===");
        System.out.println("Метод: " + methodName);
        System.out.println("Аргументы: " + Arrays.toString(args));
        System.out.println("Попытка взять товар со склада...");
    }

    @AfterReturning(
            pointcut = "execution(* com.example.lab3.Warehouse.takeProduct(..))",
            returning = "result"
    )
    public void afterReturningProduct(JoinPoint joinPoint, Object result) {
        System.out.println("\n=== AFTER RETURNING ADVICE ===");
        System.out.println("Метод успешно выполнен!");
        System.out.println("Взятый товар: " + result);
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.lab3.Warehouse.takeProduct(..))",
            throwing = "exception"
    )
    public void afterThrowingException(JoinPoint joinPoint, Exception exception) {
        System.out.println("\n=== AFTER THROWING ADVICE ===");
        System.out.println("Произошла ошибка при выполнении метода!");
        System.out.println("Исключение: " + exception.getMessage());
        System.out.println("Можно выполнить дополнительную логику обработки ошибки...");
    }

    // After (finally) advice
    @After("execution(* com.example.lab3.Warehouse.takeProduct(..))")
    public void afterFinally(JoinPoint joinPoint) {
        System.out.println("\n=== AFTER (FINALLY) ADVICE ===");
        System.out.println("Метод завершил выполнение (независимо от результата)");
    }

    // Around advice - демонстрация изменения результата и обработки ошибок
    @Around("execution(* com.example.lab3.Warehouse.takeMultipleProducts(..))")
    public Object aroundTakeMultiple(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("\n=== AROUND ADVICE - НАЧАЛО ===");

        // Получаем аргументы метода
        Object[] args = joinPoint.getArgs();
        System.out.println("Аргументы метода: " + Arrays.toString(args));

        // Модифицируем аргументы (пример)
        if (args.length > 0 && args[0] instanceof Integer) {
            int quantity = (int) args[0];
            if (quantity > 10) {
                System.out.println("Запрошено слишком много товаров (" + quantity + "), ограничиваем до 3");
                args[0] = 3; // Изменяем аргумент
            }
        }

        try {
            // Выполняем основной метод с модифицированными аргументами
            Object result = joinPoint.proceed(args);

            System.out.println("Метод успешно выполнен!");

            // Можем модифицировать результат
            if (result instanceof java.util.List) {
                System.out.println("Было взято товаров: " + ((java.util.List<?>) result).size());
            }

            System.out.println("=== AROUND ADVICE - КОНЕЦ (успешно) ===");
            return result;

        } catch (Exception e) {
            System.out.println("В методе произошло исключение: " + e.getMessage());

            // Можем обработать или изменить исключение
            if (e instanceof IllegalStateException) {
                System.out.println("Перехватываем IllegalStateException и возвращаем пустой список");
                return new java.util.ArrayList<>();
            }

            // Пробрасываем исключение дальше
            throw e;
        }
    }

    // Дополнительный before для другого метода
    @Before("execution(* com.example.lab3.Warehouse.takeProductByWeight(..))")
    public void beforeTakingByWeight(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        System.out.println("\n=== BEFORE ADVICE для takeProductByWeight ===");
        System.out.println("Попытка взять товар по весу до " + args[0] + " кг, берет: " + args[1]);
    }

    // После получения любого товара (кроме store)
    @AfterReturning(
            pointcut = "execution(* com.example.lab3.Warehouse.*(..)) && !execution(* com.example.lab3.Warehouse.store(..))",
            returning = "result"
    )
    public void afterAnyTakeMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("=== После метода '" + methodName + "' вернулся результат ===");
    }
}