## QUIZ 1

1. Why is Java considered to be a strictly typed language?

   Java is strictly typed because every variable must have a declared type, types are checked at compile time, and incompatible types don't mix automatically. You can't assign an `int` to a `byte` without explicit casting — Java catches potential data loss before your code runs.

2. What kind of error will be thrown if the main method is not found in the Java program?

   Runtime error (`java.lang.NoSuchMethodError: main`). The compiler only checks if the code is valid Java syntax — a class without `main()` is perfectly valid. The JVM only looks for `main()` when you try to execute the program, so the error happens at runtime, not compile time.

3. Why is `0b1010L` a valid long literal in Java?

   `0b1010L` combines a binary prefix (`0b`) with a long suffix (`L`). `0b1010` is the binary representation of 10 (decimal), and `L` makes it a long instead of an int. Java allows mixing any numeric literal format (binary `0b`, hex `0x`, octal `0`) with type suffixes (`L`, `F`, `D`). 