# FILM 03: DOCTOR STRANGE: THE DORMAMMU BARGAIN

**Phase I: The Awakening** | Day 3 of 14
*Tagline: Die. Return. Repeat until he yields.*

---

## Why This Title?

In *Doctor Strange*, the Sorcerer faces Dormammu and traps him in a time loop. Strange dies, the loop restarts, and it repeats until one condition is met: Dormammu gives in. That is a loop in its purest form.

| Marvel Lore | Java Concept |
|---|---|
| The time loop | A `while` or `for` loop |
| Strange dying and restarting | One iteration ending and the next beginning |
| "I've come to bargain" (the exit condition) | The loop condition becoming false |
| Strange escaping the loop early | `break` |
| Skipping a single repetition | `continue` |
| Loops inside the Mirror Dimension | Nested loops |
| The mandala patterns of the Mirror Dimension | Pattern printing (stars, pyramids, numbers) |
| A loop that never ends | The infinite loop, and why you need an exit condition |

## Mission Briefing

Make the computer repeat work for you. Master every loop form, control them precisely and use them to solve number problems and draw patterns.

## Topics You Will Practice

1. **Loop types:** `for`, `while`, `do-while`, and the enhanced `for` as a preview.
2. **Loop anatomy:** initialization, condition, update.
3. **Loop control:** `break`, `continue`, labeled `break` (introduced lightly).
4. **Nested loops:** rows and columns, and counting total iterations.
5. **Number problems:** digit extraction with `% 10` and `/ 10`.
6. **Pattern printing:** right triangles, pyramids, diamonds, number and alphabet patterns.
7. **Dry running:** tracing loops by hand on paper.

## Practice Plan

- **Block 1:** Basic loops (print 1 to N, sums, tables).
- **Block 2:** Number problems.
- **Block 3:** Patterns (spend the most time here).
- **Block 4:** Clean up and push.

### Programs to Write
1. Print the multiplication table of any number.
2. Sum of the first N natural numbers.
3. Factorial of a number.
4. Count the digits in a number.
5. Reverse a number.
6. Palindrome number check.
7. Armstrong number check.
8. Prime number check, then all primes up to N.
9. Fibonacci series up to N terms.
10. GCD and LCM.
11. Patterns: right triangle, inverted triangle, pyramid, diamond, number triangle, Floyd's triangle, hollow square.
12. `break`/`continue` demo: stop at the first multiple of 7, skip all multiples of 3.

## Common Traps to Notice
- Off-by-one errors (`<` vs `<=`).
- Infinite loops from a missing update.
- Changing the original number while extracting digits.
- Confusing which loop controls rows and which controls columns.

## Definition of Done
- [ ] You can dry-run any loop on paper
- [ ] At least 7 different patterns solved without help
- [ ] You can choose between `for`, `while` and `do-while` for a problem
- [ ] Pushed to `film-03-doctor-strange-the-dormammu-bargain`

## Folder Structure
```
film-03-doctor-strange-the-dormammu-bargain/
├── README.md
└── src/
    ├── Factorial.java
    ├── Palindrome.java
    ├── PrimeNumbers.java
    ├── Fibonacci.java
    └── patterns/
        ├── Pyramid.java
        ├── Diamond.java
        └── ...
```
