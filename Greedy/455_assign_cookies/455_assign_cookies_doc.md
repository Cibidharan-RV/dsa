# [455. Assign Cookies](https://leetcode.com/problems/assign-cookies/)

## Date
2026-12-14

## Difficulty
Easy

## Topics
- Array
- Two Pointers
- Greedy
- Sorting
- Quicksort

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/assign-cookies/submissions/2217023419)

Sort both the greed factors `g` and cookie sizes `s` in ascending order.

Use two pointers, where `i` represents the least greedy unsatisfied child and `j` represents the smallest available cookie.

- If `s[j] >= g[i]`, assign the cookie and advance both pointers. Using the smallest sufficient cookie preserves larger cookies for greedier children.
- Otherwise, discard the cookie by advancing `j`. Since even the least greedy remaining child cannot be satisfied, no subsequent child can benefit from it.

Each successful assignment increments `i`, so its final value represents the maximum number of satisfied children.

---

## Time Complexity

`O(n log n + m log m)`, where `n` is the number of children and `m` is the number of cookies. Sorting dominates the linear traversal.

## Space Complexity

`O(log n + log m)` auxiliary space under the standard in-place quicksort analysis. The two-pointer traversal uses `O(1)` space.

---

## Key Learning

- In **resource allocation** problems, assigning the smallest sufficient resource to the least demanding requirement preserves flexibility for future assignments.
- Sorting enables irreversible greedy decisions by establishing that a resource insufficient for the smallest remaining requirement is insufficient for every remaining requirement.
- An **exchange argument** establishes greedy correctness by showing that an optimal assignment can accommodate the greedy choice without reducing the number of successful assignments.

---

## Similar Problems

- 
