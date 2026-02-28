package ru.gnidenko;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class EmployeeAspect {

    @Pointcut("execution(ru.gnidenko.model.Employee.new(..))")
    public void constructor(){}

    @Around("constructor()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Before create object");
        Object result = joinPoint.proceed();
        System.out.println("After create object");
        return result;
    }

    @Pointcut("execution(* get*(..))")
    public void getNameMethod(){}

    @AfterReturning(pointcut = "getNameMethod()", returning = "result")
    public void afterReturning(Object result) {
        System.out.println("Returned name: " + result);
    }
}