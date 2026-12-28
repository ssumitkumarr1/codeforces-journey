
# 71A - Way Too Long Words

**Platform:** Codeforces
**Rating:** 800
**Topics:** Strings, Implementation
**Classification:** A - Solved independently

[Problem Link](https://codeforces.com/problemset/problem/71/A)

## 1. Problem Understanding

Words containing more than 10 characters must be abbreviated.

Keep the first and last characters and replace the middle characters with their count.

## 2. Approach

1. Read the number of test cases.
2. Read each word.
3. If its length is greater than 10:
    - Print the first character.
    - Print length minus 2.
    - Print the last character.
4. Otherwise, print the original word.

## 3. Complexity Analysis

- Time Complexity: O(n) per word.
- Space Complexity: O(n) for storing the input word.

## 4. Important Test Cases

| Input | Output |
|---|---|
| word | word |
| localization | l10n |
| internationalization | i18n |
| pneumonoultramicroscopicsilicovolcanoconiosis | p43s |

## 5. Learning

Learned string length calculation, character access and conditional abbreviation.

## 6. Solving Assessment

**Classification: A - Solved independently.**
