# JVM Basics

## JDK, JRE, and JVM — What's the difference?

Think of these three as layers stacked inside each other.

**JVM (Java Virtual Machine)** is the core engine. It reads compiled Java bytecode and actually runs it. When you click "Run" in your IDE, the JVM takes over. The important thing about the JVM is that it's platform-specific — there's a different JVM for Windows, Mac, and Linux — but they all understand the same bytecode. So as a developer you never have to think about the underlying OS.

**JRE (Java Runtime Environment)** is the JVM plus the standard Java class libraries. Things like `java.util`, `java.io`, and `java.lang` are part of the JRE. If someone just wants to *run* a Java application (not build one), they install the JRE.

**JDK (Java Development Kit)** is the full developer toolkit. It includes the JRE (so the JVM is in there too), plus the tools you need to write and compile Java code — `javac` (the compiler), `jar` (for packaging), the debugger, and more. As a developer, you always install the JDK.

A simple way to remember it:

```
JDK  ⊃  JRE  ⊃  JVM
```

---

## What is Bytecode?

When you compile a `.java` file using `javac`, it does not produce machine code (binary instructions your CPU understands directly). Instead it produces **bytecode** — a set of compact, platform-neutral instructions stored in `.class` files.

Bytecode sits in the middle: it's not human-readable like Java source code, and it's not machine-specific like assembly. It's designed specifically to be read by the JVM. When you run your program, the JVM reads the bytecode and translates it into the actual machine instructions for whatever hardware you're on.

---

## Write Once, Run Anywhere

Before Java, if you wrote a program in C or C++, you had to compile it separately for each operating system. The output binary on Windows wouldn't work on Linux, and vice versa, because each OS and CPU has different native instruction formats.

Java solved this by making the bytecode the common format. You compile your code once into bytecode, and that `.class` file can be run on any machine that has a JVM installed — Windows, Mac, Linux, even Android. The JVM handles all the platform differences so you don't have to.

This is Java's famous promise: **"Write once, run anywhere."** It was a significant shift in 1995 when Java launched, and it remains one of the core reasons Java became dominant in enterprise software and server-side development. The bytecode is the universal language; each JVM speaks it natively on its own platform.
