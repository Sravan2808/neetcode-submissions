class Solution {
    private void solve(int idx,int n,int nums[],List<List<Integer>> ans,
        List<Integer> temp,int target){

            if(target==0){
                ans.add(new ArrayList<>(temp));
                return;
            }

            if(target<0 || idx==n) return;
            
            // Take
            temp.add(nums[idx]);
            solve(idx,n,nums,ans,temp,target-nums[idx]);
            temp.remove(temp.size()-1);

            // Not Take
            solve(idx+1,n,nums,ans,temp,target);
        }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans =  new ArrayList<>();
        int n = nums.length;
        solve(0,n,nums,ans,new ArrayList<>(),target);
        return ans;
    }
}
