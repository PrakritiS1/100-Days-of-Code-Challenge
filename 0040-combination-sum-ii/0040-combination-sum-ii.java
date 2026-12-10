
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(candidates);

        findSubset(candidates, 0, target, new ArrayList<>(), ans);

        return ans;
    }

    public void findSubset(int candidates[], int idx, int target,
                           List<Integer> current, List<List<Integer>> ans) {

        // Base case
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = idx; i < candidates.length; i++) {

            // Skip duplicates
            if (i > idx && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Since array is sorted
            if (candidates[i] > target) {
                break;
            }

            // Include
            current.add(candidates[i]);

            findSubset(candidates, i + 1, target - candidates[i],
                       current, ans);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
