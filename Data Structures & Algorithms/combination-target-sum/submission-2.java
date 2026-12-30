class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> results = new ArrayList<>();
        List<Integer> currentGroup = new ArrayList<>();
        dfs(results, currentGroup, nums, target, 0, 0);
        return results;
    }

    private void dfs(List<List<Integer>> results, List<Integer> currentGroup, int[] nums,
        int target, int currentSum, int index) {
        // Check success condition BEFORE boundary check
        if (currentSum == target) {
            results.add(new ArrayList<>(currentGroup));
            return;
        }

        if (currentSum > target || index == nums.length) {
            return;
        }

        // Branch 1: Include nums[index] and stay at the same index (reuse allowed)
        currentGroup.add(nums[index]);
        dfs(results, currentGroup, nums, target, currentSum + nums[index], index);

        // Backtrack and Branch 2: Skip nums[index] and move to the next element
        currentGroup.remove(currentGroup.size() - 1);
        dfs(results, currentGroup, nums, target, currentSum, index + 1);
    }
}