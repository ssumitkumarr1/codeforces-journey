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