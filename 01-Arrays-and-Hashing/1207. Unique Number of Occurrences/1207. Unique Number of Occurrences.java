1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3        Map<Integer,Integer> map=new HashMap<>();
4        Set<Integer> set=new HashSet<>();
5        for(int i:arr){
6            map.put(i,map.getOrDefault(i,0)+1);
7        }
8        /*in will add all the freuency inthe hash set if the freq already contains
9        //then i will just return false if my freuency is unique then i will add all and return true;*/
10     
11        for(int key:map.keySet()){
12            if(set.contains(map.get(key))){
13                return false;
14            }
15            set.add(map.get(key));
16           
17        }
18        return true;
19    }
20}