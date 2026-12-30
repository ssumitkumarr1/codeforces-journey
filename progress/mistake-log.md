# Codeforces Mistake Journal

## 4A - Watermelon

**Mistake Type:** Edge Case / Logical Error

**Initial Approach:**
Checked only whether the watermelon weight was even.

**What went wrong:**
Weight = 2 is even, but it cannot be divided into two positive even parts.

**Counterexample:**
Input:
2

Expected Output:
NO

**Correction:**
Added the condition:

w >= 4 && w % 2 == 0

**Key Learning:**
Always check minimum constraints and boundary cases.

---

## 158A - Next Round

**Mistake Type:** Edge Case / Logical Error

**What went wrong:**
The initial solution returned zero whenever the k-th participant's score was zero.

**Counterexample:**
Input:
5 5
3 2 1 0 0

Expected Output:
3

**Correction:**
Removed the unnecessary condition checking whether the k-th score was positive.

**Key Learning:**
Participants before position k can still qualify if their scores are positive.

---

## Day 2 – 29 December 2026

### 50A - Domino Piling
- No significant mistake recorded.
- Successfully solved the problem using mathematical reasoning.

### 282A - Bit++
- No significant mistake recorded.
- Successfully handled increment and decrement operations.

### 339A - Helpful Maths
- No significant mistake recorded.
- Successfully extracted and sorted the numbers.

### 266A - Stones on the Table
- No significant mistake recorded.
- Successfully handled adjacent character comparisons.

### 112A - Petya and Strings
- Referred to the ASCII table to understand uppercase and lowercase character values.
- Learned how character conversion helps in case-insensitive comparison.

### Key Learning
Always understand the underlying concept instead of memorising an implementation. External references can be useful learning tools.


---

## Day 3 – 30 December 2026

### 617A - Elephant
- No significant implementation mistakes recorded.
- Successfully applied greedy reasoning to minimise the number of moves.

### 791A - Bear and Big Brother
- No significant implementation mistakes recorded.
- Correctly used the strict comparison condition `l <= b` to continue until Limak became heavier.

### 136A - Presents
- Initially struggled to understand the English problem statement.
- Needed assistance interpreting the giver-to-receiver relationship.
- Independently implemented reverse mapping using an auxiliary array.

### 266B - Queue at the School
- No significant implementation mistakes recorded.
- Correctly used `i++` after swapping to prevent a boy from moving twice in one second.

### 41A - Translation
- No significant implementation mistakes recorded.
- Independently implemented reverse string comparison using two indices.

### Key Learning
Understanding the problem statement is an essential part of solving a programming problem. Continue improving English comprehension alongside coding ability.


