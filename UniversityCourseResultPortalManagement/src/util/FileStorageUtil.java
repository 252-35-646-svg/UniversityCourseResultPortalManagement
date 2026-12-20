package util;

import java.io.*;
import java.util.ArrayList;
import model.Course;
import model.EnrollmentResult;
import model.Faculty;
import model.Student;

public class FileStorageUtil {
    private static final String STUDENT_FILE = "uni_students.txt";
    private static final String FACULTY_FILE = "uni_faculty.txt";
    private static final String COURSE_FILE = "uni_courses.txt";
    private static final String RESULT_FILE = "uni_results.txt";

    public static void saveStudents(ArrayList<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(STUDENT_FILE))) {
            for (Student s : students) {
                pw.println(String.join("|",
                    s.getStudentId(), s.getName(), s.getEmail(),
                    s.getDepartment(), String.valueOf(s.getBatch()), s.getPhone()
                ));
            }
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> list = new ArrayList<>();
        File file = new File(STUDENT_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 6) {
                    list.add(new Student(p[0], p[1], p[2], p[3], Integer.parseInt(p[4]), p[5]));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
        return list;
    }

    public static void saveFaculty(ArrayList<Faculty> faculties) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FACULTY_FILE))) {
            for (Faculty f : faculties) {
                pw.println(String.join("|",
                    f.getFacultyId(), f.getName(), f.getEmail(), f.getDepartment(), f.getDesignation()
                ));
            }
        } catch (IOException e) {
            System.err.println("Error saving faculty: " + e.getMessage());
        }
    }

    public static ArrayList<Faculty> loadFaculty() {
        ArrayList<Faculty> list = new ArrayList<>();
        File file = new File(FACULTY_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 5) {
                    list.add(new Faculty(p[0], p[1], p[2], p[3], p[4]));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading faculty: " + e.getMessage());
        }
        return list;
    }

    public static void saveCourses(ArrayList<Course> courses) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(COURSE_FILE))) {
            for (Course c : courses) {
                pw.println(String.join("|",
                    c.getCourseCode(), c.getCourseTitle(), String.valueOf(c.getCredit()),
                    c.getDepartment(), c.getInstructorName()
                ));
            }
        } catch (IOException e) {
            System.err.println("Error saving courses: " + e.getMessage());
        }
    }

    public static ArrayList<Course> loadCourses() {
        ArrayList<Course> list = new ArrayList<>();
        File file = new File(COURSE_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 5) {
                    list.add(new Course(p[0], p[1], Double.parseDouble(p[2]), p[3], p[4]));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading courses: " + e.getMessage());
        }
        return list;
    }

    public static void saveResults(ArrayList<EnrollmentResult> results) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RESULT_FILE))) {
            for (EnrollmentResult r : results) {
                pw.println(String.join("|",
                    r.getRecordId(), r.getStudentId(), r.getStudentName(),
                    r.getCourseCode(), r.getCourseTitle(), String.valueOf(r.getCredit()),
                    r.getSemester(), String.valueOf(r.getMarks())
                ));
            }
        } catch (IOException e) {
            System.err.println("Error saving results: " + e.getMessage());
        }
    }

    public static ArrayList<EnrollmentResult> loadResults() {
        ArrayList<EnrollmentResult> list = new ArrayList<>();
        File file = new File(RESULT_FILE);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 8) {
                    list.add(new EnrollmentResult(
                        p[0], p[1], p[2], p[3], p[4],
                        Double.parseDouble(p[5]), p[6], Double.parseDouble(p[7])
                    ));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading results: " + e.getMessage());
        }
        return list;
    }
}
