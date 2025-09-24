# Campus Course & Records Manager (CCRM)

A console-based Java SE 21 application to manage students, courses, enrollments and grades. This project is a demonstrator for core Java features and programming concepts required by the assignment: OOP (encapsulation, inheritance, abstraction, polymorphism), enums, exceptions, NIO.2 file I/O, Streams, Date/Time API, design patterns (Singleton, Builder), nested classes, lambdas, recursion utilities and a menu-driven CLI.

This repository contains a minimal working implementation with examples you can extend. The project is intentionally small and focused so you can study and expand each area.

Contents
 - src/edu/ccrm/... (source code)
 - test-data/ (sample CSV files for import)
 - screenshots/ (add your screenshots here)
 - out/ (build output after compiling)

Quick start
1. Install Java 21 and set JAVA_HOME and PATH to the JDK bin.
2. Compile sources (see USAGE.md for PowerShell commands).
3. Run: `java -cp out edu.ccrm.cli.Main`

Project features implemented
- Student management: add/list/deactivate students, print profile and transcript
- Course management: add/list/search (filter by instructor using Streams)
- Enrollment & grading: enroll/unenroll, record grades, compute GPA (weighted by credits)
- File operations (NIO.2): import students from CSV, export students/courses/enrollments, backup exports to timestamped folder
- Utilities: recursion-based backup size calculation, validators, interfaces, nested/inner classes
- Patterns & advanced: Singleton (`AppConfig`), Builder (`Course.Builder`), custom exceptions

---

## Java: short evolution (high-level timeline)

- 1996 — Java 1.0: language and JVM introduced
- 2004 — Java 5: Generics, Annotations, Enhanced for-loop, Autoboxing
- 2014 — Java 8: Lambda expressions, Stream API, java.time (Date/Time API)
- 2018 — Java 11: LTS with many API improvements
- 2021 — Java 17: LTS, pattern matching preview features
- 2023 — Java 21: LTS (used for this project)

## Java ME vs Java SE vs Java EE (Jakarta EE)

- Java ME (Micro Edition): For embedded/mobile devices with limited resources. Smaller class libraries.
- Java SE (Standard Edition): Desktop and general-purpose Java apps (what this project uses). Contains core language, libraries, and standard APIs.
- Java EE / Jakarta EE: Enterprise edition for large server-side systems (servlets, EJBs, JPA). Built on top of SE with additional enterprise APIs.

## JDK vs JRE vs JVM

- JVM (Java Virtual Machine): Executes compiled bytecode.
- JRE (Java Runtime Environment): JVM + platform libraries needed to run Java applications.
- JDK (Java Development Kit): JRE + developer tools (javac, javadoc, jar) necessary to compile/build Java code.

## How to install & verify Java on Windows (summary)
1. Download JDK 21 from a vendor (Temurin, Oracle, or other distributions).
2. Run the installer and set JAVA_HOME to the installation folder (e.g., `C:\Program Files\Eclipse Adoptium\jdk-21`).
3. Add `%JAVA_HOME%\bin` to your PATH environment variable.
4. Verify in PowerShell:

```powershell
java -version
javac -version
```

Place screenshot of your `java -version` at `screenshots/java-version.png`.

### Eclipse setup (brief)
1. Open Eclipse, File → New → Java Project.
2. Create project folder and import existing sources (point to `src` in this repository).
3. Set run configuration: add `edu.ccrm.cli.Main` as the main class.
4. Provide a screenshot of project and run config at `screenshots/eclipse-setup.png`.

---

## How to run (USAGE)
See `USAGE.md` for exact PowerShell commands. Short summary:

Compile:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java -Path .\src | ForEach-Object {$_.FullName}
javac -d out @($files)
```

Run:

```powershell
java -cp out edu.ccrm.cli.Main
```

Enable assertions (for invariant checks):

```powershell
java -ea -cp out edu.ccrm.cli.Main
```

---

## Project structure & mapping table (syllabus topic → file)

Core packages and examples mapping:

- CLI main: `edu.ccrm.cli.Main` — menu-driven CLI using switch and loops
- Domain model: `edu.ccrm.domain` — `Person` (abstract), `Student`, `Instructor`, `Course`, `Enrollment`, `Grade` (enum), `Semester` (enum)
- Services: `edu.ccrm.service` — `StudentService`, `CourseService`, `EnrollmentService` (business rules, CLI submenus)
- IO: `edu.ccrm.io.ImportExportService` — NIO.2-based import/export/backup, uses `Files`, `Path`, `Files.walk`, copy/move
- Utilities: `edu.ccrm.util` — `Util` (recursive size), `TranscriptUtil` (GPA computation), `Validators`, `Searchable`/`Persistable` interfaces
- Config: `edu.ccrm.config.AppConfig` — Singleton
- Exceptions: `edu.ccrm.exceptions` — custom exceptions

Mapping table (example syllabus item -> file/method):

- Encapsulation → `edu.ccrm.domain.Student` (private fields + getters/setters)
- Inheritance & abstraction → `edu.ccrm.domain.Person` (abstract), `Student`, `Instructor`
- Polymorphism & overriding → `profile()` and `toString()` methods in domain classes
- Nested classes → `edu.ccrm.domain.Course.CourseCode` (static nested), `Course.DemoInner` (inner class)
- Builder pattern → `edu.ccrm.domain.Course.Builder`
- Singleton pattern → `edu.ccrm.config.AppConfig`
- Streams & lambdas → `edu.ccrm.service.CourseService#searchByInstructor`, `ImportExportService.exportAll` pipelines
- NIO.2 file I/O → `edu.ccrm.io.ImportExportService` (import/export/backup)
- Date/Time API → `edu.ccrm.config.AppConfig#timestamp`, `edu.ccrm.domain.Enrollment` timestamps
- Custom exceptions → `edu.ccrm.exceptions.DuplicateEnrollmentException`, `MaxCreditLimitExceededException`

