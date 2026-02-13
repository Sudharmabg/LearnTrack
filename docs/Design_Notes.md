# Design Notes

## Why ArrayList Instead of Array

**ArrayList was chosen over arrays for the following reasons:**

1. **Dynamic Size**: ArrayList can grow and shrink at runtime, while arrays have fixed size
2. **Built-in Methods**: ArrayList provides useful methods like add(), remove(), contains(), size()
3. **Type Safety**: ArrayList<Student> ensures only Student objects can be added
4. **Memory Management**: ArrayList handles memory allocation automatically
5. **Easier Iteration**: Enhanced for-loops work seamlessly with ArrayList

## Static Members Usage

**Static members were used in the following scenarios:**

### IdGenerator Class
- **Static counters**: `studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`
- **Static methods**: `getNextStudentId()`, `getNextCourseId()`, `getNextEnrollmentId()`
- **Reason**: ID generation is a utility function that doesn't require object state. Static ensures single source of truth for ID generation across the application.

### Main Class
- **Static service instances**: `studentService`, `courseService`, `enrollmentService`
- **Reason**: These services need to persist throughout the application lifecycle and be accessible from static main method.

## Inheritance Implementation

**Inheritance was implemented with the following hierarchy:**

### Person (Base Class)
- Common fields: id, firstName, lastName, email
- Base method: getDisplayName()

### Student extends Person
- Additional fields: batch, active
- **Benefits gained:**
  1. **Code Reuse**: Inherited common person attributes
  2. **Polymorphism**: Can treat Student as Person when needed
  3. **Method Overriding**: Specialized getDisplayName() for students
  4. **Constructor Chaining**: Used super() to initialize parent fields
  5. **Maintainability**: Changes to Person automatically apply to Student

### Future Extensibility
- Can easily add Trainer extends Person
- Can add common behavior in Person class
- Supports polymorphic collections (List<Person>)

## Architecture Decisions

### Separation of Concerns
- **Entity**: Data models (Student, Course, Enrollment)
- **Service**: Business logic (StudentService, CourseService, EnrollmentService)
- **UI**: User interface and input handling (Main)
- **Exception**: Custom error handling
- **Util**: Helper utilities (IdGenerator, InputValidator)

### Exception Handling Strategy
- Custom exceptions for domain-specific errors
- Try-catch blocks around user input parsing
- Graceful error messages instead of application crashes