class Solution {
    String letterMap[] = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    private void solve(int idx, String digits, List<String> ans, String curr) {
        // Base Case Condition

        if (idx == digits.length()) {
            ans.add(curr);
            return;
        }

        int number = digits.charAt(idx) - '0'; // Every Number
        String numStr = letterMap[number];
        for (int i = 0; i < numStr.length(); i++)
            solve(idx + 1, digits, ans, curr + numStr.charAt(i));
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if(digits.length()==ans.size()) return ans;
        solve(0, digits, ans, "");
        return ans;
    }
}
