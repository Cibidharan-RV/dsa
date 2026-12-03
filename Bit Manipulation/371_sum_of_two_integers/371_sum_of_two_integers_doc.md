# [371. Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/)

## Date
2026-12-03

## Difficulty
Medium

## Topics
- Math
- Bit Manipulation

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/sum-of-two-integers/submissions/2208856943)

- Simulate binary addition using **full-adder logic** without using addition or subtraction operators on the operands.
- Process all 32 bits from the least significant bit to the most significant bit.
- Extract the corresponding bits of `a` and `b` using `(a >>> i) & 1` and `(b >>> i) & 1`.
- Calculate the sum bit using `aa ^ bb ^ carry`.
- Calculate the outgoing carry using `(aa & bb) | (carry & (aa ^ bb))`.
- The sum bit is set when an odd number of the three input bits are set.
- The outgoing carry is set when at least two of the three input bits are set.
- Insert the calculated sum bit at position `i` using `n |= sum << i`.
- Calculate the sum before updating the carry, since both expressions depend on the incoming carry.
- Processing all 32 bits also handles negative integers through Java's two's complement representation.

---

## Time Complexity

`O(32) = O(1)` time. Exactly 32 iterations are performed, with constant work per iteration.

## Space Complexity

`O(1)` auxiliary space. Only a fixed number of variables are maintained.

---

## Key Learning

- **Full-adder logic:** XOR calculates the sum bit, while AND and OR determine the carry.
- **Bit extraction:** `(n >>> i) & 1` extracts and normalizes the i-th bit to either `0` or `1`.
- **Bit reconstruction:** `ans |= bit << i` places a calculated bit at its required position.
- **State dependency:** When multiple state transitions depend on an existing value, preserve that value until all dependent calculations are completed.
- **Two's complement arithmetic:** The same binary addition logic works for both positive and negative integers.

---

## Mistakes Made

- Used `a & (1 << i)` and compared the result with `1`. This extracts a positional mask rather than a normalized bit value.
- Calculated the sum and outgoing carry without correctly accounting for the incoming carry in every case.
- Directly OR-ed the carry with the result, affecting the least significant bit instead of the current bit position.
- Used conditional branches that did not correctly represent all eight possible full-adder input combinations.

---

## Similar Problems

- [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/)
