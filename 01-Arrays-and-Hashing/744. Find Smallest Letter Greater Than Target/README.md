<h2><a href="https://leetcode.com/problems/find-smallest-letter-greater-than-target">744. Find Smallest Letter Greater Than Target</a></h2>

<p>You are given an array of characters <code>letters</code> that is sorted in <strong>non-decreasing order</strong>, and a character <code>target</code>. There are <strong>at least two different</strong> characters in <code>letters</code>.</p>

<p>Return <em>the smallest character in </em><code>letters</code><em> that is lexicographically greater than </em><code>target</code>. If such a character does not exist, return the first character in <code>letters</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> letters = ["c","f","j"], target = "a"
<strong>Output:</strong> "c"
<strong>Explanation:</strong> The smallest character that is lexicographically greater than 'a' in letters is 'c'.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> letters = ["c","f","j"], target = "c"
<strong>Output:</strong> "f"
<strong>Explanation:</strong> The smallest character that is lexicographically greater than 'c' in letters is 'f'.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> letters = ["x","x","y","y"], target = "z"
<strong>Output:</strong> "x"
<strong>Explanation:</strong> There are no characters in letters that is lexicographically greater than 'z' so we return letters[0].
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>2 &lt;= letters.length &lt;= 10<sup>4</sup></code></li>
	<li><code>letters[i]</code> is a lowercase English letter.</li>
	<li><code>letters</code> is sorted in <strong>non-decreasing</strong> order.</li>
	<li><code>letters</code> contains at least two different characters.</li>
	<li><code>target</code> is a lowercase English letter.</li>
</ul>


---

# 🛍️ Find-Smallest-Letter-Greater-Than-Target | Explained

## Approach 1: Binary Search (Upper Bound)

### Intuition
Think of looking at a daily bus timetable sorted by departure time. You want to catch the very next bus departing strictly after your arrival time. If you arrive after the last bus of the night has already left, the schedule simply wraps around to the first bus tomorrow morning. 

Because the character array is already sorted, we do not need to scan each letter linearly. We can repeatedly bisect the search space to find the first character strictly greater than the target.

### Algorithm Visualized

```mermaid
flowchart TD
    A["Initialize search boundary"] --> B{"Is range valid"}
    B -- "Yes" --> C["Check middle letter"]
    C --> D["Narrow search window"]
    D --> B
    B -- "No" --> E["Wrap index with modulo"]
    E --> F["Return target letter"]
```

### Approach
1. **Define the Search Window:** Initialize two pointers, `left` at index `0` and `right` at the last index (`letters.length - 1`).
2. **Binary Search for Upper Bound:**
   - Find the midpoint using `left + (right - left) / 2` to prevent potential integer overflow.
   - If `letters[mid] <= target`, the desired letter must be strictly to the right. Move `left = mid + 1`.
   - If `letters[mid] > target`, `letters[mid]` could be the answer, but a smaller valid character might exist to the left. Narrow the search space by setting `right = mid - 1`.
3. **Handle Circular Wrap-around:** When the loop terminates, `left` points to the smallest letter strictly greater than `target`. If `target` is greater than or equal to all letters, `left` will equal `letters.length`. Using the modulo operator `left % letters.length` naturally wraps the index back to `0`.

### Detailed Code Analysis

**Boundary Initialization:**
Lines 3–4 set the pointers `left = 0` and `right = letters.length - 1`. This defines the inclusive bounds of the array that could potentially hold our target.

**Bisection and Range Narrowing:**
Lines 6–13 execute the binary search loop while `left <= right`. The midpoint is calculated safely on line 7. The check `letters[mid] <= target` ensures we discard all characters that are smaller than or equal to `target`. By strictly moving `left = mid + 1`, we guarantee that `left` will land on the first element that is strictly greater than `target`. If the midpoint is already greater, `right = mid - 1` eliminates the right half while keeping candidates at or before `mid` in play.

**Modulo Result Resolution:**
Line 15 handles the circular condition specified in the problem. If no element is strictly greater than `target`, `left` increments until it reaches `letters.length`. Taking `left % letters.length` resets the index to `0` without needing an explicit `if` check, returning the first letter in the array.

### Code
```java
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left = 0;
        int right = letters.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (letters[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return letters[left % letters.length];
    }
}
```

### Complexity
- **Time:** $O(\log n)$, where $n$ is the number of elements in `letters`. The search space is halved in every iteration.
- **Space:** $O(1)$, as the algorithm only uses a few pointers and variables in place without allocating extra memory.

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **How would you handle finding the *first occurrence* of a character equal to or greater than `target` (Lower Bound)?**
   - You would change the condition to `if (letters[mid] < target) left = mid + 1; else right = mid - 1;`. This retains duplicates of `target` and finds the earliest occurrence.

2. **Can this solution fail if `letters` contains duplicate characters?**
   - No. The strict inequality check `letters[mid] <= target` pushes `left` beyond all duplicates of `target`, ensuring it always stops at the first character strictly greater than `target`.