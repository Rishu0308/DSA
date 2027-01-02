class Solution {
    public void solve(List<List<Integer>> ans, List<Integer> curr,int nums[], int i, int target){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int j = i; j<nums.length; j++){
            if(nums[j]>target){
                break;
            }

            curr.add(nums[j]);

            solve(ans, curr, nums, j, target - nums[j]);

            curr.remove(curr.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(candidates);
        solve(ans, curr, candidates, 0, target);

        return ans;
    }
}