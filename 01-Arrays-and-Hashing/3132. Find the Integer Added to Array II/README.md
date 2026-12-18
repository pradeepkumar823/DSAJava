<h2><a href="https://leetcode.com/problems/find-the-integer-added-to-array-ii">3132. Find the Integer Added to Array II</a></h2>

<p>You are given two integer arrays <code>nums1</code> and <code>nums2</code>.</p>

<p>We say that <code>nums2</code> is reachable from <code>nums1</code> with an integer <code>x</code> if there exist two elements in <code>nums1</code> that, when removed, and <code>x</code> is added to all the remaining elements of <code>nums1</code> (or subtracted in the case of a negative <code>x</code>), the resulting array becomes equal to <code>nums2</code>. Two arrays are considered <strong>equal</strong> when they contain the same integers with the same frequencies.</p>

<p>Return the <strong>minimum</strong> possible integer <code>x</code> that makes <code>nums2</code> reachable from <code>nums1</code>.</p>

<p>It is guaranteed that <code>nums2</code> is reachable from <code>nums1</code> with at least one <code>x</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io" style="font-family: Menlo, sans-serif; font-size: 0.85rem;">nums1 = [4,20,16,12,8], nums2 = [14,18,10]</span></p>

<p><strong>Output:</strong> <span class="example-io" style="font-family: Menlo, sans-serif; font-size: 0.85rem;">-2</span></p>

<p><strong>Explanation:</strong></p>

<p>After removing elements at indices <code>[0,4]</code> and adding -2, <code>nums1</code> becomes <code>[18,14,10]</code>.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io" style="font-family: Menlo, sans-serif; font-size: 0.85rem;">nums1 = [3,5,5,3], nums2 = [7,7]</span></p>

<p><strong>Output:</strong> <span class="example-io" style="font-family: Menlo, sans-serif; font-size: 0.85rem;">2</span></p>

<p><strong>Explanation:</strong></p>

<p>After removing elements at indices <code>[0,3]</code> and adding 2, <code>nums1</code> becomes <code>[7,7]</code>.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>3 &lt;= nums1.length &lt;= 200</code></li>
	<li><code>nums2.length == nums1.length - 2</code></li>
	<li><code>0 &lt;= nums1[i], nums2[i] &lt;= 1000</code></li>
	<li>
	<p>It is guaranteed that <code>nums2</code> is reachable from <code>nums1</code> with at least one <code>x</code>.</p>
	</li>
</ul>


---

# 🛍️ Find-the-Integer-Added-to-Array-II | Explained

## Approach 1: Sort and Exhaustive Difference Check

### Intuition
Imagine you are given a master set of keys (`nums1`) and a set of locks (`nums2`). You are told that exactly two decoy keys were removed from the master set, and every remaining key was lengthened by some unknown integer `x` to fit the locks. 

Because sorting both sets aligns them in the same relative order, the first lock (`nums2[0]`) must correspond to one of the keys in the sorted master set. By guessing which key matches `nums2[0]`, we can deduce the exact shift `diff = nums2[0] - nums1[k]`. Once `diff` is fixed, we simply test whether every lock in `nums2` can find a unique corresponding key in `nums1`.

### Algorithm Visualized

```mermaid
flowchart TD
    A["Sort both arrays"] --> B["Pick element to test difference"]
    B --> C["Match each element in nums2"]
    C --> D{"All matched"}
    D -- "Yes" --> E["Update minimum difference"]
    D -- "No" --> B
    E --> F["Return smallest difference"]
```

### Approach
1. **Sort Both Arrays:** Sort `nums1` and `nums2` in non-decreasing order so elements can be paired monotonically.
2. **Iterate Candidates:** Loop through each index `k` of `nums1`. Assume `nums1[k]` matches `nums2[0]`, which defines the candidate shift `diff = nums2[0] - nums1[k]`.
3. **Validate the Shift:** 
   - Initialize a boolean visited array `vis` of size `n1` to ensure each element in `nums1` is used at most once.
   - For every element in `nums2`, scan linearly through `nums1` to find an unvisited element where `nums2[j] - nums1[i] == diff`.
   - Track the total number of successful pairings using a counter `cnt`.
