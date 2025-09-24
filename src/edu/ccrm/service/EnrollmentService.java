package edu.ccrm.service;

import edu.ccrm.domain.*;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.exceptions.DuplicateEnrollmentException;

import java.util.*;
import java.util.stream.Collectors;

public class EnrollmentService {
    private final StudentService studentService;
    private final CourseService courseService;
    private final int MAX_CREDITS = 18;

    public EnrollmentService(StudentService ss, CourseService cs) {
        this.studentService = ss; this.courseService = cs;
    }

    public void enroll(String studentId, String courseCode) throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        Student s = studentService.findById(studentId).orElseThrow(() -> new IllegalArgumentException("No student"));
        Course c = courseService.listAll().stream().filter(x->x.getCode().equals(courseCode)).findFirst().orElseThrow(() -> new IllegalArgumentException("No course"));
        // duplicate check
        boolean already = s.getEnrollments().stream().anyMatch(e->e.getCourse().getCode().equals(courseCode));
        if (already) throw new DuplicateEnrollmentException("Already enrolled");
        int totalCredits = s.getEnrollments().stream().mapToInt(e->e.getCourse().getCredits()).sum();
        if (totalCredits + c.getCredits() > MAX_CREDITS) throw new MaxCreditLimitExceededException("Max credits exceeded");
        Enrollment e = new Enrollment(s, c);
        s.enroll(e);
    }

    public void recordGrade(String studentId, String courseCode, Grade grade) {
        Student s = studentService.findById(studentId).orElseThrow(() -> new IllegalArgumentException("No student"));
        s.getEnrollments().stream().filter(e->e.getCourse().getCode().equals(courseCode)).findFirst().ifPresent(en -> en.setGrade(grade));
    }

    public void cli(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nEnrollment: 1)enroll 2)record grade 3)transcript 4)back");
            String c = scanner.nextLine().trim();
            try {
                switch (c) {
                    case "1" -> {
                        System.out.print("StudentId: "); String sid = scanner.nextLine();
                        System.out.print("CourseCode: "); String cc = scanner.nextLine();
                        enroll(sid, cc);
                        System.out.println("Enrolled");
                    }
                    case "2" -> {
                        System.out.print("StudentId: "); String sid = scanner.nextLine();
                        System.out.print("CourseCode: "); String cc = scanner.nextLine();
                        System.out.print("Grade (S/A/B/C/D/E/F): "); String g = scanner.nextLine();
                        recordGrade(sid, cc, Grade.valueOf(g));
                        System.out.println("Recorded");
                    }
                    case "3" -> {
                        System.out.print("StudentId: "); String sid = scanner.nextLine();
                        studentService.findById(sid).ifPresent(st -> {
                            System.out.println(st.transcript());
                        });
                    }
                    case "4" -> back = true;
                    default -> System.out.println("Invalid");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    public void reports() {
        System.out.println("Report: GPA distribution (sample)");
        var students = studentService.listAll();
        var dist = students.stream().collect(java.util.stream.Collectors.toMap(s -> s.getId(), s -> edu.ccrm.util.TranscriptUtil.computeGpa(s.getEnrollments())));
        dist.forEach((id, gpa) -> System.out.println(id + " -> GPA=" + String.format("%.2f", gpa)));
    }
}
