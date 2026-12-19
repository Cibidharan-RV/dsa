# [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/)

## Date
2026-12-19

## Difficulty
Medium

## Topics
- Array
- Dynamic Programming
- Greedy

---

## Idea

[View Submission on LeetCode](https://leetcode.com/problems/jump-game-ii/submissions/2220382789)

Use a **greedy approach** that treats each jump as a range of reachable indices, similar to BFS levels.

- `curEnd` represents the farthest index reachable using the current number of jumps.
- `max` represents the farthest index reachable with one additional jump from the indices explored so far.
- `count` represents the minimum number of jumps committed.

For every index `i`, update `max` using `Math.max(i + nums[i], max)`.

When `i == curEnd`, every index reachable within the current jump count has been explored. An additional jump is necessary to move beyond this boundary. Increment `count` and extend `curEnd` to `max`.

Choosing the farthest reachable boundary ensures that each jump covers the maximum possible range, minimizing the total number of jumps.

Stop before the last index to avoid counting an unnecessary jump after reaching the destination. A single-element array naturally returns `0`.

---

## Time Complexity

`O(n)`, where `n` is the length of `nums`. Each index is processed once.

## Space Complexity

`O(1)` auxiliary space. Only four integer variables are maintained.

---

## Key Learning

- A **greedy range expansion** can simulate BFS levels without explicitly maintaining a queue.
- Separate the **current reachable boundary** from the **next reachable boundary** when optimizing the number of transitions.
- Delay committing to a greedy decision until all candidates within the current range have been evaluated.
- Maximizing the **reachable index** `i + nums[i]` differs from maximizing the jump length `nums[i]`.

---

## Similar Problems

- [Jump Game](https://leetcode.com/problems/jump-game/)
- [Jump Game III](https://leetcode.com/problems/jump-game-iii/)
- [Jump Game VII](https://leetcode.com/problems/jump-game-vii/)
- [Jump Game VIII](https://leetcode.com/problems/jump-game-viii/)
- [Minimum Number of Visited Cells in a Grid](https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/)
- [Maximum Number of Jumps to Reach the Last Index](https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/)
- [Visit Array Positions to Maximize Score](https://leetcode.com/problems/visit-array-positions-to-maximize-score/)
