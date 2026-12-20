package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import model.Course;
import model.EnrollmentResult;
import model.Faculty;
import model.Student;
import service.UniversityService;

public class UniversityPortalGUI extends JFrame {
    private UniversityService service;

    private JLabel lblTotalStudents, lblTotalFaculty, lblTotalCourses, lblTotalEnrollments;

    private JTextField txtSId, txtSName, txtSEmail, txtSBatch, txtSPhone, txtSSearch;
    private JComboBox<String> cmbSDept;
    private JTable studentTable;
    private DefaultTableModel studentTableModel;
    private TableRowSorter<DefaultTableModel> studentSorter;

    private JTextField txtFId, txtFName, txtFEmail;
    private JComboBox<String> cmbFDept, cmbFDesig;
    private JTable facultyTable;
    private DefaultTableModel facultyTableModel;

    private JTextField txtCCode, txtCTitle, txtCCredit;
    private JComboBox<String> cmbCDept, cmbCInstructor;
    private JTable courseTable;
    private DefaultTableModel courseTableModel;

    private JTextField txtRId, txtRStudentId, txtRMarks, txtTranscriptId;
    private JComboBox<String> cmbRCourse, cmbRSemester;
    private JTable resultTable;
    private DefaultTableModel resultTableModel;

    private final Color HEADER_BG = new Color(26, 35, 126);
    private final Color PRIMARY_BLUE = new Color(40, 53, 147);
    private final Color BG_LIGHT = new Color(244, 246, 249);
    private final Color GREEN_BTN = new Color(46, 125, 50);
    private final Color RED_BTN = new Color(198, 40, 40);
    private final Color AMBER_BTN = new Color(230, 81, 0);

    public UniversityPortalGUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        service = new UniversityService();

