//Given a string s, return the string after replacing every uppercase letter with the same lowercase letter.
//709: TO LOWERCASE

class Solution {
    public String toLowerCase(String s) {
        char[]arr=s.toCharArray();
        for(int i=0;i<s.length();i++){
            char letter=arr[i];
            if(Character.isUpperCase(letter)){
              arr[i]=Character.toLowerCase(letter);
            }
        }
        return new String(arr);
    }
}