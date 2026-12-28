<h2><a href="https://leetcode.com/problems/range-sum-of-sorted-subarray-sums">1508. Range Sum of Sorted Subarray Sums</a></h2>

<p>You are given the array <code>nums</code> consisting of <code>n</code> positive integers. You computed the sum of all non-empty continuous subarrays from the array and then sorted them in non-decreasing order, creating a new array of <code>n * (n + 1) / 2</code> numbers.</p>

<p><em>Return the sum of the numbers from index </em><code>left</code><em> to index </em><code>right</code> (<strong>indexed from 1</strong>)<em>, inclusive, in the new array. </em>Since the answer can be a huge number return it modulo <code>10<sup>9</sup> + 7</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground" fdprocessedid="kxn87f">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground" fdprocessedid="w6jcc">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,3,4], n = 4, left = 1, right = 5
<strong>Output:</strong> 13 
<strong>Explanation:</strong> All subarray sums are 1, 3, 6, 10, 2, 5, 9, 3, 7, 4. After sorting them in non-decreasing order we have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 1 to ri = 5 is 1 + 2 + 3 + 3 + 4 = 13. 
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,3,4], n = 4, left = 3, right = 4
<strong>Output:</strong> 6
<strong>Explanation:</strong> The given array is the same as example 1. We have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 3 to ri = 4 is 3 + 3 = 6.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,3,4], n = 4, left = 1, right = 10
<strong>Output:</strong> 50
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == nums.length</code></li>
	<li><code>1 &lt;= nums.length &lt;= 1000</code></li>
	<li><code>1 &lt;= nums[i] &lt;= 100</code></li>
	<li><code>1 &lt;= left &lt;= right &lt;= n * (n + 1) / 2</code></li>
</ul>


---

# 🛍️ Range-Sum-of-Sorted-Subarray-Sums | Explained

## Approach 1: Generate All Subarray Sums and Sort

### Intuition
Imagine you have a bakery counter displaying slices of cake of various lengths. You want to find every possible continuous slice combination, weigh each one, arrange the weights from lightest to heaviest on a shelf, and sum the weights between two positions. 

Because the input size $n$ is up to $1000$, the total number of continuous subarrays is $\frac{n(n + 1)}{2} \approx 500{,}000$. This count is small enough to generate every subarray sum directly, store them in a single array, sort that array, and grab the slice of sums between `left` and `right`.

### Algorithm Visualized
```mermaid
graph TD
    A["Allocate array for all sums"] --> B["Compute every subarray sum"]
    B --> C["Sort sums in ascending order"]
    C --> D["Accumulate range from left to right"]
    D --> E["Return accumulated sum"]
```

### Approach
1. **Allocate Memory**: Allocate an array `ansArray` of size $\frac{n(n + 1)}{2}$ to store every contiguous subarray sum.
2. **Generate Subarray Sums**: Use two nested loops. The outer loop fixes the start index $i$, and the inner loop extends the end index $j$. Maintain a running sum to compute each subarray sum in $O(1)$ time per subarray, then append it to `ansArray`.
3. **Sort**: Use standard sorting (`Arrays.sort`) to sort all generated sums in non-decreasing order.
4. **Sum the Query Range**: Convert the 1-based indices `left` and `right` to 0-based indices (`left - 1` to `right - 1`). Sum elements within this range modulo $10^9 + 7$ and return the result.

### Detailed Code Analysis

**Initialization and Allocation (`Lines 3-5`):**
The code calculates the exact number of subarrays using the formula $n(n + 1) / 2$ and allocates `ansArray`. It also initializes a pointer `index` to track insertion into `ansArray` and defines the modulo constant `MOD = 1000000007`.

**Subarray Sum Generation (`Lines 7-13`):**
The outer loop picks each starting index `i`. For a chosen `i`, the running variable `sum` accumulates values as the inner loop pointer `j` moves to the right. Each calculated `sum` is placed directly into `ansArray[index++]`. Because $n \le 1000$ and $nums[i] \le 100$, the maximum possible subarray sum is $100{,}000$, well below `MOD`.

**Sorting and Range Summation (`Lines 15-20`):**
`Arrays.sort(ansArray)` sorts all $\approx 5 \times 10^5$ elements using Dual-Pivot Quicksort. Then, a loop iterates from index `left - 1` to `right - 1`, accumulating the target values into a 64-bit integer `ans` with modulo arithmetic applied at each step to avoid integer overflow before casting to `int`.

### Code
```java
class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        int[] ansArray = new int[n * (n + 1) / 2];
        int index = 0;
        int MOD = 1000000007;

        for (int i = 0; i < n; ++i) {
            int sum = 0;
            for (int j = i; j < n; ++j) {
                sum = (sum + nums[j]) % MOD;
                ansArray[index++] = sum;
            }
        }

        Arrays.sort(ansArray);
        long ans = 0;
        for (int i = left - 1; i < right; ++i) {
            ans = (ans + ansArray[i]) % MOD;
        }
        return (int) ans;
    }
}
```

### Complexity
- **Time Complexity:** $O(n^2 \log n)$  
  - Generating all subarray sums takes $O(n^2)$ time.  
  - The number of sums is $M = \frac{n(n + 1)}{2}$. Sorting an array of size $M$ takes $O(M \log M) = O(n^2 \log(n^2)) = O(n^2 \log n)$.  
  - Summing the range takes $O(\text{right} - \text{left} + 1) \le O(n^2)$.
- **Space Complexity:** $O(n^2)$  
  - Requires an array to hold all $M = \frac{n(n + 1)}{2}$ subarray sums, which requires $\approx 5 \times 10^5$ integers (around 2 MB of memory).

---

## 🕵️‍♂️ Follow-up Questions

1. **How can you reduce the space complexity if $n$ is up to $10^5$?**  
   - We cannot store all $O(n^2)$ sums in memory. Instead, we can use a **Min-Heap (Priority Queue)** initialized with all single-element subarrays `(nums[i], i, i)`. We extract the minimum element and push the extended subarray `(sum + nums[j + 1], i, j + 1)` up to `right` times. This reduces space to $O(n)$ and time to $O(\text{right} \cdot \log n)$.
   
2. **Can this problem be solved in sub-quadratic time?**  
   - Yes, using **Binary Search + Prefix Sums + Two Pointers**. We can binary search for the $k$-th smallest subarray sum, count how many subarray sums are $\le X$, and compute their cumulative prefix sum. This achieves $O(n \log(\sum nums))$ time and $O(n)$ space.