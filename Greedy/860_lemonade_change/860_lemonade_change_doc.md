# [860. Lemonade Change](https://leetcode.com/problems/lemonade-change/)

## Date
2026-12-15

## Difficulty
Easy

## Topics
- Array
- Greedy

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/lemonade-change/submissions/2217788321)

Process customers in the given order while maintaining the number of available `5`, `10`, and `20` denomination bills using `fives`, `tens`.

- For a `5` bill, no change is required.
- For a `10` bill, return one `5` bill.
- For a `20` bill, preferentially return one `10` and one `5` bill. If unavailable, return three `5` bills.

The **greedy choice** is to prioritize using a `10` bill whenever possible because `5` bills are more versatile. They are required to provide change for both `10` and `20` bills, whereas `10` bills can only be used to provide change for `20` bills.

If the required change cannot be provided at any point, return `false`. Otherwise, return `true` after processing all customers.

---

## Time Complexity

`O(n)`, where `n` is the number of customers. Each transaction requires constant-time operations.

## Space Complexity

`O(1)` auxiliary space for three denomination counters.

---

## Key Learning

- When multiple valid greedy choices exist, prioritize consuming **less versatile resources** to preserve flexibility for future requirements.
- A greedy choice is safe when its resulting state can satisfy every future requirement that an alternative choice could satisfy.
- Track only resources that influence future decisions. The `20` bill counter is unnecessary because the maximum required change is `15`.

---

## Similar Problems

- 
