class Solution {
    public int reverseBits(int n) {
        int sum = 0;
        for(int i = 0; i < 32; i++){
            int rem = n % 2;
            sum = sum*2+rem;
            n/=2;
        }
        return sum;
    }
}