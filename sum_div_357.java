class Solution {
    public int sumOfMultiples(int n) {
        int [] nums=new int [n];
        int sum=0;
        int j=0;
        for(int i=1;i<n+1;i++){
            if(i%3==0 || i%5==0 || i%7==0){
                nums[j]=i;
                j++;
            }
        }
        for(int i=0;i<nums.length;i++){
                sum+=nums[i];
        }
        return sum;
    }
}