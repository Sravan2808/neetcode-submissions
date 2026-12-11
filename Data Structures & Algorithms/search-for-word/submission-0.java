class Solution {
    public boolean solve(int i, int j, int n, int m, char board[][], String word, int idx) {
        // if idx==word.length Base Case Condition
        if (idx == word.length())
            return true;

        // If Empty Board or Word Character != Board Character return false;
        if (i < 0 || j < 0 || i >= n || j >= m || board[i][j] == '.' || board[i][j] != word.charAt(idx))
            return false;

        char temp = board[i][j];
        board[i][j] = '.';

        // Check all four direction
        boolean ans = 
            solve(i-1,j,n,m,board,word,idx+1) ||
            solve(i+1,j,n,m,board,word,idx+1) ||
            solve(i,j+1,n,m,board,word,idx+1) || 
            solve(i,j-1,n,m,board,word,idx+1);

        board[i][j] = temp;

        return ans;
    }
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // Finding the words first element
                if (board[i][j] == word.charAt(0)) {
                    if (solve(i, j, n, m, board, word, 0))
                        return true;
                }
            }
        }
        return false;
    }
}
