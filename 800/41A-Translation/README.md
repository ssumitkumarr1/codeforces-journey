# 41A - Translation

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
We are given two strings. Determine whether the second string is the reverse of the first string.

## Approach
- Read both strings.
- Check whether their lengths are equal.
- Use two indices to compare characters from opposite ends.
- If any pair of characters differs, print `NO`.
- If all characters match in reverse order, print `YES`.

## Complexity Analysis
- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

## Key Learning
Practising reverse string comparison using two indices and understanding character traversal.