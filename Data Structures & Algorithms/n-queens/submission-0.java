class Solution {
    private boolean checkValid(int row,int col,List<String> board){
        int r = row;
        int c = col;

        // Checking the top element
        while(r>=0){
            if(board.get(r).charAt(c) == 'Q') return false;
            r--;
        }

        r = row;c=col; //Retriving the original values

        // Checking the bottoms Elements
        while(r<board.size()){
            if(board.get(r).charAt(c)=='Q') return false;
            r++;
        }
        r = row;c=col; //Retriving the original values

        // Checking top-right diagonal
        while(r>=0 && c<board.get(0).length()){
            if(board.get(r).charAt(c)=='Q') return false;
            r--;c++;
        }
        r = row;c=col; //Retriving the original values

        // Checking top-left diagonal
        while(r>=0 && c>=0){
            if(board.get(r).charAt(c)=='Q') return false;
            r--;
            c--;
        }
        return true;
    } 
    private void solve(int row,List<List<String>> ans,List<String> board){
        // Base Case Condition
        if(row == board.size()){
            ans.add(new ArrayList<>(board));
            return;
        }

        for(int col=0;col<board.get(0).length();col++){
            if(checkValid(row,col,board)){
                // Get the entire row 
                char rowArr[] = board.get(row).toCharArray();
                rowArr[col] = 'Q'; //Add row with col 'Q'
                board.set(row,new String(rowArr)); //set to the board
                solve(row+1,ans,board); //Next Row
                // REmove the insert row with col
                rowArr[col] = '.';
                board.set(row,new String(rowArr));
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        List<String> board = new ArrayList<>();
        for(int i=0;i<n;i++) board.add(".".repeat(n));
        solve(0,ans,board);
        return ans;
    }
}
