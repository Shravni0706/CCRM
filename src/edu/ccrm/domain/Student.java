package edu.ccrm.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Student extends Person {
    private String regNo;
    private boolean active = true;
    private final Map<String, Enrollment> enrolledCourses = new HashMap<>();

    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = regNo;
    }

    public String getRegNo() { return regNo; }
    public boolean isActive() { return active; }
    public void deactivate() { active = false; }

    public void enroll(Enrollment e) { enrolledCourses.put(e.getCourse().getCode(), e); }
    public void unenroll(String courseCode) { enrolledCourses.remove(courseCode); }

    public Collection<Enrollment> getEnrollments() { return enrolledCourses.values(); }

    @Override
    public String profile() {
        return String.format("Student[id=%s, reg=%s, name=%s, email=%s, enrollments=%d]",
                id, regNo, fullName, email, enrolledCourses.size());
    }

    @Override
    public String toString() { return profile(); }

    // Print a simple transcript using Enrollment data
    public String transcript() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for ").append(fullName).append(" (").append(regNo).append(")\n");
        double totalPoints = 0; int totalCredits = 0;
        for (Enrollment e : enrolledCourses.values()) {
            int credits = e.getCourse().getCredits();
            int points = e.getGrade() == null ? 0 : e.getGrade().getPoints();
            sb.append(String.format("%s - %s credits=%d grade=%s\n", e.getCourse().getCode(), e.getCourse().getTitle(), credits, e.getGrade()));
            totalPoints += (points * credits);
            totalCredits += credits;
        }
        double gpa = totalCredits==0 ? 0.0 : totalPoints / (double) totalCredits;
        sb.append(String.format("GPA: %.2f\n", gpa));
        return sb.toString();
    }
}
