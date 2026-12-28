// Last updated: 12/28/2026, 11:57:33 AM
1class Solution {
2    public int arraySign(int[] nums) {
3        int product = 1;
4        for (int i = 0; i < nums.length; i++) {
5            if (nums[i] == 0) {
6                return 0;
7            }
8            if (nums[i] < 0) {
9                product = product * -1;
10            }
11        }
12        return product;
13    }
14}