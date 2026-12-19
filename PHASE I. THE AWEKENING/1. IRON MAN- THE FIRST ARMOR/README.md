# FILM 01: IRON MAN: THE FIRST ARMOR

**Phase I: The Awakening** | Day 1 of 14
*Tagline: Every legend starts as scrap.*

---

## Why This Title?

In *Iron Man*, Tony Stark builds the Mark I in a cave, from scrap, with nothing but a box of parts and a deadline. It is the origin of everything that follows, and that is exactly what Day 1 is for you.

| Marvel Lore | Java Concept |
|---|---|
| The cave, where Stark has only raw scrap | Your empty editor, where you start from nothing |
| Every part has a fixed shape and capacity | Every variable has a fixed data type and size |
| Forcing a big component into a small slot breaks it | Type casting a larger type into a smaller one loses data |
| The Arc Reactor, which never changes | Constants declared with `final` |
| The suit powering on for the first time | Your first program running |

"The First Armor" is your first working program, and every later film builds on it.

---

## Mission Briefing

Set up a complete Java workspace, understand how a Java program is structured and run, and learn to store, read and print data correctly.

## Topics You Will Practice

1. **Environment setup:** installing the JDK, understanding JDK vs JRE vs JVM, setting up an IDE (IntelliJ or VS Code), running `javac` and `java` from the terminal.
2. **Program structure:** class, `main` method, statements, semicolons, braces, comments (single-line, multi-line, Javadoc).
3. **Output:** `System.out.print`, `println`, `printf` and format specifiers.
4. **Variables:** declaration, initialization, naming rules and conventions (camelCase).
5. **Constants:** the `final` keyword and naming constants in UPPER_SNAKE_CASE.
6. **Primitive data types:** `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`, with their sizes and ranges.
7. **Input:** the `Scanner` class, `nextInt`, `nextDouble`, `next`, `nextLine` and the newline-buffer trap.
8. **Type casting:** implicit (widening) and explicit (narrowing), data loss and overflow.

## Practice Plan

- **Block 1: Setup.** Install the JDK and IDE, run Hello World from both the terminal and the IDE.
- **Block 2: Concepts.** Work through variables, types and ranges. Print the min and max of every primitive using wrapper constants.
- **Block 3: Programs.** Solve the tasks below.
- **Block 4: Release.** Clean the code, add comments, commit and push.

### Programs to Write
1. Hello World, then a program printing your name, college and goal.
2. Declare one variable of every primitive type and print them.
3. Calculate the area and circumference of a circle (use a constant for PI).
4. Read two numbers and print their sum, difference, product and quotient.
5. Swap two numbers using a temporary variable.
6. Convert Celsius to Fahrenheit, then Fahrenheit to Celsius.
7. Read a character and print its ASCII value, then reverse it with casting.
8. Demonstrate narrowing casting: `double` to `int`, `int` to `byte`, and observe data loss and overflow.
9. Build a simple bill generator using `Scanner` and `printf`.

## Common Traps to Notice
- Integer division (`5 / 2` gives `2`).
- `nextInt()` followed by `nextLine()` skipping input.
- `float` needing the `f` suffix and `long` needing the `L` suffix.
- Overflow wrapping silently with no error.

## Definition of Done
- [ ] JDK and IDE working, and you can run code from the terminal
- [ ] All 9 programs run correctly
- [ ] You can explain why each data type has its range
- [ ] Code is commented and pushed to `film-01-iron-man-the-first-armor`

## Folder Structure
```
film-01-iron-man-the-first-armor/
├── README.md
└── src/
    ├── HelloWorld.java
    ├── DataTypes.java
    ├── CircleCalculator.java
    ├── TypeCasting.java
    └── ...
```
