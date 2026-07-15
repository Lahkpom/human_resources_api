package com.hr_api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.atInfo().log("""
        ################################################################################
        Application Started...
        ################################################################################
        """);

        Department d1 = new Department("d1");

        Employee[] empD1 = new Employee[] {
                new Employee("e1", 10),
                new Employee("e2", 10),
                new Employee("e3", 10),
                new Employee("e4", 10),
                new Employee("e5", 10),
                new Employee("e6", 10),
                new Employee("e7", 10),
                new Employee("e8", 10),
                new Employee("e9", 10),
                new Employee("e10", 10),
                new Employee("e11_failProof", 10)
        };

        addEmployees(d1, empD1);

        logger.atInfo().log("""
        ################################################################################
        {}
        {}
        ################################################################################
        """, d1, d1.printEmployees());

        Department d2 = new Department("d2");

        Employee[] empD2 = new Employee[] {
                new Employee("e12", 10),
                new Employee("e13", 10),
                new Employee("e14", 10)
        };

        addEmployees(d2, empD2);

        logger.atInfo().log("""
        ################################################################################
        {}
        {}
        ################################################################################
        Cantidad total de empleados creados: {}
        ################################################################################
        Buscar empleado con ID = 5: {}
        ################################################################################
        Cantidad total de salario del Department {}: {}
        Promedio de salario del Department {}: {}
        ################################################################################
        Application Ended...
        ################################################################################
        """, d2, d2.printEmployees(), Employee.lastID(), d1.getEmployeeById(5), d1.getName(), d1.getTotalSalary(), d1.getName(), d1.getAverageSalary());
    }

    public static void addEmployees (Department department, Employee[] employees) {
        try {
            for (Employee emp: employees) {
                department.addEmployee(emp);
                logger.atInfo().log("Se ha añadido correctamente al empleado {} al Departemento {}", emp.getName(), department.getName());
            }
        } catch (ArrayIndexOutOfBoundsException err) {
            logger.atWarn().log("""
            !!!!!!!!!!!!!!
                Hubo un error en 'Department.addEmployee()'
                Error message: {}
            !!!!!!!!!!!!!!
            """, err.getMessage());
        }
    }
}