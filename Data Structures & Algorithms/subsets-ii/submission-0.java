class Solution {
    private void solve(int idx,int nums[],List<List<Integer>> ans,List<Integer> temp){

        if(idx==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Take 
        temp.add(nums[idx]);
        solve(idx+1,nums,ans,temp);
        temp.remove(temp.size()-1);

        // Not Taken
        for(int i=idx+1;i<nums.length;i++){
            if(nums[i]!=nums[idx]){
                solve(i,nums,ans,temp);
                return;
            }
        }

        solve(nums.length,nums,ans,temp);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        solve(0,nums,ans,new ArrayList<>());
        return ans;
    }
}
