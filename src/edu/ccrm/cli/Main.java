package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.io.ImportExportService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Load singleton config
        AppConfig cfg = AppConfig.getInstance();
        System.out.println("CCRM - Campus Course & Records Manager (Java " + cfg.getJavaVersion() + ")");

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
        ImportExportService io = new ImportExportService(studentService, courseService, enrollmentService);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nMain Menu:\n1) Manage Students\n2) Manage Courses\n3) Enrollment/Grades\n4) Import Data\n5) Export Data\n6) Backup Exports\n7) Reports\n0) Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> studentService.cli(scanner);
                case "2" -> courseService.cli(scanner);
                case "3" -> enrollmentService.cli(scanner);
                case "4" -> io.importFromCsv();
                case "5" -> io.exportAll();
                case "6" -> io.backupExports();
                case "7" -> enrollmentService.reports();
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }

        System.out.println("Exiting CCRM. Bye.");
    }
}
