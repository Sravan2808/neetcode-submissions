class Solution {
    private void solve(int idx,int n,int nums[],
    List<List<Integer>> ans,List<Integer> temp){
        if(idx==n){
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Take
        temp.add(nums[idx]);
        solve(idx+1,n,nums,ans,temp);
        temp.remove(temp.size()-1);

        // Not Take
        solve(idx+1,n,nums,ans,temp);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        solve(0,n,nums,ans,new ArrayList<>());
        return ans;
    }
}
