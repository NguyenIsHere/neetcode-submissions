class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        dfs(nums, 0, subset, res);
        return res;
    }

    public void dfs(int[] nums, int i, List<Integer> subset, List<List<Integer>> res) {
        if (i == nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }

        // Branch 1: Include the current element
        subset.add(nums[i]);
        dfs(nums, i + 1, subset, res);

        // Backtrack: remove the element before exploring the exclude branch
        subset.remove(subset.size() - 1);

        // Branch 2: Exclude (skip) the current element
        dfs(nums, i + 1, subset, res);
        return;
    }
}
