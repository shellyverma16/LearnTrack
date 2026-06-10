# Setup Instructions

## JDK Version Used

Java 17 (LTS)

Verified with:
```
java -version
```

Expected output:
```
java version "17.0.x" ...
Java HotSpot(TM) 64-Bit Server VM
```

---

## Compiling and Running the Project

### Option 1 — IntelliJ IDEA (recommended)

1. Open IntelliJ → **Open** → select the `LearnTrack` folder.
2. Go to `File → Project Structure → SDK` and make sure Java 17 is selected.
3. Open `src/com/airtribe/learntrack/Main.java`.
4. Right-click → **Run 'Main.main()'**.

### Option 2 — Terminal

From inside the `LearnTrack` directory:

```bash
# Compile everything
javac -d out -sourcepath src src/com/airtribe/learntrack/Main.java

# Run
java -cp out com.airtribe.learntrack.Main
```

---

## Hello World — Sanity Check

Before starting the project, I ran a simple Hello World to make sure Java was working:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

```bash
javac HelloWorld.java
java HelloWorld
```

Output:
```
Hello, World!
```

JDK was working correctly after this step.
