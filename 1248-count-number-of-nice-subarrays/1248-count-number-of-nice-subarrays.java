class Solution {
    public int numberOfSubarrays(int[] nums, int k) {

        int[] freq = new int[nums.length + 1];

        freq[0] = 1;

        int oddCount = 0;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 != 0) {
                oddCount++;
            }
            int need = oddCount - k;
            if(need >= 0){
               ans += freq[need];
            }
            freq[oddCount]++;
        }

        return ans;
    }
}