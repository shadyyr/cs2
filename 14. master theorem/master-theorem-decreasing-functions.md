# Master Theorem for Solving Decreasing Function

Let $a > 0$ and $b > 0$ be constants, let $f(n)$ be a function, and let $T(n)$ be a function over the positive numbers defined by the recurrence:

$$T(n) = aT(n - b) + f(n)$$

where:

- $a > 0$,
- $b > 0$, and
- $f(n) = \Theta(n^k \log^p n)$, where $k \geq 0$ and $p \geq 0$

**Case 1:** If $a < 1$, then $\Theta(f(n)) = \Theta(n^k \log^p n)$

**Case 2:** If $a = 1$, then $\Theta(n \cdot f(n)) = \Theta(n^{k+1} \log^p n)$

**Case 3:** If $a > 1$, then $\Theta(a^{n/b} \cdot f(n)) = \Theta(a^{n/b} n^k \log^p n)$

Go through the examples discussed during the lecture.
