# 🧑‍💼 Interview Questions

---

# Q1. Why is position alone NOT enough?

Because future possibilities depend on previous jump size.

Same stone can produce different outcomes
depending on previous jump.

Therefore:

```text
(position, jump)
```

must be DP state.

---

# Q2. Why use HashMap?

HashMap provides:

```text
O(1)
```

lookup for checking whether next stone exists.

Without hashmap:
```text
O(n)
```

search every time.

---

# Q3. Why reject nextJump <= 0?

- jump 0 means staying on same stone
- negative jump means backward movement
- may cause infinite recursion

---

# Q4. What does solve(index, jump) mean?

```java
solve(index, jump)
```

means:

```text
Can frog reach last stone
from current index
with previous jump = jump ?
```

---

# Q5. Why memoization?

Many states repeat.

Memoization avoids recomputation.

---

# Q6. Why complexity becomes O(n²)?

Because:
- index can vary O(n)
- jump can vary O(n)

Total states:
```text
O(n²)
```