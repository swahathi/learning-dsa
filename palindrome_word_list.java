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
//I struggled with returning the result and i moved on to save it as a seprate variable string to 
// return and i also confused the comparing format fro strings with numeric comparison
