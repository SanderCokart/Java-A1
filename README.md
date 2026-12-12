# Java A1 — intro programming (Domein A Level 1)

First Java assignment set: the same basics exercises as the root `Java`
folder plus a packaged `Eindopdracht` copy and the terminal-RNG-generator
sub-project. Console programs only; no external libraries.

## What the assignment was

Module "Introductie programmeren in Java" (Domein A Level 1, 40–80 hrs;
reader in this folder). Learning goals: install/use a Java IDE, write,
compile and run a Java program, primitive variables and operations,
conditionals, loops/repetition, arrays, and using a simple class of
your own. Structure: 1) getting started (HelloWorld, IDE, running
`.class` files without the IDE), 2) data/variables/operators,
3) choices (conditionals), 4) loops, 5) arrays, 6) objects — closed by
the module's final assignment (`Eindopdracht` copy included).

## Stack after modernization

- Temurin JDK 25 (see `..\SDK\temurin-jdk-25.0.5.1+2`)
- Verified clean compile (0 errors, 0 deprecation warnings); no source
  changes were needed

## Run

```powershell
..\SDK\temurin-jdk-25.0.5.1+2\bin\javac.exe -d out\classes (Get-ChildItem -Recurse -Filter *.java | Where-Object FullName -notmatch '\\out\\').FullName
..\SDK\temurin-jdk-25.0.5.1+2\bin\java.exe -cp out\classes HelloWorld
```

## Verify

`HelloWorld` prints `Hello, World`.
