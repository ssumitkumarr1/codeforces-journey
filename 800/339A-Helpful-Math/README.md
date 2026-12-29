# 339A - Helpful Maths

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
We are given an addition expression containing only 1, 2 and 3.
Rearrange the numbers in non-decreasing order.

## Approach
- Extract the digits from the expression.
- Store them in an ArrayList.
- Sort the list using Collections.sort().
- Print the sorted digits with `+` between them.

## Complexity Analysis
- Time Complexity: O(n log n)
- Space Complexity: O(n)

## Key Learning
Practising string traversal, ArrayList and sorting using Collections.