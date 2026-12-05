class Solution {
    private void backTrack(List<List<Integer>> ans,List<Integer> permu,int nums[])
    {
        if(permu.size()==nums.length){
            ans.add(new ArrayList<>(permu));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(permu.contains(nums[i])) continue;
            permu.add(nums[i]);
            backTrack(ans,permu,nums);
            permu.remove(permu.size()-1);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        backTrack(ans,new ArrayList<>(),nums);
        return ans;
    }
}
