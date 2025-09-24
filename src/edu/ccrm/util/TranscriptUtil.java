package edu.ccrm.util;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;

import java.util.Collection;

public class TranscriptUtil {
    public static double computeGpa(Collection<Enrollment> enrollments) {
        double totalPoints = 0; int totalCredits = 0;
        for (Enrollment e : enrollments) {
            if (e.getGrade() == null) continue;
            int credits = e.getCourse().getCredits();
            totalPoints += e.getGrade().getPoints() * credits;
            totalCredits += credits;
        }
        return totalCredits==0 ? 0.0 : totalPoints / totalCredits;
    }
}
