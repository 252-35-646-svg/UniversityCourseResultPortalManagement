package service;

import java.util.ArrayList;
import model.Course;
import model.EnrollmentResult;
import model.Faculty;
import model.Student;
import util.FileStorageUtil;

public class UniversityService {
    private ArrayList<Student> students;
    private ArrayList<Faculty> faculties;
    private ArrayList<Course> courses;
    private ArrayList<EnrollmentResult> results;

    public UniversityService() {
        students = FileStorageUtil.loadStudents();
        faculties = FileStorageUtil.loadFaculty();
        courses = FileStorageUtil.loadCourses();
        results = FileStorageUtil.loadResults();
    }

    public boolean addStudent(Student s) {
        if (searchStudent(s.getStudentId()) != null) return false;
        students.add(s);
        FileStorageUtil.saveStudents(students);
        return true;
    }

    public ArrayList<Student> getAllStudents() { return students; }

    public Student searchStudent(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean updateStudent(String id, String name, String email, String dept, int batch, String phone) {
        Student s = searchStudent(id);
        if (s != null) {
            s.setName(name);
            s.setEmail(email);
            s.setDepartment(dept);
            s.setBatch(batch);
            s.setPhone(phone);
            FileStorageUtil.saveStudents(students);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        Student s = searchStudent(id);
        if (s != null) {
            students.remove(s);
            FileStorageUtil.saveStudents(students);
            return true;
        }
        return false;
    }

    public boolean addFaculty(Faculty f) {
        if (searchFaculty(f.getFacultyId()) != null) return false;
        faculties.add(f);
        FileStorageUtil.saveFaculty(faculties);
        return true;
    }

    public ArrayList<Faculty> getAllFaculty() { return faculties; }

    public Faculty searchFaculty(String id) {
        for (Faculty f : faculties) {
            if (f.getFacultyId().equalsIgnoreCase(id)) return f;
        }
        return null;
    }

    public boolean updateFaculty(String id, String name, String email, String dept, String desig) {
        Faculty f = searchFaculty(id);
        if (f != null) {
            f.setName(name);
            f.setEmail(email);
            f.setDepartment(dept);
            f.setDesignation(desig);
            FileStorageUtil.saveFaculty(faculties);
            return true;
        }
        return false;
    }

    public boolean deleteFaculty(String id) {
        Faculty f = searchFaculty(id);
        if (f != null) {
            faculties.remove(f);
            FileStorageUtil.saveFaculty(faculties);
            return true;
        }
        return false;
    }

    public boolean addCourse(Course c) {
        if (searchCourse(c.getCourseCode()) != null) return false;
        courses.add(c);
        FileStorageUtil.saveCourses(courses);
        return true;
    }

    public ArrayList<Course> getAllCourses() { return courses; }

    public Course searchCourse(String code) {
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(code)) return c;
        }
        return null;
    }

    public boolean updateCourse(String code, String title, double credit, String dept, String instructor) {
        Course c = searchCourse(code);
        if (c != null) {
            c.setCourseTitle(title);
            c.setCredit(credit);
            c.setDepartment(dept);
            c.setInstructorName(instructor);
            FileStorageUtil.saveCourses(courses);
            return true;
        }
        return false;
    }

    public boolean deleteCourse(String code) {
        Course c = searchCourse(code);
        if (c != null) {
            courses.remove(c);
            FileStorageUtil.saveCourses(courses);
            return true;
        }
        return false;
    }

    public boolean addResult(EnrollmentResult er) {
        for (EnrollmentResult r : results) {
            if (r.getRecordId().equalsIgnoreCase(er.getRecordId())) return false;
            if (r.getStudentId().equalsIgnoreCase(er.getStudentId()) &&
                r.getCourseCode().equalsIgnoreCase(er.getCourseCode()) &&
                r.getSemester().equalsIgnoreCase(er.getSemester())) {
                return false;
            }
        }
        results.add(er);
        FileStorageUtil.saveResults(results);
        return true;
    }

    public ArrayList<EnrollmentResult> getAllResults() { return results; }

    public boolean updateResultMarks(String recordId, double newMarks) {
        for (EnrollmentResult r : results) {
            if (r.getRecordId().equalsIgnoreCase(recordId)) {
                r.setMarks(newMarks);
                FileStorageUtil.saveResults(results);
                return true;
            }
        }
        return false;
    }

    public boolean deleteResult(String recordId) {
        for (int i = 0; i < results.size(); i++) {
            if (results.get(i).getRecordId().equalsIgnoreCase(recordId)) {
                results.remove(i);
                FileStorageUtil.saveResults(results);
                return true;
            }
        }
        return false;
    }

    public double calculateStudentCGPA(String studentId) {
        double totalWeightedPoints = 0.0;
        double totalCredits = 0.0;

        for (EnrollmentResult r : results) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                totalWeightedPoints += (r.getGradePoint() * r.getCredit());
                totalCredits += r.getCredit();
            }
        }
        return totalCredits == 0 ? 0.0 : (totalWeightedPoints / totalCredits);
    }

    public ArrayList<EnrollmentResult> getResultsByStudent(String studentId) {
        ArrayList<EnrollmentResult> studentResults = new ArrayList<>();
        for (EnrollmentResult r : results) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                studentResults.add(r);
            }
        }
        return studentResults;
    }
}
