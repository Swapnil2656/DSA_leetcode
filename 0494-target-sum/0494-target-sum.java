class Solution {
    int count = 0;

    public int findTargetSumWays(int[] nums, int target) {
        count = 0;
        backtrack(nums, 0, 0, target);
        return count;
    }
    void backtrack(int[] nums, int i, int sum, int target) {
        if (i == nums.length) {
            if (sum == target)
                count++;
            return;
        }
        backtrack(nums, i + 1, sum + nums[i], target);
        backtrack(nums, i + 1, sum - nums[i], target);
    }
}