package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class CourseService {
    private final Map<String, Course> courses = new HashMap<>();
    private final AtomicInteger codeGen = new AtomicInteger(100);

    public Course create(String code, String title, int credits, String dept, Semester sem, String instructor) {
        Course c = new Course.Builder(code)
                .title(title).credits(credits).department(dept).semester(sem).instructor(instructor)
                .build();
        courses.put(code, c);
        return c;
    }

    public List<Course> listAll() { return new ArrayList<>(courses.values()); }

    public List<Course> searchByInstructor(String instr) {
        return courses.values().stream().filter(c -> c.getInstructor()!=null && c.getInstructor().equalsIgnoreCase(instr)).collect(Collectors.toList());
    }

    public void cli(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nCourses: 1)add 2)list 3)search by instructor 4)back");
            String c = scanner.nextLine().trim();
            switch (c) {
                case "1" -> {
                    System.out.print("Code: "); String code = scanner.nextLine();
                    System.out.print("Title: "); String title = scanner.nextLine();
                    System.out.print("Credits: "); int credits = Integer.parseInt(scanner.nextLine());
                    System.out.print("Dept: "); String dept = scanner.nextLine();
                    Course cr = create(code, title, credits, dept, Semester.FALL, "TBD");
                    System.out.println("Created: " + cr);
                }
                case "2" -> listAll().forEach(System.out::println);
                case "3" -> {
                    System.out.print("Instructor name: "); String instr = scanner.nextLine();
                    searchByInstructor(instr).forEach(System.out::println);
                }
                case "4" -> back = true;
                default -> System.out.println("Invalid");
            }
        }
    }
}
