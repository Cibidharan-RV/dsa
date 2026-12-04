# [201. Bitwise AND of Numbers Range](https://leetcode.com/problems/bitwise-and-of-numbers-range/)

## Date
2026-12-04

## Difficulty
Medium

## Topics
- Bit Manipulation

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/bitwise-and-of-numbers-range/submissions/2209169102)

- The bitwise AND of a range preserves only the bits that remain set in every number within that range.
- If `left == right`, return `left`, since the range contains only one number.
- If `left` is smaller than `Integer.highestOneBit(right)`, the range crosses a power-of-two boundary, making the result zero.
- Calculate the difference `d = right - left`.
- Determine its **bit length** using `n = 32 - Integer.numberOfLeadingZeros(d)`.
- The lowest `n` bits must encounter a zero somewhere within the range.
- For higher bit positions, the range is too short to cross an entire zero segment. Therefore, a bit set in both endpoints remains set throughout the range.
- Calculate `left & right` to retain common set bits.
- Apply the mask `-1 << n` to clear the lowest `n` bits and obtain the final result.

---

## Time Complexity

`O(1)` time. All operations work on fixed-width 32-bit integers.

## Space Complexity

`O(1)` auxiliary space. Only a fixed number of variables are maintained.

---

## Key Learning

- The **bit length** of a positive integer can be calculated using `32 - Integer.numberOfLeadingZeros(n)` without floating-point logarithms.
- The expression `-1 << n` constructs a mask that clears the lowest `n` bits while preserving higher bits, for shift distances from 0 to 31.
- When two non-negative endpoints have different highest set-bit positions, their inclusive range has a bitwise AND of zero.
- The numerical difference between two endpoints can determine which lower bit positions must encounter a zero within a consecutive integer range.

---

## Mistakes Made

- Initially used `floor(log2(right - left))` to determine the number of bits to clear, overlooking the additional bit position.
- Initially attempted to clear bits from either endpoint independently, overlooking the need to eliminate higher bits that differ between the endpoints.
- Initially considered returning zero whenever `right` was a power of two, overlooking the single-element range.

---

## Similar Problems

- [Longest Nice Subarray](https://leetcode.com/problems/longest-nice-subarray/)
