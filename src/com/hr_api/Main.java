package com.hr_api;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Department d1 = new Department("d1", new Employee[] {
                new Employee("e1", 10),
                new Employee("e2", 10),
                new Employee("e3", 10)
        });

        System.out.println(d1);
        d1.printEmployees();

        System.out.println("################################################################################");

        Department d2 = new Department("d2", new Employee[] {
                new Employee("e4", 10),
                new Employee("e5", 10),
                new Employee("e6", 10)
        });

        System.out.println(d2);
        d2.printEmployees();

        System.out.println("################################################################################");

        System.out.println("Cantidad total de empleados creados: " + Employee.createdEmployees());
    }
}