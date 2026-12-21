class Solution(object):

    def minimumAverageDifference(self, nums):

        n = len(nums)

        leftSum = 0
        rightSum = sum(nums)

        Min = float('inf')
        ans = 0 
        
        for i in range(n):

            leftSum += nums[i]
            rightSum -= nums[i]

            leftAvg = leftSum // (i + 1)

            if i == n - 1:
                rightAvg = 0
            else:
                rightAvg = rightSum // (n - i - 1)

            diff = abs(rightAvg - leftAvg)

            if diff < Min:
                Min = diff
                ans = i

        return ans
