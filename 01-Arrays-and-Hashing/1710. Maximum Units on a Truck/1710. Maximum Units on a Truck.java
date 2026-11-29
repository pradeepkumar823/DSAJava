1class Solution {
2    public int maximumUnits(int[][] boxTypes, int truckSize) {
3        int n = boxTypes.length;
4        for (int i = 0; i < n; i++) {
5            int t = boxTypes[i][0];
6            boxTypes[i][0] = boxTypes[i][1];
7            boxTypes[i][1] = t;
8        }
9        Arrays.sort(boxTypes, (p, q) -> p[0] != q[0] ? Integer.compare(p[0], q[0]) : Integer.compare(p[1], q[1]));
10        int cnt = 0;
11        for (int i = n - 1; i >= 0; i--) {
12            if (boxTypes[i][1] <= truckSize) {
13                cnt += boxTypes[i][0] * boxTypes[i][1];
14                truckSize -= boxTypes[i][1];
15            } else {
16                cnt += boxTypes[i][0] * truckSize;
17                truckSize = 0;
18                break;
19            }
20        }
21        return cnt;
22    }
23}