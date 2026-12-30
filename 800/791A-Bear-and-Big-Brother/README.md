# 791A - Bear and Big Brother

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
Limak and Bob have different initial weights. Limak's weight triples every year, while Bob's weight doubles. Find the minimum number of years until Limak becomes strictly heavier.

## Approach
- Read both initial weights.
- Use a while loop while Limak's weight is less than or equal to Bob's.
- Multiply Limak's weight by 3 and Bob's by 2 each year.
- Increment the year counter.
- Print the counter when Limak becomes heavier.

## Complexity Analysis
- Time Complexity: O(k), where k is the number of years.
- Space Complexity: O(1)

## Key Learning
Using loops to simulate repeated changes and understanding strict comparison conditions.