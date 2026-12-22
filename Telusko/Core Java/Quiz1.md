## QUIZ 1

1. Why is Java considered to be a strictly typed language?

   Java is strictly typed because every variable must have a declared type, types are checked at compile time, and incompatible types don't mix automatically. You can't assign an `int` to a `byte` without explicit casting — Java catches potential data loss before your code runs.

2. What kind of error will be thrown if the main method is not found in the Java program?

   Runtime error (`java.lang.NoSuchMethodError: main`). The compiler only checks if the code is valid Java syntax — a class without `main()` is perfectly valid. The JVM only looks for `main()` when you try to execute the program, so the error happens at runtime, not compile time.

3. Why is `0b1010L` a valid long literal in Java?

   `0b1010L` combines a binary prefix (`0b`) with a long suffix (`L`). `0b1010` is the binary representation of 10 (decimal), and `L` makes it a long instead of an int. Java allows mixing any numeric literal format (binary `0b`, hex `0x`, octal `0`) with type suffixes (`L`, `F`, `D`).

4. Why is `char c = "a";` invalid while `char c = 97;` and `char c = '\u0061';` are valid?

   `"a"` is a `String` literal (double quotes), not a `char` literal. Single quotes are for chars, double quotes for Strings. `char c = 97;` is valid because `char` is an integral type and 97 is the Unicode value for `'a'`. `char c = '\u0061';` is valid because `\u0061` is a Unicode escape sequence for `'a'`.

5. What is the default value assigned to a variable of boolean type?

   `false`. Instance and static boolean variables default to `false` if not explicitly initialized.

6. What does a high-order bit represent for an integer?

   The high-order bit (most significant bit, or MSB) is the sign bit in Java's two's complement representation. If the MSB is 0, the number is positive; if the MSB is 1, the number is negative. For example, in a byte: `00000101` = 5 (MSB=0, positive), `11111011` = -5 (MSB=1, negative). The MSB carries a negative weight (-128 for a byte), so setting it to 1 makes the number negative.

   **Three signed integer representations (example: -5 in 8 bits, starting from +5 = `00000101`):**

   | Representation    | Binary    | How to compute                                   | How to read |
   |-------------------|-----------|--------------------------------------------------|-------------|
   | Sign-magnitude    | `10000101` | Set MSB to 1, keep magnitude                    | MSB = sign, rest = magnitude (5) |
   | One's complement  | `11111010` | Invert ALL bits including MSB (`00000101` → `11111010`) | MSB = sign, invert rest to get magnitude (5) |
   | Two's complement  | `11111011` | Invert ALL bits including MSB, then add 1 (`00000101` → `11111010` → `11111011`) | MSB = sign, invert rest + 1 to get magnitude (5) |

   **Note:** In one's/two's complement, you invert ALL bits (including MSB) — the MSB becomes the sign bit as a result, not because you set it specially. In sign-magnitude, you DO treat the MSB specially by setting it to 1 for negative.

   **When computing magnitude:** Ignore the MSB (it's just the sign indicator) and work only with the remaining bits. For example, in `11111011` (two's complement -5): MSB=1 (negative), remaining bits `1111011` → invert + 1 → `0000101` = 5 (magnitude).

   **Why Java uses two's complement:**
   - Arithmetic works the same for positive and negative numbers (no special circuitry needed)
   - No "negative zero" problem (sign-magnitude has +0 and -0)
   - One extra representable number (-128 to +127 instead of -127 to +127)
   - Subtraction is just addition (A - B = A + (-B)) 
