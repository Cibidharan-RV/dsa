# [89. Gray Code](https://leetcode.com/problems/gray-code/)

## Date
2026-12-08

## Difficulty
Medium

## Topics
- Math
- Backtracking
- Bit Manipulation

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/gray-code/submissions/2212313679)

- Generate the Gray code sequence by alternating between two bit-flipping operations.
- Start with `num = 0` and generate exactly `2^n` integers.
- During each iteration, append the current number and flip its least significant bit using `num ^= 1`.
- Append the resulting number.
- Identify the rightmost set bit using `num & -num`.
- Shift this isolated bit one position to the left and flip that position using `num ^= ((num & -num) << 1)`.
- Alternating these two operations generates the binary reflected Gray code sequence without repeating any number.
- Each transition flips exactly one bit, satisfying the Gray code adjacency property.
- The final generated number differs from zero only at the most significant bit of the n-bit representation, satisfying the cyclic property.

---

## Time Complexity

`O(2^n)` time, where n is the number of bits. Each iteration generates two numbers using constant-time bitwise operations.

## Space Complexity

`O(1)` auxiliary space. The returned list requires `O(2^n)` output space.

---

## Key Learning

- The expression `num & -num` isolates the rightmost set bit using two's complement representation.
- XOR with a single-bit mask guarantees that exactly one bit changes.
- Gray code sequences can be generated incrementally using bit-flipping rules without recursion or tracking previously visited numbers.
- When a problem requires exponentially many output elements, exponential time complexity can be asymptotically optimal.

---

## Similar Problems

- [1-bit and 2-bit Characters](https://leetcode.com/problems/1-bit-and-2-bit-characters/)
