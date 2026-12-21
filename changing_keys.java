class Solution {
    public int countKeyChanges(String s) {
        int count=0;
        String low=s.toLowerCase();
        for(int i=1;i<low.length();i++){
            if(low.charAt(i)==low.charAt(i-1)){continue;}
            else{count++;}
        }
        return count;
    }
}

//confused with the range of loop conditions