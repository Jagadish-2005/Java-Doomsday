# FILM 04: ANT-MAN AND THE INFINITE DEPTH

**Phase I: The Awakening** | Day 4 of 14
*Tagline: Go small enough, and everything begins again.*

---

## Why This Title?

Ant-Man goes small, then smaller, into the Quantum Realm, where each layer looks like the layer above it. A world sits inside a world sits inside a world. Pym's techniques are reusable: put in a size and get a result. Some tricks even call themselves, going one level deeper each time.

| Marvel Lore | Java Concept |
|---|---|
| A Pym Particle technique | A method: a named, reusable block of code |
| The size you shrink to | A parameter / argument |
| What comes back from the Quantum Realm | A return value |
| The same suit working at different scales | Method overloading (same name, different inputs) |
| Rules that only apply inside the Quantum Realm | Variable scope (local vs outer) |
| Going deeper layer after layer | Recursion |
| The point where you stop going deeper | The base case |

## Mission Briefing

Stop writing everything inside `main`. Learn to break problems into reusable, named pieces, and learn recursion, where a method solves a problem by solving a smaller copy of itself.

## Topics You Will Practice

1. **Method basics:** syntax, `static`, calling methods from `main`.
2. **Parameters vs arguments:** passing values, pass-by-value in Java.
3. **Return values:** return types, `void`, multiple `return` paths.
4. **Method overloading:** same name with different parameter lists.
5. **Scope:** local variables, block scope, variable lifetime.
6. **Recursion:** base case, recursive case, the call stack.
7. **Recursion vs iteration:** when each is clearer.
8. **Stack overflow:** what happens when the base case is missing.

## Practice Plan

- **Block 1:** Convert earlier programs into methods.
- **Block 2:** Overloading and scope experiments.
- **Block 3:** Recursion, drawing the call stack on paper for every problem.
- **Block 4:** Clean up and push.

### Programs to Write
1. Methods for `add`, `subtract`, `multiply` and `divide`, each called from `main`.
2. `isPrime(int n)` returning a boolean.
3. `max` overloaded for 2 ints, 3 ints and 2 doubles.
4. A scope demo showing the same variable name in two scopes.
5. Recursive factorial.
6. Recursive Fibonacci (and notice how slow it gets).
7. Recursive sum of digits.
8. Recursive power function.
9. Recursive reverse of a number.
10. Recursive GCD (Euclid).
11. Print 1 to N and N to 1 using recursion.
12. Towers of Hanoi (challenge).

## Common Traps to Notice
- Missing base case, which causes `StackOverflowError`.
- Expecting Java to modify the caller's primitive (it passes by value).
- Ambiguous overloads.
- Using a variable outside its scope.
- Exponential time in naive recursive Fibonacci.

## Definition of Done
- [ ] Every earlier program is refactored into methods
- [ ] You can draw the call stack of any recursive call
- [ ] You can explain pass-by-value with an example
- [ ] Pushed to `film-04-ant-man-and-the-infinite-depth`

## Folder Structure
```
film-04-ant-man-and-the-infinite-depth/
├── README.md
└── src/
    ├── BasicMethods.java
    ├── Overloading.java
    ├── ScopeDemo.java
    └── recursion/
        ├── Factorial.java
        ├── Fibonacci.java
        ├── Hanoi.java
        └── ...
```
