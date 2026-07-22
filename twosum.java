class Solution{
    public int[] twosum(int[]nums,int target){
        int[]array=new int[3];
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;i++){
                if(nums[i]+nums[j]==target){
                    array[0]=nums[i];
                    array[1]=nums[j];
                    return array;
                }

            }
        }
        return array;
    }
}