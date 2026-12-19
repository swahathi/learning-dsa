class Solution {
    public int mostWordsFound(String[] sentences) {
        int [] count=new int[sentences.length];
        for(int j=0;j<sentences.length;j++){
            String sentence=sentences[j];
            for(int i=0;i<sentence.length();i++){
                if(sentence.charAt(i)==' '){
                count[j]++;
            }
        }}
        int max=count[0];
        for(int i=0;i<count.length;i++){
            if(count[i]>max){
                max=count[i];
            }
        }
        return max+1;
    }
}
    
