# Overview

**SpringCodeFormatter** is a Java Spring Boot web application that lets users format, validate, and temporarily store Java source code using Google's [`google-java-format`](https://github.com/google/google-java-format) library.

It provides a simple **Thymeleaf-based web interface** where users can paste Java code, check for syntax errors, format it, and optionally save it for a custom period (10 seconds – 90 days) — saved to files on disk using Java serialization.


## Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used) 
- [Preview](#preview)
- [Installation Instructions](#installation-instructions)
- [Example Test Code](#example-test-code)

## Features

### Java Code Formatting
- Automatically formats Java source code using `com.google.googlejavaformat.java`.
- Follows the official Google Java Style Guide for consistent results.

### Error Checking
- Detects parsing and syntax errors (e.g., *end of parsing errors*).
- Prevents invalid code from being saved or formatted.

### Temporary Code Storage
- Snippets can be saved for a period from **10 seconds – 90 days**, associated with a unique **ID**.
- Snippets are stored **on disk as serialized `.ser` files** in a `saved_codes` folder, so they survive a restart. A background thread deletes them once they expire.
- Users can reload their code anytime (until expiration) by entering the ID.

### Expiration Handling
- Each saved code snippet has an expiration date.
- Expired snippets cannot be loaded — attempts redirect to an `expired` template.

### ID Management
- Prevents duplicate IDs when saving.
- If a user attempts to save code with an existing ID, they are redirected to a dedicated page that says so.
- Keeps stored snippets unique and clearly identified.

---

## Technologies Used
- **Java 21**
- **Spring Boot (MVC)**
- **Thymeleaf**
- **google-java-format**
- **Gradle**
- **File storage using Java serialization**

---


## Preview

![CodeFormatter Screenshot](assets/CodeFormatter.png)



## Installation Instructions
1. Clone the repository
 ```sh  
git clone https://github.com/shehabeldin-mohamed/spring-code-formatter.git
cd spring-code-formatter
```

2. Configure VM Options (if running manually in an IDE)
If you run the application directly from your IDE (IntelliJ, or Eclipse), add the following VM options to your run configuration:
```java
--add-exports jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.parser=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED
```

### IntelliJ IDEA
1. Go to Run → Edit Configurations…
2. Select your Spring Boot main class configuration.
3. Paste the VM options into the VM options field.
4. Click Apply → OK.

### Eclipse
1. Right-click the project → Run As → Run Configurations…
2. Select your main class configuration.
3. Under Arguments → VM arguments, paste the same lines.
4. Click Apply → Run

---
 
3. Open (`http://localhost:8080/codeFormatter/addCode`).
4. Paste your Java code into the input area.
5. Choose the time to store the formatted code, between 10 seconds and 90 days with a unique ID.
6. You can later load your saved snippet (before expiration) by clicking on Load code at the bottom and typing your ID
7. If the code has expired or the ID doesn’t exist, you’ll be redirected to the appropriate template.

---

## Example Test Code

Paste:
```java
public class Demo{public static void main(String[] args){System.out.println("Hi!");}}
```
Click Format & Save to Get this
```java
public class Demo {
  public static void main(String[] args) {
    System.out.println("Hi!");
  }
}
```
