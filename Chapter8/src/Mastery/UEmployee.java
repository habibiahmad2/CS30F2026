package Mastery;


/*
 * UEmployee.java
 * University Employee class.
 * Student Name
 */

/**
 * The UEmployee class stores an employee's name and salary.
 */
public class UEmployee {

    private String employeeName;
    private double salary;

    /**
     * constructor
     * pre: none
     * post: A UEmployee object has been created.
     */
    public UEmployee(String name, double pay) {
        employeeName = name;
        salary = pay;
    }

    /**
     * Returns the employee name.
     * pre: none
     * post: The employee name has been returned.
     */
    public String getEmployeeName() {
        return(employeeName);
    }

    /**
     * Returns the employee salary.
     * pre: none
     * post: The employee salary has been returned.
     */
    public double getSalary() {
        return(salary);
    }
}
