class Solution {
    public int hammingWeight(int n) {
        int sum = 0,place = 1,count = 0;
        while(n > 0){
           int rem = n % 2;
           sum = sum + rem*place;
           place*=10;
           n/=2;

           if(rem == 1)
            count++;

        } 
        return count; 
    }
}