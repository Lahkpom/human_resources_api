package com.hr_api;

public class Employee {
    private static int serialId = 0;

    private final int employeeId;

    private String  name;
    private double  salary;

    public Employee(String name, double salary) {
        this.employeeId = ++serialId;
        this.name       = name;
        this.salary     = salary;
    }

    @Override
    public String toString() {
        return String.format("Employee { employeeId = %d, name = '%s', salary = %.2f}", employeeId, name, salary);
    }

    public static int createdEmployees () {
        return serialId;
    }

    public int getEmployeeId() {
        return this.employeeId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return this.salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
