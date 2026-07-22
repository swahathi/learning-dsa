//Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.

class Solution{
    public int removeDuplicates(int[]nums){
        int i=0;
        for(int j=1;j<nums.length;i++){
            if(nums[j]!=nums[i]){       //if elements are same continue
                i++;
                nums[i]=nums[j];    //if different overwrite 
            }
        }
        return i+1;
    }
}