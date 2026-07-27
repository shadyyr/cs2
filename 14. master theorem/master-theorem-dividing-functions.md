# Master Theorem For Dividing Functions

In CS1 you have learned that to find the run-time of a recursive algorithm, we can take the help of a recurrence relation. After deriving the recurrence relation of a function, you have used the iterative and substitution method to solve the recurrence relation and get the run-time.

However, the Master Theorem can be used to easily get the run-time based on the recurrence relation. This note discusses the use of the Master Theorem to find the run-time of dividing functions (for example, Divide and Conquer algorithms will have this type of recurrence relation).

The **master theorem** provides a solution to the recurrence relations of the form:

$$T(n) = aT\left(\frac{n}{b}\right) + f(n)$$

for constants $a \geq 1$ and $b > 1$, with $f(n)$ asymptotically positive and $f(n)$ in the form $\Theta(n^k \log^p n)$.

Whenever you have a recurrence relation of this form, you should find the value of:

1. $\log_b a$, and
2. $k$

Then try to match one of the following cases to get the value of $T(n)$:

**Case 1:** if $\log_b a > k$, then $T(n) = \Theta(n^{\log_b a})$

**Case 2:** if $\log_b a = k$

- **Case 2.1:** if $p > -1$, then $T(n) = \Theta(n^k \log^{p+1} n)$
- **Case 2.2:** if $p = -1$, then $T(n) = \Theta(n^k \log\log n)$
- **Case 2.3:** if $p < -1$, then $T(n) = \Theta(n^k)$

**Case 3:** if $\log_b a < k$

- **Case 3.1:** if $p \geq 0$, then $T(n) = \Theta(n^k \log^p n)$
- **Case 3.2:** if $p < 0$, then $T(n) = \Theta(n^k)$

---
*Note: the original screenshot had a rendering glitch ("Unexpected text node: 'for constants'") from the source page — the text has been reconstructed correctly above as "for constants a ≥ 1 and b > 1..."*