---

## Notes on assertions and invariants
Assertions are used for developer checks (not for normal program flow). To enable assertions pass `-ea` to the JVM when running. Example:

```powershell
java -ea -cp out edu.ccrm.cli.Main
```

Use assertions in places where you want to assert invariants (ids not null, credits positive). This project includes comments where assertions would be appropriate; enable them during development and testing.

---

## Screenshots & demo video
Add the following images to the `screenshots` folder before final submission:
- `java-version.png` (java -version output)
- `eclipse-setup.png` (Eclipse project listing and run configuration)
- `program-run.png` (the CLI running showing menus)
- `exports-backups.png` (files exported and backup folder shown)

Optionally add a short demo video (2–5 minutes) and include the link in this README.

## How this project satisfies the assignment (brief checklist)
- Packages and main class: present
- OOP pillars: Person/Student/Instructor and Course demonstrate encapsulation, inheritance, abstraction and polymorphism
- Enums: `Grade`, `Semester` with fields and methods
- I/O/NIO.2: import/export/backup using `Path`, `Files`, `Files.walk`, `copy` and `write`
- Streams & Lambdas: used in service classes and export logic
- Patterns: Singleton (`AppConfig`), Builder (`Course.Builder`)
- Exceptions: custom checked and unchecked exceptions used; try/catch used in IO code

## Acknowledgements
This project template was created to help implement the assignment requirements. Add any references you used here.

Campus Course & Records Manager (CCRM) is a console-based Java SE 21 application that demonstrates core Java concepts required by the assignment: OOP, design patterns (Singleton, Builder), enums, NIO.2 file I/O, Streams, Date/Time API, exceptions, nested classes, lambdas, and a menu-driven CLI.

This repository contains a runnable main class and a minimal dataset for quick testing. Expand classes and add screenshots/video before final submission.

Minimum artifacts in this repo:
- Source code (src/...)
- README.md (this file)
- USAGE.md (compile/run instructions)
- test-data/ (sample CSVs)
- screenshots/ (place screenshots here)

Java and platform notes

Evolution of Java (short timeline)
- Java 1.0 (1996): initial release
- Java 5 (2004): generics, annotations, enhanced for-loop
- Java 8 (2014): Streams, Date/Time API (java.time), lambda expressions
- Java 11 (2018): LTS, newer APIs
- Java 17 (2021): LTS
- Java 21 (2023): current LTS used by this project (records, pattern matching, etc.)

Java ME vs Java SE vs Java EE (summary)
- Java ME: Micro Edition for constrained devices (IoT, embedded)
- Java SE: Standard Edition for desktop/console/server applications (what this project uses)
- Java EE (Jakarta EE): Enterprise Edition for large-scale server-side applications (servlets, EJBs, JPA)

JDK vs JRE vs JVM
- JVM: Java Virtual Machine, executes bytecode
- JRE: Java Runtime Environment, JVM + core libraries to run Java programs
- JDK: Java Development Kit, contains javac + tools + JRE for development

Mapping table (syllabus topic -> example file)
- Singleton pattern -> `edu.ccrm.config.AppConfig`
- Builder pattern -> `edu.ccrm.domain.Course.Builder`
- Enums & grade points -> `edu.ccrm.domain.Grade`
- Date/Time API -> `edu.ccrm.config.AppConfig`, `edu.ccrm.domain.Enrollment`
- NIO.2 file ops -> `edu.ccrm.io.ImportExportService`, `edu.ccrm.util.Util`
- Streams & lambdas -> `edu.ccrm.service.CourseService#searchByInstructor`
- Custom exceptions -> `edu.ccrm.exceptions.DuplicateEnrollmentException`
- Assertions example -> `edu.ccrm.util.Validators` (see README section on assertions)

Screenshots
Place required screenshots in the `screenshots/` folder. Required images:
- java-version.png (output of `java -version`)
- eclipse-setup.png (Eclipse new project & run config)
- program-run.png (CLI running with menu)
- exports-backups.png (exported files & backup folder)

Academic integrity
This starter code was generated to help you build the project and must be adapted to your own work. Add an acknowledgements section listing any external references you used.
