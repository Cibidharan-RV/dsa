# [55. Jump Game](https://leetcode.com/problems/jump-game/)

## Date
2026-12-16

## Difficulty
Medium

## Topics
- Array
- Dynamic Programming
- Greedy

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/jump-game/submissions/2218650427)

Maintain `maxReach`, the farthest index reachable from the starting position using the indices processed so far.

Since each element represents the **maximum jump length**, every index between the current position and its maximum jump destination is also reachable. This allows the entire reachable range to be represented using a single variable.

For each index `i`:

- If `i > maxReach`, the current index is unreachable. No previously visited index can bridge this gap, so return `false`.
- Otherwise, update `maxReach = Math.max(maxReach, i + nums[i])` to extend the reachable range whenever possible.
- If `maxReach >= nums.length - 1`, the last index is reachable, so return `true`.

The greedy approach evaluates every reachable position without committing to a specific jump sequence.

---

## Time Complexity

`O(n)`, where `n` is the length of `nums`. Each index is processed at most once.

## Space Complexity

`O(1)` auxiliary space for tracking the farthest reachable index.

---

## Key Learning

- When reachable states form a **continuous range**, the entire range can be represented by its boundary instead of tracking individual states.
- Maximizing the **farthest reachable index** differs from always taking the longest available jump. The former preserves all intermediate possibilities.
- A zero is only an obstacle when no previously reachable position can jump beyond it, provided it is not the destination.
- A greedy approach can eliminate branching when one state captures all relevant information from previously explored possibilities.

---

## Similar Problems

- [Jump Game II](https://leetcode.com/problems/jump-game-ii/)
- [Jump Game III](https://leetcode.com/problems/jump-game-iii/)
- [Jump Game VII](https://leetcode.com/problems/jump-game-vii/)
- [Jump Game VIII](https://leetcode.com/problems/jump-game-viii/)
- [Minimum Number of Visited Cells in a Grid](https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/)
- [Largest Element in an Array after Merge Operations](https://leetcode.com/problems/largest-element-in-an-array-after-merge-operations/)
