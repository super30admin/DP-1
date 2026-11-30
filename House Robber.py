#Problem 2
#Using Memoization each index is solved only once. We store the result for each index once it’s computed.
#T: O(n)

#S: O(n)


class Solution:
    def rob(self, nums: list[int]) -> int:
        cache = [-1]*len(nums)

        def helper(nums, i):
            if i >= len(nums):
                return 0

            if cache[i] != -1:
                return cache[i]

            case0 = helper(nums, i+1)
            case1 = helper(nums, i+2) + nums[i]
            cache[i] = max(case0, case1)

            return cache[i]

        return helper(nums, 0)
