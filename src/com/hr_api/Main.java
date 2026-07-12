package com.hr_api;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("################################################################################");
        System.out.println("Application Started...");
        System.out.println("################################################################################");


        Department d1 = new Department("d1");

        Employee[] empD1 = new Employee[] {
                new Employee("e1", 10),
                new Employee("e2", 10),
                new Employee("e3", 10),
                new Employee("e3", 10),
                new Employee("e3", 10),
                new Employee("e3", 10),
                new Employee("e3", 10),
                new Employee("e3", 10),
                new Employee("e3", 10),
                new Employee("e3", 10)
        };

        addEmployees(d1, empD1);

        System.out.println(d1);
        System.out.println(d1.printEmployees());

        System.out.println("################################################################################");

        Department d2 = new Department("d2");

        Employee[] empD2 = new Employee[] {
                new Employee("e4", 10),
                new Employee("e5", 10),
                new Employee("e6", 10)
        };

        addEmployees(d2, empD2);

        System.out.println(d2);
        System.out.println(d2.printEmployees());

        System.out.println("################################################################################");

        System.out.println("Cantidad total de empleados creados: " + Employee.createdEmployees());

        System.out.println("################################################################################");

        System.out.println("Buscar empleado con ID = 5: " + d2.getEmployeeById(5));

        System.out.println("################################################################################");

        System.out.println("Cantidad total de salario del Department " + d1.getName() + ": " + d1.getTotalSalary());
        System.out.println("Promedio de salario del Department " + d1.getName() + ": " + d1.getAverageSalary());

        System.out.println("################################################################################");
        System.out.println("Application Ended...");
    }

    public static void addEmployees (Department department, Employee[] employees) {
        try {
            for (Employee emp: employees) {
                department.addEmployee(emp);
            }
        } catch (ArrayIndexOutOfBoundsException err) {
            System.out.println(err.getMessage());
        }
    }
}