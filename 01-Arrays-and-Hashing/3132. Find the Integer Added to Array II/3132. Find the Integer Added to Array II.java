1class Solution {
2    public int minimumAddedInteger(int[] nums1, int[] nums2) {
3
4        int min =Integer.MAX_VALUE;
5        int n1=nums1.length;
6        int n2=nums2.length;
7
8        Arrays.sort(nums1);
9        Arrays.sort(nums2);
10
11        int k =0;
12
13        while(k<nums1.length){
14            boolean vis[]=new boolean[n1];
15            int diff=nums2[0]-nums1[k];
16            int cnt=0;
17            for(int j=0;j<nums2.length;j++){
18                for(int i=0;i<nums1.length;i++){
19                    if(nums2[j]-nums1[i]==diff){
20                        if(vis[i]==false){
21                            cnt++;
22                            vis[i]=true;
23                            break;
24                        }
25                    }
26                }
27            }
28            if(cnt==nums2.length){
29                min=Math.min(min,diff);
30            }
31            k++;
32        }
33        return min;
34        
35    }
36}