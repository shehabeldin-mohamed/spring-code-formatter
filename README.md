# CodeFormatter

**CodeFormatter** is a Java Spring Boot web application that lets users format, validate, and temporarily store Java source code using Google's [`google-java-format`](https://github.com/google/google-java-format) library.

It provides a simple **Thymeleaf-based web interface** where users can paste Java code, check for syntax errors, format it, and optionally save it for a custom period (10 seconds – 90 days) — all handled in-memory using Java serialization.

---

## Features

### Java Code Formatting
- Automatically formats Java source code using `com.google.googlejavaformat.java`.
- Follows the official Google Java Style Guide for consistent results.

### Error Checking
- Detects parsing and syntax errors (e.g., *end of parsing errors*).
- Prevents invalid code from being saved or formatted.

### Temporary Code Storage
- Snippets can be saved for **10–90 days**, associated with a unique **ID**.
- Codes are stored **in-memory via `Serializable`**, meaning they are cleared when the application restarts.
- Users can reload their code anytime (until expiration) by entering the ID.

### Expiration Handling
- Each saved code snippet has an expiration date.
- Expired snippets cannot be loaded — attempts redirect to an `expired` template.

### ID Management
- Prevents duplicate IDs when saving.
- If a user attempts to save code with an existing ID, they are redirected to a dedicated `duplicate` page.
- Keeps stored snippets unique and clearly identified.

---

## How It Works
1. Clone the repository
git clone https://github.com/shehabeldin-mohamed/CodeFormatter.git
cd CodeFormatter

2. Configure VM Options (if running manually in an IDE)
If you run the application directly from your IDE (IntelliJ, Eclipse, or VS Code), add the following VM options to your run configuration:
--add-exports jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.parser=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED
--add-exports jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED

IntelliJ IDEA
Go to Run → Edit Configurations…
Select your Spring Boot main class configuration.
Paste the VM options into the VM options field.
Click Apply → OK.

Eclipse
Right-click the project → Run As → Run Configurations…
Select your main class configuration.
Under Arguments → VM arguments, paste the same lines.

Click Apply → Run
3. Click apply and save
4. Open (`http://localhost:8080/CodeFormatter/addCode`).
5. Paste your Java code into the input area.
6. Choose the time to store the formatted code in-memory between 10 seconds and 90 days with a unique ID.
7. You can later load your saved snippet (before expiration) by clicking on Load code at the bottom and typing your ID
8. If the code has expired or the ID doesn’t exist, you’ll be redirected to the appropriate template.

---

---

## Tech Stack
- **Java 17+**
- **Spring Boot (MVC)**
- **Thymeleaf**
- **google-java-format**
- **Gradle**
- **Serializable-based in-memory storage**

---
## Example Use Case

1. Paste:
   ```java
    public class Demo{public static void main(String[]a){System.out.println("Hi!");}}
Click Format & Save to Get this
```java
public class Demo {
  public static void main(String[] a) {
    System.out.println("Hi!");
  }
}
