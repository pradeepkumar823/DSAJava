<h2><a href="https://leetcode.com/problems/find-the-highest-altitude">1732. Find the Highest Altitude</a></h2>

<p>There is a biker going on a road trip. The road trip consists of <code>n + 1</code> points at various altitudes. The biker starts his trip on point <code>0</code> with altitude equal <code>0</code>.</p>

<p>You are given an integer array <code>gain</code> of length <code>n</code> where <code>gain[i]</code> is the <strong>net gain in altitude</strong> between points <code>i</code>​​​​​​ and <code>i + 1</code> for all (<code>0 &lt;= i &lt; n)</code>. Return <em>the <strong>highest altitude</strong> of a point.</em></p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> gain = [-5,1,5,0,-7]
<strong>Output:</strong> 1
<strong>Explanation:</strong> The altitudes are [0,-5,-4,1,1,-6]. The highest is 1.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> gain = [-4,-3,-2,-1,4,3,2]
<strong>Output:</strong> 0
<strong>Explanation:</strong> The altitudes are [0,-4,-7,-9,-10,-6,-3,-1]. The highest is 0.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == gain.length</code></li>
	<li><code>1 &lt;= n &lt;= 100</code></li>
	<li><code>-100 &lt;= gain[i] &lt;= 100</code></li>
</ul>


---

# 🛍️ Find-the-Highest-Altitude | Explained

## Approach 1: Running Prefix Sum (Single Pass)

### Intuition
Think of a road trip through rolling mountains starting at sea level (altitude 0). Each element in `gain` simply tells you whether the road climbs upward or slopes downward by that many meters. You do not need to construct and store the full elevation profile of every campsite along the way. Instead, you keep an eye on your car's altimeter at each stage and remember the highest number you ever observe.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Start at sea level"] --> B["Add net altitude change"]
    B --> C["Update peak altitude"]
    C --> D{"More changes left"}
    D -- "Yes" --> B
    D -- "No" --> E["Return peak altitude"]
```

### Approach
1. **Initialize Ground State:** Start at altitude `0`. The maximum altitude seen so far is also `0` because the journey begins at sea level.
2. **Iterate and Accumulate:** Step through each net gain in the route. Add the current gain to the cumulative altitude counter.
3. **Track Peak:** After each step, compare the current elevation against the highest recorded elevation so far and update the record if a new peak is reached.
4. **Return Maximum:** After processing all changes, the recorded peak represents the highest elevation reached during the trip.

### Detailed Code Analysis
The method initializes two scalar variables: `maxAltitude` and `currentAltitude`, both set to `0`. Initializing `maxAltitude` to `0` rather than negative infinity is essential because the biker starts at point `0` with an altitude of `0`. Even if all altitude changes are negative (purely downhill), the highest point of the journey remains the starting point.

The `for-each` loop traverses through the `gain` array sequentially. In each iteration, `currentAltitude += change;` updates the running elevation. This acts as an on-the-fly prefix sum without needing extra memory to hold intermediate points.

Within the same loop iteration, an `if` condition compares `currentAltitude` against `maxAltitude`. If the newly computed elevation exceeds the previous record, `maxAltitude` is overwritten. Once the loop exhausts all elements, `maxAltitude` is returned directly.

### Code
```java
class Solution {
    public int largestAltitude(int[] gain) {
        int maxAltitude = 0;
        int currentAltitude = 0;

        // Traverse altitude changes
        for (int change : gain) {
            currentAltitude += change;

            // Track highest altitude reached
            if (currentAltitude > maxAltitude) {
                maxAltitude = currentAltitude;
            }
        }

        return maxAltitude;
    }
}
```

### Complexity
- **Time:** $O(n)$, where $n$ is the length of the `gain` array. We iterate through the array exactly once, performing constant-time $O(1)$ arithmetic and comparisons at each step.
- **Space:** $O(1)$. No auxiliary arrays or data structures are allocated; only two integer variables are kept in memory regardless of the input size.

---

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **How would you adapt this solution if the altitude points arrive as an infinite stream?**
   The current running sum approach already handles streaming inputs naturally. Because state is maintained using only two variables (`currentAltitude` and `maxAltitude`), elements can be consumed one by one from an input stream without buffering past values.

2. **What if the problem asked for the point (index) where the highest altitude was reached?**
   You would introduce an additional variable (e.g., `maxIndex = 0`) and a loop counter. Whenever `currentAltitude > maxAltitude`, you update both `maxAltitude` and set `maxIndex = i + 1` (accounting for the 1-based indexing of point labels).