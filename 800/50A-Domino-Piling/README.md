# 50A - Domino Piling

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
We are given an M × N board and dominoes of size 2 × 1.
Find the maximum number of dominoes that can be placed without overlapping.

## Approach
- Each domino covers exactly 2 cells.
- The maximum number of dominoes is the integer division of total cells by 2.
- Formula: `(M * N) / 2`

## Complexity Analysis
- Time Complexity: O(1)
- Space Complexity: O(1)

## Key Learning
Understanding how to convert a placement problem into a simple mathematical formula.