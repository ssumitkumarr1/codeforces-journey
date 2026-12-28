
# 158A - Next Round

**Platform:** Codeforces
**Rating:** 800
**Topics:** Implementation
**Classification:** B - Solved with minor hints

[Problem Link](https://codeforces.com/problemset/problem/158/A)

## 1. Problem Understanding

A participant advances to the next round if their score is at least the score of the k-th participant and their score is positive.

Find the number of participants who advance.

## 2. Key Observation

Two conditions must be satisfied:

- Score must be greater than zero.
- Score must be greater than or equal to the k-th participant's score.

## 3. Approach

1. Read n and k.
2. Store all participant scores in an array.
3. Set the threshold as scores[k - 1].
4. Traverse the array.
5. Count scores satisfying both conditions.
6. Print the count.

## 4. Complexity Analysis

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(n)

## 5. Important Test Cases

| Input | Output |
|---|---|
| 8 5 / 10 9 8 7 7 7 5 5 | 6 |
| 4 2 / 0 0 0 0 | 0 |
| 5 5 / 3 2 1 0 0 | 3 |

## 6. Mistakes & Learning

Initially, I incorrectly returned zero whenever the k-th participant's score was zero.

The counterexample was:

5 5
3 2 1 0 0

The first three participants still qualify.

**Lesson:** Check both eligibility conditions independently.

## 7. Solving Assessment

**Classification: B - Solved with minor hints.**
