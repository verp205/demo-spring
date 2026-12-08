package com.ivan_naumenko.demospring.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Around("@annotation(LogExecutionTime)")
    public Object logTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long stop = System.nanoTime() - start;

            System.out.println(
                    "Время выполнения: " +
                            stop / 1_000_000.0 + " мс"
            );
        }
    }

    @Before("execution(* com.ivan_naumenko.demospring.service.OrderService.processOrder(..))")
    public void logBefore(JoinPoint joinPoint) {

        System.out.println(
                "Вызван метод: " +
                        joinPoint.getSignature().getName()
        );

        System.out.println("Аргументы: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning("execution(* com.ivan_naumenko.demospring.service.OrderService.processOrder(..))")
    public void logAfterReturning() {
        System.out.println("Заказ успешно обработан");
    }

    @AfterThrowing(pointcut = "execution(* com.ivan_naumenko.demospring.service.OrderService.processOrder(..))",
            throwing = "exception")
    public void logAfterThrowing(Throwable exception) {
        System.out.println("Ошибка: " + exception.getMessage());
    }
}
