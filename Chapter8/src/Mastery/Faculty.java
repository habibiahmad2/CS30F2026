package Mastery;


/*
 * Faculty.java
 * Faculty class.
 * Student Name
 */

/**
 * The Faculty class represents a university faculty member.
 */
public class Faculty extends UEmployee {

    private String department;

    /**
     * constructor
     * pre: none
     * post: A Faculty object has been created.
     */
    public Faculty(String name, double pay, String dept) {
        super(name, pay);
        department = dept;
    }

    /**
     * Returns the department name.
     * pre: none
     * post: The department name has been returned.
     */
    public String getDepartment() {
        return(department);
    }
}
