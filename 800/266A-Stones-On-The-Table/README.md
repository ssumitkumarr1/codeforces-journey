# 266A - Stones on the Table

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
We are given a row of coloured stones.
Find the minimum number of stones to remove so that no two adjacent stones have the same colour.

## Approach
- Traverse the string from left to right.
- Compare each stone with the previous stone.
- If both colours are equal, increment the removal count.
- Otherwise, update the previous stone.

## Complexity Analysis
- Time Complexity: O(n)
- Space Complexity: O(1)

## Key Learning
Understanding adjacent element comparison and single-pass traversal.