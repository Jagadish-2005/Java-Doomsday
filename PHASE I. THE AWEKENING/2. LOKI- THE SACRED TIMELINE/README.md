# FILM 02: LOKI: THE SACRED TIMELINE

**Phase I: The Awakening** | Day 2 of 14
*Tagline: Every choice erases a thousand futures.*

---

## Why This Title?

In *Loki*, the TVA guards a single approved timeline. Whenever reality branches into a path that should not exist, it gets pruned. Every branch exists because of a decision, and only one survives. That is exactly how a program decides what to run.

| Marvel Lore | Java Concept |
|---|---|
| The Sacred Timeline | The one path your program actually executes |
| A branching event | An `if` condition evaluating to true or false |
| The TVA pruning a variant branch | Skipped code blocks that never run |
| Multiple possible timelines, one chosen | `if / else if / else` chains and `switch` cases |
| A quick judgment call | The ternary operator `? :` |

## Mission Briefing

Teach your programs to think. Learn to compare values, combine conditions and send execution down exactly one path.

## Topics You Will Practice

1. **Operators:** arithmetic (`+ - * / %`), relational (`== != > < >= <=`), logical (`&& || !`), assignment and compound assignment (`+=`, `-=`), increment/decrement (`++`, `--`), operator precedence.
2. **Conditional statements:** `if`, `if-else`, `else-if` ladders, nested `if`.
3. **Short-circuit evaluation:** why `&&` and `||` skip the right side.
4. **Switch:** classic `switch`, `break`, fall-through, `default`, and the modern arrow-form `switch`.
5. **Ternary operator:** compact decisions and when not to nest them.
6. **Bitwise basics (light):** `&`, `|`, `^` and shifts, as a preview only.

## Practice Plan

- **Block 1:** Operators and precedence, with small prediction exercises before running.
- **Block 2:** `if`/`else` programs.
- **Block 3:** `switch` and ternary rewrites of the same programs.
- **Block 4:** Clean up and push.

### Programs to Write
1. Check whether a number is positive, negative or zero.
2. Even or odd, using `%`.
3. Largest of three numbers, with `if-else` and then with ternary.
4. Leap year checker (the full rule, with logical operators).
5. Grade calculator from marks (A, B, C...) with an `else-if` ladder.
6. Simple calculator using `switch` on an operator character.
7. Day of the week from a number using `switch`, then the arrow form.
8. Triangle validity and type (equilateral, isosceles, scalene).
9. ATM-style menu: balance, deposit, withdraw choice with checks.
10. Vowel or consonant using `switch` with grouped cases.

## Common Traps to Notice
- `=` vs `==`.
- Forgetting `break` and falling through.
- Dangling `else` matching the wrong `if`.
- Integer division inside conditions.
- Comparing floating-point values with `==`.

## Definition of Done
- [ ] You can predict the output of mixed-operator expressions
- [ ] All 10 programs run and handle edge cases
- [ ] You can rewrite any `if` ladder as a `switch`, and when allowed, as a ternary
- [ ] Pushed to `film-02-loki-the-sacred-timeline`

## Folder Structure
```
film-02-loki-the-sacred-timeline/
├── README.md
└── src/
    ├── EvenOdd.java
    ├── LeapYear.java
    ├── GradeCalculator.java
    ├── SwitchCalculator.java
    └── ...
```