4. **Update Result:** If `cnt == nums2.length`, the shift is valid. Update `min` with `Math.min(min, diff)`.
5. **Return Answer:** Return the smallest valid `min` found after testing all possible starting keys.

### Detailed Code Analysis

**Array Preprocessing**  
The arrays are sorted using `Arrays.sort(nums1)` and `Arrays.sort(nums2)`. Sorting establishes an invariant where smaller values in `nums2` must correspond to smaller valid values in `nums1`. Variable `min` is initialized to `Integer.MAX_VALUE` to track the lowest valid addition found across all iterations.

**Candidate Selection Loop**  
The `while (k < nums1.length)` loop tests each `nums1[k]` as the counterpart to `nums2[0]`. Inside the loop, `diff` is computed as `nums2[0] - nums1[k]`. A fresh boolean array `vis` of size `n1` is instantiated for every candidate to prevent reusing the same index from `nums1`.

**Nested Verification Loop**  
The nested `for` loops attempt to match every element in `nums2` with an element in `nums1`. For each `nums2[j]`, the inner loop scans `nums1` from left to right. When a matching difference is found at an unvisited index (`vis[i] == false`), the index is marked visited, `cnt` is incremented, and the inner loop immediately breaks to proceed to the next element of `nums2`.

**Validation and State Update**  
After checking all elements in `nums2`, the code verifies whether `cnt == nums2.length`. If true, every required element was successfully paired under this difference, and `min = Math.min(min, diff)` stores the optimal value. Index `k` is incremented to evaluate the next potential starting match until all possibilities are exhausted.

### Code

```java
class Solution {
    public int minimumAddedInteger(int[] nums1, int[] nums2) {

        int min = Integer.MAX_VALUE;
        int n1 = nums1.length;
        int n2 = nums2.length;

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int k = 0;

        while (k < nums1.length) {
            boolean vis[] = new boolean[n1];
            int diff = nums2[0] - nums1[k];
            int cnt = 0;
            for (int j = 0; j < nums2.length; j++) {
                for (int i = 0; i < nums1.length; i++) {
                    if (nums2[j] - nums1[i] == diff) {
                        if (vis[i] == false) {
                            cnt++;
                            vis[i] = true;
                            break;
                        }
                    }
                }
            }
            if (cnt == nums2.length) {
                min = Math.min(min, diff);
            }
            k++;
        }
        return min;
        
    }
}
```

### Complexity

- **Time Complexity:** $O(n_1 \log n_1 + n_2 \log n_2 + n_1^2 \cdot n_2)$  
  Sorting takes $O(n_1 \log n_1 + n_2 \log n_2)$. The outer `while` loop runs $n_1$ times. Inside, verifying the candidate pairs requires scanning all $n_1$ elements for each of the $n_2$ elements, taking $O(n_1 \cdot n_2)$ per candidate. With $n_1 \le 200$, the operations roughly total $200^3 \approx 8 \times 10^6$, which easily passes within the 1-second limit.

- **Space Complexity:** $O(n_1)$ auxiliary space  
  A boolean array `vis` of size $n_1$ is allocated in each iteration. Sorting also utilizes $O(\log n_1 + \log n_2)$ auxiliary stack space.

---

## 🕵️‍♂️ Follow-up Questions

1. **Can we optimize the candidate search range?**  
   Yes. Because exactly two elements are removed from `nums1`, the smallest element of `nums2` (`nums2[0]`) must match one of the first three elements of sorted `nums1` (`nums1[0]`, `nums1[1]`, or `nums1[2]`). Checking beyond index `2` is redundant.

2. **Can we optimize the verification step from $O(n_1 \cdot n_2)$ to $O(n_1)$?**  
   Yes. Since both arrays are sorted, we can use a two-pointer approach to verify if `nums2` is a valid subsequence of `nums1` shifted by `diff` in a single $O(n_1)$ pass, dropping overall runtime to $O(n_1 \log n_1)$.