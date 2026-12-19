# Core Java exercises

Small console programs for practising loops, objects and encapsulation. Sources live under [core_java/src](core_java/src).

| Topic | Example |
| --- | --- |
| Nested loops | [Enumerate index pairs](core_java/src/Arrays/sum_arr.java) |
| Working with objects | [Shopping cart](core_java/src/java_intro/Shoppingcart.java) |
| Encapsulation | [Bank account exercise](core_java/src/com/oop/encapsulation/Encapsulation.java) |

## Run the pair exercise

From the repository root with a JDK installed, run

```sh
javac -d out core_java/src/Arrays/sum_arr.java
java -cp out Arrays.sum_arr
```

Despite the filename, this example prints pairs of indices. The inner loop starts at `i + 1`, so it skips self-pairs and reversed duplicates. The final count for eleven positions is **55**.

Try changing the length to four. Predict all six pairs before running it. Compile exercises separately when exploring different package layouts.
