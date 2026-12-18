class Solution {
    public int firstUniqChar(String s) {
        int[] freq= new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1){
                return i;
            }
        }
    
        return -1;
    }
}
// I learned that in the first logic code I wrote with O(n^2) time complexity,
// I can use two loops with iteration starting from beginning but use i != j.
// In the second frequency version, I understood that it can be saved as ASCII format
// and checked differently.