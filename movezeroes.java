//Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.

class Solution{
    public void moveZeroes(int []nums){
        int i=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=0){ //if non zero
                int temp=nums[i]; //swap numbers
                nums[i]=nums[j];
                nums[j]=temp;
                i++; //iterate i only if elements not equal
            }
        }
    }
}