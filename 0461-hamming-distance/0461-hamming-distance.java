class Solution {
    public int hammingDistance(int x, int y) {
        int num = x ^ y;
        int count = 0;
        while(num > 0){
            int rem = num % 2;
            if(rem == 1){
                count++;
            }
            num/=2;
        }
        return count;
    }
}