<h2><a href="https://leetcode.com/problems/unique-number-of-occurrences">1207. Unique Number of Occurrences</a></h2>

<p>Given an array of integers <code>arr</code>, return <code>true</code> <em>if the number of occurrences of each value in the array is <strong>unique</strong> or </em><code>false</code><em> otherwise</em>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> arr = [1,2,2,1,1,3]
<strong>Output:</strong> true
<strong>Explanation:</strong>&nbsp;The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> arr = [1,2]
<strong>Output:</strong> false
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> arr = [-3,0,1,-3,1,1,1,-3,10,0]
<strong>Output:</strong> true
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= arr.length &lt;= 1000</code></li>
	<li><code>-1000 &lt;= arr[i] &lt;= 1000</code></li>
</ul>


---

# 🛍️ Unique-Number-of-Occurrences | Explained

## Approach 1: Frequency Map and Seen Set

### Intuition
Imagine tallying votes for different items in an election. Each candidate gets a certain total number of votes. To ensure that every candidate has a distinct level of popularity, no two candidates can end up with the exact same vote total. If candidate A receives 3 votes, no other candidate can have exactly 3 votes. By counting each element's total appearances and then checking whether any count appears more than once, we determine if the occurrences are truly unique.

### Algorithm Visualized

```mermaid
flowchart TD
    A["Count frequencies in map"] --> B["Iterate through unique keys"]
    B --> C{"Frequency already in set"}
    C -- "Yes" --> D["Return false"]
    C -- "No" --> E["Add frequency to set"]
    E --> F["Finished checking all keys"]
    F --> G["Return true"]
```

### Approach
1. **Count Occurrences**: Traverse the input array `arr` and record the frequency of each unique integer using a hash map.
2. **Track Frequencies**: Traverse the generated frequencies using a hash set to track counts seen so far.
3. **Collision Check**: For each element's frequency:
   - If it already exists in the set, a duplicate frequency has been detected—return `false` immediately.
   - Otherwise, insert the frequency into the set.
4. **Validation Complete**: If the loop finishes without detecting duplicates, return `true`.

### Detailed Code Analysis

The first block initializes a `HashMap` called `map` and populates it by looping through the array `arr`. Using `map.getOrDefault(i, 0) + 1` allows the counter to increment cleanly without an explicit check for whether the key already exists. After this loop, every distinct integer from `arr` is paired with its total occurrence count.

The second block instantiates a `HashSet` called `set` to track encountered frequencies. The code iterates through the keys of the map via `map.keySet()`. For each key, it retrieves the count using `map.get(key)`. If `set.contains(...)` returns `true`, two different numbers share the exact same frequency, so the method terminates early and returns `false`.

The final block adds the count to the `set` if it was not already present. If all keys are processed without any frequency collisions, line 18 returns `true`, confirming all occurrence counts are unique.

### Code
```java
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        
        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
     
        for (int key : map.keySet()) {
            if (set.contains(map.get(key))) {
                return false;
            }
            set.add(map.get(key));
        }
        
        return true;
    }
}
```

### Complexity
- **Time:** $O(N)$, where $N$ is the length of `arr`. Building the frequency map requires iterating through all $N$ elements. Checking and inserting frequencies into the set takes $O(U)$ time, where $U$ is the number of unique elements ($U \le N$). Average hash operations take $O(1)$ time.
- **Space:** $O(U)$, where $U$ is the number of distinct elements in `arr`. The `map` holds $U$ key-value pairs, and the `set` holds at most $U$ unique frequency counts.

---

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **Can we make the verification step more concise in Java?**
   - Yes. Instead of manually looping and checking `set.contains()`, you can compare sizes:
     `return map.size() == new HashSet<>(map.values()).size();`
   - This converts all counts into a set; if any counts were duplicates, the set will collapse them, resulting in a smaller size than the map.

2. **How can we optimize space if the values are strictly bounded?**
   - If the problem constraints state elements fall within $[-1000, 1000]$, a fixed-size array of length $2001$ (`int[2001]`) can replace the `HashMap`. This eliminates object allocation overhead and avoids hash collisions entirely.