package model;

public class Student extends Person {
    private static final long serialVersionUID = 1L;
    private String studentId;
    private String department;
    private int batch;
    private String phone;

    public Student(String studentId, String name, String email, String department, int batch, String phone) {
        super(name, email);
        this.studentId = studentId;
        this.department = department;
        this.batch = batch;
        this.phone = phone;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getBatch() { return batch; }
    public void setBatch(int batch) { this.batch = batch; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public void displayDetails() {
        System.out.println("Student [" + studentId + "] " + getName() + " | Dept: " + department + " | Batch: " + batch);
    }
}
