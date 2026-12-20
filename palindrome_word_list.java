class Solution {
    public String firstPalindrome(String[] words) {
        String result="";
        for(int i=0;i<words.length;i++){
            String word=words[i];
            String reversed=new StringBuilder(word).reverse().toString();
            if(word.equals(reversed)){
                result=word;
                break;
            }
        }
        return result;
    }
}
