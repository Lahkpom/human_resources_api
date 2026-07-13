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
        int         counter         = 0;
        Employee[]  activeEmployees = new Employee[amountEmployees];

        for (Employee emp: this.employees) {
            if (emp != null) activeEmployees[counter++] = emp;
        }

        return activeEmployees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public void addEmployee (Employee emp) throws ArrayIndexOutOfBoundsException {
        if (this.amountEmployees == MAX_EMPLOYEE_CAPACITY) throw new ArrayIndexOutOfBoundsException(String.format("La capacidad de empleados del Departamento %s está completa. No se ha podido añadir al empleado %s", this.name, emp.toString()));

        for (Employee field: this.employees) {
            if (field == null) {
                this.employees[this.amountEmployees++] = emp;
                break;
            }
        }
    }

    public Employee getEmployeeById (int employeeId) {
        for (Employee emp: this.getActiveEmployees()) {
            if (emp.getEmployeeId() == employeeId) return emp;
        }
        return null;
    }

    public double getTotalSalary () {
        double total = 0;

        for (Employee emp: this.getActiveEmployees()) {
            total += emp.getSalary();
        }

        return total;
    }

    public double getAverageSalary () {
        return this.amountEmployees > 0 ? (this.getTotalSalary() / this.amountEmployees) : 0;
    }
}