        setTitle("University Course & Result Portal - OOP & Swing");
        setSize(1280, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(BG_LIGHT);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER_BG);
        headerPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel lblTitle = new JLabel("UNIVERSITY COURSE & RESULT MANAGEMENT PORTAL");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 23));
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Academic ERP: Student Registry, Faculty, Course Offerings, Auto-Grading & CGPA Transcript");
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSub.setForeground(new Color(197, 202, 233));

        JPanel titleBox = new JPanel(new GridLayout(2, 1));
        titleBox.setOpaque(false);
        titleBox.add(lblTitle);
        titleBox.add(lblSub);
        headerPanel.add(titleBox, BorderLayout.WEST);

        rootPanel.add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));

        tabs.addTab("  Academic Dashboard  ", createDashboardTab());
        tabs.addTab("  Student Registry  ", createStudentTab());
        tabs.addTab("  Faculty Members  ", createFacultyTab());
        tabs.addTab("  Course Catalog  ", createCourseTab());
        tabs.addTab("  Marks & CGPA Transcript  ", createResultTab());

        rootPanel.add(tabs, BorderLayout.CENTER);
        add(rootPanel);

        refreshAll();
        setVisible(true);
    }

    private JPanel createDashboardTab() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(BG_LIGHT);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 20, 20));
        statsGrid.setOpaque(false);

        lblTotalStudents = new JLabel("0", SwingConstants.CENTER);
        lblTotalFaculty = new JLabel("0", SwingConstants.CENTER);
        lblTotalCourses = new JLabel("0", SwingConstants.CENTER);
        lblTotalEnrollments = new JLabel("0", SwingConstants.CENTER);

        statsGrid.add(createStatCard("Registered Students", lblTotalStudents, PRIMARY_BLUE));
        statsGrid.add(createStatCard("Faculty Members", lblTotalFaculty, GREEN_BTN));
        statsGrid.add(createStatCard("Offered Courses", lblTotalCourses, AMBER_BTN));
        statsGrid.add(createStatCard("Course Enrollments", lblTotalEnrollments, new Color(106, 27, 154)));

        panel.add(statsGrid, BorderLayout.NORTH);

        JPanel centerBox = new JPanel(new GridLayout(1, 2, 20, 20));
        centerBox.setOpaque(false);

        JPanel workflowCard = createInfoCard("Getting Started (Clean Database)",
            "All tables start completely empty so you can add your own academic records:

" +
            "Step 1: Go to 'Student Registry' and register students (e.g., ID: 241-15-001).
" +
            "Step 2: Go to 'Faculty Members' and add course instructors.
" +
            "Step 3: Go to 'Course Catalog' and create courses (e.g., CSE-215, Object Oriented Programming, 3.0 Credits).
" +
            "Step 4: Go to 'Marks & CGPA Transcript' to enroll students, enter marks (0-100), and generate official CGPA Grade Sheets!

" +
            "Note: All entries are automatically saved to local files so your data stays safe."
        );

        JPanel gradingCard = createInfoCard("University Grading Policy (Auto-Calculated)",
            "Marks entered in the Result tab are automatically converted into Letter Grades & Grade Points:

" +
            "  • 80 - 100  :  A+  (4.00)       • 55 - 59  :  B-  (2.75)
" +
            "  • 75 - 79   :  A   (3.75)       • 50 - 54  :  C+  (2.50)
" +
            "  • 70 - 74   :  A-  (3.50)       • 45 - 49  :  C   (2.25)
" +
            "  • 65 - 69   :  B+  (3.25)       • 40 - 44  :  D   (2.00)
" +
            "  • 60 - 64   :  B   (3.00)       • Below 40 :  F   (0.00)

" +
            "CGPA Formula = Sum(Course Credit × Grade Point) / Total Credits"
        );

        centerBox.add(workflowCard);
        centerBox.add(gradingCard);
        panel.add(centerBox, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String title, JLabel valLabel, Color color) {
        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, color),
            new EmptyBorder(20, 15, 20, 15)
        ));
        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setFont(new Font("SansSerif", Font.BOLD, 14));
        t.setForeground(Color.GRAY);

        valLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        valLabel.setForeground(color);

        card.add(t, BorderLayout.NORTH);
        card.add(valLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createInfoCard(String heading, String body) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 230), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));
        JLabel h = new JLabel(heading);
        h.setFont(new Font("SansSerif", Font.BOLD, 16));
        h.setForeground(HEADER_BG);

        JTextArea area = new JTextArea(body);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(Color.WHITE);

        card.add(h, BorderLayout.NORTH);
        card.add(area, BorderLayout.CENTER);
        return card;
    }

    private JPanel createStudentTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG_LIGHT);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 15));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Student Information"),
            new EmptyBorder(15, 15, 15, 15)
        ));

        form.add(new JLabel("Student ID:"));
        txtSId = new JTextField();
        form.add(txtSId);

        form.add(new JLabel("Full Name:"));
        txtSName = new JTextField();
        form.add(txtSName);

        form.add(new JLabel("University Email:"));
        txtSEmail = new JTextField();
        form.add(txtSEmail);

        form.add(new JLabel("Department:"));
        cmbSDept = new JComboBox<>(new String[]{"CSE", "EEE", "SWE", "BBA", "English", "Pharmacy"});
        form.add(cmbSDept);

        form.add(new JLabel("Batch No:"));
        txtSBatch = new JTextField();
        form.add(txtSBatch);

        form.add(new JLabel("Phone Number:"));
        txtSPhone = new JTextField();
        form.add(txtSPhone);

        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setOpaque(false);

        JPanel searchBar = new JPanel(new BorderLayout(10, 5));
        searchBar.setBackground(Color.WHITE);
        searchBar.setBorder(new EmptyBorder(8, 12, 8, 12));
        searchBar.add(new JLabel("Live Filter (ID, Name, Dept): "), BorderLayout.WEST);
        txtSSearch = new JTextField();
        searchBar.add(txtSSearch, BorderLayout.CENTER);

        String[] cols = {"Student ID", "Name", "Email", "Department", "Batch", "Phone", "Current CGPA"};
        studentTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        studentTable = new JTable(studentTableModel);
        studentTable.setRowHeight(25);
        studentSorter = new TableRowSorter<>(studentTableModel);
        studentTable.setRowSorter(studentSorter);

        JScrollPane scroll = new JScrollPane(studentTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Registered Students"));

        rightPanel.add(searchBar, BorderLayout.NORTH);
        rightPanel.add(scroll, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, rightPanel);
        split.setDividerLocation(390);
        panel.add(split, BorderLayout.CENTER);

        JPanel btns = new JPanel(new GridLayout(1, 5, 10, 10));
        btns.setOpaque(false);
        JButton bAdd = makeBtn("Add Student", GREEN_BTN);
        JButton bUpd = makeBtn("Update", PRIMARY_BLUE);
        JButton bDel = makeBtn("Delete", RED_BTN);
        JButton bSrc = makeBtn("Search ID", new Color(84, 110, 122));
        JButton bClr = makeBtn("Clear", Color.DARK_GRAY);

        btns.add(bAdd); btns.add(bUpd); btns.add(bDel); btns.add(bSrc); btns.add(bClr);
        panel.add(btns, BorderLayout.SOUTH);

        bAdd.addActionListener(e -> addStudent());
        bUpd.addActionListener(e -> updateStudent());
        bDel.addActionListener(e -> deleteStudent());
        bSrc.addActionListener(e -> searchStudent());
        bClr.addActionListener(e -> clearStudentFields());

        txtSSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterStudents(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterStudents(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterStudents(); }
        });

        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && studentTable.getSelectedRow() >= 0) {
                int r = studentTable.convertRowIndexToModel(studentTable.getSelectedRow());
                txtSId.setText(studentTableModel.getValueAt(r, 0).toString());
                txtSName.setText(studentTableModel.getValueAt(r, 1).toString());
                txtSEmail.setText(studentTableModel.getValueAt(r, 2).toString());
                cmbSDept.setSelectedItem(studentTableModel.getValueAt(r, 3).toString());
                txtSBatch.setText(studentTableModel.getValueAt(r, 4).toString());
                txtSPhone.setText(studentTableModel.getValueAt(r, 5).toString());
            }
        });

        return panel;
    }

    private JPanel createFacultyTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG_LIGHT);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 18));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Faculty Details"),
            new EmptyBorder(15, 15, 15, 15)
        ));

        form.add(new JLabel("Faculty ID:"));
        txtFId = new JTextField();
        form.add(txtFId);

        form.add(new JLabel("Faculty Name:"));
        txtFName = new JTextField();
        form.add(txtFName);

        form.add(new JLabel("Email:"));
        txtFEmail = new JTextField();
        form.add(txtFEmail);

        form.add(new JLabel("Department:"));
        cmbFDept = new JComboBox<>(new String[]{"CSE", "EEE", "SWE", "BBA", "English", "Pharmacy"});
        form.add(cmbFDept);

        form.add(new JLabel("Designation:"));
        cmbFDesig = new JComboBox<>(new String[]{"Lecturer", "Senior Lecturer", "Assistant Professor", "Associate Professor", "Professor"});
        form.add(cmbFDesig);

        String[] cols = {"Faculty ID", "Name", "Email", "Department", "Designation"};
        facultyTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        facultyTable = new JTable(facultyTableModel);
        facultyTable.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(facultyTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Faculty Directory"));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, scroll);
        split.setDividerLocation(390);
        panel.add(split, BorderLayout.CENTER);

        JPanel btns = new JPanel(new GridLayout(1, 4, 10, 10));
        btns.setOpaque(false);
        JButton bAdd = makeBtn("Add Faculty", GREEN_BTN);
        JButton bUpd = makeBtn("Update Faculty", PRIMARY_BLUE);
        JButton bDel = makeBtn("Delete Faculty", RED_BTN);
        JButton bClr = makeBtn("Clear", Color.DARK_GRAY);

        btns.add(bAdd); btns.add(bUpd); btns.add(bDel); btns.add(bClr);
        panel.add(btns, BorderLayout.SOUTH);

        bAdd.addActionListener(e -> addFaculty());
        bUpd.addActionListener(e -> updateFaculty());
        bDel.addActionListener(e -> deleteFaculty());
        bClr.addActionListener(e -> clearFacultyFields());

        facultyTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && facultyTable.getSelectedRow() >= 0) {
                int r = facultyTable.getSelectedRow();
                txtFId.setText(facultyTableModel.getValueAt(r, 0).toString());
                txtFName.setText(facultyTableModel.getValueAt(r, 1).toString());
                txtFEmail.setText(facultyTableModel.getValueAt(r, 2).toString());
                cmbFDept.setSelectedItem(facultyTableModel.getValueAt(r, 3).toString());
                cmbFDesig.setSelectedItem(facultyTableModel.getValueAt(r, 4).toString());
            }
        });

        return panel;
    }

    private JPanel createCourseTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG_LIGHT);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 18));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Course Setup"),
            new EmptyBorder(15, 15, 15, 15)
        ));

        form.add(new JLabel("Course Code:"));
        txtCCode = new JTextField();
        form.add(txtCCode);

        form.add(new JLabel("Course Title:"));
        txtCTitle = new JTextField();
        form.add(txtCTitle);

        form.add(new JLabel("Credit Hours:"));
        txtCCredit = new JTextField();
        form.add(txtCCredit);

        form.add(new JLabel("Department:"));
        cmbCDept = new JComboBox<>(new String[]{"CSE", "EEE", "SWE", "BBA", "English", "Pharmacy"});
        form.add(cmbCDept);

        form.add(new JLabel("Course Instructor:"));
        cmbCInstructor = new JComboBox<>();
        cmbCInstructor.setEditable(true);
        form.add(cmbCInstructor);

        String[] cols = {"Course Code", "Course Title", "Credits", "Department", "Instructor"};
        courseTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        courseTable = new JTable(courseTableModel);
        courseTable.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(courseTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Offered Courses"));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, scroll);
        split.setDividerLocation(390);
        panel.add(split, BorderLayout.CENTER);

        JPanel btns = new JPanel(new GridLayout(1, 4, 10, 10));
        btns.setOpaque(false);
        JButton bAdd = makeBtn("Add Course", GREEN_BTN);
        JButton bUpd = makeBtn("Update Course", PRIMARY_BLUE);
        JButton bDel = makeBtn("Delete Course", RED_BTN);
        JButton bClr = makeBtn("Clear", Color.DARK_GRAY);

        btns.add(bAdd); btns.add(bUpd); btns.add(bDel); btns.add(bClr);
        panel.add(btns, BorderLayout.SOUTH);

        bAdd.addActionListener(e -> addCourse());
        bUpd.addActionListener(e -> updateCourse());
        bDel.addActionListener(e -> deleteCourse());
        bClr.addActionListener(e -> clearCourseFields());

        courseTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && courseTable.getSelectedRow() >= 0) {
                int r = courseTable.getSelectedRow();
                txtCCode.setText(courseTableModel.getValueAt(r, 0).toString());
                txtCTitle.setText(courseTableModel.getValueAt(r, 1).toString());
                txtCCredit.setText(courseTableModel.getValueAt(r, 2).toString());
                cmbCDept.setSelectedItem(courseTableModel.getValueAt(r, 3).toString());
                cmbCInstructor.setSelectedItem(courseTableModel.getValueAt(r, 4).toString());
            }
        });

        return panel;
    }

    private JPanel createResultTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG_LIGHT);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel leftContainer = new JPanel(new BorderLayout(10, 15));
        leftContainer.setOpaque(false);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 12));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Course Enrollment & Marks Entry"),
            new EmptyBorder(12, 12, 12, 12)
        ));

        form.add(new JLabel("Record ID:"));
        txtRId = new JTextField();
        form.add(txtRId);

        form.add(new JLabel("Student ID:"));
        txtRStudentId = new JTextField();
        form.add(txtRStudentId);

        form.add(new JLabel("Select Course:"));
        cmbRCourse = new JComboBox<>();
        form.add(cmbRCourse);

        form.add(new JLabel("Semester:"));
        cmbRSemester = new JComboBox<>(new String[]{"Spring 2026", "Summer 2026", "Fall 2026", "Spring 2027"});
        form.add(cmbRSemester);

        form.add(new JLabel("Obtained Marks (0-100):"));
        txtRMarks = new JTextField();
        form.add(txtRMarks);

        JPanel transcriptBox = new JPanel(new BorderLayout(8, 8));
        transcriptBox.setBackground(Color.WHITE);
        transcriptBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Official CGPA Transcript Generator"),
            new EmptyBorder(12, 12, 12, 12)
        ));
        transcriptBox.add(new JLabel("Enter Student ID for Transcript:"), BorderLayout.NORTH);
        txtTranscriptId = new JTextField();
        transcriptBox.add(txtTranscriptId, BorderLayout.CENTER);
        JButton btnGenTranscript = makeBtn("Generate & Save Grade Sheet", AMBER_BTN);
        transcriptBox.add(btnGenTranscript, BorderLayout.SOUTH);

        leftContainer.add(form, BorderLayout.CENTER);
        leftContainer.add(transcriptBox, BorderLayout.SOUTH);

        String[] cols = {"Rec ID", "Student ID", "Student Name", "Course", "Credits", "Semester", "Marks", "Grade", "GPA"};
        resultTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        resultTable = new JTable(resultTableModel);
        resultTable.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(resultTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Enrolled Courses & Calculated Grades"));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftContainer, scroll);
        split.setDividerLocation(390);
        panel.add(split, BorderLayout.CENTER);

        JPanel btns = new JPanel(new GridLayout(1, 4, 10, 10));
        btns.setOpaque(false);
        JButton bSave = makeBtn("Submit Result", GREEN_BTN);
        JButton bUpd = makeBtn("Update Marks", PRIMARY_BLUE);
        JButton bDel = makeBtn("Delete Record", RED_BTN);
        JButton bClr = makeBtn("Clear", Color.DARK_GRAY);

        btns.add(bSave); btns.add(bUpd); btns.add(bDel); btns.add(bClr);
        panel.add(btns, BorderLayout.SOUTH);

        bSave.addActionListener(e -> addResult());
        bUpd.addActionListener(e -> updateResult());
        bDel.addActionListener(e -> deleteResult());
        bClr.addActionListener(e -> clearResultFields());
        btnGenTranscript.addActionListener(e -> generateTranscript());

        resultTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && resultTable.getSelectedRow() >= 0) {
                int r = resultTable.getSelectedRow();
                txtRId.setText(resultTableModel.getValueAt(r, 0).toString());
                txtRStudentId.setText(resultTableModel.getValueAt(r, 1).toString());
                txtTranscriptId.setText(resultTableModel.getValueAt(r, 1).toString());
                cmbRSemester.setSelectedItem(resultTableModel.getValueAt(r, 5).toString());
                txtRMarks.setText(resultTableModel.getValueAt(r, 6).toString());
            }
        });

        return panel;
    }

    private JButton makeBtn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void refreshAll() {
        studentTableModel.setRowCount(0);
        for (Student s : service.getAllStudents()) {
            double cgpa = service.calculateStudentCGPA(s.getStudentId());
            studentTableModel.addRow(new Object[]{
                s.getStudentId(), s.getName(), s.getEmail(),
                s.getDepartment(), s.getBatch(), s.getPhone(),
                String.format("%.2f", cgpa)
            });
        }

        facultyTableModel.setRowCount(0);
        cmbCInstructor.removeAllItems();
        for (Faculty f : service.getAllFaculty()) {
            facultyTableModel.addRow(new Object[]{
                f.getFacultyId(), f.getName(), f.getEmail(), f.getDepartment(), f.getDesignation()
            });
            cmbCInstructor.addItem(f.getName() + " (" + f.getDepartment() + ")");
        }

        courseTableModel.setRowCount(0);
        cmbRCourse.removeAllItems();
        for (Course c : service.getAllCourses()) {
            courseTableModel.addRow(new Object[]{
                c.getCourseCode(), c.getCourseTitle(), c.getCredit(), c.getDepartment(), c.getInstructorName()
            });
            cmbRCourse.addItem(c.getCourseCode() + " - " + c.getCourseTitle());
        }

        resultTableModel.setRowCount(0);
        for (EnrollmentResult r : service.getAllResults()) {
            resultTableModel.addRow(new Object[]{
                r.getRecordId(), r.getStudentId(), r.getStudentName(),
                r.getCourseCode(), r.getCredit(), r.getSemester(),
                r.getMarks(), r.getLetterGrade(), String.format("%.2f", r.getGradePoint())
            });
        }

        lblTotalStudents.setText(String.valueOf(service.getAllStudents().size()));
        lblTotalFaculty.setText(String.valueOf(service.getAllFaculty().size()));
        lblTotalCourses.setText(String.valueOf(service.getAllCourses().size()));
        lblTotalEnrollments.setText(String.valueOf(service.getAllResults().size()));
    }

    private void addStudent() {
        try {
            String id = txtSId.getText().trim();
            String name = txtSName.getText().trim();
            String email = txtSEmail.getText().trim();
            String dept = cmbSDept.getSelectedItem().toString();
            int batch = Integer.parseInt(txtSBatch.getText().trim());
            String phone = txtSPhone.getText().trim();

            if (id.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all Student fields!");
                return;
            }
            if (service.addStudent(new Student(id, name, email, dept, batch, phone))) {
                refreshAll();
                clearStudentFields();
                JOptionPane.showMessageDialog(this, "Student registered successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Student ID already exists!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Batch must be a valid number!");
        }
    }

    private void updateStudent() {
        try {
            String id = txtSId.getText().trim();
            String name = txtSName.getText().trim();
            String email = txtSEmail.getText().trim();
            String dept = cmbSDept.getSelectedItem().toString();
            int batch = Integer.parseInt(txtSBatch.getText().trim());
            String phone = txtSPhone.getText().trim();

            if (service.updateStudent(id, name, email, dept, batch, phone)) {
                refreshAll();
                clearStudentFields();
                JOptionPane.showMessageDialog(this, "Student info updated!");
            } else {
                JOptionPane.showMessageDialog(this, "Student ID not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Batch must be a valid number!");
        }
    }

    private void deleteStudent() {
        String id = txtSId.getText().trim();
        if (service.deleteStudent(id)) {
            refreshAll();
            clearStudentFields();
            JOptionPane.showMessageDialog(this, "Student deleted!");
        } else {
            JOptionPane.showMessageDialog(this, "Student not found!");
        }
    }

    private void searchStudent() {
        Student s = service.searchStudent(txtSId.getText().trim());
        if (s != null) {
            txtSName.setText(s.getName());
            txtSEmail.setText(s.getEmail());
            cmbSDept.setSelectedItem(s.getDepartment());
            txtSBatch.setText(String.valueOf(s.getBatch()));
            txtSPhone.setText(s.getPhone());
        } else {
            JOptionPane.showMessageDialog(this, "Student not found!");
        }
    }

    private void filterStudents() {
        String text = txtSSearch.getText().trim();
        studentSorter.setRowFilter(text.isEmpty() ? null : RowFilter.regexFilter("(?i)" + text));
    }

    private void clearStudentFields() {
        txtSId.setText(""); txtSName.setText(""); txtSEmail.setText("");
        txtSBatch.setText(""); txtSPhone.setText("");
        studentTable.clearSelection();
    }

    private void addFaculty() {
        String id = txtFId.getText().trim();
        String name = txtFName.getText().trim();
        String email = txtFEmail.getText().trim();
        String dept = cmbFDept.getSelectedItem().toString();
        String desig = cmbFDesig.getSelectedItem().toString();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all Faculty fields!");
            return;
        }
        if (service.addFaculty(new Faculty(id, name, email, dept, desig))) {
            refreshAll();
            clearFacultyFields();
            JOptionPane.showMessageDialog(this, "Faculty added!");
        } else {
            JOptionPane.showMessageDialog(this, "Faculty ID already exists!");
        }
    }

    private void updateFaculty() {
        String id = txtFId.getText().trim();
        String name = txtFName.getText().trim();
        String email = txtFEmail.getText().trim();
        String dept = cmbFDept.getSelectedItem().toString();
        String desig = cmbFDesig.getSelectedItem().toString();

        if (service.updateFaculty(id, name, email, dept, desig)) {
            refreshAll();
            clearFacultyFields();
            JOptionPane.showMessageDialog(this, "Faculty updated!");
        } else {
            JOptionPane.showMessageDialog(this, "Faculty ID not found!");
        }
    }

    private void deleteFaculty() {
        if (service.deleteFaculty(txtFId.getText().trim())) {
            refreshAll();
            clearFacultyFields();
            JOptionPane.showMessageDialog(this, "Faculty deleted!");
        } else {
            JOptionPane.showMessageDialog(this, "Faculty not found!");
        }
    }

    private void clearFacultyFields() {
        txtFId.setText(""); txtFName.setText(""); txtFEmail.setText("");
        facultyTable.clearSelection();
    }

    private void addCourse() {
        try {
            String code = txtCCode.getText().trim();
            String title = txtCTitle.getText().trim();
            double credit = Double.parseDouble(txtCCredit.getText().trim());
            String dept = cmbCDept.getSelectedItem().toString();
            String inst = cmbCInstructor.getSelectedItem() != null ? cmbCInstructor.getSelectedItem().toString() : "TBA";

            if (code.isEmpty() || title.isEmpty() || credit <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter valid Course details!");
                return;
            }
            if (service.addCourse(new Course(code, title, credit, dept, inst))) {
                refreshAll();
                clearCourseFields();
                JOptionPane.showMessageDialog(this, "Course added to catalog!");
            } else {
                JOptionPane.showMessageDialog(this, "Course Code already exists!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credits must be a valid number (e.g., 3.0)!");
        }
    }

    private void updateCourse() {
        try {
            String code = txtCCode.getText().trim();
            String title = txtCTitle.getText().trim();
            double credit = Double.parseDouble(txtCCredit.getText().trim());
            String dept = cmbCDept.getSelectedItem().toString();
            String inst = cmbCInstructor.getSelectedItem() != null ? cmbCInstructor.getSelectedItem().toString() : "TBA";

            if (service.updateCourse(code, title, credit, dept, inst)) {
                refreshAll();
                clearCourseFields();
                JOptionPane.showMessageDialog(this, "Course updated!");
            } else {
                JOptionPane.showMessageDialog(this, "Course Code not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Credit value!");
        }
    }

    private void deleteCourse() {
        if (service.deleteCourse(txtCCode.getText().trim())) {
            refreshAll();
            clearCourseFields();
            JOptionPane.showMessageDialog(this, "Course deleted!");
        } else {
            JOptionPane.showMessageDialog(this, "Course not found!");
        }
    }

    private void clearCourseFields() {
        txtCCode.setText(""); txtCTitle.setText(""); txtCCredit.setText("");
        courseTable.clearSelection();
    }

    private void addResult() {
        try {
            String rId = txtRId.getText().trim();
            String sId = txtRStudentId.getText().trim();
            String sem = cmbRSemester.getSelectedItem().toString();
            double marks = Double.parseDouble(txtRMarks.getText().trim());

            if (rId.isEmpty() || sId.isEmpty() || cmbRCourse.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Fill all fields and ensure at least one Course exists!");
                return;
            }
            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100!");
                return;
            }

            Student st = service.searchStudent(sId);
            if (st == null) {
                JOptionPane.showMessageDialog(this, "Student ID '" + sId + "' not found! Register student first.");
                return;
            }

            String selectedCourseStr = cmbRCourse.getSelectedItem().toString();
            String courseCode = selectedCourseStr.split(" - ")[0];
            Course course = service.searchCourse(courseCode);

            EnrollmentResult er = new EnrollmentResult(
                rId, st.getStudentId(), st.getName(),
                course.getCourseCode(), course.getCourseTitle(), course.getCredit(),
                sem, marks
            );

            if (service.addResult(er)) {
                refreshAll();
                clearResultFields();
                JOptionPane.showMessageDialog(this, "Result saved! Auto-Grade: " + er.getLetterGrade() + " (" + er.getGradePoint() + ")");
            } else {
                JOptionPane.showMessageDialog(this, "Duplicate Record ID or Student already enrolled in this course!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric marks (0 - 100)!");
        }
    }

    private void updateResult() {
        try {
            String rId = txtRId.getText().trim();
            double marks = Double.parseDouble(txtRMarks.getText().trim());
            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100!");
                return;
            }
            if (service.updateResultMarks(rId, marks)) {
                refreshAll();
                clearResultFields();
                JOptionPane.showMessageDialog(this, "Marks & Grade recalculated successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Record ID not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid marks!");
        }
    }

    private void deleteResult() {
        if (service.deleteResult(txtRId.getText().trim())) {
            refreshAll();
            clearResultFields();
            JOptionPane.showMessageDialog(this, "Result record deleted!");
        } else {
            JOptionPane.showMessageDialog(this, "Record ID not found!");
        }
    }

    private void clearResultFields() {
        txtRId.setText(""); txtRStudentId.setText(""); txtRMarks.setText("");
        resultTable.clearSelection();
    }

    private void generateTranscript() {
        String sId = txtTranscriptId.getText().trim();
        Student st = service.searchStudent(sId);
        if (st == null) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Student ID!");
            return;
        }

        ArrayList<EnrollmentResult> list = service.getResultsByStudent(sId);
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No course results found for " + st.getName() + ".");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("==================================================================\n");
        sb.append("             OFFICIAL ACADEMIC TRANSCRIPT / GRADE SHEET           \n");
        sb.append("==================================================================\n");
        sb.append("Student ID   : ").append(st.getStudentId()).append("\n");
        sb.append("Student Name : ").append(st.getName()).append("\n");
        sb.append("Department   : ").append(st.getDepartment()).append(" (Batch: ").append(st.getBatch()).append(")\n");
        sb.append("Email        : ").append(st.getEmail()).append("\n");
        sb.append("------------------------------------------------------------------\n");
        sb.append(String.format("%-10s %-24s %-8s %-7s %-6s %-5s\n", "Code", "Course Title", "Sem", "Credit", "Grade", "GPA"));
        sb.append("------------------------------------------------------------------\n");

        double totalCredits = 0;
        for (EnrollmentResult r : list) {
            totalCredits += r.getCredit();
            String title = r.getCourseTitle().length() > 22 ? r.getCourseTitle().substring(0, 22) : r.getCourseTitle();
            sb.append(String.format("%-10s %-24s %-8s %-7.1f %-6s %-5.2f\n",
                r.getCourseCode(), title, r.getSemester(), r.getCredit(), r.getLetterGrade(), r.getGradePoint()));
        }

        double cgpa = service.calculateStudentCGPA(sId);
        sb.append("------------------------------------------------------------------\n");
        sb.append(String.format("Total Completed Credits : %.1f\n", totalCredits));
        sb.append(String.format("Cumulative GPA (CGPA)   : %.2f / 4.00\n", cgpa));
        sb.append("==================================================================\n");

        String fileName = "Transcript_" + st.getStudentId() + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.print(sb.toString());
        } catch (Exception ignored) {}

        JTextArea area = new JTextArea(sb.toString());
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Academic Transcript (" + fileName + " saved)", JOptionPane.INFORMATION_MESSAGE);
    }
}
