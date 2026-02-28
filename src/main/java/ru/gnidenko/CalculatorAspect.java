package ru.gnidenko;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class CalculatorAspect {

    @Pointcut("execution(* ru.gnidenko.service.*.calculate(..))")
    public void calculateMethod(){}

    @Pointcut("execution(* ru.gnidenko.service.*.divide(..))")
    public void divideMethod(){}

    @Before("calculateMethod()")
    public void calculateMethodAfter(JoinPoint joinPoint){
        System.out.println("Before calculate method: " + joinPoint.getSignature().getName());
    }

    @AfterThrowing("divideMethod()")
    public void divideMethodAfterThrowing(JoinPoint joinPoint){
        System.out.println("After throwing calculate method: " + joinPoint.getSignature().getName());
    }

    @Around("calculateMethod()")
    public void calculateMethodAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        joinPoint.proceed();
        long end = System.nanoTime();
        System.out.println("Time taken: " + (end - start) / 1000000 + "ms");
    }

}
