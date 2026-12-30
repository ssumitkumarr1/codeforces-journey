# 136A - Presents

**Rating:** 800  
**Classification:** B - Solved with Minor Assistance

## Problem Understanding
Each friend gives a present to exactly one other friend. The given array tells us who each friend gives a present to. We need to find who gives a present to each friend.

## Approach
- Store the given relationships in an array.
- Create another array to store the reverse mapping.
- For every friend i, assign `answer[gift[i]] = i`.
- Print the answer array from index 1 to n.

## Complexity Analysis
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Learning
Understanding reverse mapping using arrays and converting giver-to-receiver relationships into receiver-to-giver relationships.

## Challenge Faced
Needed assistance understanding the English problem statement before independently developing the implementation.