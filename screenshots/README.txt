Campus Course Records Manager (CCRM)
A console-based Java SE 21 application to manage students, courses, enrollments, and grades. This project demonstrates core Java OOP and programming concepts for educational use.

Project Overview
Type: Console Java Application (Java SE 21)

Features: Student/course management, enrollments, grading, import/export with NIO.2, Streams API, exceptions, Singleton/Builder patterns, nested classes, menu-driven CLI.

Purpose: Minimal demo for quick study & assignment extension.

How to Run:
https://github.com/Shravni0706/CCRM

Install Java 21 (JDK) and set JAVA_HOME and Path to the JDK's bin folder.
Compile: See detailed commands in USAGE.md. Example:
text
powershell
javac -d out $(Get-ChildItem -Recurse -Filter *.java | ForEach-Object FullName)

Run:

text
java -cp out edu.ccrm.cli.Main
Enable Assertions:

text
java -ea -cp out edu.ccrm.cli.Main
Eclipse Setup:

File > New Java Project (name: ccrm)

Import src sources

Set project's JDK to Java 21

Run config: Main class = edu.ccrm.cli.Main

Screenshots added:
exportandbackup.png
javaversion.png
output1.png
output2.png
output3.png
Evolution of Java (Short Timeline)
1996: Java 1.0 (language, JVM)

2004: Java 5 (generics, annotations, for-each, autoboxing)

2014: Java 8 (lambda, Stream API, DateTime API)

2018: Java 11 LTS

2021: Java 17 LTS (pattern matching preview)

2023: Java 21 LTS (used in this project)

Java ME vs SE vs EE Comparison
Aspect	Java ME (Micro Edition)	Java SE (Standard Edition)	Java EE/Jakarta EE (Enterprise Edition)
Device Target	Embedded, IoT, Mobile	Desktop, CLI, servers	Enterprise servers, web apps
Core APIs	Subset of SE	Full language & libraries	SE + enterprise APIs (JPA, Servlet, JMS)
Use Cases	Small, constrained	Tools, desktop, CLI	Large-scale web services
JDK, JRE, JVM Explained
JVM (Java Virtual Machine): Executes compiled bytecode.

JRE (Java Runtime Environment): JVM + libraries for running Java apps.

JDK (Java Development Kit): JRE + development tools (javac, javadoc, jar).

How They Interact
Write .java source code and compile with javac (JDK).

JVM (in JRE/JDK) runs the .class files.

JDK contains both JRE and developer tools.

Windows Install Steps (with Screenshots)
Download JDK 21 from a vendor (Temurin/Adoptium, Oracle).

Install JDK: Note install path (e.g., C:\Files\Adoptium-21).

Set Environment Variables:

Set JAVA_HOME

Add JAVA_HOME\bin to Path

Verify Install:

text
java -version
javac -version
Add screenshot: screenshots/java-version.png

Troubleshooting:

If Java is not recognized, check JAVA_HOME and Path.

Remove old Java paths if multiple versions are installed.

Eclipse Setup (with Screenshots)
Open Eclipse IDE.

File > New Java Project (ccrm)

Import sources from src, or use File > Import > General > Existing Projects.

Set JDK to Java 21 (Project Properties > Java Build Path > Libraries).

Create Run Configuration (edu.ccrm.cli.Main).



Enable Assertions in Eclipse
Edit Run Configuration VM arguments: add -ea

Syllabus Topic → Project Mapping
Syllabus Topic	File/Class/Method
Encapsulation	edu.ccrm.domain.Student (private fields/getters/setters)
Inheritance	edu.ccrm.domain.Person, Student, Instructor
Polymorphism	Overridden profile, toString in domain classes
Nested Classes	edu.ccrm.domain.Course.CourseCode, Course.DemoInner
Builder Pattern	edu.ccrm.domain.Course.Builder
Singleton Pattern	edu.ccrm.config.AppConfig
Enums	edu.ccrm.domain.Grade, Semester
Streams/Lambdas	edu.ccrm.service.CourseService.searchByInstructor, file export logic
NIO.2 File IO	edu.ccrm.io.ImportExportService, backup/export logic
DateTime API	edu.ccrm.config.AppConfig, Enrollment
Custom Exceptions	edu.ccrm.exceptions.DuplicateEnrollmentException, MaxCreditLimitExceededException
Assertions	edu.ccrm.util.Validators (see below)
Notes on Assertions
Use for invariant checks only (not regular control flow).

Enable via -ea JVM flag (see above).

Example: assert id != null;, assert credits > 0;

Assertions indicated by comments in code—not required to be always enabled.

Required Screenshots / Artifacts
java-version.png: Java version output.

eclipse-setup.png: Eclipse project setup.

program-run.png: Program running with menu.

exports-backups.png: Files exported, backup folder.


Project Checklist
Packages and main class present

OOP pillars and design patterns demonstrated

Enums, Lambdas, Streams, NIO.2, exceptions used in business logic

Comments and code correspond to syllabus topics for learning