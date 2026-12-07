class Solution {
    public boolean isSafe(int row, int col, char[][] board, int n){
        //check upper side
        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q')
                return false;
        }
        
        //check upper left side
        for(int i=row-1, j=col-1; i >= 0 && j >= 0 ; i--, j--){
            if(board[i][j] == 'Q')
                return false;
        }

        //check upper right side
        for(int i=row-1, j=col+1; i >= 0 && j < n ; i--, j++){
            if(board[i][j] == 'Q')
                return false;
        }
        return true;
    }

    public void generate(int row, int n, List<List<String>> ans, char[][] board){
        if(row == n){
            List<String> curr = new ArrayList<>();
            for(char[] r:board){
                curr.add(new String(r));
            }
            ans.add(curr);
            return;
        }
        for(int col=0; col<n; col++){
            if(isSafe(row, col, board, n)){
                board[row][col]='Q';

                generate(row+1, n, ans, board);

                board[row][col]='.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(char[] row: board){
            Arrays.fill(row,'.');
        }
        generate(0, n, ans, board);
        return ans;
    }
}