package model;

import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private String courseCode;
    private String courseTitle;
    private double credit;
    private String department;
    private String instructorName;

    public Course(String courseCode, String courseTitle, double credit, String department, String instructorName) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.credit = credit;
        this.department = department;
        this.instructorName = instructorName;
    }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }

    public double getCredit() { return credit; }
    public void setCredit(double credit) { this.credit = credit; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
}
