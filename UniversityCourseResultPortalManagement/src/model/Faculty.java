package model;

public class Faculty extends Person {
    private static final long serialVersionUID = 1L;
    private String facultyId;
    private String department;
    private String designation;

    public Faculty(String facultyId, String name, String email, String department, String designation) {
        super(name, email);
        this.facultyId = facultyId;
        this.department = department;
        this.designation = designation;
    }

    public String getFacultyId() { return facultyId; }
    public void setFacultyId(String facultyId) { this.facultyId = facultyId; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    @Override
    public void displayDetails() {
        System.out.println("Faculty [" + facultyId + "] " + getName() + " (" + designation + ", " + department + ")");
    }
}
