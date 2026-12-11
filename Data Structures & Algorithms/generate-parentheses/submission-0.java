class Solution {
    private void solve(int open,int close,List<String> result,String curr,int n){

        if(open>n) return;
        if(open+close == 2*n && open==close){
            result.add(curr);
            return;
        }
        solve(open+1,close,result,curr+'(',n);
        if(open>close) solve(open,close+1,result,curr+')',n);
    }
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        solve(0,0,result,"",n);
        return result;
    }
}
