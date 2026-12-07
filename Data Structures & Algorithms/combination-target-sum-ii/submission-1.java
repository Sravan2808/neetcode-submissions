class Solution {
    private void solve(int idx,int[] candidates,List<List<Integer>> ans,List<Integer> temp,int target){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(target<0 || idx==candidates.length) return;

        // Take
        temp.add(candidates[idx]);
        solve(idx+1,candidates,ans,temp,target-candidates[idx]);
        temp.remove(temp.size()-1);

        // Not Take
        for(int i=idx+1;i<candidates.length;i++){
            if(candidates[i]!=candidates[idx]){
                solve(i,candidates,ans,temp,target);
                return;
            }
            solve(candidates.length,candidates,ans,temp,target);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,candidates,ans,new ArrayList<>(),target);
        return ans;
    }
}
