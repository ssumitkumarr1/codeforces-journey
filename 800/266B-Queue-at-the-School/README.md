# 266B - Queue at the School

**Rating:** 800  
**Classification:** A - Solved Independently

## Problem Understanding
Boys and girls stand in a queue. Every second, each boy standing immediately before a girl swaps positions with her. Find the final arrangement after t seconds.

## Approach
- Store the queue in a StringBuilder.
- Simulate each second using a loop.
- Check adjacent characters for the pattern `BG`.
- Swap them to `GB`.
- Increment the index after swapping to prevent the same boy from moving twice in one second.

## Complexity Analysis
- Time Complexity: O(n × t)
- Space Complexity: O(n)

## Key Learning
Using StringBuilder for mutable strings and implementing controlled adjacent swaps in simulation problems.