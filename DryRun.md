# 🧪 Dry Run

Input:

```text
stones = [0,1,3,5,6,8,12,17]
```

---

# STEP 1

Current:
```text
0
```

First jump:
```text
1
```

Move:
```text
0 → 1
```

---

# STEP 2

Current:
```text
1
```

Previous jump:
```text
1
```

Allowed:
```text
0,1,2
```

Useful:
```text
1,2
```

---

## Jump = 1

```text
1 + 1 = 2
```

Stone exists?
```text
NO ❌
```

---

## Jump = 2

```text
1 + 2 = 3
```

Stone exists?
```text
YES ✅
```

Move:
```text
1 → 3
```

---

# Continue similarly...

Successful path:

```text
0 → 1 → 3 → 5 → 8 → 12 → 17
```