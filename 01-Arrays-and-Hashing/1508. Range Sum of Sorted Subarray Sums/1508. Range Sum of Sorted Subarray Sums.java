1class Solution {
2    public int rangeSum(int[] nums, int n, int left, int right) {
3        int[] ansArray = new int[n * (n + 1) / 2];
4        int index = 0;
5        int MOD = 1000000007;
6
7        for (int i = 0; i < n; ++i) {
8            int sum = 0;
9            for (int j = i; j < n; ++j) {
10                sum = (sum + nums[j]) % MOD;
11                ansArray[index++] = sum;
12            }
13        }
14
15        Arrays.sort(ansArray);
16        long ans = 0;
17        for (int i = left - 1; i < right; ++i) {
18            ans = (ans + ansArray[i]) % MOD;
19        }
20        return (int) ans;
21    }
22}