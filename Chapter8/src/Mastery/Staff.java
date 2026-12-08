package Mastery;


/*
 * Staff.java
 * Staff class.
 * Student Name
 */

/**
 * The Staff class represents a university staff member.
 */
public class Staff extends UEmployee {

    private String jobTitle;

    /**
     * constructor
     * pre: none
     * post: A Staff object has been created.
     */
    public Staff(String name, double pay, String title) {
        super(name, pay);
        jobTitle = title;
    }

    /**
     * Returns the job title.
     * pre: none
     * post: The job title has been returned.
     */
    public String getJobTitle() {
        return(jobTitle);
    }
}
