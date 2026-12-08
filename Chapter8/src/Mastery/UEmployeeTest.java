package Mastery;


/*
 * UEmployeeTest.java
 * Tests the UEmployee, Faculty, and Staff classes.
 * Student Name
 */

/**
 * The UEmployeeTest application tests the employee classes.
 */
public class UEmployeeTest {

    public static void main(String[] args) {

        UEmployee employee = new UEmployee("John Smith", 50000);
        Faculty faculty = new Faculty("Sarah Brown", 65000, "Science");
        Staff staff = new Staff("David Wilson", 45000, "Secretary");

        // Display UEmployee information
        System.out.println("University Employee");
        System.out.println("Name: " + employee.getEmployeeName());
        System.out.println("Salary: $" + employee.getSalary());

        // Display Faculty information
        System.out.println("\nFaculty");
        System.out.println("Name: " + faculty.getEmployeeName());
        System.out.println("Salary: $" + faculty.getSalary());
        System.out.println("Department: " + faculty.getDepartment());

        // Display Staff information
        System.out.println("\nStaff");
        System.out.println("Name: " + staff.getEmployeeName());
        System.out.println("Salary: $" + staff.getSalary());
        System.out.println("Job Title: " + staff.getJobTitle());
    }
}
