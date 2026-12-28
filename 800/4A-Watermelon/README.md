# 4A - Watermelon

**Platform:** Codeforces  
**Problem Rating:** 800  
**Topics:** Implementation, Mathematics  
**Difficulty:** Easy

[Problem Link](https://codeforces.com/problemset/problem/4/A)

## 1. Problem Understanding

We are given the weight of a watermelon.

We need to determine whether it can be divided into two parts such that:

- Both parts have positive weight.
- Both parts have even weight.

Print YES if possible, otherwise NO.

## 2. Key Observation

For both parts to be even, the total weight must be even.

However, an even weight of 2 cannot be divided into two positive even parts.

Therefore, the necessary and sufficient condition is:

- Weight must be even.
- Weight must be at least 4.

## 3. Approach

1. Read the watermelon weight `w`.
2. Check whether `w >= 4`.
3. Check whether `w % 2 == 0`.
4. If both conditions are true, print YES.
5. Otherwise, print NO.

## 4. Complexity Analysis

- Time Complexity: O(1)
- Space Complexity: O(1)

## 5. Important Test Cases

| Input | Output | Reason |
|---|---|---|
| 2 | NO | Cannot split into two positive even parts |
| 4 | YES | 2 + 2 |
| 6 | YES | 2 + 4 |
| 7 | NO | Odd weight |
| 10 | YES | 2 + 8 |

## 6. Mistakes & Learning

**Initial Mistake:**

Initially, I checked only whether the weight was even.

This incorrectly accepted weight = 2.

**Correction:**

Added the condition `w >= 4`.

**Key Learning:**

Always check minimum constraints and boundary cases, not just the main mathematical condition.

## 7. Solving Assessment

**Classification:** B - Solved with minor hints.

I initially missed an important edge case and corrected the condition after reviewing it.