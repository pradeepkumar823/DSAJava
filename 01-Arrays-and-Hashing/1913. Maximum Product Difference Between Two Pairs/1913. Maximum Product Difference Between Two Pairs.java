1class Solution {
2    public int maxProductDifference(int[] nums) {
3        int ans = 0;
4        int maxNumber = Integer.MIN_VALUE;
5        int minNumber = Integer.MAX_VALUE;
6        for (int i = 0; i < nums.length; i++) {
7            for (int j = i + 1; j < nums.length; j++) {
8
9                int prod = nums[i] * nums[j];
10                maxNumber = Math.max(prod, maxNumber);
11                minNumber = Math.min(minNumber, prod);
12
13                ans = maxNumber - minNumber;
14
15            }
16        }
17        return ans;
18    }
19}