# 🐸 LeetCode 403 — Frog Jump

## 🔗 Problem Link
https://leetcode.com/problems/frog-jump/

---

# 📌 Problem Statement

A frog is crossing a river.

The river contains stones at different positions:

```text
stones = [0,1,3,5,6,8,12,17]
```

The frog:
- starts at stone 0
- first jump must be exactly 1
- if previous jump was k,
  next jump can be:
  
k-1
k
k+1

- frog can only move forward
- frog must land exactly on a stone

Return true if frog can reach the last stone.

---

# 🧠 Core Intuition

This is NOT a normal jump game.

Here:
future movement depends on previous jump.

So:
same stone can behave differently
depending on previous jump size.

Example:

At stone = 8

Case 1:
previous jump = 2

Allowed:
1,2,3

Cannot reach 12.

---

Case 2:
previous jump = 4

Allowed:
3,4,5

Can reach 12.

Therefore:

```text
position alone is NOT enough
```

We need:

```text
(position, previousJump)
```

This becomes our DP state.

---

# 🧠 DP State

```java
solve(index, jump)
```

Meaning:

```text
Can frog reach the last stone
starting from current index
with previous jump = jump ?
```

---

# ⚡ Why HashMap?

We repeatedly need to check:

```text
Does next stone exist?
```

Without hashmap:
```text
O(n)
```

With hashmap:
```text
O(1)
```

---

# 🚀 Approach

1. Store:
```text
stoneValue → index
```

inside HashMap.

2. Use recursion + memoization.

3. From every state:
```text
(index, jump)
```

try:
```text
jump-1
jump
jump+1
```

4. If any path reaches last stone:
```text
return true
```

---

# ⏱️ Complexity

## Time Complexity
```text
O(n²)
```

## Space Complexity
```text
O(n²)
```

---

# 🔥 Key Learnings

- DP state design
- Why previous state matters
- Memoization
- HashMap optimization
- Backtracking intuition