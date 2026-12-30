class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> results = new ArrayList<>();
        List<Integer> group = new ArrayList<>();
        dfs(results, group, nums, target, 0, 0);
        return results;
    }

    private void dfs(List<List<Integer>> results, List<Integer> group, int[] nums, int target,
        int currSum, int index) {
        if (currSum > target || index == nums.length) {
            return;
        }

        if (currSum == target) {
            results.add(new ArrayList<>(group));
            return;
        }

        currSum += nums[index];
        group.add(nums[index]);
        dfs(results, group, nums, target, currSum, index);

        group.remove(group.size() - 1);
        currSum -= nums[index];
        dfs(results, group, nums, target, currSum, index + 1);
    }
}
