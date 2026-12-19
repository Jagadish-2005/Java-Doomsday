# FILM 06: THOR: RUNES OF URU

**Phase I: The Awakening** | Day 6 of 14
*Tagline: What is written in Uru is never erased.*

---

## Why This Title?

Uru is the enchanted metal of Asgard's greatest weapons, such as Mjolnir. Runes inscribed on it are permanent. You cannot edit them, so changing the inscription means forging a new weapon. Odin's Vault, meanwhile, keeps one shared copy of each identical relic, and Eitri's forge can reshape metal in place. All of that maps onto how Java handles text.

| Marvel Lore | Java Concept |
|---|---|
| Runes that cannot be rewritten | String immutability |
| Forging a new weapon to change the inscription | Operations on a String create a new String object |
| Odin's Vault keeping one copy of identical relics | The String pool |
| Two relics that look the same vs the same relic | `==` (reference) vs `.equals()` (content) |
| Eitri's forge, which reshapes in place | `StringBuilder` and `StringBuffer` |
| Individual runes | Characters, accessed with `charAt` |

## Mission Briefing

Text is everywhere in programs. Learn how Java stores strings, why they cannot change, how to compare them correctly and how to build or modify text efficiently.

## Topics You Will Practice

1. **Strings basics:** creating with literals and with `new`.
2. **Immutability:** what it means, and why Java did it.
3. **String pool:** literal reuse, `intern()`, and `new String()` objects.
4. **Comparison:** `==` vs `equals()`, `equalsIgnoreCase`, `compareTo`.
5. **Common methods:** `length`, `charAt`, `substring`, `indexOf`, `contains`, `replace`, `split`, `trim`, `toUpperCase`, `toLowerCase`, `startsWith`, `endsWith`.
6. **Character manipulation:** the `Character` class (`isDigit`, `isLetter`, `isUpperCase`), conversion with `toCharArray`.
7. **StringBuilder:** `append`, `insert`, `delete`, `reverse`, `setCharAt`.
8. **StringBuilder vs StringBuffer vs String:** performance and thread safety.

## Practice Plan

- **Block 1:** String methods, one experiment per method.
- **Block 2:** Pool and comparison experiments (print `==` results and explain them).
- **Block 3:** Text-processing programs.
- **Block 4:** Clean up and push.

### Programs to Write
1. Count vowels, consonants, digits and spaces.
2. Reverse a string (with a loop, then with `StringBuilder`).
3. Palindrome string check.
4. Count the words in a sentence.
5. Check whether two strings are anagrams.
6. Remove duplicate characters.
7. First non-repeating character.
8. Character frequency counter with an array.
9. Toggle the case of every character.
10. Capitalize the first letter of every word.
11. A demo proving `==` and `equals()` differ.
12. A performance test comparing `String +=` in a loop with `StringBuilder.append`.

## Common Traps to Notice
- Using `==` to compare content.
- Expecting `s.toUpperCase()` to change `s` without reassigning.
- String concatenation in a loop creating thousands of objects.
- `charAt` out of range.

## Definition of Done
- [ ] You can explain the string pool with a diagram
- [ ] You can explain why strings are immutable and how it helps
- [ ] You know when to use `StringBuilder`
- [ ] Pushed to `film-06-thor-runes-of-uru`

## Folder Structure
```
film-06-thor-runes-of-uru/
├── README.md
└── src/
    ├── StringBasics.java
    ├── StringPoolDemo.java
    ├── Anagram.java
    ├── StringBuilderDemo.java
    └── ...
```
