# Last updated: 12/28/2026, 2:20:25 PM
1class Solution:
2    def maxProduct(self, nums: List[int]) -> int:
3        nums.sort()
4        n = len(nums)
5        return (nums[n-1] - 1) * (nums[n-2] - 1)   