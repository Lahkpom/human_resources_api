package com.hr_api;

public class Department {
    private String      name;
    private Employee[]  employees;

    public Department(String name, Employee[] employees) {
        this.name       = name;
        this.employees  = employees;
    }

    @Override
    public String toString () {
        return String.format("%s Department {%d employees}", this.name, this.employees.length);
    }

    public void printEmployees () {
        for (Employee e: this.employees) {
            System.out.println(e);
        }
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee[] getEmployees() {
        return this.employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }
}
