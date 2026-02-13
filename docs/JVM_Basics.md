# JVM Basics

## JDK vs JRE vs JVM

### JDK (Java Development Kit)
- Complete development environment for Java
- Includes JRE + development tools (compiler, debugger, etc.)
- Used by developers to write, compile, and debug Java applications

### JRE (Java Runtime Environment)
- Runtime environment for executing Java applications
- Includes JVM + core libraries
- Used by end-users to run Java applications

### JVM (Java Virtual Machine)
- The actual runtime that executes Java bytecode
- Platform-specific implementation
- Provides memory management, garbage collection, and security

## Bytecode
Bytecode is the intermediate representation of Java code after compilation. When you compile a .java file, the Java compiler (javac) converts it into platform-independent .class files containing bytecode. This bytecode is then interpreted or compiled by the JVM at runtime.

## "Write Once, Run Anywhere" (WORA)
This principle means that Java code compiled on one platform can run on any other platform that has a JVM installed. The source code is compiled into platform-independent bytecode, which the JVM then translates into platform-specific machine code. This eliminates the need to rewrite or recompile code for different operating systems, making Java highly portable across Windows, Linux, macOS, and other platforms.