package model;

import java.io.Serializable;

public class EnrollmentResult implements Serializable {
    private static final long serialVersionUID = 1L;
    private String recordId;
    private String studentId;
    private String studentName;
    private String courseCode;
    private String courseTitle;
    private double credit;
    private String semester;
    private double marks;
    private String letterGrade;
    private double gradePoint;

    public EnrollmentResult(String recordId, String studentId, String studentName,
                            String courseCode, String courseTitle, double credit,
                            String semester, double marks) {
        this.recordId = recordId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.credit = credit;
        this.semester = semester;
        setMarks(marks);
    }

    public void setMarks(double marks) {
        this.marks = marks;
        calculateGrade();
    }

    private void calculateGrade() {
        if (marks >= 80) {
            letterGrade = "A+";
            gradePoint = 4.00;
        } else if (marks >= 75) {
            letterGrade = "A";
            gradePoint = 3.75;
        } else if (marks >= 70) {
            letterGrade = "A-";
            gradePoint = 3.50;
        } else if (marks >= 65) {
            letterGrade = "B+";
            gradePoint = 3.25;
        } else if (marks >= 60) {
            letterGrade = "B";
            gradePoint = 3.00;
        } else if (marks >= 55) {
            letterGrade = "B-";
            gradePoint = 2.75;
        } else if (marks >= 50) {
            letterGrade = "C+";
            gradePoint = 2.50;
        } else if (marks >= 45) {
            letterGrade = "C";
            gradePoint = 2.25;
        } else if (marks >= 40) {
            letterGrade = "D";
            gradePoint = 2.00;
        } else {
            letterGrade = "F";
            gradePoint = 0.00;
        }
    }

    public String getRecordId() { return recordId; }
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getCourseCode() { return courseCode; }
    public String getCourseTitle() { return courseTitle; }
    public double getCredit() { return credit; }
    public String getSemester() { return semester; }
    public double getMarks() { return marks; }
    public String getLetterGrade() { return letterGrade; }
    public double getGradePoint() { return gradePoint; }
}
