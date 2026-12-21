
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long leftSum = 0;
        long rightSum = 0;

        for (int num : nums) {
            rightSum += num;
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightAvg;

            if (i == n - 1) {
                rightAvg = 0;
            } else {
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(rightAvg - leftAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
