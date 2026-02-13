# LearnTrack - Student & Course Management System

## Project Description

LearnTrack is a console-based Student & Course Management System built using Core Java. It demonstrates fundamental Java concepts including OOP principles, collections, exception handling, and clean code practices.

## Features

### Student Management
- Add new students (with/without email)
- View all students
- Search student by ID
- Deactivate students

### Course Management
- Add new courses
- View all courses
- Activate/Deactivate courses

### Enrollment Management
- Enroll students in courses
- View student enrollments
- Update enrollment status (ACTIVE/COMPLETED/CANCELLED)
- View all enrollments

## How to Compile and Run

### Prerequisites
- JDK 17 or higher
- Command line or Java IDE

### Compilation
```bash
# Navigate to src directory
cd src

# Compile all Java files
javac com/airtribe/learntrack/ui/Main.java

# Or compile with classpath
javac -cp . com/airtribe/learntrack/ui/Main.java
```

### Execution
```bash
# Run the application
java com.airtribe.learntrack.ui.Main
```

## Class Diagram

```
I have attached image downloaded from mermaid in docs folder with image name as class_diagram.png 

```

## Project Structure

```
LearnTrack/
├── src/
│   └── com/
│       └── airtribe/
│           └── learntrack/
│               ├── entity/
│               │   ├── Person.java
│               │   ├── Student.java
│               │   ├── Course.java
│               │   └── Enrollment.java
│               ├── service/
│               │   ├── StudentService.java
│               │   ├── CourseService.java
│               │   └── EnrollmentService.java
│               ├── ui/
│               │   └── Main.java
│               ├── exception/
│               │   ├── EntityNotFoundException.java
│               │   └── InvalidInputException.java
│               └── util/
│                   ├── IdGenerator.java
│                   └── InputValidator.java
└── docs/
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

## Key Java Concepts Demonstrated

### OOP Principles
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: Student extends Person
- **Polymorphism**: Method overriding in getDisplayName()

### Core Java Features
- **Constructor Overloading**: Multiple constructors in Student class
- **Static Members**: IdGenerator utility class
- **Collections**: ArrayList for dynamic data storage
- **Exception Handling**: Custom exceptions with try-catch blocks
- **Packages**: Organized code structure

### Clean Code Practices
- Separation of concerns (Entity, Service, UI layers)
- Meaningful method and variable names
- Small, focused methods
- Proper error handling

## Sample Usage

1. **Start Application**: Run Main.java
2. **Add Students**: Use Student Management → Add Student
3. **Add Courses**: Use Course Management → Add Course
4. **Enroll Students**: Use Enrollment Management → Enroll Student
5. **View Data**: Use respective "View All" options in each menu

## Future Enhancements

- File-based data persistence
- Advanced search and filtering
- Reporting features
- GUI interface
- Database integration