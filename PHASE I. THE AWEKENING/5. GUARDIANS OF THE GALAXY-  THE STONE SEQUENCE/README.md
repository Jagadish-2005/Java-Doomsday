# FILM 05: GUARDIANS OF THE GALAXY: THE STONE SEQUENCE

**Phase I: The Awakening** | Day 5 of 14
*Tagline: Six slots. One universe to search.*

---

## Why This Title?

The six Infinity Stones are a fixed set. In the Gauntlet they sit in numbered slots, and the Guardians race across a grid of worlds hunting for them. Finding the right Stone depends on knowing where it sits, how the collection is ordered and how efficiently you search.

| Marvel Lore | Java Concept |
|---|---|
| Six Stones in numbered slots | An array: fixed size, indexed positions |
| Slot numbers starting at the first slot | Zero-based indexing |
| A grid of worlds to search | A 2D array (matrix) |
| Walking every world, one by one | Array traversal |
| Hunting a specific Stone | Linear and binary search |
| Arranging the Stones in an order | Sorting |

## Mission Briefing

Store many values under one name and work with them as a group. Learn to traverse, search and sort, and extend all of it to two dimensions.

## Topics You Will Practice

1. **Arrays:** declaration, creation, default values, `length`.
2. **Traversal:** `for` loop and enhanced `for`.
3. **Common operations:** sum, max/min, average, reverse, copy, count occurrences.
4. **Searching:** linear search and binary search (requires a sorted array).
5. **Sorting:** bubble sort, selection sort and insertion sort, plus `Arrays.sort`.
6. **Utility class:** `Arrays.toString`, `Arrays.fill`, `Arrays.copyOf`.
7. **2D arrays:** rows and columns, nested-loop traversal, jagged arrays.
8. **Matrix operations:** addition, multiplication, transpose, diagonals.
9. **Passing arrays to methods:** arrays are reference types.

## Practice Plan

- **Block 1:** 1D arrays and basic operations.
- **Block 2:** Searching and sorting by hand and in code.
- **Block 3:** 2D arrays and matrices.
- **Block 4:** Clean up and push.

### Programs to Write
1. Read N numbers into an array and print them.
2. Find the largest, smallest and second largest.
3. Reverse an array in place.
4. Linear search, then binary search.
5. Bubble sort, selection sort and insertion sort.
6. Remove duplicates from a sorted array.
7. Rotate an array by K positions.
8. Check whether an array is sorted.
9. Matrix addition and multiplication.
10. Transpose of a matrix.
11. Sum of each row and each column.
12. Print the diagonals and check a symmetric matrix.
13. Spiral traversal of a matrix (challenge).

## Common Traps to Notice
- `ArrayIndexOutOfBoundsException` from `i <= length`.
- Binary search on an unsorted array.
- Assuming `array2 = array1` makes a copy (it shares the reference).
- Mixing up rows and columns in nested loops.

## Definition of Done
- [ ] Three sorting algorithms written from memory
- [ ] Binary search explained and coded without help
- [ ] Matrix multiplication works for non-square matrices
- [ ] Pushed to `film-05-guardians-of-the-galaxy-the-stone-sequence`

## Folder Structure
```
film-05-guardians-of-the-galaxy-the-stone-sequence/
├── README.md
└── src/
    ├── ArrayBasics.java
    ├── Searching.java
    ├── Sorting.java
    └── matrix/
        ├── MatrixOps.java
        ├── Transpose.java
        └── ...
```
