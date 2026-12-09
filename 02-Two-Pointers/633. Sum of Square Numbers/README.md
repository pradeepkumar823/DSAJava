<h2><a href="https://leetcode.com/problems/sum-of-square-numbers">633. Sum of Square Numbers</a></h2>

<p>Given a non-negative integer <code>c</code>, decide whether there're two integers <code>a</code> and <code>b</code> such that <code>a<sup>2</sup> + b<sup>2</sup> = c</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> c = 5
<strong>Output:</strong> true
<strong>Explanation:</strong> 1 * 1 + 2 * 2 = 5
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> c = 3
<strong>Output:</strong> false
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= c &lt;= 2<sup>31</sup> - 1</code></li>
</ul>


---

# 🛍️ Sum-of-Square-Numbers | Explained

## Approach 1: Binary Search Bound with Two Pointers
### Intuition
Imagine trying to balance a scale with two weighted blocks whose weights must both be square numbers ($0^2, 1^2, 2^2, \dots$). Because squares are strictly increasing, this setup behaves like a sorted list. 

If the combined weight of your smallest available block and your largest available block is too heavy, your largest block is simply too big—so you swap it for a smaller one. If the sum is too light, your smallest block is too light—so you swap it for a heavier one. To avoid checking numbers that are way too large from the start, we first find the integer square root of the target to set a hard ceiling for our heaviest block.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Start search for integer root"] --> B["Compute mid squared"]
    B --> C["Shrink search space"]
    C --> D["Set two pointer bounds"]
    D --> E["Calculate sum of squares"]
    E --> F["Adjust pointers until match"]
    F --> G["Return match or false"]
```

### Approach
1. **Find the Integer Square Root Ceiling:** Use binary search in the range $[1, c]$ to locate $\lfloor\sqrt{c}\rfloor$. Along the way, if any midpoint squared equals $c$ exactly, return `true` immediately ($0^2 + \text{mid}^2 = c$).
2. **Initialize Two Pointers:** Place the left pointer at $0$ (the minimum non-negative value) and the right pointer at the integer square root found in step 1.
3. **Squeeze the Pointers:**
   - Calculate $l^2 + r^2$.
   - If the sum matches $c$, return `true`.
   - If the sum exceeds $c$, decrement the right pointer to reduce the total.
   - If the sum is less than $c$, increment the left pointer to increase the total.
4. **Exhaustion:** If the left pointer crosses the right pointer without finding a match, no valid pair of integers exists, so return `false`.

### Detailed Code Analysis
The algorithm begins by declaring variables using `long` instead of `int`. Because $c$ can be as large as $2^{31} - 1$, squaring values in the 32-bit range will trigger integer overflow. Using 64-bit `long` types prevents silent negative wrap-arounds when evaluating midpoints and sums.

The first `while` loop implements a standard binary search over the search interval `[1, c]`. It calculates `mid` and checks `mid * mid`. If an exact square matches `c`, it terminates early. Otherwise, it tracks the floor of the square root inside `root` and narrows the window until `l > r`.

The second `while` loop implements the two-pointer scan. With `l` reset to `0` and `r` assigned to `root`, every valid candidate pair falls strictly within this bounded range. The sum `l * l + r * r` is evaluated at each iteration, monotonically stepping inward by adjusting either `l` or `r` based on whether the sum is currently lower or higher than `c`.

### Code
```java
class Solution {
    public boolean judgeSquareSum(int c) {
        long root = 0;
        long l = 1;
        long r = c;
        
        // Binary search to find the integer square root of c
        while (l <= r) {
            long mid = l + (r - l) / 2;
            long prod = mid * mid;
            if (prod == c) return true;
            if (prod > c) {
                r = mid - 1;
            } else {
                root = mid;
                l = mid + 1;
            }
        }
        
        l = 0;
        r = root;
        
        // Two-pointer approach to find if two squares sum to c
        while (l <= r) {
            long prod = l * l + r * r;
            if (prod == c) return true;
            if (prod > c) {
                r--;
            } else {
                l++;
            }
        }
        
        return false;
    }
}
```

### Complexity
- **Time:** $O(\sqrt{c})$. The binary search for the integer square root takes $O(\log c)$ time. The two-pointer search inspects each candidate from $0$ to $\lfloor\sqrt{c}\rfloor$ at most once, which takes $O(\sqrt{c})$ iterations. Dominant time: $O(\sqrt{c})$.
- **Space:** $O(1)$. Only a few 64-bit integer registers (`root`, `l`, `r`, `mid`, `prod`) are used regardless of input size.

## 🕵️‍♂️ Follow-up Questions (Optional)
- **Can we eliminate the manual binary search?**  
  Yes. You can compute the ceiling directly using `long r = (long) Math.sqrt(c);`, which runs in $O(1)$ hardware instructions and reduces the code size while preserving the same asymptotic complexity.
- **Can this be solved using number theory?**  
  Yes, using Fermat's Theorem on sums of two squares. An integer $c$ can be written as the sum of two squares if and only if every prime factor of the form $4k + 3$ appears with an even exponent in the prime factorization of $c$. Factoring up to $\sqrt{c}$ gives an alternative $O(\sqrt{c})$ approach that requires no two-pointer search.