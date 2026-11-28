1class Solution {
2    public int largestAltitude(int[] gain) {
3
4        int maxAltitude = 0;
5        int currentAltitude = 0;
6
7        // Traverse altitude changes
8        for (int change : gain) {
9            currentAltitude += change;
10
11            // Track highest altitude reached
12            if (currentAltitude > maxAltitude) {
13                maxAltitude = currentAltitude;
14            }
15        }
16
17        return maxAltitude;
18    }
19}