
# 263A - Beautiful Matrix

**Platform:** Codeforces
**Rating:** 800
**Topics:** Implementation, Matrices, Mathematics
**Classification:** A - Solved independently

[Problem Link](https://codeforces.com/problemset/problem/263/A)

## 1. Problem Understanding

A 5 × 5 matrix contains twenty-five elements.

Exactly one element is equal to 1.

Find the minimum number of moves required to bring 1 to the centre of the matrix.

## 2. Key Observation

The centre of a 5 × 5 matrix is at zero-based coordinates (2, 2).

The minimum number of moves is the Manhattan distance.

## 3. Approach

1. Traverse the complete matrix.
2. Find the coordinates of element 1.
3. Calculate:

   abs(x - 2) + abs(y - 2)

4. Print the answer.

## 4. Complexity Analysis

- Time Complexity: O(1), because the matrix size is fixed at 5 × 5.
- Auxiliary Space Complexity: O(1).

## 5. Learning

Practised nested loops, matrix traversal, coordinate tracking and Manhattan distance.

## 6. Solving Assessment

**Classification: A - Solved independently.**
