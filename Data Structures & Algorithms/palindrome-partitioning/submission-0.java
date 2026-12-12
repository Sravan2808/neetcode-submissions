class Solution {
    private boolean isPalindrome(String s,int left,int right){
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
    private void solve(int idx, int n, List<String> path, List<List<String>> result,String s) {
        // Base Case Condition
        if (idx == n) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = idx; i < n; i++) {
            if (isPalindrome(s, idx, i)) {
                // Add to the path
                path.add(s.substring(idx,i+1));
                // Explore
                solve(i + 1, n, path, result,s);
                // Remove
                path.remove(path.size() - 1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<String> path = new ArrayList<>();
        List<List<String>> result = new ArrayList<>();
        solve(0, s.length(), path, result,s);
        return result;
    }
}
