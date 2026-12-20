class Solution {
    public long subArrayRanges(int[] nums) {

        int MAX,MIN;
        long ANS = 0;

        for (int i = 0; i < nums.length; i++){
            
            MAX = MIN = nums[i];

            for (int j = i; j < nums.length; j++){
                
                MAX = Math.max(MAX,nums[j]);
                MIN = Math.min(MIN,nums[j]);
                ANS = ANS + (MAX - MIN);
            }
        }
        return ANS;
    }
}