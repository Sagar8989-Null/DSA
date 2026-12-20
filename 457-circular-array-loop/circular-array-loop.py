
class Solution(object):
    def circularArrayLoop(self, nums):

        n = len(nums)

        for start in range(n):

            i = start
            seen = set()
            direction = nums[i] > 0

            while True:
                
                if nums[i] == 0 or (nums[i] > 0) != direction:
                    break

                next_i = (i + nums[i]) % n

                if next_i == i:
                    break

                if next_i in seen:
                    return True

                seen.add(i)
                i = next_i

        return False
