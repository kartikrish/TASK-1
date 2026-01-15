
# Java Environment Setup, Compilation, and Execution

## Introduction
This repository documents my hands-on experience with setting up the Java Development Kit (JDK), resolving environment configuration issues, and successfully compiling and executing a Java program using the command line.  
The objective of this task was to understand Java at a fundamental system level rather than relying solely on an IDE.

---

## Initial Struggles with JDK Configuration
While starting this task, I faced multiple common issues related to Java setup:

- Java commands (`java`, `javac`) were not recognized in the terminal.
- The `JAVA_HOME` environment variable was either missing or incorrectly configured.
- Confusion between the JDK installation directory and the project working directory.
- Runtime errors such as:
  - *“java is not recognized as an internal or external command”*
  - *“Could not find or load main class”*

These issues occurred because the JDK was not properly linked with the system environment variables.

---

## Resolution of JDK Linking Issues
To resolve these problems, the following steps were performed:

1. Installed **OpenJDK** from an official and trusted source.
2. Identified the correct JDK installation path (for example):
```

C:\Program Files\Java\jdk-<version>

````
3. Configured system environment variables:
- Set `JAVA_HOME` to the JDK installation directory.
- Added `%JAVA_HOME%\bin` to the system `Path`.
4. Restarted the terminal to apply changes.

After completing these steps, Java commands worked globally across the system.

---

## Java Installation Verification
The Java installation was verified using the following commands:

```bash
java -version
javac -version
````

Successful output confirmed that:

* The JVM was available
* The Java compiler was functioning correctly

---

## Java Program Description

The Java source file `Main.java` demonstrates:

* Proper Java class structure
* Use of the `main` method as the entry point
* Handling of command-line arguments
* Console output for user interaction

The program prints a confirmation message and optionally welcomes the user based on the command-line input.

---

## Source Code Explanation

Key points of the implementation:

* The class name `Main` matches the file name `Main.java`.
* The `main` method is declared as `public static`, allowing the JVM to invoke it without creating an object.
* Command-line arguments are accessed using the `args` array.
* If an argument is provided, it is stored in `args[0]` and displayed.
* If no arguments are passed, a default message is shown.

---

## Compilation Process

The program was compiled using the Java compiler:

```bash
javac Main.java
```

This step converted the source code into a `Main.class` file containing Java bytecode.

---

## Execution Process

The compiled program was executed using:

```bash
java Main kartik
```

Important observations:

* The `java` command runs the **class name**, not the file name.
* Java is case-sensitive.
* The first command-line argument is stored in `args[0]`.

---

## Output Proof

Screenshots included in the repository show:

* Java version verification
* Successful compilation
* Successful execution with command-line arguments
* Project folder structure

---

## Key Learnings

* Difference between JDK, JRE, and JVM
* Importance of `JAVA_HOME` and `PATH`
* Java compilation vs execution
* Understanding Java bytecode
* Handling runtime input using command-line arguments
* Debugging common Java errors

---

## Conclusion

This task provided a strong foundation in Java fundamentals, especially in understanding how Java programs are compiled and executed at the system level. The challenges faced during JDK configuration helped reinforce practical knowledge that is essential for real-world development and interviews.

---
