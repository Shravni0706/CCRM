package edu.ccrm.service;

import edu.ccrm.domain.Student;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class StudentService {
    private final Map<String, Student> students = new HashMap<>();
    private final AtomicInteger idGen = new AtomicInteger(1000);

    public Student create(String regNo, String fullName, String email) {
        String id = "S" + idGen.getAndIncrement();
        Student s = new Student(id, regNo, fullName, email);
        students.put(id, s);
        return s;
    }

    public Optional<Student> findById(String id) { return Optional.ofNullable(students.get(id)); }

    public List<Student> listAll() { return new ArrayList<>(students.values()); }

    public void cli(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nStudents: 1)add 2)list 3)back");
            String c = scanner.nextLine().trim();
            switch (c) {
                case "1" -> {
                    System.out.print("RegNo: ");
                    String reg = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    Student s = create(reg, name, email);
                    System.out.println("Created: " + s);
                }
                case "2" -> listAll().forEach(System.out::println);
                case "3" -> back = true;
                default -> System.out.println("Invalid");
            }
        }
    }
}
