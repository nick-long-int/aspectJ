package ru.gnidenko;

import ru.gnidenko.model.Employee;
import ru.gnidenko.service.CalculatorService;

public class Main {
    public static void main(String[] args) {
        CalculatorService calculatorService = new CalculatorService();
        calculatorService.calculate();


        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Jack");

        employee.getName();


        try {
            calculatorService.divide();
        } catch (Exception e) {

        }

    }
}