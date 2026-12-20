class Solution {
    public int differenceOfSum(int[] nums) {
        int esum=0;
        int dsum=0;
        for(int i=0;i<nums.length;i++){
            esum+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            while(num>0){
                int digit=num%10;
                dsum+=digit;
                num=num/10;
            }
        }
        return Math.abs(esum-dsum);
    }
}
//i forgot abou the Math. for the format for absolute difference