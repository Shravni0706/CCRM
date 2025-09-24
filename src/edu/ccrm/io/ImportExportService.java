package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Student;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.util.Util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class ImportExportService {
    private final StudentService ss;
    private final CourseService cs;
    private final EnrollmentService es;
    private final Path exportDir;

    public ImportExportService(StudentService ss, CourseService cs, EnrollmentService es) {
        this.ss = ss; this.cs = cs; this.es = es;
        this.exportDir = AppConfig.getInstance().getDataFolder();
        try { Files.createDirectories(exportDir); } catch (IOException e) { /* ignore */ }
    }

    public void importFromCsv() {
        Path td = Paths.get(System.getProperty("user.dir"), "test-data");
        Path students = td.resolve("students.csv");
        if (Files.exists(students)) {
            try {
                List<String> lines = Files.readAllLines(students, StandardCharsets.UTF_8);
                for (String ln : lines) {
                    String[] parts = ln.split(",");
                    if (parts.length>=3) ss.create(parts[0].trim(), parts[1].trim(), parts[2].trim());
                }
                System.out.println("Imported students: " + lines.size());
            } catch (IOException e) { System.out.println("Import error: " + e.getMessage()); }
        } else System.out.println("No test-data/students.csv found");
    }

    public void exportAll() {
        try {
            Path sOut = exportDir.resolve("students_export_" + System.currentTimeMillis() + ".csv");
            List<String> sLines = ss.listAll().stream().map(st -> String.join(",", st.getId(), st.getRegNo(), st.getFullName(), st.getEmail())).collect(Collectors.toList());
            Files.write(sOut, sLines, StandardCharsets.UTF_8);
            System.out.println("Exported students to " + sOut);

            Path cOut = exportDir.resolve("courses_export_" + System.currentTimeMillis() + ".csv");
            List<String> cLines = cs.listAll().stream().map(c -> String.join(",", c.getCode(), c.getTitle(), String.valueOf(c.getCredits()), c.getDepartment(), String.valueOf(c.getSemester()), c.getInstructor())).collect(Collectors.toList());
            Files.write(cOut, cLines, StandardCharsets.UTF_8);
            System.out.println("Exported courses to " + cOut);

            // enrollments export: studentId,courseCode,grade
            Path eOut = exportDir.resolve("enrollments_export_" + System.currentTimeMillis() + ".csv");
            List<String> eLines = ss.listAll().stream().flatMap(st -> st.getEnrollments().stream().map(en -> String.join(",", st.getId(), en.getCourse().getCode(), en.getGrade()==null?"":en.getGrade().name()))).collect(Collectors.toList());
            Files.write(eOut, eLines, StandardCharsets.UTF_8);
            System.out.println("Exported enrollments to " + eOut);

        } catch (IOException e) { System.out.println("Export error: " + e.getMessage()); }
    }

    public void backupExports() {
    String stamp = ZonedDateTime.now().toString().replace(':','-');
    Path backupRoot = exportDir.resolve("backup_").resolve(stamp);
        try {
            Files.createDirectories(backupRoot);
            // copy all files from exportDir into backupRoot
            try (var s = Files.walk(exportDir)) {
                s.filter(Files::isRegularFile).forEach(p -> {
                    try {
                        Path target = backupRoot.resolve(exportDir.relativize(p));
                        Files.createDirectories(target.getParent());
                        Files.copy(p, target, StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException ex) { /* ignore */ }
                });
            }
            System.out.println("Backup created at " + backupRoot);
            long size = Util.recursiveDirSize(backupRoot);
            System.out.println("Backup size bytes: " + size);
        } catch (IOException e) { System.out.println("Backup error: " + e.getMessage()); }
    }
}
