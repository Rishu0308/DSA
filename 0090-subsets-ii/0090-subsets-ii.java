class Solution {
    void solve(List<List<Integer>> ans, List<Integer> cur, int nums[], int i){
        //Base Case
        if(i == nums.length){
            ans.add(new ArrayList<>(cur));
            return;
        }

        //Pick
        cur.add(nums[i]);
        solve(ans, cur, nums, i+1);

        //Backtracking
        cur.remove(cur.size() - 1);

        //Skip Duplicate
        while(i+1 < nums.length && nums[i] == nums[i+1]){
            i++;
        }

        //Not Pick
        solve(ans, cur, nums, i+1);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();

        Arrays.sort(nums);
        
        solve(ans, cur, nums, 0);

        return ans;
    }
}