//Given a signed 32-bit integer x, return x with its digits reversed.
//If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], 
//then return 0.

class Solution {
    public int reverse(int x) {
        long rev=0;
        int temp=x;
        int digit;
        
        while(temp!=0){
            digit=temp%10;
            rev=digit+rev*10;
            temp/=10;
        }
        if(rev<Integer.MIN_VALUE || rev>Integer.MAX_VALUE)
        {
            return 0;
        }
        return (int)rev;
    }
}
/*Time  Complexity is O(1) since each digit takes one while loop execution,
 and the number can atleast take -2^31 and +2^31 values which takes atmost 10 digits 
 and it has a fixed upper bound limit*/