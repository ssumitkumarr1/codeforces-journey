# 617A - Elephant

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
An elephant needs to reach position x. It can move forward by 1, 2, 3, 4 or 5 positions in each move. Find the minimum number of moves.

## Approach
- Start with the largest possible jump of 5.
- Divide the target distance by 5 to calculate the required full jumps.
- Use the remainder to determine whether one additional move is needed.
- My implementation processes jump sizes from 5 down to 1.

## Complexity Analysis
- Time Complexity: O(1)
- Space Complexity: O(1)

## Key Learning
Using greedy reasoning to minimise the number of moves.