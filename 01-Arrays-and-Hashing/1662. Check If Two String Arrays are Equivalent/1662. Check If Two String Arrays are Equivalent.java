1class Solution {
2    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
3        StringBuilder str1=new StringBuilder();
4        StringBuilder str2=new StringBuilder();
5
6        for(String word:word1){
7            str1.append(word);
8        }
9
10        for(String word:word2){
11            str2.append(word);
12        }
13
14        String s1=str1.toString();
15        String s2=str2.toString();
16        if(s1.equals(s2)){
17            return true;
18        }
19
20        return false;
21        
22    }
23}