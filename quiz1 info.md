# CS2 — Quiz 1 Study Guide

## Exam Info
- **Format:** Completely written (no multiple choice)
- **Weight:** 5% of grade
- **Scope:** Mini exam

---

## Topics

### 1. Being Clever
*Efficient vs. inefficient problem solving*

- **SLMP** — review strategy/approach
- **PA1 (Two Tracker)** — two-pointer / two-variable tracking technique
- **Lab 1** — covered concepts and patterns
- Basic **runtime analysis** — recognize O(n), O(n²), O(log n), etc.
- Know how to identify *why* one approach is better than another

---

### 2. Java Data Structures
*How they work, runtimes, pitfalls, and applied usage*

| Structure | Key Operations | Common Pitfalls |
|-----------|---------------|-----------------|
| ArrayList | get O(1), add O(1) amortized | Shifting on insert/remove is O(n) |
| LinkedList | add/remove head O(1) | get(i) is O(n); no random access |
| HashMap | get/put O(1) avg | Hash collisions; no ordering |
| HashSet | add/contains O(1) avg | No duplicates, unordered |
| Stack | push/pop O(1) | Use Deque in Java (Stack class is legacy) |
| Queue / Deque | enqueue/dequeue O(1) | LinkedList or ArrayDeque as backing |
| PriorityQueue | peek O(1), poll O(log n) | Natural ordering vs. custom Comparator |

- Be able to **use** these structures to solve small problems
- Know **class examples** that used each structure
- Understand **related concepts** (e.g., hashing, generics, iterators)

---

### 3. Backtracking
*Maze, N-Queens, Magic Square, PA2 (Word Search)*

#### Core Concepts
- **Recursion tree** — understand structure and how branches are pruned
- **Runtime** — typically exponential; know how to reason about it
- **Safety checker** — a function that validates whether a placement/move is legal before recursing
- **Backtracking function** — the main recursive function that places, recurses, and *undoes* on failure

#### You Should Be Able To
- [ ] Write a safety checker function from scratch
- [ ] Write a full backtracking function
- [ ] Trace the **output** of a backtracking algorithm step-by-step
- [ ] Read buggy backtracking code, identify the bug, and fix it

#### Problem Reference
| Problem | Key Idea |
|---------|----------|
| Maze | Find path from start to end; mark visited, unmark on backtrack |
| N-Queens | Place N queens so none attack; check row/col/diagonal safety |
| Magic Square | Fill grid so all rows/cols/diags sum equally |
| PA2 (Word Search) | Find word in 2D grid; recurse in all directions, backtrack on mismatch |

---

### 4. Disjoint Sets (Union-Find)
*Operations, representation, optimizations, runtime, applications*

#### Representation
- Array-based: `parent[]`, where `parent[i]` = parent of element `i`
- Root of a set has `parent[root] = root` (or `-1` / negative size)

#### Core Operations
| Operation | Description | Naive Runtime |
|-----------|-------------|---------------|
| `makeSet(x)` | Initialize element as its own set | O(1) |
| `find(x)` | Return root/representative of x's set | O(n) worst |
| `union(x, y)` | Merge the sets containing x and y | O(n) worst |

#### Optimization Techniques
- **Union by Rank** — always attach the shorter tree under the taller one; prevents skewed trees
- **Path Compression** — during `find`, make every node on the path point directly to the root; flattens the tree for future queries
- **Combined runtime:** nearly O(1) amortized per operation — O(α(n)), where α is the inverse Ackermann function (effectively constant)

#### You Should Be Able To
- [ ] Step through union/find operations on a diagram
- [ ] Code `find` with path compression
- [ ] Code `union` with union by rank
- [ ] Explain why each optimization improves runtime

#### Application — Cycle Detection in a Graph
- For each edge (u, v): if `find(u) == find(v)`, a **cycle exists**
- Otherwise, call `union(u, v)` and continue
- Review the exercise PDF provided in class

---

### 5. B-Tree / B+ Tree *(~30–40% of quiz)*
> ⚠️ **Info not yet provided** — fill in once released

#### To Cover (placeholder)
- [ ] Structure and properties of B-Trees vs. B+ Trees
- [ ] Insertion, deletion, search operations
- [ ] Node splitting and merging
- [ ] Runtime analysis
- [ ] When/why B+ Trees are preferred (e.g., databases, file systems)

---

## Study Checklist

- [ ] Review PA1 two-tracker approach and runtime
- [ ] Know runtimes for all major Java data structures
- [ ] Practice writing a backtracking function from scratch
- [ ] Trace through a backtracking recursion tree by hand
- [ ] Step through union-find operations manually (with and without optimizations)
- [ ] Code path compression + union by rank from memory
- [ ] Complete disjoint set exercise PDF
- [ ] Fill in B-Tree / B+ Tree section once notes are available
