# [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/)

## Date
2026-12-20

## Difficulty
Medium

## Topics
- Array
- Dynamic Programming
- Greedy
- Sorting

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/non-overlapping-intervals/submissions/2221388344)

The goal is to **minimize the number of intervals removed**, which is
equivalent to maximizing the number of non-overlapping intervals retained.

Sort the intervals in ascending order of their ending points.

The greedy observation is that choosing the interval that **ends earliest**
leaves the maximum possible room for future intervals.

Maintain `end` as the ending point of the last retained interval.

- If `intervals[i][0] < end`, the current interval overlaps with the
  previously retained interval. Remove the current interval by incrementing
  `count`.
- Otherwise, retain the current interval and update `end`.

Since the intervals are sorted by ending points, replacing the retained
interval with an overlapping interval can never provide more room for
future intervals. Therefore, retaining the earliest-ending interval is
always a safe greedy choice.

Intervals sharing only an endpoint are considered non-overlapping,
which is why the comparison uses `<` instead of `<=`.

---

## Time Complexity

`O(n log n)`, where `n` is the number of intervals. Sorting takes `O(n log n)` and traversal takes `O(n)`.

## Space Complexity

`O(n)` auxiliary space in the worst case for Java's object-array sorting. The greedy traversal uses `O(1)` space.

---

## Key Learning

- **Minimization to maximization** — minimizing removals is equivalent to maximizing valid selections.
- In interval scheduling problems that maximize the number of non-overlapping intervals, prioritize the **earliest ending point**.
- A greedy choice can be justified using an **exchange argument**. Replacing any first interval of an optimal selection with the earliest-ending interval preserves the feasibility of all subsequent selections.
- When processing sorted intervals, a single boundary can be sufficient to represent all relevant information about previously selected intervals.

---

## Similar Problems

- [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/)
- [Determine if Two Events Have Conflict](https://leetcode.com/problems/determine-if-two-events-have-conflict/)
