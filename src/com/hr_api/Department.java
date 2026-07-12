package com.hr_api;

public class Department {
    public static final int MAX_EMPLOYEE_CAPACITY = 10;

    private String      name;
    private Employee[]  employees;
    private int         amountEmployees;

    public Department(String name) {
        this.name               = name;
        this.employees          = new Employee[MAX_EMPLOYEE_CAPACITY];
        this.amountEmployees    = 0;
    }

    @Override
    public String toString () {
        return String.format("%s Department {%d employees}", this.name, this.getActiveEmployees().length);
    }

    public String printEmployees () {
        StringBuilder bld = new StringBuilder();
        for (Employee emp: this.getActiveEmployees()) {
            bld.append(emp.toString()).append("\n");
        }
        return bld.toString();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAmountEmployees () {
        return this.amountEmployees;
    }

    public Employee[] getEmployees() {
        return this.employees;
    }

    public Employee[] getActiveEmployees() {
        Employee[]  activeEmployees = new Employee[amountEmployees];
        int         counter         = 0;

        for (Employee emp: this.employees) {
            if (emp != null) activeEmployees[counter++] = emp;
        }

        return activeEmployees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public void addEmployee (Employee emp) throws ArrayIndexOutOfBoundsException {
        if (this.amountEmployees == MAX_EMPLOYEE_CAPACITY) throw new ArrayIndexOutOfBoundsException(String.format("La capacidad de empleados del Departamento %s está completa.", this.name));

        this.employees[this.amountEmployees] = emp;
        this.amountEmployees++;
    }

    public Employee getEmployeeById (int employeeId) {
        Employee result = null;

        for (Employee emp: this.getActiveEmployees()) {
            if (emp.getEmployeeId() == employeeId) {
                result = emp;
                break;
            }
        }

        return result;
    }

    public double getTotalSalary () {
        double total = 0;

        for (Employee emp: this.getActiveEmployees()) {
            total += emp.getSalary();
        }

        return total;
    }

    public double getAverageSalary () {
        double total = this.getTotalSalary();

        return this.amountEmployees > 0 ? (total / this.amountEmployees) : 0;
    }
}
