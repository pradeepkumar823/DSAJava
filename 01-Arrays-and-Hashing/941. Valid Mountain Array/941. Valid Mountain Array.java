1class Solution {
2    public boolean validMountainArray(int[] arr) {
3        int n=arr.length;
4        int i=0;
5        while(i+1<n&&arr[i]<arr[i+1]){
6            i++;
7        }
8        if(i==0||i==n-1){
9            return false;
10        }
11        while(i+1<n&&arr[i]>arr[i+1]){
12            i++;
13        }
14        return i==n-1;
15        
16    }
17}