class Solution {
    public int findGCD(int[] nums) {
        int max=-1000;
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(nums[i]>nums[j]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
        }
        int gcd=0;
        int low=nums[0];
        int high=nums[n-1];
        for(int i=1;i<low+1;i++){
            if(low%i==0 && high%i==0){
                gcd=i;
            }
        }
        return gcd;
    }
}