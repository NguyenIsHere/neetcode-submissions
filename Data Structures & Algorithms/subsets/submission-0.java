class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> results = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();
        addSubsets(results, temp, nums, 0);

        return results;
    }

    private void addSubsets(
        List<List<Integer>> results, List<Integer> temp, int[] nums, int index) {
        if (index == nums.length) {
            results.add(new ArrayList<>(temp));
            return;
        }

        // Branch 1: Include the current element
        temp.add(nums[index]);
        addSubsets(results, temp, nums, index + 1);

        // Backtrack: remove the element before exploring the exclude branch
        temp.remove(temp.size() - 1);

        // Branch 2: Exclude (skip) the current element (cuz we just removed it above)
        addSubsets(results, temp, nums, index + 1);
    }
}
