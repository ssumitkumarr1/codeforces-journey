# 112A - Petya and Strings

**Rating:** 800  
**Classification:** B - Solved with Minor Reference Assistance

## Problem Understanding
We are given two strings of equal length.
Compare them lexicographically without considering uppercase and lowercase differences.

## Approach
- Traverse both strings character by character.
- Convert uppercase characters to lowercase using ASCII values.
- Compare corresponding characters.
- Print 1 if the first string is greater, -1 if the second is greater, and 0 if both are equal.

## Complexity Analysis
- Time Complexity: O(n)
- Space Complexity: O(1)

## Key Learning
Understanding ASCII values, character conversion and lexicographical string comparison.