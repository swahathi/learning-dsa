class Solution {
    public int countDigits(int num) {
        int o=num;
        int count=0;
        while(o>0){
            int digit=o%10;
            if(num%digit==0){
                count++;
            }
        o=o/10;
        }
        return count;
    }
}