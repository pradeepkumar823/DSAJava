<h2><a href="https://leetcode.com/problems/number-of-good-pairs">1512. Number of Good Pairs</a></h2>

<p>Given an array of integers <code>nums</code>, return <em>the number of <strong>good pairs</strong></em>.</p>

<p>A pair <code>(i, j)</code> is called <em>good</em> if <code>nums[i] == nums[j]</code> and <code>i</code> &lt; <code>j</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,3,1,1,3]
<strong>Output:</strong> 4
<strong>Explanation:</strong> There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [1,1,1,1]
<strong>Output:</strong> 6
<strong>Explanation:</strong> Each pair in the array are <em>good</em>.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,3]
<strong>Output:</strong> 0
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 100</code></li>
	<li><code>1 &lt;= nums[i] &lt;= 100</code></li>
</ul>


---

# 🛍️ Number-of-Good-Pairs | Explained

## Approach 1: One-Pass Hash Map (Running Pair Count)

### Intuition
Think of this problem like people arriving at a party wearing colored shirts. Every time someone enters wearing a blue shirt, they can form a valid pair with every person already inside who is also wearing a blue shirt. If there are already 3 people wearing blue, the newcomer immediately forms 3 new pairs. Instead of recounting all pairs at the end using combinations, we can tally newly formed pairs on the fly as each number arrives.

### Algorithm Visualized

```mermaid
flowchart TD
    A["Iterate through each number"] --> B{"Seen number before"}
    B -- "Yes" --> C["Add previous count to total"]
    B -- "No" --> D["Set initial count to one"]
    C --> E["Increment frequency in map"]
    D --> F["Check next number"]
    E --> F
    F --> G["Return total good pairs"]
```

### Approach
1. Initialize a hash table to track how many times each number has appeared so far, along with an accumulator for total pairs.
2. Iterate through each number in the array.
3. If the number has been seen before, add its existing frequency to the running total pair count (since the current number pairs with each prior occurrence).
4. Increment the recorded frequency of the current number in the map by one (or set it to one if it is the first occurrence).
5. Once all numbers are processed, return the total accumulated pairs.

### Detailed Code Analysis
The method begins by initializing `numCount` as a `HashMap` to store element-to-frequency mappings, along with `count` initialized to `0` to accumulate valid pairs.

Inside the loop iterating over `nums`, the code checks `numCount.containsKey(num)`. If true, the current number matches previously seen elements. The line `count += numCount.get(num)` immediately increases the pair count by the number of prior occurrences, and the map entry is updated by incrementing its frequency by one.

If the number has not been encountered yet, the `else` branch executes, registering the number in `numCount` with an initial frequency of `1`. This entry will allow any future duplicate to form pairs with it. Finally, the accumulated `count` is returned.

### Code
```java
class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer, Integer> numCount = new HashMap<>();
        int count = 0;
        for (int num : nums) {
            if (numCount.containsKey(num)) {
                count += numCount.get(num);
                numCount.put(num, numCount.get(num) + 1);
            } else {
                numCount.put(num, 1);
            }
        }
        return count;
    }
}
```

### Complexity
- **Time:** $O(n)$, where $n$ is the length of `nums`. We traverse the array once, and each hash map lookup and insertion runs in $O(1)$ average time.
- **Space:** $O(u)$, where $u$ is the number of unique elements in `nums`. In the worst case where all elements are distinct, the map stores $n$ entries, resulting in $O(n)$ space complexity.

---

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **How can you optimize space if the problem constraints state $1 \le nums[i] \le 100$?**
   Instead of a generic `HashMap`, you can use a fixed-size primitive array `int[] freq = new int[101]`. This eliminates object overhead, avoids hashing collisions, and reduces auxiliary space to $O(1)$.

2. **Can this problem be solved using combinatorics instead of running sums?**
   Yes. You can first build the complete frequency map, and then for each count $k$, add $\frac{k \times (k - 1)}{2}$ to the answer. Both approaches share identical time and space complexities, but the one-pass approach avoids the second iteration.