package ru.gnidenko.service;

public class CalculatorService {
    public void calculate(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void divide(){
        throw new ArithmeticException();
    }
}
